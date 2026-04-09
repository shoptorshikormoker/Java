import java.util.ArrayList;

public class ArrayTest {
    ArrayList<Integer> arrayList = new ArrayList<>();

     ArrayTest() {
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(6);
        arrayList.add(7);
        arrayList.add(8);
        arrayList.add(9);
        arrayList.add(10);

    }

    Integer sum() {
        Integer sum = 0;
        for (Integer value : arrayList) {
            sum += value;
        }
        return sum;
    }

  Integer maximum(){
        Integer max = 0;
        for (Integer value : arrayList){
            if(max < value ){
                max = value;
            }
        }
        return max;
    }

   Integer minimun(){
        Integer min = 0;
        for (Integer value : arrayList){
            if(min > value){
                min = value;
            }
        }
        return min;

    }

    Double average(){
        double avg = sum()/arrayList.size();
        return avg;
    }
}

