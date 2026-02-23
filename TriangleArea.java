import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter base in cm: ");
        double base = sc.nextDouble();
        
        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();
        
        // Area in square centimeters
        double areaCm = 0.5 * base * height;
        double areaInch = areaCm / 6.4516;
        
        System.out.println("The Area of the triangle in sq in is " 
                            + areaInch + " and sq cm is " + areaCm);
        
        sc.close();
    }
}