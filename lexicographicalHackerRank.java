import java.io.*;
import java.util.*;

public class lexicographicalHackerRank {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        String meargeString = Character.toUpperCase(A.charAt(0))+A.substring(1)+" "+Character.toUpperCase(B.charAt(0))+B.substring(1);
        String lexCheck = "yes";
        /* Enter your code here. Print output to STDOUT. */
        if(A.toLowerCase().compareTo(B.toLowerCase())<=0){
            lexCheck = "No";
        }
        System.out.println((A.length()+B.length())+"\n"+lexCheck+"\n"+ meargeString);
    }
}
