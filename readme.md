

```
notepad $env:USERPROFILE\.wslconfig
```

Paste this in

```
[wsl2]
nestedVirtualization=true
```

If on windows, enter WSL

```
wsl
```

Run the container via this command

```
docker run --privileged --device /dev/kvm --rm \
  -v "$(pwd)/images:/android-images" \
  -v "$(pwd)/apps:/app/apps" \
  -v "$(pwd)/test_script.py:/app/test_script.py" \
  appium-runner
```

## Building the container

```bash
docker build -t appium-runner .
```

## Modifying the android images

Go to the entrypoint.sh file and add images via this line

```bash
# --- List of Required Android Images ---
# You can add as many image strings here as needed.
REQUIRED_IMAGES=(
    "system-images;android-34;google_apis;x86_64" # Android 14
    "system-images;android-35;google_apis;x86_64" # Android 15
    "system-images;android-36;google_apis;x86_64" # Android 16
)
```