package lt.viko.eif.rsa;

public class MathService {
    public long euklido(long a, long b) {
        while (b != 0) {
            long remain = a % b;
            a = b;
            b = remain;
        }
        return Math.abs(a);
    }

    public long findD(long fi, long e) {
        long r0 = fi;
        long r1 = e;
        long t0 = 0;
        long t1 = 1;

        while (r1 != 0) {
            long q = r0 / r1;

            long r2 = r0 - q * r1;
            r0 = r1;
            r1 = r2;

            long t2 = t0 - q * t1;
            t0 = t1;
            t1 = t2;
        }

        if (t0 < 0) {
            t0 = t0 + fi;
        }

        return t0;
    }

    public long chooseExponent(long fi) {
        long[] candidates = {3, 5, 17, 257, 65537};

        for (long e : candidates) {
            if (e < fi && euklido(e, fi) == 1) {
                return e;
            }
        }

        for (long e = 3; e < fi; e += 2) {
            if (euklido(e, fi) == 1) {
                return e;
            }
        }

        throw new IllegalArgumentException("Nepavyko rasti tinkamos e reiksmes.");
    }

    public long moduleInPower(long main, long exponent, long module) {
        long result = 1;

        for (long i = 0; i < exponent; i++) {
            result = (result * main) % module;
        }

        return result;
    }
}
