package javaScriptAlerts;

import Pages.JavaScriptAlertsPage;
import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class JavaScriptAlertsTests extends BaseTests {


    @Test
    public void TestAlert(){
        JavaScriptAlertsPage javaScriptAlertsPage = homePage.ClickJavascriptAlerts();
        javaScriptAlertsPage.triggerAlert();
        javaScriptAlertsPage.alert_clickAccept();
        assertEquals(javaScriptAlertsPage.getResult(),"You successfully clicked an alert","error message");

    }
    @Test
    public void TestConfirm(){
        JavaScriptAlertsPage javaScriptAlertsPage = homePage.ClickJavascriptAlerts();
        javaScriptAlertsPage.triggerConfirm();
        assertEquals(javaScriptAlertsPage.alert_getText(),"I am a JS Confirm","error message");
        javaScriptAlertsPage.alert_clickDismiss();
        assertEquals(javaScriptAlertsPage.getResult(),"You clicked: Cancel","error message");

    }

    @Test
    public void TestPrompt(){
        JavaScriptAlertsPage javaScriptAlertsPage = homePage.ClickJavascriptAlerts();
        javaScriptAlertsPage.triggerPrompt();
        javaScriptAlertsPage.alert_sendText("Amr");
        javaScriptAlertsPage.alert_clickAccept();
        assertEquals(javaScriptAlertsPage.getResult(),"You entered: Amr","error message");

    }
}
