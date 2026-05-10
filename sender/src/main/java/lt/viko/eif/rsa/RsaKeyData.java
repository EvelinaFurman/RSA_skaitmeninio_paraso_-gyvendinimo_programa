package lt.viko.eif.rsa;

public class RsaKeyData {
    private long p;
    private long q;
    private long n;
    private long fi;
    private long e;
    private long d;

    public RsaKeyData(long p, long q, long n, long fi, long e, long d) {
        this.p = p;
        this.q = q;
        this.n = n;
        this.fi = fi;
        this.e = e;
        this.d = d;
    }

    public long getP() {
        return p;
    }

    public long getQ() {
        return q;
    }

    public long getN() {
        return n;
    }

    public long getFi() {
        return fi;
    }

    public long getE() {
        return e;
    }

    public long getD() {
        return d;
    }
}
