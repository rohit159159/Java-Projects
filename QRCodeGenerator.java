// https://repo1.maven.org/maven2/com/google/zxing/core/3.5.2/core-3.5.2.jar
// https://repo1.maven.org/maven2/com/google/zxing/javase/3.5.2/javase-3.5.2.jar
import com.google.zxing.BarcodeFormat;                    //BarcodeFormat → tells Java we are creating QR code
import com.google.zxing.MultiFormatWriter;                //MultiFormatWriter → converts text into QR structure
import com.google.zxing.client.j2se.MatrixToImageWriter;  //MatrixToImageWriter → converts QR into image
import com.google.zxing.common.BitMatrix;                 //BitMatrix → stores QR code design

import java.nio.file.Path;                                //Path & Paths → store file location
import java.nio.file.Paths;
import java.sql.SQLOutput;
import java.util.Scanner;                                 //Scanner → takes user input

public class QRCodeGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your URL: ");
        String url=sc.nextLine();

        String filePath=":/Users/rohit/OneDrive/qrcode02.png";

        //try and catch .  tryy and catch is designed to handle errors safely
        try {
            int width = 300;
            int height = 300;

            BitMatrix matrix = new MultiFormatWriter()
                    .encode(url, BarcodeFormat.QR_CODE, width, height);
            Path path = Paths.get(filePath);
            MatrixToImageWriter.writeToPath(matrix, "PNG", path);
            System.out.println(" QR Code was generated successfully! ");
        }catch(Exception e){
            System.out.println("Error generating QR Code");
            e.printStackTrace();
        }
    }
}



