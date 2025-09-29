import java.util.Scanner;//import the thingy to be able to read from the keyboard :-)

/**
 * Takes a temperature and its unit and converts it to the opposite unit
 * 1) create input output variables for temp, and input for unit, make
 * scanner object as well
 * 2) create a large do while loop, for a repeatable sequence of the 
 * code
 * 3) user prompt and get temp input and unit input
 * 4) while pit in case they dont enter valid units
 * 5) check what type of valid unit they entered, and return
 * the temp with opposite units
 * 6) user prompt to do another value 
 * 7) end of large do while loop, stops or runs again based
 * on the user input of yes or no.
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/28/2025
 */

public class Temperature{  //Remove _Starter.
    public static void main (String[] args){
        ////vars section
        //create vars for inputTemp, output (num with decimal), and char inputUnit
        double inputTemp, output;
        char inputUnit;
        String answer = "";
        //create Scanner object to read in keyboard
        Scanner keyboard = new Scanner(System.in);
        do{  ////create working program and then put in do-while
            //Enter msg to user something like, Enter a whole number, a space, 
            //  and C or F (ie 100 F converts to Cels");
            System.out.print("Enter a number, a space, and C or F: ");
            //get inputTemp
            inputTemp = keyboard.nextDouble();
            //get inputUnit, recommend forcing toUpperCase or toLowerCase
            //  before getting char.  This will make the while pit easier :-)
            inputUnit = keyboard.next().toLowerCase().charAt(0);
            
            ////while loop pit.  You want a 'C' OR 'F', if a user enters this
            ////you want to keep them out.  So how do you do the opposite?
            ////How about using !
            ////If a user is in the while pit, tell them want you want to get
            ////them out by entering 'C' OR 'F'.  Grab the char, just like above
            ////before the while pit. 
            while ((inputUnit != 'f') && (inputUnit != 'c')){
                System.out.print("Enter C or F: ");
                inputUnit = keyboard.next().toLowerCase().charAt(0);
            }
            //if inputUnit is 'F'  ////remember a primitive type therefore use ==
            ////compute output (F->C).  Assuming you collected an int from the user, you will need
            ////to cast part of the equation as a double or using a double in the equation (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            if(inputUnit == 'f'){
                output = (inputTemp - 32) * (5.0/9);
                System.out.printf("Your temp in celsius is %.1f", output);
            }
            else{
                output = inputTemp * (9.0/5) + 32;
                System.out.printf("Your temp in Fahrenheit is %.1f", output);
            }
            // else
            //  compute output (C->F).  You know at this point the only other possible char is 'C'
            ////You will need to cast part of the equation as a double or use a double (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            
            //Now you can will need to collect input for the do-while part
            //Message to user to enter yes to calculate another temp.
            System.out.print(" Enter yes to calculate another temp: ");
            answer = keyboard.next();
            
        }while (answer.equalsIgnoreCase("yes"));
        //      toUpperCase/toLowerCase and then grab charAt(0) and have the while evaluate to == 'Y' (or 'y')
    }//// end main ()
}//// end class