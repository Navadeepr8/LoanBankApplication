
import java.util.*;
//child class or sub class or derived class
public class PersonalLoan extends Loan {

    static Scanner sc=new Scanner(System.in);

    void getPersonalLoanInfo(){
        System.out.println("submitted all the documents successfully");
    }
    
    @Override 
    double getROI(){
        return 10.5;

    }


    public static void main(String[] args) {
        System.out.println("welcome to Navadeep Loan Banking");
// Scenario 1 : By using Child object & child reference ,we can call both
//Parent class functionalites as well as child class functionalities
        PersonalLoan pl=new PersonalLoan();

// scenario 2 : By using Parent object & parent reference, what we call...?
// Ans : We can call only parent loan class functionalities but not child class functionalities
        Loan l1 =new Loan();

// scenario 3 : Can we store child object into parent reference..?
// ans : Yes !! which will consider as Up-Casting.
// If yes ..? Which methods we can call by using Child object with Parent reference,
// Only parent or Only child or Both..?
// ans : Only parent functionalities

        Loan l2=new PersonalLoan();
        System.out.println("*************"+l2.getROI());



// Scenario 4 : Can we store Parent object into child reference..?
// If yes ..? Which methods we can call,only parent or only child or Both..?
//PersonalLoan p2 = new Loan();

        int cibil=pl.getCibilScore();
        double salary=pl.getCustomerSalary();
        int age=pl.getCustomerAge();

        if(cibil >760 && salary >1000000.00 && age>25 && pl.isValidAadhaar() && pl.isValidPAN() && pl.isValidPhone()){
            System.out.println("Congratulations !! Your Loan got approved");
            System.out.println("Your Personal loan ROI is : "+pl.getROI());
            System.out.println("As entered Conifirming Your Details are : ");
            System.out.println(pl.getCustomerAddressDetails());
            pl.getPersonalLoanInfo();
        }
        else{
            System.out.println("Sorry !! Your Loan got rejected");
        }
        
    }
    
}
