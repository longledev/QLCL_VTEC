package com.felix.utils;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * GenerateCodeUtils
 *
 * @author nguyenquoccuong
 * @edit by Huynh Van Hoanh
 *
 */
public class GenerateCodeUtils {

    private final static char[] characters = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K',
        'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'X', 'Y', 'Z', 'W'};
    private final static char[] numberCharacters = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private final static char[] textCharacters = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K',
        'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'X', 'Y', 'Z', 'W'};

    /**
     * generate10Character
     * @return 
     */
    public static String generateAny10Character(){
        return generateRandomBySize(10);
    }
    public static String generate10Character() {
        return generateRandomTextBySize(3) + generateRandomNumberBySize(3) + generateRandomTextBySize(2) + generateRandomNumberBySize(2);
    }
    public static String generate9Character(){
        return generateRandomTextBySize(3) + generateRandomNumberBySize(3) + generateRandomTextBySize(3);
    }
    
    public static String generate6Character(){
        return generateRandomTextBySize(3) + generateRandomNumberBySize(3);
    }

    public static String generateRandomBySize(int size) {
        String value = "";
        try {
            SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
            for (int i = 0; i < size; i++) {
                int index = random.nextInt(characters.length);
                value += characters[index];
            }
        } catch (NoSuchAlgorithmException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return value;
    }
    
    public static String generateRandomNumberBySize(int size) {
    	String value = "";
        try {
            SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
            for(int i = 0; i < size; i++) {
                    int index = random.nextInt(numberCharacters.length);
                    value += numberCharacters[index];
            }
         } catch (NoSuchAlgorithmException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    	return value;
    }
    
    public static String generateRandomTextBySize(int size) {
    	String value = "";
        try {
        SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
    	for(int i = 0; i < size; i++) {
            int index = random.nextInt(textCharacters.length);
    		value += textCharacters[index];
    	}
        } catch (NoSuchAlgorithmException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    	return value;
    }
    
    public static String generateCodeByDate(){
        Date dNow = new Date( );
        SimpleDateFormat sdf = new SimpleDateFormat ("ddMMyyyyhhmmss");
        return sdf.format(dNow);
    }

}
