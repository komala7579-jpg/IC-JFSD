class Course{
    int courseId;
    String courseName;
    double courseFee;
    Course(int courseId,String courseName,double courseFee){
        this.courseId=courseId;
        this.courseName=courseName;
        this.courseFee=courseFee;
    }
}
class OnlineCourse extends Course{
    String platformName;
    int duration;
    OnlineCourse(int courseId,String courseName,double courseFee,String platformName,int duration){
        super(courseId,courseName,courseFee);
        this.platformName=platformName;
        this.duration=duration;
    }
    void calculateFees(){
        double finalFee=courseFee+(courseFee*0.10);
        System.out.println("Final Fee: "+finalFee);
    }
    void display(){
        System.out.println("Course ID: "+courseId);
        System.out.println("Course Name: "+courseName);
        System.out.println("Course Fee: "+courseFee);
        System.out.println("Platform Name: "+platformName);
        System.out.println("Duration: "+duration+" Months");
        calculateFees();
    }
}
class OfflineCourse extends Course{
    String classroomLocation;
    String batchTiming;
    OfflineCourse(int courseId,String courseName,double courseFee,String classroomLocation,String batchTiming){
        super(courseId,courseName,courseFee);
        this.classroomLocation=classroomLocation;
        this.batchTiming=batchTiming;
    }
    void calculateFees(){
        double finalFee=courseFee+(courseFee*0.20);
        System.out.println("Final Fee: "+finalFee);
    }
    void display(){
        System.out.println("Course ID: "+courseId);
        System.out.println("Course Name: "+courseName);
        System.out.println("Course Fee: "+courseFee);
        System.out.println("Classroom Location: "+classroomLocation);
        System.out.println("Batch Timing: "+batchTiming);
        calculateFees();
    }
}
public class Cour{
    public static void main(String[] args){
        OnlineCourse o1=new OnlineCourse(101,"Java",5000,"Udemy",3);
        OfflineCourse f1=new OfflineCourse(102,"Python",6000,"Chittoor","10 AM");
        System.out.println("Online Course Details");
        o1.display();
        System.out.println("Offline Course Details");
        f1.display();
    }
}