// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.tools;

import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECFieldElement;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECCurve;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Integers;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.math.ec.ECAlgorithms;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec.CustomNamedCurves;
import java.util.Collection;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable;
import java.security.SecureRandom;
import java.math.BigInteger;

public class TraceOptimizer
{
    private static final BigInteger ONE;
    private static final SecureRandom R;
    
    public static void main(final String[] array) {
        final TreeSet set = new TreeSet(enumToList(ECNamedCurveTable.getNames()));
        set.addAll(enumToList(CustomNamedCurves.getNames()));
        for (final String str : set) {
            X9ECParameters x9ECParameters = CustomNamedCurves.getByName(str);
            if (x9ECParameters == null) {
                x9ECParameters = ECNamedCurveTable.getByName(str);
            }
            if (x9ECParameters != null && ECAlgorithms.isF2mCurve(x9ECParameters.getCurve())) {
                System.out.print(str + ":");
                implPrintNonZeroTraceBits(x9ECParameters);
            }
        }
    }
    
    public static void printNonZeroTraceBits(final X9ECParameters x9ECParameters) {
        if (!ECAlgorithms.isF2mCurve(x9ECParameters.getCurve())) {
            throw new IllegalArgumentException("Trace only defined over characteristic-2 fields");
        }
        implPrintNonZeroTraceBits(x9ECParameters);
    }
    
    public static void implPrintNonZeroTraceBits(final X9ECParameters x9ECParameters) {
        final ECCurve curve = x9ECParameters.getCurve();
        final int fieldSize = curve.getFieldSize();
        final ArrayList list = new ArrayList();
        for (int i = 0; i < fieldSize; ++i) {
            if ((i & 0x1) == 0x0 && i) {
                if (list.contains(Integers.valueOf(i >>> 1))) {
                    list.add(Integers.valueOf(i));
                    System.out.print(" " + i);
                }
            }
            else if (calculateTrace(curve.fromBigInteger(TraceOptimizer.ONE.shiftLeft(i))) != 0) {
                list.add(Integers.valueOf(i));
                System.out.print(" " + i);
            }
        }
        System.out.println();
        for (int j = 0; j < 1000; ++j) {
            final BigInteger bigInteger = new BigInteger(fieldSize, TraceOptimizer.R);
            final int calculateTrace = calculateTrace(curve.fromBigInteger(bigInteger));
            int n = 0;
            for (int k = 0; k < list.size(); ++k) {
                if (bigInteger.testBit((int)list.get(k))) {
                    n ^= 0x1;
                }
            }
            if (calculateTrace != n) {
                throw new IllegalStateException("Optimized-trace sanity check failed");
            }
        }
    }
    
    private static int calculateTrace(final ECFieldElement ecFieldElement) {
        final int fieldSize = ecFieldElement.getFieldSize();
        int i = 31 - Integers.numberOfLeadingZeros(fieldSize);
        int n = 1;
        ECFieldElement ecFieldElement2 = ecFieldElement;
        while (i > 0) {
            ecFieldElement2 = ecFieldElement2.squarePow(n).add(ecFieldElement2);
            n = fieldSize >>> --i;
            if (0x0 != (n & 0x1)) {
                ecFieldElement2 = ecFieldElement2.square().add(ecFieldElement);
            }
        }
        if (ecFieldElement2.isZero()) {
            return 0;
        }
        if (ecFieldElement2.isOne()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }
    
    private static ArrayList enumToList(final Enumeration enumeration) {
        final ArrayList list = new ArrayList();
        while (enumeration.hasMoreElements()) {
            list.add(enumeration.nextElement());
        }
        return list;
    }
    
    static {
        ONE = BigInteger.valueOf(1L);
        R = new SecureRandom();
    }
}
