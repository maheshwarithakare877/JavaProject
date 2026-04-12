package lecture11;

public class MissingElementWithFun
{
    public void findElement()
    {
        int []arr={1,2,3,5,6};
        int noOfExpectedElement= arr.length+1;
        int totalExpectedSum=( noOfExpectedElement * (noOfExpectedElement +1))/2;
        int actualSum=0;
        for(int i=0;i< arr.length;i++)
        {
            actualSum=actualSum+arr[i];
        }
        int missElement=totalExpectedSum-actualSum;
        System.out.println(+missElement);
    }
    public static void main(String[]arg)
    {
        MissingElementWithFun m=new MissingElementWithFun();
        System.out.print("Missing Eelement is :" );
        m.findElement();


    }
}
