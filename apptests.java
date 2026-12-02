public class apptests {
    public static void main(String[] args){
        int a = 30;
        int b = 40;
        int sum = a+b;

        System.out.println("testing Java Application");
        System.out.println("Value of a is:"+a);
        System.out.println("Value of b is:"+b);
        System.out.println("The calculated Sum is:"+sum);

        if(sum == 30){
            System.out.println("test Passed");
        }
        else{
            throw new RuntimeException("test Failed");
        }
    }
    
}
