// Check whether the Number is strong number or not

/* 
Algorithm : 

Accept number from user store in NO varible 
splits the number into digits
factorial logic 
if factorial of digit > NO :break
sum logic 
if sum == NO its strong number


*/
import java.util.Scanner;
class program1
{
    public static void main(String A[])
    {
        int iNO= 0,iDigit =0,iFact =0,iSum =0, iCnt =0, iTemp =0;
        Scanner sobj =new Scanner(System.in);
        System.out.println("Enter the number");
        iNO = sobj.nextInt();
       

        // split the number
        iTemp =iNO;
        while(iNO !=0)
        {
            iDigit =iNO %10;
          
            for(iFact=1, iCnt =1;iCnt<=iDigit;iCnt++)
            {
                iFact = iCnt * iFact;
            }
            iSum =iSum + iFact;
            iNO =iNO/10;
        }
    
    
    if(iSum ==iTemp)
    {
        System.out.println("its a strong number");
    }
    else 
    {
        System.out.println("its a not strong number");

    }
}
    
}