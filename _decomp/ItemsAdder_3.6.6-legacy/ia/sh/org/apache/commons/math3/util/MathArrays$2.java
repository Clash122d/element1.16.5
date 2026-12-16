// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.Comparator;

final class MathArrays$2 implements Comparator<MathArrays$PairDoubleInteger>
{
    public int compare(final MathArrays$PairDoubleInteger mathArrays$PairDoubleInteger, final MathArrays$PairDoubleInteger mathArrays$PairDoubleInteger2) {
        return Double.compare(mathArrays$PairDoubleInteger2.getKey(), mathArrays$PairDoubleInteger.getKey());
    }
}
