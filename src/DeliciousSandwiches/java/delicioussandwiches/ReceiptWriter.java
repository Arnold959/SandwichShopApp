package delicioussandwiches;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public Path saveReceipt(Order order) throws IOException {
        //Create the receipts folder if it  does not exist
        Path folder = Paths.get("Receipts");
        Files.createDirectories(folder);
        //Get the current date and time
        LocalDateTime now = LocalDateTime.now();
        //Format the receipt filename
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Path file = folder.resolve(now.format(format)+".txt");
        //Save the order details without overwriting a receipt
        Files.writeString(file,"Date: "+
                now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))+"\n"
                +order.getOrderDetails(),StandardOpenOption.CREATE_NEW);
        return file;
    }
}
