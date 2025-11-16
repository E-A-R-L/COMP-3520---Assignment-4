import java.util.Scanner;

public class TempConvProgram 
{

	// varaible to c rather than t for clarity of conversion(Readability)
    public static double CtoF(double c) {
        return c * 9/5 + 32;
    }

	//FtoC improved consistency in function name (Readability)
    public static double FtoC(double f) {
        return (f - 32) * 5/9;
    }

    public static double CtoK(double c) {
        return c + 273.15;
    }

    public static void printMenu() {
        System.out.println("1: Convert C to F");
        System.out.println("2: Convert F to C");
        System.out.println("3: Convert C to K");
        System.out.println("4: Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome! Temp Conversion App");

		while (true) 
		{
			int userChoice;

			
			while (true) 
			{
				printMenu();
				userChoice = sc.nextInt();
				
				 //valid menu options (Error handling)
				if (userChoice >= 1 && userChoice <= 4) 
				{
					break; 
				}

				System.out.println("Invalid option. Please try again.\n");
			}

			if (userChoice == 4) 
			{
				System.out.println("Goodbye.");
				break;
			}
            
            System.out.print("Enter temperature: ");
            double temp = sc.nextDouble();
			
			
			// Using switch-case for clarity (Readability
            switch (userChoice) 
            {
                case 1: 
                //shorten variables(Maintainability)
                System.out.println("Result = " + CtoF(temp));
                break;
                case 2: 
                System.out.println("Result = " + FtoC(temp));
                break;
                case 3: 
                System.out.println("Result = " + CtoK(temp));
                break;
                default: 
                System.out.println("Invalid option.");
                System.out.println("please Try again");
            }
        }

        sc.close();
    }
}
