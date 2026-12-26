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
}

class program356
{
    public static void main(String A[])
    {
        Number nObj1 = new Number(5);

        nObj1.Accept();
        nObj1.Display();

        nObj1 = null;
        System.gc();
    }
}