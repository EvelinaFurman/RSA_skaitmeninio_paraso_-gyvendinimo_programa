package lt.viko.eif.rsa;

public class SignedMessage {
    private String message;
    private long signature;
    private long e;
    private long n;

    public SignedMessage(String message, long signature, long e, long n) {
        this.message = message;
        this.signature = signature;
        this.e = e;
        this.n = n;
    }

    public String getMessage() {
        return message;
    }

    public long getSignature() {
        return signature;
    }

    public long getE() {
        return e;
    }

    public long getN() {
        return n;
    }

    public void setSignature(long signature) {
        this.signature = signature;
    }
}
