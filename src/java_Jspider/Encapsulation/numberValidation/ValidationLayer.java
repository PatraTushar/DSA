package java_Jspider.Encapsulation.numberValidation;

import java.util.Random;

public class ValidationLayer {

    public static boolean validateMobileNumber(long number){

        String res=""+number;
        char ch=res.charAt(0);

        if (res.length()==10 && (ch=='6' || ch=='7' || ch=='8' || ch=='9')) return true;

        return false;

    }


    public static int generateOTP(){

        Random r=new Random();
        return r.nextInt(9999);
    }
}
