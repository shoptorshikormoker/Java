/*HashSet:

        *. Create a Java program that defines a HashSet of strings.
        *. Add at least 5 unique country names to the HashSet (e.g., "USA," "Canada," "France," "Japan," "Australia").
        *. Print the country names using enhanced for loop.
*/
void main() {


   Set<String> CountrySet = new HashSet<>();
   CountrySet.add("USA");
   CountrySet.add("Canada");
   CountrySet.add("France");
   CountrySet.add("Japan");
   CountrySet.add("Australia");
        for(String country: CountrySet){
            IO.println("Countrt name: "+ country);
        }
}
