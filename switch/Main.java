import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String fruit = input.next();

        // switch (fruit) {
        //     case "Mango":
        //         System.out.println("king of fruit");
        //         break;
        //     case "Apple":
        //         System.out.println("a sweet red fruit");
        //         break;
        //     case "Orange":
        //         System.out.println("a round fruit");
        //        break;
        //     case "Grapes":
        //         System.out.println("small fruits");
        //         break;
        
        //     default:
        //     System.out.println("please enter valid fruit");
            
        // }

        int day  = input.nextInt();
        switch (day) {
            case 1 -> System.out.println("Mon");
            case 2 -> System.out.println("Tue");
            case 3 -> System.out.println("Wed");
            case 4 -> System.out.println("Thu");
            case 5 -> System.out.println("Fri");
            case 6 -> System.out.println("Sat");
            case 7 -> System.out.println("Sun");
                
                
        
           
        }
    }    
}
