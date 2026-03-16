package testbankaccount;

public class TestBankAccount {
    public static void main(String[] args) {
        
        //إنشاء حساب 
        BankAccount acc1 = new BankAccount("Mahmoud Fahd",1003,5000);
        
        // طباعةالبيانات الاولية
        acc1.printData();        
        System.out.println("----------------------------------");
        
        //اختبار عملية السحب
        acc1.withdrawal(1543);        
        System.out.println("----------------------------------");
        
        //اختبار عملية الايداع
        acc1.deposit(300);
        System.out.println("----------------------------------");
        
        //دالة اسم صاحب الحساب
        System.out.println("Name Owner: "+acc1.getName());
        System.out.println("----------------------------------");
        
        //دالة رقم الحساب
        System.out.println("Account Number: "+acc1.getAccountNo());
        System.out.println("----------------------------------");
        
        //دالة رصيد الحساب
        System.out.println("The Balance: "+acc1.getBalance());
        System.out.println("----------------------------------");
        
        //دالة بيانات الحساب
        acc1.printData();
        System.out.println("----------------------------------");
        
        acc1.withdrawal(10000);
        System.out.println("----------------------------------");
        
        acc1.deposit(-300);
        System.out.println("----------------------------------");
    }
    
}
