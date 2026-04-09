/*. Create a Java program that defines an ArrayList of integers.
*. Populate the ArrayList with 10 integers (e.g., 1, 2, 3, ... 10).
*. Implement a method to calculate the sum of all elements in the ArrayList.
*. Implement a method to find the maximum element in the ArrayList.
*. Implement a method to find the minimum element in the ArrayList.
*. Implement a method to find the average of all elements in the ArrayList.

 */
void main() {
   ArrayTest arrayTest = new ArrayTest();

  // int sum = arrayTest.sum();
   IO.println("The sum = "+ arrayTest.sum());

   int max = arrayTest.maximum();
   IO.println("The maximum = "+arrayTest.maximum());

   int min = arrayTest.minimun();
   IO.println("The minimun = "+arrayTest.minimun());

   double average = arrayTest.average();
   IO.println("The average = "+arrayTest.average());


}
