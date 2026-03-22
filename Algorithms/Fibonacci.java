public class Fibonacci
{

    public static void main(String[] args)
    {
        int n = 100;

        for (int num = 0; num < 100; num++)
        {
            System.out.println(num + " " + fibo(num));
        }
    }

    public static long fibo(int num)
    {
        if (num == 0 )
        {
            return 0;  //base case
        }
        if (num == 1)
        {
            return 1;   //base case
        }     

        long[] fibonacci = new long[num+1];
        fibonacci[0] = 0;
        fibonacci[1] = 1;

        for(int i=2; i<=num; i++)
        {
            fibonacci[i] = fibonacci[i-1] + fibonacci[i-2];
        }

        return fibonacci[num];
    }

    

}
