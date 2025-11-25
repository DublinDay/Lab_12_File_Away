import java.util.Scanner;
public class SafeInput {
    public static String getNonZeroLenString(Scanner in, String prompt){
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = in.nextLine();
        }while(retString.length() == 0);

        return retString;
    }
    public static int getInt(Scanner pipe, String prompt){
        int retVal = 0;
        String trash = "";
        boolean done = false;
        do{
            System.out.println(prompt);
            if(pipe.hasNextInt()){
                retVal=pipe.nextInt();
                pipe.nextLine();
                done=true;
            }
            else{
                System.out.println("Sorry, you must enter a double");
                pipe.nextLine(); //clear the buffer
            }
        }while(!done);
        return retVal;
    }
    public static double getDouble(Scanner in, String prompt){
        double result=0;
        boolean done=false;
        do{
            System.out.println(prompt);
            if(in.hasNextDouble()){
                result=in.nextDouble();
                in.nextLine();
                done=true;
            }
            else{
                System.out.println("Sorry, you must enter a double");
                in.nextLine(); //clear the buffer
            }
        }while(!done);
        return result;
    }

    public static int getRangedInt(Scanner in, String prompt, int low, int high) {
        int result = 0;
        boolean done = false;
        do {
            System.out.println(prompt);
            if (in.hasNextInt()) {
                result = in.nextInt();
                in.nextLine();
                if (result >= low && result <= high) {
                    done = true;
                } else {
                    System.out.println("the number must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Sorry, enter a number");
                in.nextLine();
            }
        } while (!done);
        return result;
    }
    public static double getRangedDouble(Scanner in, String prompt, double low, double high){
        double result =0;
        boolean done=false;
        do{
            System.out.println(prompt);
            if(in.hasNextDouble()){
                result= in.nextDouble();
                in.nextLine();
                if(result >= low && result<= high){
                    done=true;
                }
                else{
                    System.out.println("the number must be between "+low+" and "+high);
                }
            }
            else{
                System.out.println("Sorry, enter a number");
                in.nextLine();//clear the buffer
            }
        }while(!done);
        return result;
    }
    public static boolean getYNConfirm(Scanner in, String prompt){
        boolean result = false;
        boolean done=false;
        String input="";
        System.out.println(prompt);
        input=in.nextLine();
        do{
            if(input.equalsIgnoreCase("Y")){

                result=true;
                done=true;
            }
            else if (input.equalsIgnoreCase("N")){
                result=false;
                done=true;
            }
            else{
                System.out.println("You must enter Y or N");
                result=false;
                done=true;
            }

        }while(!done);
        return result;
    }
    public static String getRegExString(Scanner in, String prompt, String regEx){
        String value = "";
        boolean gotAValue = false;

        do
        {
            System.out.print(prompt + ": ");
            value = in.nextLine();
            if(value.matches(regEx))
            {
                gotAValue = true;}
            else
            {
                System.out.println("\nInvalid input: " + value);}

        }while(!gotAValue);

        return value;
    }

}