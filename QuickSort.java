package project401;
import java.io.*;
import java.util.*;
public class QuickSort 
{
	public static void main(String[]args)
	{
		
		//STate your files, have in javaProject
		String[] files = 
			{
				"duplicates_10000-2.txt", "duplicates_1000-3.txt", 
				"nearly_10000-2.txt", "nearly_1000-2.txt", 
				"random_10000-2.txt","random_1000-2.txt",
				"reverse_10000-2.txt", "reverse_1000-2.txt",
			};
		
		
		//look through files
		for(String fileName : files)
		{
			int[] data = loadFile(fileName);
			
			//if file is missing
			if(data == null) continue;
			
			//StartTime in nanoseconds
			long timerStart = System.nanoTime();
			
			//Sort the data using QuickSort method
			quickSort(data);
			
			//EndTime
			long timerEnd = System.nanoTime();
			
			//nano seconds divided by 1,000,000 equals milliseconds
			double milliseconds = (timerEnd - timerStart) / 1_000_000.0;
			
			//Print the Results with name, and time(in milliseconds), and QuickSorted
			System.out.println("File Name: "+ fileName + 
					"/ Time: " + milliseconds + "ms / Quick Sorted: " + isSorted(data));
			
			//Save the sorted file
			saveToFile(fileName, data);
		}
	}
	
	
	//Calls recursive QuickSort on array 
	 
	private static void quickSort(int[] array)
	{
		quickSort(array, 0, array.length -1);
	}
	
	
	//Actual QuickSOrt Method
	private static void quickSort(int[] array, int lowIndex, int highIndex)
	{
		
		//Base case: stops the method in case subarray 0-1 elements
		if(lowIndex >= highIndex)
		{
			return;
		}
		
		//int pivot = array[highIndex];
		
		//choosing pivot at random!
	    /*makes the pivot random rather than choose highest/last index
	      Random is better to not get the worst case time complexity which is O(n^2)
		  add plus 1 to include highest index, makes it more random(less biased)
		*/
		int pivotIndex = new Random().nextInt(highIndex - lowIndex +1 ) + lowIndex;
		
		//Moves the pivot to the end for partitioning
		swap(array, pivotIndex, highIndex);
		
		
		//Partition Array and gets the final pivot location (partition uses it)
		int pivotLocation = partition(array, lowIndex, highIndex);
		
		//recursively quicksorting the left and right partitions 
		quickSort(array, lowIndex, pivotLocation -1);
		quickSort(array, pivotLocation +1, highIndex);
	}

	//use lumuto parition
	private static int partition(int[] array, int lowIndex, int highIndex) 
	{
		//chooses pivot(is random because it is swapped with the pivotIndex in QuickSort method)
		int pivot = array[highIndex];
		
		//index of smaller elments
		//right position of pivot found 
		int i = lowIndex -1;
		
		//go through array using pointer j
		for(int j = lowIndex; j < highIndex; j++)
		{
			//if arr[j] < pivot, swap arr[i] and arr[j], increment i
			if(array[j] < pivot)
			{
				i++;
				swap(array, i, j);
			}
		}
		
		swap(array, i+1, highIndex);
		
		return i + 1;
		
	}
	
	//swaps two elements in array
	private static void swap(int[] array, int index1, int index2)
	{
		int temp = array[index1];
		array[index1] = array[index2];
		array[index2] = temp;
	}
	
	//Loads and Reads the numbers given from example files into an array
	private static int[] loadFile(String fileName)
	{
		try 
		{
			Scanner sFile = new Scanner(new File(fileName));
			List <Integer> list = new ArrayList<>();
			
			//this reads all the numbers from the file
			while(sFile.hasNextInt())
			{
				list.add(sFile.nextInt());
			}
			sFile.close();
			
			//turn ArrayList into int array(int[])
			return list.stream().mapToInt(i -> i).toArray();
		}
		catch(FileNotFoundException e)
		{
			//Takes care of any missing files
			System.out.println("Missing File(s): " + fileName);
			return null;
		}
	}
	
	//Saves the quickSorted array into a new file
	private static void saveToFile(String origName, int[] sortedData)
	{
		try
		{
			//Makes a new file using orginal name with QuickSorted at the end
			String newName = origName.replace(".txt", "_QuickSorted.txt");
			BufferedWriter writer = new BufferedWriter(new FileWriter(newName));
			
			//write the value on a new line in each file
			for(int val: sortedData)
			{
				writer.write(val + "\n");
			}
			
			writer.close();
		}
		catch(IOException e)
		{
			//takes care of any errors
			System.out.println("Error Saving: " + origName);
		}
	}
	
	//makes sure array is sorted 
	//so from least to greatest
	public static boolean isSorted(int[] arr)
	{
		for(int i = 0; i < arr.length -1; i++)
		{
			if(arr[i] > arr[i +1])
				return false;
		}
		return true;
	}
	

}
