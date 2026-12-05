public class c1_SET2 {
    public static void main(String[] args) {
        /*for cuboid*/
        int l = 10;
        int w = 20;
        int h = 30;
        /*for cube*/
        int side = 5;
        /*for cylinder*/
        double radius = 7;
        /*for triangle*/
        int a = 5;
        int b = 10;
        int c = 15;
        /*for coodinates*/
        int x1 = 2;
        int y1 = 3;
        int x2 = 5;
        int y2 = 7;
        /* for herons formula */
        double s = (a + b + c) / 2.0;

        System.out.println("Volume of the cuboid : " + (l * w * h));
        System.out.println("Surface area of the cube : " + (2*(side*side)));
        System.out.println("Surface area of the cuboid : " + (2 * (l * w + w * h + h * l)));
        System.out.println("Volume of cylinder : " + (3.14 * Math.pow(radius, 2) * h));
        System.out.println("Area of semicircle : " + (0.5 * 3.14 * Math.pow(radius, 2)));
        System.out.println("perimeter of triangle : " + (a + b + c));
        System.out.println("Diagonal of a rectangle : " + (Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2))));
        System.out.println("Distance between two coordinates : " + (Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2))));
        System.out.println("midpoint of two coordinates : " + ("(" + (x1 + x2) / 2 + "," + (y1 + y2) / 2 + ")"));
        System.out.println("Area of triangle using Heron's formula : " + (Math.sqrt(s * (s - a) * (s - b) * (s - c))));
}
}