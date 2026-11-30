import java.io.FileOutputStream;
import java.io.IOException;

public class AppendExample {
   public static void main(String[] args) {
            try{
            FileOutputStream fos = new FileOutputStream("demo.txt",true);
            String message = "\n Hello mansur, This is FileOutputstream";

            fos.write(message.getBytes());
            fos.close();


            /*why is close is important
            1.data my not fully written. 
            2.resoyurce leak can happpen
            3. file corruptionn can happen
            4.file may stay locked for some system
             */

            System.out.println("Data written successfully");
        }catch (IOException e){
            System.out.println("Exception handled: " + e.getMessage());
        }
   } 
}
