
/**
 * Write a description of class Fibanacci here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Fibanacci
{
    public static void main(String arg[]) {
        double answer = 1.0 + 22/60.0 + 7/Math.pow(60.0, 2) + 42/Math.pow(60.0, 3) + 33/Math.pow(60.0, 4) + 4/Math.pow(60.0, 5) + 40/Math.pow(60.0, 6);
        System.out.println(answer);
        double input = answer;
        double solution = Math.pow(input, 3) + 2*Math.pow(input, 2) + 10*input;
        System.out.println("solution is: " + solution);
    }
}
