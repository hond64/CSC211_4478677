import java.io.File;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        try {
            Scanner file =new File("encrypted_thursday.txt");
            char [] arr=file.nextLine();
            file.canRead();
            char[] arr=file.list("encrypted_thursday.txt");
            for(char charac:arr){
                if(charac==char){
                    int shift=3;
                }
            }
        }catch(IOException e) {
        System.out.println("error!File not found");
            e.getStackTrace();
        }
        File newFile= new File("decrypted_message.txt");
    }

}