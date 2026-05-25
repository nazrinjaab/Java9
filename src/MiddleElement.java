public class MiddleElement {

    Integer[] arr={1,2,3,5};
    int middle;

    public <T> T middleOfArr(T[]arr){

        middle=arr.length/2;
        return arr[middle];
    }
}
