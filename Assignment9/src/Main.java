/*1. Write a console program to manage student information by writing and reading data to/from a file. Each line in the file presents a student record containing their ID, name, password, program, batch, and CGPA.

2. Create functionality to handle advised courses information for students by writing and reading data to/from a file. Each record in the file should contain a student ID paired with the corresponding course code.

3. Add functionality to search by student ID to retrieve the corresponding advised course information from the stored file records.

 */
void main() {
    int id;
    String name;
    String password;
    String program;
    int batch;
    double cgpa;

    Scanner input = new Scanner(System.in);
    IO.println("Enter your id: ");
    id = input.nextInt();
    IO.println("Enter your name: ");
    name = input.next();
    IO.println("Enter your password: ");
    password = input.next();
    IO.println("Enter your program: ");
    program = input.next();
    IO.println("Enter your batch: ");
    batch = input.nextInt();
    IO.println("Enter your cgpa: ");
    cgpa = input.nextDouble();
    String line = id + "," + name + "," + password + "," + program + "," + batch + "," + cgpa;

    writeToFile("student.txt", line);
    readFromFile("student.txt");

    int inputid;
    String courseCode;
    IO.println("Enter your id: ");
    inputid = input.nextInt();
    IO.println("Enter yor couse code: ");
    courseCode = input.next();
    line = inputid + "," + courseCode;
    writeToFile("student-course.txt",line);
   readFromFile("student-course.txt");

    IO.println("Enter your student id: ");
   int studentid = input.nextInt();
    searchCourse(studentid);





}

void writeToFile(String filepath, String line) {
    try {
        RandomAccessFile ref = new RandomAccessFile(filepath, "rw");
        ref.seek(ref.length());
        ref.writeBytes(line + "\n");
    } catch (FileNotFoundException ex) {
        IO.println("File not found");
        ex.printStackTrace();

    } catch (IOException e) {
        IO.println("Error ");
        e.printStackTrace();
    }
}

void readFromFile(String filePath) {
    try {
        RandomAccessFile ref = new RandomAccessFile(filePath, "r");
        String line;
        while ((line = ref.readLine()) != null) {
            IO.println(line);
        }
    } catch (FileNotFoundException ex) {
        IO.println("File not found.");
        ex.printStackTrace();
    } catch (IOException e) {
        IO.println("Error reading to file");
        e.printStackTrace();
    }


}
void searchCourse(Integer id){
    try{
        RandomAccessFile raf = new RandomAccessFile("student-course.txt","r");
        String line;
        while ((line = raf.readLine()) != null){
            String[] courseInfo = line.split(",");
            if(courseInfo[0].equals(id.toString())){
                IO.println(courseInfo[1]);
            }
        }
    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}

