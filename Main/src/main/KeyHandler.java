package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    public static boolean upPressed, downPressed, leftPressed, rightPressed, pausePressed;

    @Override
    public void keyPressed(KeyEvent e) { //only use this
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_SPACE){  //up - cause the pausing rotate bug - this is not a bug, it's a feature
            upPressed = true;
        }
        if(code == KeyEvent.VK_UP){  //up
            upPressed = true;
        }
        if(code == KeyEvent.VK_DOWN){  //down
            downPressed = true;
        }
        if(code == KeyEvent.VK_LEFT){  //left
            leftPressed = true;
        }
        if(code == KeyEvent.VK_RIGHT){  //right
            rightPressed = true;
        }
        if(code == KeyEvent.VK_SPACE){
            if(pausePressed){
                pausePressed = false;
            }
            else{
                pausePressed = true;
            }
        }

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
    @Override
    public void keyReleased(KeyEvent e) {

    }
}
