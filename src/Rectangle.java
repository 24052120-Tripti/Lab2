import java.util.Scanner;
class shape{
    int length;
    int breadth;
    int area;
    int perimeter;

    void read(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length : ");
        length = sc.nextInt();
        System.out.println("Enter breadth : ");
        breadth = sc.nextInt();
    }
    void calculate(){
         area = length*breadth;
         perimeter = 2*(length+breadth);
    }
    void display(){
        System.out.println("Area of the rectangle = "+area);
        System.out.println("Perimeter of the rectangle = "+perimeter);
    }
}
class Rectangle {
    /*int length;
    int breadth;
    int area;
    int perimeter;

    void read(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length : ");
        length = sc.nextInt();
        System.out.println("Enter breadth : ");
        breadth = sc.nextInt();
    }
    void calculate(){
        area = length*breadth;
        perimeter = 2*(length+breadth);
    }
    void display(){
        System.out.println("Area of the rectangle = "+area);
        System.out.println("Perimeter of the rectangle = "+perimeter);
    }*/
    public static void main(String[] args) {
        shape s = new shape();
        s.read();
        s.calculate();
        s.display();
    }
}
