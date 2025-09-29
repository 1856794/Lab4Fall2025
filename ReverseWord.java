import java.util.Scanner;//Yup you guessed it we need to import something to get user keyboard input

/**
 * Places the first letter at the end of the word,
 * then reads the word in reverse to see if it is
 * the same as it was initially
 * 1) Declare variables for input, remainder of the word
 * after altering, the letter when its at the end, the 
 * flipped word, yesorno variable for the do while loop, 
 * char variable for first letter, and scanner object
 * 2) create do while loop for repeating prompt
 * 3) prompt user input and set word to scanner object method
 * 4) while loop checking if quit is not present, and running 
 * 5) reset variables in case of previous loop, then find firstLetter
 * remaining and combined
 * 6) use loops to construct flipped and compare with word and
 * display whether or not it works
 * 7) user input for whether or not to do it all again
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/28/2025
 */

public class ReverseWord{ //Remove _Starter.
    public static void main (String[] args){
        ////vars section
        //String for word, remaining, combined, and flipped
        String word, remaining, combined, flipped, yesOrNo;
        //char for firstLetter
        char firstLetter;
        //Create Scanner object to get input
        Scanner keyboard = new Scanner(System.in);
        do{  ////optional do while.  Get main program up and running and then the do while
            ////this program allows for adding all words with quit as last word
            ////you can get the first word using .next() and forcing .toLowerCase();
            ////Since we don't know how many words, best to use a while. Create while loop (pit) looking
            ////for the word quit, since we don't want "quit' to work, think ! here
            System.out.print("Enter words separated by spaces "+ 
                                "ending with the word quit: ");
            word = keyboard.next().toLowerCase();
            while (!word.equals("quit")){
                
            
                //on each pass through the while loop, clear combined and flipped 
                combined = "";
                flipped = "";
                yesOrNo = "";
                
                //(ie combined = "";)  NOTE-This is 2 "s without a space.
                //get firstLetter
                firstLetter = word.charAt(0);
                //get remaining, think substring here
                remaining = word.substring(1);
                //set combined to remaining + firstLetter
                combined = remaining + firstLetter;
                //for loop to reverse combined and set to flipped.  Start with right most letter (char)
                //  in combined and add char to flipped, decrement for loop, and stop when no more 
                //  chars left (when you reach 0)
                //  use something like this in the for loop, flipped+=combined.charAt(i);
                for(int i = word.length() - 1; i >= 0; i--){
                    flipped += combined.charAt(i);
                }
                //Test to see if flipped is same as word.  HINT-Since strings, must use equals()
                if(flipped.equals(word)){
                    ////Print out <word> works
                    System.out.println(word + " works. ");
                }
                else{
                    ////Print out <word> does not work
                    System.out.println(word + " does not work. ");
                }
                    
                
                    
                //get next word that while boolean will test (HINT-use same statement just before while loop)
                word = keyboard.next().toLowerCase();
            } ////end while
            System.out.print("Enter yes to enter another list of words: ");
            yesOrNo = keyboard.next();
            ////Optional do while, print msg to process another line (ie type yes)
        }while (yesOrNo.equalsIgnoreCase("yes"));
    }////end main ()
}////end class