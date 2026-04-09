//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
List<String> nameList = new ArrayList<>();
nameList.add("jhon");
nameList.add("Jane");
nameList.add("Jack");
nameList.add("jhon");
nameList.add("Jill");

for(String name : nameList){
    IO.println(name);
}
Set<String> nameSet = new HashSet<>();
nameSet.add("jhon");
nameSet.add("jane");
nameSet.add("jack");
nameSet.add("jhon");
nameSet.add("jill");
IO.println("From Set: ");
for(String name : nameSet){
    IO.println(name);
}
Map<Integer, String> idNameMap = new HashMap<>();
idNameMap.put(1001,"Jhon");
idNameMap.put(1002,"Jane");
idNameMap.put(1003,"Jack");
idNameMap.put(1001,"Jill");
IO.println(idNameMap.get(1001));

Student s1 = new Student(1001, "jhon");
Student s2 = new Student(1001, "jane");
Student s3 = new Student(1001, "jill");

List<Student> studentList = new ArrayList<>();
studentList.add(s1);
studentList.add(s2);
studentList.add(s3);
IO.println(studentList.size());
for(Student student : studentList);
IO.println(student.id + " " + student.name);

}
