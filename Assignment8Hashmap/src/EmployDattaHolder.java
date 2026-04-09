import java.util.HashMap;

public class EmployDattaHolder {
    HashMap<Integer,Double> employeeData = new HashMap<>();

    public void addemploydata(){
        employeeData.put(1,500000.0);
        employeeData.put(2,600000.0);
        employeeData.put(3,70000.0);
        employeeData.put(4,450000.0);
        employeeData.put(5,300000.0);
    }

    public void printEmploydata(){
        IO.println("EmployData: ");
        for(int id: employeeData.keySet()){
            IO.println("Employ Id: "+ id + " Employ Salary: "+employeeData.get(id));
        }
    }

    public double findAverage(){
        double sum =0;
        for (double salary: employeeData.values()){
            sum+= salary;

        }
        return  sum/employeeData.size();
    }
}
