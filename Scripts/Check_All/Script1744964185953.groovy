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
WebUI.openBrowser(" https://testpages.herokuapp.com/styled/basic-html-form-test.html")
WebUI.maximizeWindow()
WebUI.setText(findTestObject('Object Repository/Set_Username'),'usuario_test')
WebUI.setText(findTestObject('Object Repository/Set_password'),'clave123')
WebUI.setText(findTestObject('Object Repository/Set_Text_Area'),'Nuevo comentario')
WebUI.click(findTestObject('Object Repository/Checkbox_1'))
WebUI.click(findTestObject('Object Repository/Submit_button'))
String currentUrl = WebUI.getUrl()
WebUI.verifyMatch(currentUrl, 'https://testpages.herokuapp.com/styled/the_form_processor.php', false)
Boolean verifytitle = WebUI.waitForElementPresent(findTestObject('Object Repository/Verify_Title'), 5)
if (!verifytitle) {
	WebUI.takeScreenshot("C:/Users/User/OneDrive/Documents/ROBLOX/not_succesLogin.jpg")
}
WebUI.verifyElementText(findTestObject('Object Repository/Verify_Title'), 'Processed Form Details')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_username'),'usuario_test')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_password'), 'clave123')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_comments'),  'Nuevo comentario')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_Checkbox_1'), 'cb1')
WebUI.verifyElementText(findTestObject('Object Repository/Verify_Checkbox_3'),  'cb3')

Thread.sleep(4000)
WebUI.closeBrowser()
