import java.util.Random;//import class to generate random numbers

/**
 * generates random number from 0 to 999 and generates 1 star
 * per hundred. says if number is less than 100
 * 1) create variables for the first second and third random number
 * 2) create random object and use to assign 1 2 3
 * 3) display numbers, then skip a line to start displaying bar chart
 * 4) use printStars() that uses a loop and truncation to print the 
 * correct number of stars
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/28/2025
 */
public class BarChartMethods{ //Remove _Starter.
    public static void main (String[] args) {
        ////vars section
        //int vars for first, second, third
        int first, second, third;

        ////generate and assign random numbers section
        //Create a Random object (ie generator)
        Random generator = new Random();
        //Use generator to create a random number btw 0 and 999 and assign to first.  Do the same for second and third
        first = generator.nextInt(1000);
        second = generator.nextInt(1000);
        third = generator.nextInt(1000);
        ////Print out numbers
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        //Message to print out something like, Number 1 is: XXX. Do the same for Number 2 and 3
        //Print blank line
        System.out.println("");
        ////Bar Chart Section
        //Print out NUMBER BAR CHART as a header
        System.out.println("NUMBER BAR CHART");
        ////first stars
        //Print out "Number 1: " without a line break
        System.out.print("Number 1: ");
        printStars(first);
        
        ////second stars
        //Print out "Number 2: " without a line break
        //printStars(second);
        System.out.print("Number 2: ");
        printStars(second);
        
        ////third stars
        //Print out "Number 3: " without a line break
        //printStars(third);
        System.out.print("Number 3: ");
        printStars(third);
    }////end main()

    /**
     * Accepts int input and prints stars
     * @param input - number of stars to print out
     */
    public static void printStars(int input){
        if (input<100)
            System.out.print("<100 no stars");
        else
            //for loop that prints out stars for each 100 (ie 356 prints out 3 stars).  Take advantage of integer division here (input/100)
            for (int i = input/100; i > 0; i --){
                System.out.print("*");
            }
                //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        System.out.println("");
    }////end printStars()
}////end Grades