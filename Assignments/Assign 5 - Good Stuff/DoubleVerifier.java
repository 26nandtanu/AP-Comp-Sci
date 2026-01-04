/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: IntVerifier.java
    Date: Oct 24, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.InputMismatchException;
import java.util.Scanner;
import javax.sound.sampled.Clip;

public class DoubleVerifier {
    
    
    public DoubleVerifier(Scanner sc, double lo, boolean loInc, double hi, boolean hiInc, Clip eSnd){
        keyboard = sc;
        low = lo;
        lowInc = loInc;
        high = hi;
        highInc = hiInc;
        errorSnd = eSnd;
    }
    
    public double readAndVerify() {
        while(true){
            try {
                double val = keyboard.nextDouble();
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

                System.out.println("Should be Double with no characters and in between the values");
                playAlarmSound();

                keyboard.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Should be Double with no characters and in between the values");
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
    private final double low;
    private final double high;
    private final boolean highInc;
    private final boolean lowInc;
    private final Clip errorSnd;

}