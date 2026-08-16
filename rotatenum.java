import java.util.Scanner;
public class rotatenum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter an integer to rotate:");
        String num=sc.nextLine();
        System.out.println("enter an integer number of rotations: ");
        int rot=sc.nextInt();
        for(int i=1; i<=rot; i++){
        char last=num.charAt(num.length()-1);
        String rest=num.substring(0, num.length()-1);
        num=last+rest;
        }
        System.out.println(num);
    }
}