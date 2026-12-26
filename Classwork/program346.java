import java.util.Scanner;

class program346
{
    public static float Average(int Arr[])
    {
        int iCnt = 0, iSum  = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }

        return ((float)iSum / (float)Arr.length);
    }

    public static int Summation(int Arr[])
    {
        int iCnt = 0, iSum  = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }

        return iSum;
    }


    public static void main(String  A[])
    {  
        int iCnt = 0, iSize = 0, iRet = 0;
        float fRet = 0.0f;
        int ptr[] = null;

        Scanner scanner = null;
        scanner = new Scanner(System.in);

        System.out.println("Enter the number of Elements: ");
        iSize = scanner.nextInt();

        // Step 1: Allocate the memory.

        ptr = new int[iSize];



        // Step 2: Use the memory.

        System.out.println("Enter the Elements: ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        iRet = Summation(ptr);

        System.out.println("Summation of the elements in array is: " + iRet);

        fRet = Average(ptr);

        System.out.println("Average of the elements in array is: " + fRet);



        // Step 3: Deallocate the memory.
        scanner = null;

    }
}