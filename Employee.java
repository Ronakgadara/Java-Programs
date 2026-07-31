import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;
import java.nio.file.Path;

class EmployeeDetails{
    public int empId = 0;
    private String empName;
    private String empSalary;
    private String empDepartment;
    private String empAddress;

    public int getEmpId() {
        return empId;
    }
    public void setEmpId(int empId) {
        this.empId = empId;
    }
    public String getEmpName() {
        return empName;
    }
    public void setEmpName(String empName) {
        this.empName = empName;
    }
    public String getEmpSalary() {
        return empSalary;
    }
    public void setEmpSalary(String empSalary) {
        this.empSalary = empSalary;
    }
    public String getEmpDepartment() {
        return empDepartment;
    }
    public void setEmpDepartment(String empDepartment) {
        this.empDepartment = empDepartment;
    }
    public String getEmpAddress() {
        return empAddress;
    }
    public void setEmpAddress(String empAddress) {
        this.empAddress = empAddress;
    }
}

class ManageEmployee {
    private final Scanner sc = new Scanner(System.in);
    private final String path = "Employee.txt";

    private int getNextId() throws IOException {
        File file = new File(path);
        if (!file.exists() || file.length() == 0) return 1;
        List<String> lines = Files.readAllLines(Path.of(path));
        for (int i = lines.size() - 1; i >= 0; i--) {

        String line = lines.get(i).trim();

        if (!line.isEmpty()) {
            String[] data = line.split(",");
            return Integer.parseInt(data[0]) + 1;
        }
    }

    return 1;
    }

    public void newEmployee() {
        try(FileWriter fw = new FileWriter(path,true)){
            int id = getNextId();
            System.out.println("Employee ID: "+id);

            System.out.print("Enter Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Salary: ");
            String salary=sc.nextLine();

            System.out.print("Enter Department: ");
            String dept=sc.nextLine();

            System.out.print("Enter Address: ");
            String addr=sc.nextLine();

            fw.write(id+","+name+","+salary+","+dept+","+addr+System.lineSeparator());
            System.out.println("Employee added.");
        }catch(Exception e){e.printStackTrace();}
    }

    public void viewEmployees(){
        try{
            File file=new File(path);
            if(!file.exists()||file.length()==0){
                System.out.println("No employee records.");
                return;
            }
            for(String line: Files.readAllLines(Path.of(path))){
                String[] d=line.split(",");
                System.out.println("ID: "+d[0]);
                System.out.println("Name: "+d[1]);
                System.out.println("Salary: "+d[2]);
                System.out.println("Department: "+d[3]);
                System.out.println("Address: "+d[4]);
                System.out.println("----------------------");
            }
        }catch(Exception e){e.printStackTrace();}
    }

    public void updateEmployee(){
        try{
            System.out.print("Enter Employee ID: ");
            int id=Integer.parseInt(sc.nextLine());
            List<String> lines=Files.readAllLines(Path.of(path));
            boolean found=false;

            for(int i=0;i<lines.size();i++){
                String[] d=lines.get(i).split(",");
                if(Integer.parseInt(d[0])==id){
                    found=true;
                    System.out.println("1.Update Name 2.Update Salary 3.Update Department 4.Update Address");
                    System.out.print("Enter your choice: ");
                    int ch=Integer.parseInt(sc.nextLine());
                    switch(ch){
                        case 1:
                            System.out.print("New Name: ");
                            d[1]=sc.nextLine(); break;
                        case 2:
                            System.out.print("New Salary: ");
                            d[2]=sc.nextLine(); break;
                        case 3:
                            System.out.print("New Department: ");
                            d[3]=sc.nextLine(); break;
                        case 4:
                            System.out.print("New Address: ");
                            d[4]=sc.nextLine(); break;
                        default:
                            System.out.println("Invalid choice");
                            return;
                    }
                    lines.set(i,String.join(",",d));
                    break;
                }
            }

            if(found){
                Files.write(Path.of(path),lines);
                System.out.println("Employee updated.");
            }else{
                System.out.println("Employee ID not found.");
            }

        }catch(Exception e){e.printStackTrace();}
    }

    public void viewEmployee(){
        try {
            System.out.print("Enter Employee ID: ");
            int id=Integer.parseInt(sc.nextLine());
            List<String> lines=Files.readAllLines(Path.of(path));
            boolean found = false;

            for(int i=0;i<lines.size();i++){
                String[] d=lines.get(i).split(",");
                if(Integer.parseInt(d[0])==id){
                    found=true;
                    System.out.println("ID: "+d[0]);
                    System.out.println("Name: "+d[1]);
                    System.out.println("Salary: "+d[2]);
                    System.out.println("Department: "+d[3]);
                    System.out.println("Address: "+d[4]);
                    break;
                }
            }    
            if (found) {
                System.out.println("----------------------");
            }else{
                System.out.println("Employee ID not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(){
        try {
            System.out.print("Enter Employee ID: ");
            int id=Integer.parseInt(sc.nextLine());
            List<String> lines=Files.readAllLines(Path.of(path));
            boolean found = false;

            for(int i=0;i<lines.size();i++){
                String[] d=lines.get(i).split(",");
                if(Integer.parseInt(d[0])==id){
                    found=true;
                    lines.remove(i);
                    break;
                }
            }    

            if(found){
                Files.write(Path.of(path),lines);
                System.out.println("Employee deleted.");
            }else{
                System.out.println("Employee ID not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class Employee{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ManageEmployee me=new ManageEmployee();

        while(true){
            System.out.println("\n1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View all Employees");
            System.out.println("5. View specific Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice=Integer.parseInt(sc.nextLine());

            switch(choice){
                case 1 -> me.newEmployee();
                case 2 -> me.updateEmployee();
                case 3 -> me.deleteEmployee();
                case 4 -> me.viewEmployees();
                case 5 -> me.viewEmployee();
                case 6 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}