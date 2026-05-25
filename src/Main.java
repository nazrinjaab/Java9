//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    CompareArrays compareArrays = new CompareArrays();
    boolean result = compareArrays.compare2Array(compareArrays.arr1, compareArrays.arr2);

    System.out.println(result); //1

    System.out.println("-----------------------------------");


    MiddleElement middleElement = new MiddleElement();
    Integer result2 = middleElement.middleOfArr(middleElement.arr);
    System.out.println(result2); //4

    System.out.println("-----------------------------------");

    ReverseArray reverseArray = new ReverseArray();

    reverseArray.reverse(reverseArray.arr);
    System.out.println(Arrays.toString(reverseArray.arr)); //5
}
