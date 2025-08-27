

import java.util.InputMismatchException;
import java.util.Scanner;

public class CarUser 
{
	public static void main(String args[]) 
		{
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the condition you want to know :");
			System.out.println(" 1) for Car Stopped Exception "
					+ "2) for Car Punctured Exception "
					+ "3) for Car Heat Exception");
			
			int choice = Integer.parseInt(sc.nextLine());
	try
	{
			switch(choice)
			{
			
			case 1 :
			{
				
			try {
				System.out.print("Enter the input :");
				String input = sc.nextLine();
				CarTest.stop(input);
				
			}
			catch(CarStoppedException e)
			{
				System.out.println(e.getMessage());
				
			}
			
			}
			break;
			
			case 2 :
			{
				try {
					System.out.print("Enter the input :");
					String input = sc.nextLine();
					CarTest.puncture(input);
					
				}
				catch(CarPunctureException e)
				{
					System.out.println(e.getMessage());
					
				}
				
			}
			break;
			
			
			case 3 :
			{
				try {
					System.out.print("Enter the Temperature  :");
					int temp = Integer.parseInt(sc.nextLine());
					CarTest.carHeat(temp);
					
				}
				catch(CarHeatException e)
				{
					System.out.println(e.getMessage());
					
				}
			}
			break;
			default :
			{
				System.err.print("Invalid choice buddy ");
				
			}
			
			
		}
	}

catch(InputMismatchException e)
	{
	System.err.println(e.getMessage());
  }
	sc.close();
	}
}
