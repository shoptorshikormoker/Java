import java.util.ArrayList;
import java.util.List;

public class Main {
    static List<Dress> dresses = new ArrayList<>();
    public static void main(String[] args) {



        dresses.add(new Dress("Nike Hoodie", "Hoodie", "M", 1200, 10));
        dresses.add(new Dress("Nike Hoodie", "Hoodie", "L", 1300, 5));
        dresses.add(new Dress("Nike Hoodie", "Hoodie", "S", 1100, 0));

        dresses.add(new Dress("Adidas Hoodie", "Hoodie", "M", 1500, 7));
        dresses.add(new Dress("Puma Hoodie", "Hoodie", "L", 1400, 3));
        dresses.add(new Dress("Puma Hoodie", "Hoodie", "M", 1450, 6));

        dresses.add(new Dress("Adidas T-Shirt", "T-Shirt", "M", 700, 12));
        dresses.add(new Dress("Adidas T-Shirt", "T-Shirt", "L", 750, 8));
        dresses.add(new Dress("Nike T-Shirt", "T-Shirt", "M", 800, 15));
        dresses.add(new Dress("Nike T-Shirt", "T-Shirt", "S", 780, 0));

        dresses.add(new Dress("Zara Shirt", "Shirt", "M", 1000, 4));
        dresses.add(new Dress("Zara Shirt", "Shirt", "L", 1050, 6));
        dresses.add(new Dress("H&M Shirt", "Shirt", "M", 950, 9));
        dresses.add(new Dress("H&M Shirt", "Shirt", "S", 900, 2));

        dresses.add(new Dress("Levis Jeans", "Jeans", "32", 1800, 5));
        dresses.add(new Dress("Levis Jeans", "Jeans", "34", 1850, 0));
        dresses.add(new Dress("Denim Jeans", "Jeans", "30", 1600, 7));
        dresses.add(new Dress("Denim Jeans", "Jeans", "32", 1650, 3));

        dresses.add(new Dress("Winter Jacket", "Jacket", "L", 2500, 4));
        dresses.add(new Dress("Winter Jacket", "Jacket", "M", 2400, 2));

        String name =  "Puma Hoodie";

//        for (int i = 0; i < dresses.size(); i++) {
//            //IO.println(dresses.get(i));
//            //IO.println(dresses.get(i).getName());
//             Dress dress =  dresses.get(i);
//                if (dress.getName().equals(name)) {
//                    IO.println("Name: " + dress.getName()
//                            + ", Size: " + dress.getSize());
//                }
//        }

        List<Dress> filteredList = filterByName("Puma Hoodie");
        System.out.println(filteredList);

    }

    static List<Dress> filterByName(String name) {
        List<Dress> newList = new ArrayList<>();


       /* for (int i = 0; i < dresses.size(); i++) {
            Dress dress = dresses.get(i);
            if (dress.getName().equals(name)) {
                newList.add(dress);
            }

        }*/

        for (Dress dress : dresses) {
            if (dress.getName().equals(name)) {
                newList.add(dress);
            }
        }
        dresses.forEach(dress -> {
            if (dress.getName().equals(name)) {
                newList.add(dress);
            }
        });

        dresses.forEach((dress)->{

        });

        return newList;

    }



//    static void main() {
//        int[] num = new int[]{1, 3, 4, 1, 6, 4, 2, 1, 6, 4, 1, 2, 4, 3};
//        int count = 0;
//        for (int i = 0; i < num.length; i++) {
//            if (num[i] == 1) {
//                count++;
//            }
//
//        }
//        IO.println(count);
//    }
}