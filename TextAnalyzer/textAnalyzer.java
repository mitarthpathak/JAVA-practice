package TextAnalyzer;

import java.util.*;

class StringOperationsClass{
    public static void ConvertUpper(String s){
        System.out.println("the string in Upper is: " + s.toUpperCase());
    }
    public static void ConvertLower(String s){
        System.out.println("the string in lower is: " + s.toLowerCase());
    }
    public static void ToggleCharacters(String s){
        char[] sTemp = new char[s.length()];
        int count =0;
        for (char c:s.toCharArray()){
            if (Character.isUpperCase(c)){
                sTemp[count] = Character.toLowerCase(c);
            }
            else if (Character.isLowerCase(c)){
                sTemp[count] = Character.toUpperCase(c);
            }
            else{
                sTemp[count] = c;
            }
            count++;
        }
        System.out.println("the string after toggling is: " + new String(sTemp));
    }
    public static void ReverseString(String s){
        char sTemp[] = new char[s.length()];
        int counter = s.length()-1;
        for (char c:s.toCharArray()){
            sTemp[counter] = c;
            counter--;
        }
        System.out.println("the reversedString is: ");
        for (char ch:sTemp){
            System.out.print(ch);
        }
    }
    public static void CountUpperCase(String s){
        int count =0;
        for (char c:s.toCharArray()){
            if(Character.isUpperCase(c)){
                count++;
            }
        }
        System.out.println("the total upper case are: " + count);
    }
    public static void CountLowerCases(String s){
        int count =0;
        for (char c:s.toCharArray()){
            if(Character.isLowerCase(c)){
                count++;
            }
        }
        System.out.println("the total lower cases are: " + count);
    }
    public static void Countdigits(String s){
        int count =0;
        for (char c:s.toCharArray()){
            if(Character.isDigit(c)){
                count++;
            }
        }
        System.out.println("the total digits are: " + count);
    }
    public static void CountSpecialCharacters(String s){
        int count =0;
        for (char c:s.toCharArray()){
            if(!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)){
                count++;
            }

        }
        System.out.println("the total number of special cases are : " + count);
    }
    public static void CountWhiteSpaces(String s){
        int count =0;
        for (char c:s.toCharArray()){
            if(Character.isWhitespace(c)){
                count++;
            }
        }
        System.out.println("the total whitespaces are: " + count);
    }
    public static void CountVowelAndConsonants(String s){
        int countVowels =0, countConstants=0;
        for (char c:s.toCharArray()){
            if("aeiouAIEOU".indexOf(c) != -1){
                countVowels++;
            }
            else if (Character.isLetter(c)){
                countConstants++;
            }
        }
        System.out.println("the total count of vowels are : " + countVowels);
        System.out.println("the total count of Constants are : " + countConstants);
    }
    public static void CheckPalindromes(String s){
        char sTemp[] = new char[s.length()];
        int counter = s.length()-1;
        for (char c:s.toCharArray()){
            sTemp[counter] = c;
            counter--;
        }
        String temp = new String(sTemp);
            if (!(temp.equals(s))){
                System.out.println("not a palindrome");
            }
            else 
            if ((temp.equals(s))){
                System.out.println("it is a palindrome");
            }

    }
    public static void RemoveSpaces(String s){
        String sTemp = "";
        for (char c : s.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                sTemp += c;
            }
        }
        System.out.println("the removed spaces version is: " + sTemp);
    }
    public static void StringLength(String s){
        System.out.println("the length of the array is : " + s.length());
    }
    
}

public class textAnalyzer {
    public static void main(String[] args) {
        String value;
        System.out.print("enter a value: ");
        Scanner sc = new Scanner(System.in);
        value = sc.nextLine();
        while(true){
        System.out.println("The following operations are : ");
        System.out.println("1. Convert to uppercase\n" + //
                        "2. Convert to lowercase\n" + //
                        "3. Toggle character case\n" + //
                        "4. Reverse the string\n" + //
                        "5. Count uppercase letters\n" + //
                        "6. Count lowercase letters\n" + //
                        "7. Count digits\n" + //
                        "8. Count special characters\n" + //
                        "9. Count whitespace\n" + //
                        "10. Count vowels and consonants\n" + //
                        "11. Check palindrome\n" + //
                        "12. Remove spaces\n" + //
                        "13. Display string length\n" + //
                        "0. Exit");
        int choice;
        System.out.print("Enter Choice: ");
        choice = sc.nextInt();
        StringOperationsClass soc = new StringOperationsClass();
        if (choice==1){
            soc.ConvertUpper(value);
        }
        else if(choice==2){
            soc.ConvertLower(value);
        }
        else if(choice==3){
            soc.ToggleCharacters(value);
        }
        else if(choice==4){
            soc.ReverseString(value);
        }
        else if(choice==5){
            soc.CountUpperCase(value);
        }
        else if(choice==6){
            soc.CountLowerCases(value);
        }
        else if(choice==7){
            soc.Countdigits(value);
        }
        else if(choice==8){
            soc.CountSpecialCharacters(value);
        }
        else if(choice==9){
            soc.CountWhiteSpaces(value);
        }
        else if(choice==10){
            soc.CountVowelAndConsonants(value);           
        }
        else if(choice==11){
            soc.CheckPalindromes(value);
        }
        else if(choice==12){
            soc.RemoveSpaces(value);
        }
        else if(choice==13){
            soc.StringLength(value);
        }
        else if(choice==0){
            break;
        }
        else {
            System.out.println("enter only form the above options");
        }
        sc.close();
        }
    }
}
