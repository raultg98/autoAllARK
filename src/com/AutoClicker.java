package com;

import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class AutoClicker {

	private Robot robot;
	
	public AutoClicker() throws AWTException {
		robot = new Robot();
	}
	
	public void move(int x, int y) {
		robot.mouseMove(x, y);
	}
	
	public void click() {
		robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
	}
	
	public void tap(int key) {
		robot.keyPress(key);
		robot.keyRelease(key);
	}
	
	public void clickWithDekay() {
		robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robot.delay(20);
		robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
	}
	
	public void pressAndHold(int keycode) {
		robot.keyPress(keycode);
	}
	
	public void release(int keycode) {
		robot.keyRelease(keycode);
	}
	
	public void write(String text) {
        for (char c : text.toCharArray()) {
            int key = KeyEvent.getExtendedKeyCodeForChar(c);
            robot.keyPress(key);
            robot.keyRelease(key);
            robot.delay(40);
        }
    }
	
	public void paste() {
	    robot.keyPress(KeyEvent.VK_CONTROL);
	    robot.keyPress(KeyEvent.VK_V);

	    robot.keyRelease(KeyEvent.VK_V);
	    robot.keyRelease(KeyEvent.VK_CONTROL);

	    robot.delay(50);
	}

    public void delay(int ms) {
        robot.delay(ms);
    }
    
    public void stableDelay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {}
    }

}
