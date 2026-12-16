public class StringParse {
    public static void main(){
        String s1 = IO.readln("Enter a number between 1-10 ");
        if(Integer.parseInt(s1) > 10) System.err.println("Please Enter a number between 1-10");
        else{

            // Convert String to number
            IO.println("Convert to integer" + Integer.parseInt(s1));
            // Convert String to number
            IO.println("Convert to double" + Double.parseDouble(s1));
            // Convert String to Float
            IO.println("Convert to float" + Float.parseFloat(s1));
            // Convert String to Long
            IO.println("Convert to long" + Long.parseLong(s1));
            // Convert String to Long
            // IO.println("Convert to long" + Long.parseLong(s1));
        }
    }
}