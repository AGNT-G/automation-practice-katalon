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
WebUI.scrollToElement(findTestObject('Object Repository/Cases_Web/Submit'), 5)
WebUI.click(findTestObject('Object Repository/Cases_Web/Submit'))
WebUI.verifyElementNotPresent(findTestObject('Object Repository/Cases_Web/Succes_Modal'), 5)
WebUI.verifyElementAttributeValue(findTestObject('Object Repository/Cases_Web/First_Name'), 'value', '', 5)
WebUI.verifyElementAttributeValue(findTestObject('Object Repository/Cases_Web/Last_Name'), 'value', '', 5)
WebUI.verifyElementNotChecked(findTestObject('Object Repository/Cases_Web/Radio_1'), 5)
WebUI.verifyElementNotChecked(findTestObject('Object Repository/Cases_Web/Radio_2'), 5)
WebUI.verifyElementNotChecked(findTestObject('Object Repository/Cases_Web/Radio_3'), 5)
WebUI.verifyElementAttributeValue(findTestObject('Object Repository/Cases_Web/UserNumber'), 'value', '', 5)



Thread.sleep(4000)
WebUI.closeBrowser()