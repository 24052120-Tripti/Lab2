import java.util.Scanner;
class EvenOdd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;
        int even = 0;
        int odd = 0;
        System.out.println("Enter number : ");
        for(int i=0; i<10; i++) {
            n = sc.nextInt();
            if(n%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Count even numbers : "+even);
        System.out.println("Count odd numbers : "+odd);

    }
}

