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
WebUI.openBrowser("https://testpages.eviltester.com/styled/dynamic-buttons-disabled.html")
WebUI.verifyElementClickable(findTestObject('Object Repository/Buttons_folder/Button00'))
WebUI.click(findTestObject('Object Repository/Buttons_folder/Button00'))
WebUI.waitForElementClickable(findTestObject('Object Repository/Buttons_folder/Button01'), 3)
WebUI.verifyElementClickable(findTestObject('Object Repository/Buttons_folder/Button01'))
WebUI.click(findTestObject('Object Repository/Buttons_folder/Button01'))
WebUI.waitForElementClickable(findTestObject('Object Repository/Buttons_folder/Button02'), 5)
WebUI.verifyElementClickable(findTestObject('Object Repository/Buttons_folder/Button02'))
WebUI.click(findTestObject('Object Repository/Buttons_folder/Button02'))
WebUI.waitForElementClickable(findTestObject('Object Repository/Buttons_folder/Button03'), 8)
WebUI.verifyElementClickable(findTestObject('Object Repository/Buttons_folder/Button03'))
WebUI.click(findTestObject('Object Repository/Buttons_folder/Button03'))
// Verificar que el mensaje "All Buttons Clicked" aparezca
WebUI.verifyElementText(findTestObject('Object Repository/Buttons_folder/Verify_All_buttons_clicked'), 'All Buttons Clicked')
boolean TextPresent = WebUI.waitForElementPresent(findTestObject('Object Repository/Buttons_folder/Verify_All_buttons_clicked'), 5, FailureHandling.OPTIONAL)

if (TextPresent) {
	WebUI.verifyElementText(findTestObject('Object Repository/Buttons_folder/Verify_All_buttons_clicked'), 'All Buttons Clicked')
} else {
	WebUI.takeScreenshot("C:/Users/User/OneDrive/Documents/ROBLOX/misegundopantallazo.jpg")
}










Thread.sleep(4000)
WebUI.closeBrowser()
