package lecture11;

public class FindMissingElement
{
    public static void main(String[]arg)
    {
        int[]arr={1,2,3,5,6}; //no of element of actual array= arr.length=5
        //Expected array=6
        int noOfExpectedElement=arr.length+1;  //6
        int totalExpectedSum=( noOfExpectedElement * ( noOfExpectedElement + 1 )  ) /2;//6*7/2=21
        int actualSum=0;
        for (int i=0;i<arr.length;i++){
            actualSum = actualSum + arr[i];

        }
        System.out.println("Missing Element="+ (totalExpectedSum- actualSum) );


    }
}
