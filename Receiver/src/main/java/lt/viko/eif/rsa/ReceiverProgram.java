package lt.viko.eif.rsa;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ReceiverProgram {
    public static void main(String[] args) throws Exception {
        RsaSignatureService rsaService = new RsaSignatureService();

        System.out.println("3 programa - gavimas ir tikrinimas");
        System.out.println("Laukiama duomenu is 2 programos per localhost:6000");

        ServerSocket serverSocket = new ServerSocket(6000);
        Socket socket = serverSocket.accept();
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String json = reader.readLine();
        socket.close();
        serverSocket.close();

        SignedMessage data = JsonUtil.fromJson(json);
        long expectedHash = HashUtil.hashToNumber(data.getMessage(), data.getN());
        boolean valid = rsaService.verify(data.getMessage(), data.getSignature(), data.getE(), data.getN());

        System.out.println("Gautas JSON:");
        System.out.println(json);
        System.out.println("Pranesimas: " + data.getMessage());
        System.out.println("Parasas: " + data.getSignature());
        System.out.println("Viesasis raktas: e=" + data.getE() + ", n=" + data.getN());
        System.out.println("Apskaiciuota pranesimo maisa pagal n: " + expectedHash);

        if (valid) {
            System.out.println("Rezultatas: parasas GALIOJA. Pranesimas nepakeistas.");
        } else {
            System.out.println("Rezultatas: parasas NEGALIOJA. Parasas arba pranesimas buvo pakeistas.");
        }
    }
}
