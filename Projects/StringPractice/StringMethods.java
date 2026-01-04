import java.net.URL;
import java.io.BufferedReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.io.InputStreamReader;
import java.text.DecimalFormat;

/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: StringMethods.java
    Date: Jan 8, 2024
 Purpose: Pascals, SongTitle, findTitle, 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class StringMethods {

    /*****************************************************************
     *     public String pascalsTri(int levels) {
     * pre:  levels >= 3
     * post: returns a String consisting of Pascals' triangle with
     *       \t and \n as appropriate
     * example
     * levels = 3
     * \t\t1\n
     * \t1\t\t1\n
     * 1\t\t2\t\t1\n
     * 
     * @param levels levels of Pascal's triangle desired
     * 
     *
     *****************************************************************/
    public String pascalsTri(int levels) { //hate
        String pascal = "";
        for (int row = 1; row <= levels; row++) { //prints out the spaces and the numbers then moves to next line
            for (int i = levels; i > row; i=i-1) { //prints out the tabs in front of the numbers
                pascal += "\t";
            }
            int c = 1;
            for (int i = 1; i <= row; i++) { //prints out the logic of pascal's
                pascal += c + "\t\t";
                c = c * (row - i) / i;
            }
            pascal += "\n";
        }
        return pascal;
    }
    

    /*****************************************************************
     *       public int numWords(String songTitle) {
     * pre: Title of a song give
     * post: The number of words in the title is returned
     *
     *****************************************************************/
    public int numWords(String songTitle) {
        String [] words = songTitle.split(" ");
        return words.length;
    }
    
    
    /*****************************************************************
     *       public String findTitle(String html)
     * pre: html file given
     * post: find the <title> tag and read title
     *
     *****************************************************************/
    public String findTitle(String html) {
        int start;
        int end;
        if(html.indexOf("<title>") == -1){
            return "No title";
        } else {
            start = html.indexOf("<title>");
        end = html.indexOf("</title>");
        
        String title = html.substring(start+7, end);
        
        return title; 
        }
    }
    
    
     /*****************************************************************
     *       public String findLinks(String html)
     * pre: html file given
     * post: find the a href= tag and create Array with count, and send links into the array
     *
     *****************************************************************/
    public String[] findLinks(String html) {
        String substr = "href=";
        int i;
        int last = 0;
        int count = 0;
        do {
            i = html.indexOf(substr, last);
            if (i != -1) {
                count++;
            }
            last = i + substr.length();
        } while (i != -1);
        
        String[]links = new String[count];
        
        int start, end;
        last = 0;
        for (int j = 0; j < count; j++) {
            start = html.indexOf(substr, last);
            end = html.indexOf(">", start);
            
            links [j] = html.substring(start+substr.length(), end);
            
            last = start + substr.length();
        }
        
        //return
        return links;
    }
    
    /*****************************************************************
     *       public boolean passwordVerify(String text, int level)
     * pre:  pass in pw and which level to test
     * post: true if password meets requirements for that level
     *
     *****************************************************************/
    public boolean passwordVerify(String text, int level) {
        char ch;
        boolean lengthFlag = false;
        boolean digitFlag = false;
        boolean capitalFlag = false;
        boolean symbolFlag = false;
        if(level == 1){
            if(text.length() >= 6){ //check if at least 6 characters
                lengthFlag = true;
            } 
            for (int i = 0; i < text.length(); i++) { //check if non alpha
                ch=text.charAt(i);
                if(!Character.isLetter(ch)){
                    digitFlag = true;
                }
            }
            
            //result
            if(lengthFlag && digitFlag){
                return true;
            }
        } else {
            if (text.length() >= 8) { //check if at least 8 characters
                lengthFlag = true;
            }
            for (int i = 0; i < text.length(); i++) {
                ch = text.charAt(i);
                if(Character.isDigit(ch)){ //check for digit
                    digitFlag = true;
                }
                if (Character.isUpperCase(ch)) { //check for upper case
                    capitalFlag = true;
                }
                if (!Character.isLetter(ch) && !Character.isDigit(ch)) { //check for symbol
                    symbolFlag = true;
                }
            } 
            if(lengthFlag && digitFlag && capitalFlag && symbolFlag){ //return results
                return true;
            }
        }
        
        //default
        return false;
    }
    
    
    //Don't bother from here, not your code!
    
    /*****************************************************************
     *      public String openURL(String url) props to Josh Komoroske
     * pre:  pass in a url with http:// in front
     * post: returns the page source if possible
     *
     *****************************************************************/
    public String openURL(String url) throws Exception {
        URL server = null;
        try {
            server = new URL(url); //connect to the target URL
        } catch (MalformedURLException m) {
            throw new Exception(m);
        }

        BufferedReader in = null;
        try {
            in = new BufferedReader(new InputStreamReader(server.openStream())); //open a new stream buffer
        } catch (IOException ex) {
            throw new Exception(ex);
        }
        //Read in one line at at time and then add to pageSource
        String pageSource = "", sourceLine;
        try {
            while ((sourceLine = in.readLine()) != null) { //keep building the string until there is no more to read
                pageSource += sourceLine + "\n";
            }
            in.close();

        } catch (IOException ex) {
            throw new Exception(ex);
        }

        return pageSource;
    }
}