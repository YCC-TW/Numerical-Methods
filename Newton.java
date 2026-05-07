
/**
 * Write a description of class SolvingEquation here.
 *
 * @Yu-Cheng 
 * @2022-02-21
 */
public class Newton
{
    public static void main(String args[]) {
        int i = 0;
        double x_n = 1.5;
        double TOL = Math.pow(10, -15);
        
        while (i <= 20) {
            double f = (Math.pow(x_n, 3.0) + 2.0 * (Math.pow(x_n, 2.0)) + 10.0 * x_n) - 20;
            double g = (3.0 * (Math.pow(x_n, 2.0)) + 4.0 * x_n + 10.0);
            double x = x_n - f / g;
            double diff = Math.abs(x - x_n);
            if (diff < TOL) {
                System.out.println("f is: " + f);
                System.out.println("g is: " + g);
                System.out.println("x is: " + x);
                System.out.println("x_n is: " + x_n);
                System.out.println("iteration: " + i);
                System.out.println("diff is: " + diff);
                break;
            }
            i++;
            x_n = x;
        }
    }
}
