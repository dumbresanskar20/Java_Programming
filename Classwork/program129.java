import java.util.Scanner;

class Digit
{
    
    public int SumDigits(int iNo)
    {
        int iSum = 0;
        if(iNo < 0)
        {   
        iNo = -iNo;
        }

        while(iNo != 0)
        {
            iSum = iSum + (iNo % 10);
            iNo = iNo / 10;

        }

        return iSum;
    }
}
public class program129
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        Digit digit = new Digit();

        System.out.println("Enter Number: ");
        int iValue = scanner.nextInt();

        int iRet = 0;
        
        iRet = digit.SumDigits(iValue);

        System.out.println("Summation of Digits: " + iRet);
    }
}