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
WebUI.openBrowser("https://testpages.herokuapp.com/styled/file-upload-test.html")
WebUI.click(findTestObject('Object Repository/Verify_Uploaded_Files/Upload_Image'))
WebUI.uploadFile(findTestObject('Object Repository/Verify_Uploaded_Files/Upload_File'), "C:/Users/User/OneDrive/Imágenes/Capturas de pantalla/Captura de pantalla 2023-11-29 151948.png")
WebUI.click(findTestObject('Object Repository/Verify_Uploaded_Files/Upload_Button'))
Boolean verifyupload = WebUI.verifyElementText(findTestObject('Object Repository/Verify_Uploaded_Files/Verify_Uploaded_File'), 'You uploaded a file. This is the result.')
if (!verifyupload) {
	WebUI.takeScreenshot("C:/Users/User/OneDrive/Documents/ROBLOX/Verify_error.jpg")
}

WebUI.verifyMatch(WebUI.getUrl(), 'https://testpages.herokuapp.com/uploads/fileprocessor', false)





Thread.sleep(4000)
WebUI.closeBrowser()

