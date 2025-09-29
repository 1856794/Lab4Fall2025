import java.util.Scanner;//import for Scanner;

/**
 * creates a star of asteriks with a width of user input, forces odd 
 * if input is even
 * 1) declare variables for the lines, width, spaces, and stars
 * and create a scanner variable
 * 2) take in user width and make sure it is an odd number
 * 3) create loop to create top half of diamond
 * 4) create 2 loops inside that loop, one for spaces
 * and one for stars
 * 5) decide spaces needed by dividing width by 2,
 * and start line on 1, in outer loop increment line up
 * and space down
 * 6) first nested loop creates a single space 'spaces' 
 * number of times
 * 7) second nested loop creates a single star
 * 'stars' number of times, and then the outer loop
 * increments stars up and space down, and a 
 * prinln statement for next line
 * 8) second for loop for bottom half of star, with space 
 * incrementing up and line inrementing down
 * 9) nested loops that print the stars and spaces,
 * with println for the next line
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/28/2025
 */

public class Stars{ //Remove _Starter.
    public static void main (String args[]){
        ////vars section
        //int for width (largest width of stars), line, spaces, and stars
        int width, line, spaces, stars;
        //Scanner to get user input, something like "Enter max width for stars"
        Scanner keyboard = new Scanner(System.in);
        //test to see if width is even (width%2==0).  If true increment width by 1.  Ensures width is an odd number
        System.out.print("Enter the width of the star: ");
        width = keyboard.nextInt();
        
        if(width%2 == 0){
            width ++;
        }
        ////top half section
        for (line=1,spaces=width/2;line<=width/2 + 1;line++,spaces--){ ////how many lines should be based on width
            for (int i=1;i<=spaces;i++){  //this is for spaces
                System.out.print(" ");
            }
            for (stars=1;stars<=line*2-1;stars++){  //this is for stars
                System.out.print("*");
            }
            System.out.println("");  //this gets to next line
        }

        ////bottom half
        for (line=width/2,spaces=1;line>0;line--,spaces++){  //lines start one less than largest line in top half, go down, based on width
            for (int i=1;i<=spaces;i++){  //this is for spaces
                System.out.print(" ");
            }
            for (stars=1;stars<=line*2-1;stars++){  //this is for stars
                System.out.print("*");
            }
            System.out.println("");  //this gets to next line
        }
    }  ////end main()
} ////end class