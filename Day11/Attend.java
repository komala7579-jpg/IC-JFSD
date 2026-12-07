abstract class Attendance{
    abstract void calculateWorkingHours();
    void displayAttendance(){
        System.out.println("Employee Attendance Report");
    }
}
class OfficeAttendance extends Attendance{
    int loginTime=9,logoutTime=18;
    void calculateWorkingHours(){
        int hours=logoutTime-loginTime;
        System.out.println("Office Working Hours: "+hours);
    }
}
class RemoteAttendance extends Attendance{
    int startTime=10,endTime=17;
    void calculateWorkingHours(){
        int hours=endTime-startTime;
        System.out.println("Remote Working Hours: "+hours);
    }
}
public class Attend{
    public static void main(String[] args){
        Attendance a;
        a=new OfficeAttendance();
        a.displayAttendance();
        a.calculateWorkingHours();
        a=new RemoteAttendance();
        a.displayAttendance();
        a.calculateWorkingHours();
    }
}