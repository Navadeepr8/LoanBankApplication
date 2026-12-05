
import java.util.*;
//Parent or Super or Base
public class Loan {

     static Scanner sc=new Scanner(System.in);
     public String getCustomerAddressDetails(){
        String address=null;

        System.out.println("Enter your flat number : ");
        String fno=sc.next();

        System.out.println("Enter your plot number : ");
        String plot=sc.next();

        System.out.println("Enter your street name : ");
        String street=sc.next();

        System.out.println("Enter your city name : ");
        String city=sc.next();

        System.out.println("Enter your PINCODE : ");
        Long pin=sc.nextLong();

        address="Flat No : "+fno
                +"  , plot :"+plot
                +"  , Street : "+street
                +"  , City : "+city
                +"  , PIN : "+pin;


        return address;
    }

    public boolean isValidPAN(){
        System.out.println("Enter PAN number : ");
        String pan =sc.next();
        return pan.matches("[A-z]{5}[0-9]{4}[A-Z]");
    }
    public boolean isValidPhone(){
        System.out.println("Enter your phone number : ");
        String phone=sc.next();
        return phone.matches("[6-9]\\d{9}");
    }
    public boolean isValidAadhaar(){
        System.out.println("Enter 12 digit Aadhaar number : ");
        String aadhaar=sc.next();

        return aadhaar.matches("\\d{12}");
    }
    
    double getROI(){
        return 10.5;

    }

    int getCibilScore(){
        System.out.println("Enter your cibil score:");
        int cibil=sc.nextInt();
        return cibil;
    }

    int getCustomerAge(){
        System.out.println("Customer age :");
        int age=sc.nextInt();
        return age;
    }
    double getCustomerSalary(){
        System.out.println("Enter your salary :");
        double salary=sc.nextDouble();
        return salary;
    }
    void getPersonalLoanInfo(){
        System.out.println("Submitted all the documents Succesfully !!");


    }
}
