package lt.viko.eif.rsa;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class SenderProgram {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        RsaSignatureService rsaService = new RsaSignatureService();

        RsaKeyData keys = rsaService.buildKeys(3557, 2579);

        System.out.println("1 programa - pasirasymas ir siuntimas");
        System.out.println("RSA viesasis raktas: e=" + keys.getE() + ", n=" + keys.getN());
        System.out.println("RSA privatus raktas: d=" + keys.getD() + ", n=" + keys.getN());
        System.out.print("Iveskite pranesima: ");
        String message = scanner.nextLine();

        long hash = HashUtil.hashToNumber(message, keys.getN());
        long signature = rsaService.sign(message, keys.getD(), keys.getN());

        SignedMessage data = new SignedMessage(message, signature, keys.getE(), keys.getN());
        String json = JsonUtil.toJson(data);

        System.out.println("Pranesimo SHA-256 maisa pagal n: " + hash);
        System.out.println("Sugeneruotas parasas: " + signature);
        System.out.println("Siunciama 2 programai per localhost:5000");

        Socket socket = new Socket("localhost", 5000);
        PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
        writer.println(json);
        socket.close();

        System.out.println("Issiustas JSON:");
        System.out.println(json);
    }
}
