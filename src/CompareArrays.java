public class CompareArrays {


    Integer[] arr1={1,2,3,5};
    Integer[] arr2={1,2,3,5};

    public <T> boolean compare2Array(T[]arr1, T[]arr2){

//        if(arr1.length!= arr2.length){
//            return false;
//        }

        for (int i=0; i<arr1.length;i++ ){

            if(!arr1[i].equals(arr2[i])){
                return false;
            }
        }

        return true;
    }
}
