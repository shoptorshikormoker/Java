//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Rectangle rectangle1 = new Rectangle(5.5, 7.6);
    Rectangle rectangle2 = new Rectangle(9.5, 8.6);
    Rectangle rectangle3 = new Rectangle(4.9, 6.6);
    Rectangle rectangle4 = new Rectangle(3.4, 4.9);
    Rectangle rectangle5 = new Rectangle(2.3, 1.6);

    Employee employee1 = new Employee("Shoptorshi", 104, 40000);
    Employee employee2 = new Employee("joya", 105, 45000);
    Employee employee3 = new Employee("araddha", 106, 50000);
    Employee employee4 = new Employee("rony", 107, 55000);
    Employee employee5 = new Employee("joni", 108, 60000);

    Circle circle1 = new Circle(4.5);
    Circle circle2 = new Circle(5.5);
    Circle circle3 = new Circle(6.5);
    Circle circle4 = new Circle(7.5);
    Circle circle5 = new Circle(8.5);

    Car car1 = new Car("bmw", "A4s", 2020);
    Car car2 = new Car("mmv", "wes", 2021);
    Car car3 = new Car("emv", "Ew4s", 2022);
    Car car4 = new Car("jqm", "Qews", 2023);
    Car car5 = new Car("bov", "Jws", 2024);

    Student student1 = new Student("Chumky",76,"Bsc",66);
    Student student2 = new Student("Riya",75,"Msc",60);
    Student student3 = new Student("Anamika",74,"EEE",61);
    Student student4 = new Student("Moni",73,"Textile",63);
    Student student5 = new Student("Kothika",72,"BBA",62);


    Rectangle Newrectangle = new Rectangle();
    Newrectangle.setLength(5.8);
    Newrectangle.setWidth(6.9);

    IO.println("New Rectangle length is " + Newrectangle.getLength() );
    IO.println("New Rectangle Width is " + Newrectangle.getwidth());


    Car car6 = new Car();
    car6.setBrand("BMWB");
    car6.setModel("a#Ef7");
    car6.setYear(2005);

    IO.println("car6 brand is " + car6.getBrand());
    IO.println("car6 model is " + car6.getModel());
    IO.println("car6 year is " + car6.getYear());

    Circle Newcircle = new Circle();
    Newcircle.setRadius(7.9);
    IO.println("New circle radius is " + Newcircle.getRadius());

    Employee employee6 = new Employee();
    employee6.setName("pinky");
    employee6.setId(30);
    employee6.setSalary(450000);

    IO.println("Emplyee6 name is " + employee6.getName());
    IO.println("Employee6 id is " + employee6.getId());
    IO.println("Employee6 salary " + employee6.getSalary());

    Student student6 = new Student();
    student6.setName("Rai");
    student6.setRollNumber(45);
    student6.setProgram("Bsc in CSE");
    student6.setBatch(66);

    IO.println("Student6 name is " + student6.getName());
    IO.println("Student6 roll number is " + student6.getRollNumber());
    IO.println("Student6 program name is " + student6.getProgram());
    IO.println("Student6 batch is " + student6.getBatch());

}

