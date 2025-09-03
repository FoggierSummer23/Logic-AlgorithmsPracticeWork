/**
 * 
 * @author  Harrison Syfert
 * @version Sep 03, 2025
 */

 /**Create a hash class that takes the string and places into an array based on the length of the strnig.
 Uses mod to return the remainder characers in the string, then place it into the list based off that.
 If collision occurs, index +1 till index is null, then place the the element into that index.
**/
public class Hashing {
    int mod; 
    // Saves the length of the string "name" in the function.
    public void hash(String[] x, String name){
        //Creates a hashkey based off the length of the string in name to store later in an array.
        int mod=name.length()%7;
        //Loop to itterate through an array.
        while(true){
            //Checks if indexing has reached the end of the list, an resets to the start of the array to check for avaliable slots.
            if(mod>=x.length){
                mod=0;
            }
           //Checks if index is null.
            else if(x[mod]!=null){
                mod++;
            }
            //If index is empty, inputs the String into the list and breaks the loop.
            else if(x[mod]==null){
                x[mod]=name;
                break;
            }
        }
    }
public static void main(String[] args) {
        String[] name = new String[7];
        //Initializng the hashing class to attempt placing the items into the list.
        Hashing runner = new Hashing();
        runner.hash(name,"Dragon");
        runner.hash(name,"Pirate");
        runner.hash(name,"Owl");
        runner.hash(name,"Tiger");
        runner.hash(name,"Eagle");
        runner.hash(name,"Cane");
        runner.hash(name,"RoadRunner");

        //Used to join the list to print the results and visually confirm the method works.
        String joined = String.join(",", name);
        System.out.println(joined);
    }
}

