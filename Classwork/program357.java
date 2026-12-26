import java.util.Scanner;

class Number
{
    private int Arr[];

    public Number(int iSize)
    {
        this.Arr = new int[iSize];
    }

    public void Accept()
    {
        int iCnt = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Elements: ");
        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            Arr[iCnt] = scanner.nextInt();
        }

    }

    public void Display()
    {
        int iCnt = 0;

        System.out.println("Elements of the Array are: ");
        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }

    }

    public int Summation()
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum+ Arr[iCnt];
        }

        return iSum;
    }

    public float Average()
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum+ Arr[iCnt];
        }

        return ((float)iSum / (float)Arr.length);
    }
}

class program357
{
    public static void main(String A[])
    {
        int iRet = 0;
        float fRet = 0.0f;

        Number nObj1 = new Number(5);

        nObj1.Accept();
        nObj1.Display();

        iRet = nObj1.Summation();
        fRet = nObj1.Average();
        
        
        System.out.println("Addition is : " + iRet);
        System.out.println("Average is : " + fRet);
        

        nObj1 = null;
        System.gc();
    }
}