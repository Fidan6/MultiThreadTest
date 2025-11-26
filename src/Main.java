//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder();
        StringBuffer sb1=new StringBuffer();

        Thread t1=new Thread(() ->{
            for(int i=0;i<1000;i++){
                sb.append("A");
                sb.append("A");
            }
        });
        Thread t2=new Thread(() ->{
            for(int i=0;i<1000;i++){
                sb.append("B");
                sb.append("B");
            }
        });
        t1.start();
        t2.start();

       // t2.join();
       // t2.join();

        System.out.println("StringBuilderuzunlugu" + sb.length());
        System.out.println("StringBuilder ilk 50 simvol" +sb.substring(0,Math.min(50,sb.length())));
        System.out.println("StringBuffer ilk 50 simvol" +sb1.substring(0,Math.min(50,sb1.length())));
        System.out.println("StringBufferuzunlugu" + sb1.length());
    }
}