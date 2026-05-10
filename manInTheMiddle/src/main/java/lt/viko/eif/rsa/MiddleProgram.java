package lt.viko.eif.rsa;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class MiddleProgram {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("2 programa - pakeitimo tarpininke");
        System.out.println("Laukiama duomenu is 1 programos per localhost:5000");

        ServerSocket serverSocket = new ServerSocket(5000);
        Socket senderSocket = serverSocket.accept();
        BufferedReader reader = new BufferedReader(new InputStreamReader(senderSocket.getInputStream()));
        String json = reader.readLine();
        senderSocket.close();
        serverSocket.close();

        SignedMessage data = JsonUtil.fromJson(json);

        System.out.println("Gautas pranesimas: " + data.getMessage());
        System.out.println("Gautas parasas: " + data.getSignature());
        System.out.println("Viesasis raktas: e=" + data.getE() + ", n=" + data.getN());
        System.out.print("Iveskite nauja parasa arba spauskite Enter, jei nekeiciate: ");
        String changedSignature = scanner.nextLine();

        if (!changedSignature.isBlank()) {
            data.setSignature(Long.parseLong(changedSignature));
            System.out.println("Parasas pakeistas i: " + data.getSignature());
        } else {
            System.out.println("Parasas nepakeistas.");
        }

        String newJson = JsonUtil.toJson(data);

        System.out.println("Persiunciama 3 programai per localhost:6000");
        Socket receiverSocket = new Socket("localhost", 6000);
        PrintWriter writer = new PrintWriter(receiverSocket.getOutputStream(), true);
        writer.println(newJson);
        receiverSocket.close();

        System.out.println("Persiusta JSON formatu:");
        System.out.println(newJson);
    }
}
