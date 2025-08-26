package login_pages

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows


import internal.GlobalVariable

public class ExecuteLoginTest {
	@Keyword
	def runLoginTests() {
		def testData = findTestData('Login_Data')
		for (int i = 1; i <= testData.getRowNumbers(); i++) {
			String username = testData.getValue('username', i)
			String password = testData.getValue('password', i)
			String expected = testData.getValue('expected_result', i)
			WebUI.openBrowser("https://practicetestautomation.com/practice-test-login/")
			new login_pages.LogInActions().loginAs(username, password)
			if (expected == 'Logged In Successfully') {
				new login_pages.Logged_succesfully().SuccesLogin()
			} else {
				new login_pages.id_error().invalid_login()
			}
			WebUI.closeBrowser()
		}
	}
}
