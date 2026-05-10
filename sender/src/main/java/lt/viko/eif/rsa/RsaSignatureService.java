package lt.viko.eif.rsa;

public class RsaSignatureService {
    private PrimeService primeService = new PrimeService();
    private MathService mathService = new MathService();

    public RsaKeyData buildKeys(long p, long q) {
        if (!primeService.isPrime(p) || !primeService.isPrime(q)) {
            throw new IllegalArgumentException("p ir q turi buti pirminiai skaiciai.");
        }
        if (p == q) {
            throw new IllegalArgumentException("p ir q negali buti vienodi.");
        }

        long n = p * q;
        long fi = (p - 1) * (q - 1);
        long e = mathService.chooseExponent(fi);
        long d = mathService.findD(fi, e);

        return new RsaKeyData(p, q, n, fi, e, d);
    }

    public long sign(String message, long d, long n) {
        long hash = HashUtil.hashToNumber(message, n);
        return mathService.moduleInPower(hash, d, n);
    }

    public boolean verify(String message, long signature, long e, long n) {
        long expectedHash = HashUtil.hashToNumber(message, n);
        long hashFromSignature = mathService.moduleInPower(signature, e, n);
        return expectedHash == hashFromSignature;
    }
}
