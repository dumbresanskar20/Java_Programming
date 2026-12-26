import java.util.Scanner;

class Digit
{
    
    public int SumDigits(int iNo)
    {
        int iSum = 0;
        int iDigit = 0;
        if(iNo < 0)
        {   
        iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iNo = iNo / 10;
            iSum = iSum + iDigit;
        }

        return iSum;
    }
}
public class program128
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