import java.util.Scanner;
class Main{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no :");
        int no = sc.nextInt();
        int a = 1;
        for(int i=1;i<=no;i++){
            for(int j=1;j<=no;j++){
                System.out.print(a++ + " ");
            }
            System.out.println();
        }
    }
}
