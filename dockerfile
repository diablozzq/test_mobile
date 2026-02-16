FROM appium/appium:v3.2.0-p0

USER root

# 1. Basic Packages
# Added 'curl' to download the uv installation script
RUN apt-get -qqy update && apt-get -qqy install --no-install-recommends \
    ca-certificates \
    python3-pip \
    socat \
    supervisor \
    unzip \
    wget \
    curl \
    libxcomposite-dev \
 && apt-get autoremove -y \
 && apt-get clean all \
 && rm -rf /var/lib/apt/lists/*

# 2. Setup Android Emulator Tools
ENV PATH=${PATH}:${ANDROID_HOME}/emulator:${ANDROID_HOME}/build-tools
RUN yes | sdkmanager --licenses \
 && sdkmanager "emulator" \
 && ln -s ${ANDROID_HOME}/emulator/emulator /usr/bin/ || true

 # 3. Install uv and Setup Python Virtual Environment
RUN curl -LsSf https://astral.sh/uv/install.sh | sh
ENV PATH="/root/.local/bin:$PATH"
RUN uv venv /opt/venv
ENV VIRTUAL_ENV="/opt/venv"
ENV PATH="/opt/venv/bin:$PATH"
RUN uv pip install Appium-Python-Client html-testRunner

# 4. Install Appium UIAutomator2 Driver
# Appium 2.x requires explicit driver installation
RUN appium driver install uiautomator2

# 5. Setup Image Persistence Directory
RUN mkdir -p /android-images \
 && ln -s /android-images ${ANDROID_HOME}/system-images

# 6. Setup App Workspace
WORKDIR /app
COPY entrypoint.sh /app/entrypoint.sh
COPY run_suite.py /app/run_suite.py
RUN chmod +x /app/entrypoint.sh

EXPOSE 4723 5554 5555

ENTRYPOINT ["/app/entrypoint.sh"]