import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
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
		System.out.println("**************************************\r\n"
				+ "Animal Rescue Center Analysis\r\n"
				+ "**************************************\r\n"
				+ "Reads animal information from a text file\r\n"
				+ "Displays each animal's weight category and weekly food\r\n"
				+ "Calculates average daily and total weekly food\r\n"
				+ "Writes rescue information and analysis to a file\r\n"
				+ "");
	}
	
	public static void rescueSetUp(String fileName, Rescue rescueCenter)
	{
		
	}
	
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
	

	
	//prints the total weekly food, average, and names and daily food amounts of animals above the average daily food

	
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
		System.out.println("Animal Name:" + name);
		System.out.println("Animal Species:" + species);
		System.out.println("Animal daily food amount:" + dailyFood);
		System.out.println("Animal weekly food amount" + getWeeklyFood());
	}
	String findWeightCategory() //returns animal weight category
	{
			//assign thresholds for each category
			double smallThreshold = 20.0;
			double mediumThreshold = 50.0;
			double largeThreshold = 100.0;
			String category;
			
				if (this.weight < smallThreshold && this.weight > 0)
				{
					category = "Small";
				} 
				else if (this.weight > smallThreshold && this.weight < mediumThreshold)
				{
					category = "Medium";
				}
				else if (this.weight > mediumThreshold && this.weight < largeThreshold)
				{
					category = "Large";
				}
				else if (this.weight > largeThreshold)
				{
					category = "Extra Large";
				}
				else
				{
					category = "Error";
				}
			return category; 
		} //end of assignWeightCategory
} //end Animal class

class Rescue
{
	private Animal[] animals;
	private String name;
	private int numPets;
	
	Rescue(String name, int maxAnimals){ //constructor for class
		animals = new Animal[maxAnimals];
	}//end constructor
	
	String getRescueName() //getter for rescue name
	{
		return this.name;
	}//end getter
	
	int getAnimalCount() //getter for numPets
	{
		return numPets;
	}//end getter
	
	void addAnimal(Animal newPet) //constructs a new animal in animals array
	{
		if (numPets < animals.length)
		{
			animals[numPets] = new Animal(newPet.getName(), newPet.getSpecies(), newPet.getWeight(), newPet.getDailyFood());
			numPets++;
		} else 
		{
			System.out.println("Error: Cannot add new pet, " + this.name + " is full!");
		}
	} //end of addPet
	
	void displayAnimalResults() //print individual animal statistics to console
	{
		System.out.println("========== Animal Second Chance Rescue Summary ==========");
		System.out.println("Animal Rescue Name: " + name);
		System.out.println("Maximum number of animals: " + animals.length);
		System.out.println("Current number of animals: " + numPets);
		System.out.println("====================================");
		for (int i = 0; i < numPets; i++)
		{
			System.out.println("Name: " + animals[i].getName());
			System.out.println("Species: " + animals[i].getSpecies());
			System.out.println("Weight: " + animals[i].getWeight());
			System.out.println("Weight category: " + animals[i].findWeightCategory());
			System.out.println("Daily food amount" + animals[i].getDailyFood());
			System.out.println("Weekly food amount" + animals[i].getWeeklyFood());
		}
	} //end displayAnimalResults
	
	double calculateTotalWeeklyFood() //calculates the total weekly food of all animals in the rescue
	{
		double weeklyFood = 0;
		for (int i = 0; i < numPets; i++) {
			weeklyFood = weeklyFood + animals[i].getWeeklyFood();
		}
		return weeklyFood;
	} //end calculateTotalWeeklyFood
	
	double calculateAverageDailyFood() //calculates the average daily food of all animals in the rescue
	{
		double total = 0;
		for (int i = 0; i < numPets; i++)
		{
			total = total + animals[i].getDailyFood();
		}
		return total/numPets;
	} //end calculateAverageDailyFood
	
	void displayAnimalsAtOrAboveAverageDailyFood(double average) //displays the animals that have daily food amounts above or at the average
	{
		System.out.println("==============================================");
		System.out.println("Animals at or above average daily food amount:");
		for (int i = 0; i < numPets; i++)
		{
			if (animals[i].getDailyFood() >= average)
			{
				System.out.println(animals[i].getName() + " Daily food: " + animals[i].getDailyFood());
			}
		}
		System.out.println("==============================================");
	} //end displayAnimalsAtOrAboveAverageDailyFood
	
	void writeAnimalsToFile(String fileName) throws FileNotFoundException
	{
		
	}
	
} //end Rescue class
