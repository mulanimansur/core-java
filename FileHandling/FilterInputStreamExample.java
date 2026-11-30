import java.io.FileInputStream;
import java.io.IOException;

public class FilterInputStreamExample{
    public static void main(String[] args) {
        try{
            FileInputStream file = new FileInputStream("demo.txt");

            int data;
            while((data = file.read()) != -1){
                System.out.print((char)data);
            }
            file.close();

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}