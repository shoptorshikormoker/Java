
void main() throws IOException {
    Scanner input = new Scanner(System.in);
    IO.println("Enter your username: ");
    String inputusername = input.next();
    IO.println("Enter your password: ");
    String inputpassword = input.next();

    FileReader reader = new FileReader("src/password.txt");
    BufferedReader bufferedReader = new BufferedReader(reader);
    String line;
    ArrayList<Userinformation> userList = new ArrayList<>();
    while ((line = bufferedReader.readLine())!= null){
        String [] splitLine = line.split(",");
        String username = splitLine[0];
        String password = splitLine[1];
        Userinformation user = new Userinformation(username,password);
        userList.add(user);
    }
    bufferedReader.close();
    reader.close();
}
