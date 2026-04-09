
void main() {
    Scanner input = new Scanner(System.in);
    IO.println("Enter 3 country: ");
    String country1 = input.next();
    String country2 = input.next();
    String country3 = input.next();

    List<String> countryList = new ArrayList<>();
    countryList.add(country1);
    countryList.add(country2);
    countryList.add(country3);

    for(String country : countryList){
        IO.println(country);
    }


    String input1 = input.next();
    String input2 = input.next();
    String input3 = input.next();

    Set<String> fruitSet = new HashSet<>();
    fruitSet.add(input1);
    fruitSet.add(input2);
    fruitSet.add(input3);
    for(String  fruit: fruitSet){
        IO.println(fruit);
    }

    Map<String, Double> nameCgpaMap =  new HashMap<>();
    String name = input.next();
    Double cgpa = input.nextDouble();
    nameCgpaMap.put(name, cgpa);

    IO.println(nameCgpaMap.get(name));
}
