package com.framework.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.awt.*;
import java.awt.event.KeyEvent;

public class ReusableMethods {

    public void handleNativePopup() {
        try {
            Robot robot = new Robot();
            robot.setAutoDelay(1000);

            // Press Enter a couple of times to ensure dialog is dismissed
            for (int i = 0; i < 3; i++) {
                robot.keyPress(KeyEvent.VK_ENTER);
                robot.keyRelease(KeyEvent.VK_ENTER);
                Thread.sleep(3000);
                System.out.println("Attempted to dismiss native popup with Enter key press #" + (i + 1));
            }

            // Alternatively, you can try pressing Escape to dismiss the dialog
            robot.keyPress(KeyEvent.VK_ESCAPE);
            robot.keyRelease(KeyEvent.VK_ESCAPE);
            System.out.println("Attempted to dismiss native popup with Escape key press");

        } catch (Exception e) {
            // ignore - if Robot fails or no dialog present, continue test
            System.out.println("No native popup detected or Robot failed: " + e.getMessage());
        }
    }

    /**
     * Attempt to hide or remove common overlays/iframes that can block clicks.
     * This performs a best-effort JS cleanup of elements matching common
     * selectors (modals, popups, cookie banners, visible iframes) by setting
     * their style to hidden or removing them from the DOM.
     */
    public static void dismissOverlays(WebDriver driver) {
        if (driver == null) return;
        try {
            String script = "(function(){"+
                    "var selectors = ['.modal', '.popup', '.overlay', '.newsletter-modal', '.cookie-consent', '.cookie-banner', '[role\\x3d\"dialog\"]'];"+
                    "selectors.forEach(function(s){var els = document.querySelectorAll(s); els.forEach(function(e){ e.style.display='none'; e.style.visibility='hidden'; }); });"+
                            "var iframes = document.querySelectorAll('iframe'); for(var i=0;i<iframes.length;i++){ try{ iframes[i].remove(); }catch(e){} }"+
                    "return true;})();";
            ((JavascriptExecutor) driver).executeScript(script);
        } catch (Exception e) {
            // best-effort - ignore failures
            System.out.println("dismissOverlays failed: " + e.getMessage());
        }
    }
}
