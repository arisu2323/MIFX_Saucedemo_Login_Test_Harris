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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.callTestCase(findTestCase('Open Browser'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Object_saucedemo_loginPage/field_username'), '')

WebUI.setText(findTestObject('Object_saucedemo_loginPage/field_password'), '')

WebUI.waitForElementClickable(findTestObject('Object_saucedemo_loginPage/btn_login'), 0)

WebUI.click(findTestObject('Object_saucedemo_loginPage/btn_login'))

WebUI.verifyElementVisible(findTestObject('Object_saucedemo_loginPage/errorMessage_Username_Password_do_not_match'))

String errorMessageU = WebUI.getText(findTestObject('Object_saucedemo_loginPage/errorMessage_Username_Password_do_not_match'))

KeywordUtil.logInfo('Page Title: ' + errorMessageU)

String expectedErrorMessageU = 'Epic sadface: Username is required'

WebUI.verifyMatch(errorMessageU, expectedErrorMessageU, false)

WebUI.setText(findTestObject('Object_saucedemo_loginPage/field_username'), GlobalVariable.standardUser)

WebUI.click(findTestObject('Object_saucedemo_loginPage/btn_login'))

String errorMessagePW = WebUI.getText(findTestObject('Object_saucedemo_loginPage/errorMessage_Username_Password_do_not_match'))

KeywordUtil.logInfo('Page Title: ' + errorMessagePW)

String expectedErrorMessagePW = 'Epic sadface: Password is required'

WebUI.verifyMatch(errorMessagePW, expectedErrorMessagePW, false)

