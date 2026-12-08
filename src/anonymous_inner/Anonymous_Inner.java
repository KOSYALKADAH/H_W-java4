
package anonymous_inner;


public class Anonymous_Inner {

   
    public static void main(String[] args) {
        Executor ex1 = new Executor();
        
        ex1.excuteOpration(10 ,8 , new MathOpration(){
        @Override 
            public int oprate(int a, int b){
                return a+b;
        
        
            }
        });
        
        
        ex1.excuteOpration(10 ,20 , new MathOpration(){
        @Override 
            public int oprate(int a, int b){
                return a*b;
                
            }
        });
    }
    
}
