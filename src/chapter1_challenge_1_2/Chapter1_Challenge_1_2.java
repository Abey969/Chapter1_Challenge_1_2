

package chapter1_challenge_1_2;


public class Chapter1_Challenge_1_2 {

    public static void main(String[] args) {
        // Initialize the array with winning numbers
   String[] winningNumbers = {"12-34-56-78-90", "33-44-11-66-22", "01-02-03-04-05"};
             
        // Variables to track the highest average
        String highestAvgNumber = "";
        double highestAverage = 0;
        
        // For-each loop to iterate through each winning number
        for (String number : winningNumbers) {
            System.out.println("Analyzing: " + number);
            
            // Remove dashes to form one continuous string
            String continuousString = number.replace("-", "");
            
            // Create character array from the string
            char[] charArray = continuousString.toCharArray();
            
            // Create integer array and calculate sum
            int[] digitArray = new int[charArray.length];
            int sum = 0;
            
            // For loop to process each character
            for (int i = 0; i < charArray.length; i++) {
                digitArray[i] = Character.getNumericValue(charArray[i]);
                sum += digitArray[i];
            }
            
            // Calculate average
            double average = (double) sum / digitArray.length;
            
            // Print analysis for current ticket
            System.out.println("Digit Sum: " + sum + ", Digit Average: " + average);
            System.out.println();
            
            // Check if this is the highest average so far
            if (average > highestAverage) {
                highestAverage = average;
                highestAvgNumber = number;
            }
        }
        
        // Announce the winning number with highest average
        System.out.println("The winning number with the highest average is: " + 
                          highestAvgNumber + " with an average of " + highestAverage);
    }
}
     
