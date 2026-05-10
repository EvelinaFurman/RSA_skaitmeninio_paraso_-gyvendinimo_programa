package lt.viko.eif.rsa;

public class RsaSignatureService {
    private MathService mathService = new MathService();

    public boolean verify(String message, long signature, long e, long n) {
        long expectedHash = HashUtil.hashToNumber(message, n);
        long hashFromSignature = mathService.moduleInPower(signature, e, n);
        return expectedHash == hashFromSignature;
    }
}