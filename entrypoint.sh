#!/bin/bash
set -e

# Define OS versions to test against
REQUIRED_IMAGES=(
    "system-images;android-36;google_apis;x86_64"
    "system-images;android-35;google_apis;x86_64"
    "system-images;android-34;google_apis;x86_64"
)

for IMAGE in "${REQUIRED_IMAGES[@]}"; do
    OS_LABEL=$(echo $IMAGE | cut -d';' -f2) # e.g. android-34
    AVD_NAME="dev_${OS_LABEL}"

    echo "------------------------------------------------"
    echo "🌐 Environment: $OS_LABEL"
    echo "------------------------------------------------"

    # 1. Ensure Image exists
    if ! sdkmanager --list_installed | grep -q "${IMAGE}"; then
        echo "📥 Downloading $IMAGE..."
        yes | sdkmanager "${IMAGE}" > /dev/null
    fi

    # 2. Re-create AVD for a fresh slate
    echo "no" | avdmanager create avd -n "${AVD_NAME}" -k "${IMAGE}" --force

    # 3. Start Emulator
    emulator @${AVD_NAME} -no-window -no-audio -no-boot-anim -gpu swiftshader_indirect &
    EMULATOR_PID=$!

    # 4. Wait for Boot
    adb wait-for-device
    while [ "$(adb shell getprop sys.boot_completed | tr -d '\r')" != "1" ]; do sleep 2; done
    echo "✅ Emulator Online"

    # 5. Start Appium (Bind to 0.0.0.0 and use a wait loop)
    echo "--- Starting Appium Server ---"
    appium --address 0.0.0.0 --relaxed-security > /app/appium.log 2>&1 &
    APPIUM_PID=$!

    echo "Waiting for Appium to respond..."
    # Poll Appium status endpoint until it returns HTTP 200
    until curl -s http://127.0.0.1:4723/status > /dev/null; do
        echo "..."
        sleep 2
    done
    echo "✅ Appium is up and running"

    # 6. Run the Modular Suite
    python3 /app/run_suite.py "$OS_LABEL"

    # 7. Cleanup for next OS
    kill $APPIUM_PID
    kill $EMULATOR_PID
    wait $EMULATOR_PID 2>/dev/null || true
    sleep 2
done