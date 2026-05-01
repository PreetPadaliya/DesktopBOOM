import java.util.Scanner;
public class loop10 {
        public static void main(String[] args) {
            System.out.print("Enter a string: ");

            Scanner input=new Scanner(System.in);
            String s=input.nextLine();

            String reverse="";
            int len=s.length();
            int i;
            boolean c=true;

            for(i=len-1;i>=0;i--)
                reverse=reverse+s.charAt(i);
            for(i=0;i<len;i++) {
                if(s.charAt(i)!=reverse.charAt(i)) {
                    c=false;
                    break;
                }
            }

            System.out.println((c==true)?"Palindrom":"Not Palindrome");
        }
}
