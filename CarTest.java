

class CarTest 
{
	public static void stop(String  stop ) throws CarStoppedException
	{
		if(stop.equalsIgnoreCase("stop")) 
		{
			throw new CarStoppedException("Car stopped for some reason.");
		}
		else
		{
			System.out.print("Car not stalled");
		}
	}
	
	
	
	public static void puncture(String message) throws CarPunctureException
	{
		if(message.equalsIgnoreCase("move"))
		{
			System.out.print("Car not Punctured ");
			
		}
		else
		{
		throw new CarPunctureException("Car is punctured");
	}
}
	
	public static void carHeat(int temp) throws CarHeatException
	{
		
		if(temp<50)
		{
			System.out.println("Car Temperature is Normal");
		}
		else
		{
			throw new CarHeatException("Car is heated more than 50 degrees Celsius.");
		}
	}
}


