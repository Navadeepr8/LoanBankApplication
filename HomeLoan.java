

public class HomeLoan extends Loan{

    void getHomeLoanDocInfo(){
        System.out.println("All docs submitted succesfully");
    }
    public static void main(String[] args) {
        System.out.println("welcome to Homeloan Loan Banking");

        HomeLoan hl=new HomeLoan();

        int cibil=hl.getCibilScore();
        double salary=hl.getCustomerSalary();
        int age=hl.getCustomerAge();

        if(cibil >760 && salary >1000000.00 && age>25 && hl.isValidAadhaar() && hl.isValidPAN() && hl.isValidPhone()){
            System.out.println("Congratulations !! Your Home Loan got approved");
            System.out.println("Your Home loan ROI is : "+hl.getROI());
            System.out.println("As entered Conifirming Your Details are : ");
            System.out.println(hl.getCustomerAddressDetails());
            hl.getHomeLoanDocInfo();
        }
        else{
            System.out.println("Sorry !! Your  HomeLoan got rejected");
        }
        
    }
    


}
