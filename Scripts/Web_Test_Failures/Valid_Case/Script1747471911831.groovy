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

WebUI.openBrowser("https://demoqa.com/automation-practice-form")
WebUI.waitForPageLoad(5)
WebUI.setText(findTestObject('Object Repository/Cases_Web/First_Name'), 'Juan')
WebUI.setText(findTestObject('Object Repository/Cases_Web/Last_Name'), 'Pérez')
WebUI.click(findTestObject('Object Repository/Cases_Web/Radio_1'))
WebUI.setText(findTestObject('Object Repository/Cases_Web/UserNumber'), '1111111111')
TestObject dateInput= findTestObject('Object Repository/Cases_Web/Set_Birth')
// Selecciona todo y borra
// Escribir la fecha
WebUI.click(dateInput)
WebUI.selectOptionByLabel(findTestObject('Object Repository/Cases_Web/Dropdown_year'), '2025', false)
WebUI.selectOptionByLabel(findTestObject('Object Repository/Cases_Web/Dropdown_month'), 'May', false)
WebUI.click(findTestObject('Object Repository/Cases_Web/Dropdown_day'))
WebUI.scrollToElement(findTestObject('Object Repository/Cases_Web/Submit'), 5)
WebUI.click(findTestObject('Object Repository/Cases_Web/Submit'))
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Succes_Modal'), 'Thanks for submitting the form')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Name'), 'Juan Pérez')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Email'), '')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Gender'), 'Male')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Number'), '1111111111')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Birth'), '20 May,2025')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Subjects'), '')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Hobbies'), '')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Picture'), '')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_Address'), '')
WebUI.verifyElementText(findTestObject('Object Repository/Cases_Web/Verify_State and City'), '')

Thread.sleep(4000)
WebUI.closeBrowser()




