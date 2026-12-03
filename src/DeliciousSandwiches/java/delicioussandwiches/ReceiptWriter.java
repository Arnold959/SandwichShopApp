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
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmm1ss");
        //Create the receipt filename.
        String fileName = now.format(formatter)+".txt";
        //Set the location of the receipt
        Path file = folder.resolve(fileName);
        //Save the order details without overwriting a receipt
        Files.writeString(file,order.getOrderDetails(),StandardOpenOption.CREATE_NEW);
        return file;
    }
}
