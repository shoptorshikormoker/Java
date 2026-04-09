/*
HashMap:
*. Create a HashMap named employeeData to store employee IDs (keys) and their corresponding salary amount (values).
*. Add at least 5 employee records to the employeeData HashMap. Ensure that each employee ID is unique.
*. Print the employee id and corresponding salary using for-each loop.
*. Implement a method to find the average salary in the HashMap.
*/

void main() {
   EmployDattaHolder holder = new EmployDattaHolder();
   holder.addemploydata();;
   holder.printEmploydata();
   double avg = holder.findAverage();
   IO.println("Avgerage salary: "+avg);

}
