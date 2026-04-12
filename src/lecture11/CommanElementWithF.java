package lecture11;

public class CommanElementWithF
{
    public void commanEle()
    {
        int[]arr1={5,2,4,1,6};
        int[]arr2={1,7,3,4,5};
        for (int k : arr1)//enhance for loop
        {
            for (int i : arr2)
            {
                if (k == i) {
                    System.out.print(" " + k);
                }
            }
        }
    }
    public static void main(String[]arg)
    {
        CommanElementWithF f=new CommanElementWithF();
        System.out.println("Comman Element:");
        f.commanEle();
    }
}
