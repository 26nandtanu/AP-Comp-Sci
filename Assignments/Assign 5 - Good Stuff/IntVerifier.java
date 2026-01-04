/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: IntVerifier.java
    Date: Oct 24, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.io.File;
import java.util.InputMismatchException;
import java.util.Scanner;
import javax.sound.sampled.Clip;

public class IntVerifier {
    
    
    Clip bombSnd = null;
    File bombSndF = new File("sounds/Explosion.wav");
    
    
    public IntVerifier(Scanner sc, int lo, boolean loInc, int hi, boolean hiInc, Clip bombSnd){
        keyboard = sc;
        low = lo;
        lowInc = loInc;
        high = hi;
        highInc = hiInc;
        errorSnd = bombSnd;
    }
    
    public int readAndVerify() {
        while(true){
            try {
                int val = keyboard.nextInt();
                if (lowInc == true && highInc == true) {  // int inc && inc
                    if (val >= low && val <= high) {
                        return val;
                    }
                } else if (lowInc == false && highInc == true) {     //int exc && inc
                    if (val > low && val <= high) {
                        return val;
                    }
                } else if (lowInc == true && highInc == false) {    //int inc && exc
                    if (val >= low && val < high) {
                        return val;
                    }
                } else if (lowInc == false && highInc == false) {   //int exc && exc
                    if (val > low && val < high) {
                        return val;
                    }
                }

                System.out.println("Should be Interger with no characters and in between the values");
                playAlarmSound();

                keyboard.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Should be Interger with no characters and in between the values");
                playAlarmSound();

                keyboard.nextLine();
            }
        }
    }
    
    private void playAlarmSound() {
        if(errorSnd != null){
            errorSnd.setFramePosition(0);
            errorSnd.start();
        }
    }
    
    private final Scanner keyboard;
    private final int low;
    private final int high;
    private final boolean highInc;
    private final boolean lowInc;
    private final Clip errorSnd;

}