
void main()  {
    Scanner input = new Scanner(System.in);


    Map<String, String> userMap = new HashMap<>();
    try {
        RandomAccessFile raf = new RandomAccessFile("src/Userinformation.txt","r");
        String line;

        while ((line = raf.readLine()) != null) {
            String[] splitLine = line.split(",");
            String username = splitLine[0];
            String password = splitLine[1];
            userMap.put(username, password);
        }
    }catch (FileNotFoundException ex){
        IO.println("File not found");
        ex.printStackTrace();
    }
    catch (IOException e) {
        IO.println("Error");
        e.printStackTrace();
    }

    boolean loggedin = false;


    int attampt = 1;
    while (attampt <= 3) {
        IO.println("Enter your username: ");
        String inputUserName = input.next();
        IO.println("Enter your password: ");
        String inputPassword = input.next();
        String existingPassword = userMap.get(inputUserName);
        if (Objects.equals(existingPassword, inputPassword)) {
            loggedin = true;
            break;

        } else if (attampt < 3) {
            attampt++;
            IO.println("Your  information incorrect.Try Again.");

        } else {
            attampt++;
            IO.println("Your information incorrect.Try Later");
        }

    }
    if(!loggedin){
        return;
    }

    boolean exit = false;
    while (!exit) {
        IO.println("Enter 1 to add student.\n"
                + "Enter 2 to view student.\n"
                + "Enter 3 to assign course.\n"
                + "Enter 4 to view course by student id.\n"
                + "Enter 0 to exit.\n");

        int option = input.nextInt();

        switch (option) {
            case 1:
                addStudent();
                break;
            case 2:
                IO.println("Enter Student ID: ");
                int id = input.nextInt();
                viewStudent(id);
                break;
            case 3:
                assignCourse();
                break;
            case 4:
                IO.println("Enter Student ID: ");
                int studentId = input.nextInt();
                viewStudent(studentId);
                viewCourseByStudentId(studentId);
                break;
            case 0:
                exit = true;
                break;
            default:
                IO.println("Invalied information.");
                break;
        }

    }
}

public void writeToFile(String filepath,String line){
    try {
        RandomAccessFile raf = new RandomAccessFile(filepath,"rw");
        raf.seek(raf.length());
        raf.writeBytes(line + "\n");
    }catch (FileNotFoundException ex){
        IO.println("File not found");
        ex.printStackTrace();
    }

    catch (IOException e) {
        IO.println("Error");
        e.printStackTrace();
    }
}


public void addStudent(){
    int id;
    String name;
    String program;
    int batch;
    String password;
    double CGPA;

    IO.println("Provide student information; ");
    Scanner input = new Scanner(System.in);
    IO.println("Id: ");
    id = input.nextInt();
    IO.println("Name: ");
    name = input.next();
    IO.println("program: ");
    program = input.next();
    IO.println("Batch: ");
    batch = input.nextInt();
    IO.println("Password: ");
    password = input.next();
    IO.println("cgpa: ");
    CGPA = input.nextDouble();

    String line = id + "," + name + "," + program + "," + batch + "," + password + "," + CGPA;

    writeToFile("src/studentinformation.txt", line);

    IO.println("Student add successfully.");
}


public void viewStudent(int studentId){

    HashMap<Integer, Student> studentMap = new HashMap<>();

    try{
        RandomAccessFile raf = new RandomAccessFile("src/studentinformation.txt","r");
        String line;

        while ((line = raf.readLine()) != null) {
            String[] parts = line.split(",");

            int id = Integer.parseInt(parts[0]);
            String name = parts[1];
            String program = parts[2];
            int batch = Integer.parseInt(parts[3]);
            String password = parts[4];
            double CGPA = Double.parseDouble(parts[5]);

            studentMap.put(id, new Student(id, name, program, batch, password, CGPA));
        }
        raf.close();
    } catch (FileNotFoundException ex) {
       IO.println("File not found.");
       ex.printStackTrace();

    } catch (IOException e) {
        IO.println("Error reading to file");
        e.printStackTrace();
    }


    if (studentMap.containsKey(studentId)) {
        IO.println("Student Found:");
        Student student = studentMap.get(studentId);
        IO.println(student.show());
    } else {
        IO.println("No student found with this ID.");
    }
}

public void assignCourse(){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter Student Id : ");
    int id = input.nextInt();
    input.nextLine();
    System.out.print("Enter course code : ");
    String courseCode= input.nextLine();

    String line = id+","+courseCode;

    writeToFile("src/course.txt", line);

    IO.println("Course assign successfully");

}
private void viewCourseByStudentId(int id) {
    try{
        String courseList = "";
        RandomAccessFile raf = new RandomAccessFile("src/course.txt","r");
        String line;
        while ((line = raf.readLine()) != null){
            String[] courseInfo = line.split(",");
            if(courseInfo[0].equals(""+id)){
                courseList = courseList + courseInfo[1] + " ";
            }
        }
        IO.println("Courses: "+ courseList);
    } catch (FileNotFoundException ex) {
        IO.println("File not found.");
        ex.printStackTrace();
    } catch (IOException e) {
        IO.println("Error reading to file.");
        e.printStackTrace();
    }
}