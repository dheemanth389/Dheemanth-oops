import java.util.Scanner;
class AreaPerimeter {
    public static void main(String args[])
    {
        Scanner Myobj =new Scanner(System.in);
        System.out.println("K.Dheemanth");
        System.out.println("AV.SC.U4CSE26123");
        System.out.println("Enter Length and Bredth");
        System.out.println("Enter Length: ");
        double length = Myobj.nextDouble();
        System.out.println("Enter Breadth: ");
        double bredth = Myobj.nextDouble();
        double area = length*bredth;
        double perimeter = 2*(length+bredth);
        System.out.println("Area of rectangle : " + area);
        System.out.println("Perimeter of rectangle : " + perimeter);
        Myobj.close();
    }
}