import java.util.ArrayList;
import java.util.List;

abstract class Empolyee{
    private String name ;
   private int id ;

   public Empolyee(String name , int id){
       this.name = name ;
       this.id = id ;
   }

   public String getName(){
       return name ;
   }

   public int getId(){
       return id ;
   }

   public abstract double calculateSalary();

   @Override
   public String toString(){
       return "Employee[name = " + name + " , id = " +  id + " , salary = " + calculateSalary() + "]";
   }

}

class FullTimeEmployee extends Empolyee{

    private double monthlySalary ;

    public FullTimeEmployee(int id , String name , double monthlySalary){
        super(name , id);
        this.monthlySalary = monthlySalary ;
    }

    @Override
    public double calculateSalary(){
        return monthlySalary ;
    }

}

class PartTimeEmployee extends Empolyee{
         private int hoursWork ;
         private double hourlyRate ;

        public PartTimeEmployee(int id , String name , int hoursWork , double hourlyRate){
             super(name , id);
             this.hourlyRate=hourlyRate ;
             this.hoursWork=hoursWork ;
         }

         @Override
        public double calculateSalary(){
            return  hourlyRate * hoursWork ;

         }
}

class PayRollSystem{
    private List<Empolyee> empolyeeList ;

    public PayRollSystem(){
        empolyeeList = new ArrayList<>();
    }

    public void addEmpolyee(Empolyee empolyee){
        empolyeeList.add(empolyee);
    }

    public void removeEmpolyee(int id){
        Empolyee empolyeeToRemove = null ;
        for (Empolyee empolyee : empolyeeList){
            if(empolyee.getId() == id){
                 empolyeeToRemove = empolyee ;
                 break;
            }
        }
        if(empolyeeToRemove != null){
            empolyeeList.remove(empolyeeToRemove);
        }
    }

    public void displayEmployee(){
        for(Empolyee empolyee : empolyeeList){
            System.out.println(empolyee);
        }
    }

}


public class Main {

    public static void main(String[] args){

    PayRollSystem payRollSystem = new PayRollSystem();

    PartTimeEmployee partTimeEmployee1 = new PartTimeEmployee(1,"sunny",2,300);
    FullTimeEmployee fullTimeEmployee1 = new FullTimeEmployee(2,"vikas",9000);

    payRollSystem.addEmpolyee(partTimeEmployee1);
    payRollSystem.addEmpolyee(fullTimeEmployee1);


    payRollSystem.displayEmployee();

    payRollSystem.removeEmpolyee(1);

        System.out.println("After remove sunny");
    payRollSystem.displayEmployee();

        payRollSystem.removeEmpolyee(2);

        System.out.println("After remove vikas");
        payRollSystem.displayEmployee();
        System.out.println("null");

    }

}
