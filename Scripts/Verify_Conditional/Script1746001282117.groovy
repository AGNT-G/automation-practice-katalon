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
WebUI.openBrowser("https://testpages.eviltester.com/styled/validation/input-validation.html")
WebUI.setText(findTestObject('Object Repository/Verify_All/username'), 'Juan')
WebUI.setText(findTestObject('Object Repository/Verify_All/lastname'), 'Pérez')
WebUI.setText(findTestObject('Object Repository/Verify_All/age'), '30')
WebUI.selectOptionByValue(findTestObject('Object Repository/Verify_All/dropdown'), 'Colombia', false)
WebUI.setText(findTestObject('Object Repository/Verify_All/notes'), 'Gracias chatgpt por enseñarme, corregirme y apoyarme :)')
WebUI.click(findTestObject('Object Repository/Verify_All/submit'))
boolean succeslogin = WebUI.waitForElementPresent(findTestObject('Object Repository/Verify_All/succes_login'), 5, FailureHandling.OPTIONAL) 
if (!succeslogin) {
	WebUI.takeScreenshot("C:/Users/User/OneDrive/Documents/ROBLOX/posiblebug_apellido.jpg")
} else { 
	WebUI.verifyElementText(findTestObject('Object Repository/Verify_All/succes_login'), 'Input Validation Response')
}





Thread.sleep(4000)
WebUI.closeBrowser()
