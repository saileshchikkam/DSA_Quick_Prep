package Quick_Placement_Preps;

public class prep_1 {
    public static void String_Reversal(String str){
        char [] charArray = str.toCharArray();
        int start = 0;
        int end = str.length() - 1;
        while(start < end){
            char temp = charArray[start];
            charArray[start] = charArray[end];
            charArray[end] = temp;
            start++;
            end--;
        }
        System.out.println(charArray);
    }
    public static void Palindrome_Check(String str){
        char [] charArray = str.toCharArray();
        int start = 0;
        int end = str.length() - 1;
        boolean ispalindrome = true;
        while(start < end){
            if(charArray[start] == charArray[end]){
                start++;
                end--;
            }
            else{
                ispalindrome = false;
                break;
            }
        }
        if(ispalindrome){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
    public static void CharFrequency_Check(String str){
        char [] charArray = str.toCharArray();
        boolean [] visited = new boolean[charArray.length];

        for(int i = 0; i < charArray.length; i++){
            if(visited[i] == true){
                continue; // skip
            }
            int count = 1;
            for(int j = i+1; j < charArray.length; j++){
                if(charArray[i] == charArray[j]){
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(charArray[i] + " -----> " + count);
        }
    }
    static void main() {
        String_Reversal("sailesh");
        Palindrome_Check("madam");
        CharFrequency_Check("madam");
    }
}
