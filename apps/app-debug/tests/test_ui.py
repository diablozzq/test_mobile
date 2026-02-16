import unittest
from appium.webdriver.common.appiumby import AppiumBy
import os

class MobileUITests(unittest.TestCase):
    # Placeholders injected by run_suite.py
    driver = None
    error_dir = ""

    def test_button_click(self):
        try:
            self.driver.implicitly_wait(5)
            # Replace with your actual element logic
            el = self.driver.find_element(AppiumBy.ACCESSIBILITY_ID, "Login")
            el.click()
        except Exception as e:
            # Capture failure artifacts
            filename = f"{self._testMethodName}"
            self.driver.save_screenshot(os.path.join(self.error_dir, f"{filename}.png"))
            with open(os.path.join(self.error_dir, f"{filename}.xml"), "w") as f:
                f.write(self.driver.page_source)
            raise e
    def test_verify_editor_and_cancel(self):
        try:
            self.driver.implicitly_wait(5)
            
            # Verify the Title field exists using its Resource ID
            title_field = self.driver.find_element(AppiumBy.ID, "edu.gatech.seclass.jobcompare6300:id/titleDID")
            title_field.send_keys("Software Engineer")
            
            # Click the CANCEL button
            cancel_btn = self.driver.find_element(AppiumBy.ID, "edu.gatech.seclass.jobcompare6300:id/cancelButtonDID")
            cancel_btn.click()
            
        except Exception as e:
            filename = f"{self._testMethodName}"
            self.driver.save_screenshot(os.path.join(self.error_dir, f"{filename}.png"))
            with open(os.path.join(self.error_dir, f"{filename}.xml"), "w") as f:
                f.write(self.driver.page_source)
            raise e