public class exception3 {
    public static void main(String[] args) {
        int salary = 15000;
        int bonus =0;
        try {
            System.out.println("basic employees salary");
            try {
                int totalsalary = salary/bonus;
                System.out.println("Totalsalary :" +totalsalary );
                
            } catch (ArithmeticException e) {
                System.out.println("error in operation");
            }
            System.out.println("Employee Details");
            int [] employeeID = {101,102,103}; 
            System.out.println(employeeID[5]);  
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("error: employeeId");
        }
        System.out.println("salary completed");
    }
    
}