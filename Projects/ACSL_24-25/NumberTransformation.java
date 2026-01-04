import java.io.*;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: NumberTransformation.java
    Date: Dec 25, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class NumberTransformation {

    public static void main(String[] args) {
        
        String filePath = "txtFiles/numbers.txt";
        String delimiter = " ";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = br.readLine()) != null) {
                String [] values = line.split(delimiter);
                
                String n = values[0];
                int p = Integer.parseInt(values[1]);
                
                int index = n.length()-p;
                
                for(int i = 0; i < index; i++){
                    int temp = n.charAt(i);
                    temp -=48;
                    temp = temp + (n.charAt(index) - 48);
                    temp %= 10;
                    System.out.print(temp);
                }
                
                System.out.print(n.charAt(index)-48);
                
                for(int i = 1 + index; i < n.length(); i++){
                    int temp = n.charAt(i);
                    temp -= 48;
                    temp = Math.abs(temp - (n.charAt(index)-48));
                    temp %= 10;
                    System.out.print(temp);
                }
                
                System.out.println("");
            }
        } catch (IOException e){
            e.printStackTrace();
        }

    }

}
