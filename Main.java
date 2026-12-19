import java.util.*;


public class Main {
    //#region printPancakes
    public static void Flip(int[] pancakes, int k, int IndexOfBiggestPancake) {                                                // Flip the pancakes
        int temp;
        for (int i = 0; i < k / 2; i++) {
            temp = pancakes[i];
            pancakes[i] = pancakes[k - i - 1];
            pancakes[k - i - 1] = temp;
        }

    }

    public static void PancakeSortAlgorithm(int[] pancakes) {
        for (int size = pancakes.length; size > 1; size--) {
            int IndexOfBiggestPancake = 0;
            for (int i = 0; i < size; i++) {                       // Find the index of the biggest pancake
                if (pancakes[i] > pancakes[IndexOfBiggestPancake]) {
                    IndexOfBiggestPancake = i;
                }
            }

            Flip(pancakes, IndexOfBiggestPancake + 1, IndexOfBiggestPancake);  // Flip it to the top
            Flip(pancakes, size, IndexOfBiggestPancake);                            // Flip it down to its sorted spot
        }
    }

    public static void printPancakes(int[] pancakes) {                               // Print the sorted pancakes
        System.out.println("The sorted pancake are:");
        for (int i = 0; i < pancakes.length; i++) {
            System.out.println("Pancake " + (i + 1) + ": " + pancakes[i]);
        }
    }
    //Quick Sort begins in here

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);       // Recursively sort left of pivot
            quickSort(arr, p + 1, high);        // Recursively sort right of pivot
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];      //we can replace the pivot to first ele with arr[low]
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    //#endregion

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of Pancake you need: ");
        // Number of pancakes
        int NumberOfPancake=input.nextInt();

        while (NumberOfPancake<=0){                                                // Check if the number of pancakes is valid
            System.out.println("Please enter a valid number of pancake");
            NumberOfPancake=input.nextInt();
        }
        // Create an array to store the sizes of the pancakes
        int[] pancakes = new int[NumberOfPancake];
        for (int i = 0; i < NumberOfPancake; i++)
        {
            System.out.print("Enter the size of pancake " + (i + 1) + ": ");
            pancakes[i] = input.nextInt();
        }
        //pancake sort call
        PancakeSortAlgorithm(pancakes); //sorting ... ...
        printPancakes(pancakes);// print it sorted

        //Quick Sort Call and validation

        System.out.print("Enter The Number Of Ele: ");                                  //Read Number Of Ele
        int Ele=input.nextInt();

        while (Ele<=0){
            System.out.println("Please enter a valid number of Ele.");                  //Validate it
            Ele=input.nextInt();
        }

        int[] ArrEle=new int[Ele];

        for (int i = 0; i < Ele; i++)
        {
            System.out.print("Enter the size of Ele " + (i + 1) + ": ");                //Read Values From User
            ArrEle[i] = input.nextInt();
        }

        quickSort(ArrEle, 0, ArrEle.length - 1);                            //Sorting... ...
        System.out.println(Arrays.toString(ArrEle));                                  //Print the Sorted Arr
    }
}
