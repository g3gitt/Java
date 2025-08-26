public class cmp {
       public static void main(String args[]){
        String a="a";
        String b="a";

        String f1= new String("a");
        String f2= new String("a");
        if(a==b)//checs address
        {
            System.out.println("a and b are same");
        } else {
            System.out.println("a and b are different");
        }

         if(f1==f2)//checs address
        {
            System.out.println("a and b are same");
        } else {
            System.out.println("a and b are different");
        }
       

       //correct method to compare :
       if(a.equals(b)) {
            System.out.println("a and b are same");
        } else {
            System.out.println("a and b are different");
        }

        if(f1.equals(f2)) {
            System.out.println("f1 and f2 are same");
        } else {
            System.out.println("f1 and f2 are different");
        }

        
    }
    
}
