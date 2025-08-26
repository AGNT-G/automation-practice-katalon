import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
WebUI.openBrowser("https://testpages.herokuapp.com/styled/basic-html-form-test.html")
WebUI.maximizeWindow()
WebUI.waitForElementVisible(findTestObject('Object Repository/Test_Dropdown'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Test_Dropdown'))
WebUI.selectOptionByLabel(findTestObject('Object Repository/Test_Dropdown'), 'Drop Down Item 2', false)
WebUI.click(findTestObject('Object Repository/Radio_Item_1'))
WebUI.click(findTestObject('Object Repository/Submit_button'))
WebUI.verifyElementText(findTestObject('Object Repository/Verify_Title'), 'Processed Form Details')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_rd'), 'rd1')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_dd2'), 'dd2')
