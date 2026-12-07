public class EmployeeAccount{
    int employeeId;
    String username;
    private String password;
    String accessLevel;
    public EmployeeAccount(int employeeId,String username,String password,String accessLevel){
        this.employeeId=employeeId;
        this.username=username;
        this.password=password;
        this.accessLevel=accessLevel;
    }
    public void updatePassword(String oldPassword,String newPassword){
        if(password.equals(oldPassword)){
            password=newPassword;
            System.out.println("Password Updated Successfully");
        }
        else{
            System.out.println("Incorrect Old Password");
        }
    }
    public void display(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Username: "+username);
        System.out.println("Access Level: "+accessLevel);
    }
    public static void main(String[] args){
        EmployeeAccount e1=new EmployeeAccount(101,"Komala","12345","Admin");
        e1.display();
        e1.updatePassword("12345","67890");
        e1.display();
    }
}