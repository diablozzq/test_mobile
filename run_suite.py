import unittest
import os
import glob
import HtmlTestRunner
from appium import webdriver
from appium.options.android import UiAutomator2Options

def run_modular_suite(target_os_label):
    apps_root = "/app/apps"
    
    # 1. Find all subdirectories in /app/apps
    for entry in os.listdir(apps_root):
        apk_dir = os.path.join(apps_root, entry)
        if not os.path.isdir(apk_dir):
            continue

        # 2. Identify the APK and Test folder
        apk_files = glob.glob(os.path.join(apk_dir, "*.apk"))
        test_folder = os.path.join(apk_dir, "tests")

        if not apk_files or not os.path.exists(test_folder):
            print(f"⏩ Skipping {entry}: Missing .apk or /tests folder")
            continue

        target_apk = apk_files[0]
        report_dir = os.path.join(apk_dir, "reports")
        error_dir_base = os.path.join(apk_dir, "errors")
        
        os.makedirs(report_dir, exist_ok=True)
        os.makedirs(error_dir_base, exist_ok=True)

        print(f"🚀 Testing APK: {os.path.basename(target_apk)} on {target_os_label}")

        # 3. Discover Tests
        loader = unittest.TestLoader()
        suite = loader.discover(start_dir=test_folder, pattern='*.py')

        # 4. Appium Driver Setup
        options = UiAutomator2Options()
        options.platform_name = 'Android'
        options.automation_name = 'UiAutomator2'
        options.device_name = 'emulator-5554'
        options.app = target_apk
        options.enforce_app_install = True 

        driver = webdriver.Remote('http://localhost:4723', options=options)

        # 5. Inject Context into Test Instances
        for test_group in suite:
            for test_case in test_group:
                if hasattr(test_case, '__iter__'): # Handle nested suites
                    for sub_test in test_case:
                        sub_test.driver = driver
                        sub_test.error_dir = os.path.join(error_dir_base, sub_test.__class__.__name__)
                        os.makedirs(sub_test.error_dir, exist_ok=True)
                else:
                    test_case.driver = driver
                    test_case.error_dir = os.path.join(error_dir_base, test_case.__class__.__name__)
                    os.makedirs(test_case.error_dir, exist_ok=True)

        # 6. Execute and Report
        runner = HtmlTestRunner.HTMLTestRunner(
            output=report_dir,
            report_name=f"Report_{target_os_label}",
            combine_reports=True,
            add_timestamp=True
        )
        runner.run(suite)
        driver.quit()

if __name__ == "__main__":
    import sys
    os_label = sys.argv[1] if len(sys.argv) > 1 else "Android_Unknown"
    run_modular_suite(os_label)