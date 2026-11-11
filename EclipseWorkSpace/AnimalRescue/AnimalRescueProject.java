import java.util.Scanner;
public class AnimalRescueProject
{

	public static void main(String[] args)
	{
		programOverview();
		Scanner input = new Scanner(System.in);
		int animalNumber;
		double totalWeeklyFood = 0.0;
		double average = 0.0;
		
		System.out.print("How many animals are in the rescue?");
		animalNumber = (int)getValidDouble();
		
		String[] firstNames = new String[animalNumber];
		double[] weights = new double[animalNumber];
		String[] weightCategories = new String[animalNumber];
		double[] dailyFoodAmount = new double[animalNumber];
		double[] weeklyFoodAmount = new double[animalNumber];
		
		/**get user input to assign each animal's name, weight, and daily food amount
		   repeats for animalNumber amount of times **/
		assignAnimalInformation(firstNames, weights, dailyFoodAmount);
		
		weeklyFoodAmount = calculateWeeklyFood(dailyFoodAmount);
		weightCategories = assignWeightCategory(weights);
		printAnimalSummary(firstNames, weights, weightCategories, dailyFoodAmount, weeklyFoodAmount);
	
		totalWeeklyFood = calculateSum(weeklyFoodAmount); //calculates total weekly food
		average = calculateAverage(dailyFoodAmount); //calculates average of all animals' daily food
		//print the total weekly food, average daily food, and displays animals at or above average
		printProgramSummary(firstNames, dailyFoodAmount, totalWeeklyFood, average);		
		input.close();
		
	} // end of main
	public static void programOverview()//displays an overview of the program
	{
		System.out.println(" ************************************** \n Animal Rescue Center Analysis \n ************************************** \n The rescue employee enters the number of animals currently in the rescue\n\nFor each animal, the employee enters:\n- name\n- weight in pounds\ndaily food amount in cups \n \n The program analyzes the animal information to: \n - calculate each animal's weekly food amount \n - categorize each animal by weight: \n - 	Small: less than 20 lbs\n - 	Medium: 20 to less than 50 lbs \n -	Large: 50 to less than 100 lbs \n - 	Extra large: 100 lbs or greater");
	}
	
	public static double getValidDouble() //gets user input for a double and checks if that double is above 0
	{
		double userInput = 0.0;
		Scanner input = new Scanner(System.in);
		do
		{
			userInput = input.nextDouble();
		}
		while (userInput <= 0.0);
		return userInput;
	} //end of getValidDouble
	
	//calculates the weekly food amount for each animal 
	public static double[] calculateWeeklyFood(double dailyFood[])//calculates the weekly food amount
	{
		//new array for weeklyFood - length of passed array
		double[] weeklyFood = new double[dailyFood.length];
		
		for (int count = 0; count < dailyFood.length; count++)
		{
			weeklyFood[count] = dailyFood[count] * 7;
		}
		return weeklyFood;
	} //end of calculateWeeklyFood
	
	//Assigns each animal a weight category
	public static String[] assignWeightCategory(double passedArray[]) 
	{
		//assign thresholds for each category
		double smallThreshold = 20.0;
		double mediumThreshold = 50.0;
		double largeThreshold = 100.0;
		
		String category[] = new String[passedArray.length]; //create array for categories
		
		for (int i = 0; i < passedArray.length; i++)
		{
			if (passedArray[i] < smallThreshold && passedArray[i] > 0)
			{
				category[i] = "Small";
			} 
			else if (passedArray[i] > smallThreshold && passedArray[i] < mediumThreshold)
			{
				category[i] = "Medium";
			}
			else if (passedArray[i] > mediumThreshold && passedArray[i] < largeThreshold)
			{
				category[i] = "Large";
			}
			else if (passedArray[i] > largeThreshold)
			{
				category[i] = "Extra Large";
			}
			else
			{
				category[i] = "Error";
			}
		}
		return category; 
	} //end of assignWeightCategory
 
	public static void printAnimalSummary(String[] name, double[] weight, String[] weightCategory, double[] dailyFood, double[] weeklyFood)
	{
		for (int i = 0; i < name.length; i++)
		{
			System.out.print("====Animal " + i + " Summary==== \n \n Name: " + name[i] + " \n Weight:" + weight[i] + " \n Weight Category: " + weightCategory[i] + " \n Daily food amount: " + dailyFood[i] + " \n Weekly food amount: " + weeklyFood[i] + "\n ==============");
		}
	}// end of printAnimalSummary
	
	//calculate the sum of all numbers in an array
	public static double calculateSum(double[] numbers)
	{
		double sum = 0.0;
		for (int i = 0; i < numbers.length; i++)
		{
			sum = sum + numbers[i];
		}
		return sum;
	}// end of calculateSum
	
	public static double calculateAverage(double[] passedArray)
	{
		double sum = calculateSum(passedArray);
		return sum / passedArray.length;
	} //end of calculateAverage
	
	//prints the total weekly food, average, and names and daily food amounts of animals above the average daily food
	public static void printProgramSummary(String[] names, double[] dailyFood, double totalWeekly, double average) 
	{
		System.out.println("*********** Program Summary ************");
		System.out.println("Total weekly food: " + totalWeekly);
		System.out.println("Average daily food: " + average);
		System.out.println("\n \n Animals above average daily food:");
		for (int i = 0; i < names.length; i++)
		{
			if (dailyFood[i] > average)
			{
				System.out.println("=================");
				System.out.println("Animal " + i);
				System.out.println("Name: " + names[i]);
				System.out.println("Daily food amount: " + dailyFood[i]);
				System.out.println("==================");
			}
		}
	}// end of printProgramSummary
	
	public static void assignAnimalInformation(String[] names, double[] weight, double[] dailyFood)
	{
		Scanner input = new Scanner(System.in);
		for (int i = 0; i < names.length; i++)
		{
			System.out.print("Enter animal " + (i+1) + " name: ");
			names[i] = input.next();
			
			System.out.print("Enter animal" + (i+1) + " weight: ");
			weight[i] = getValidDouble();
			
			System.out.print("Enter animal " + (i+1) + " daily food: ");
			dailyFood[i] = getValidDouble();
		}
	} //end of assignAnimalInformation
}// end of class

class Animal //holds information for each animal
{
	private String name;
	private String species;
	private double weight;
	private double dailyFood;
	
	Animal(String name, String species, double weight, double dailyFood) //constructor for Animal class
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFood = dailyFood;
	} //end of constructor
	
	String getName() //getter for animal name
	{
		return this.name;
	} //end of getter
	
	String getSpecies() //getter for species
	{
		return this.species;
	} //end getter
	
	double getWeight() //getter for weight
	{
		return this.weight;
	} //end getter
	
	double getDailyFood() //getter for daily food amount
	{
		return this.dailyFood;
	} //end getter
	
	double getWeeklyFood() //calculates and returns the animal's weekly food amount
	{
		return (this.dailyFood * 7);
	} //end getWeeklyFood
	
	void displayDetails()
	{
		System.out.println("");
	}
} //end Animal class

class Rescue
{
	private Animal[] animals;
	private String name;
	private int numPets;
	
	String getName() //getter for rescue name
	{
		return this.name;
	}
	void addPet(Animal newPet) //constructs a new animal in animals array
	{
		if (numPets < animals.length)
		{
			animals[numPets] = new Animal(newPet.getName(), newPet.getSpecies(), newPet.getWeight(), newPet.getDailyFood());
			numPets++;
		} else 
		{
			System.out.println("Error: Cannot add new pet, " + this.name + " is full!");
		}
	} //end of addCar
}
