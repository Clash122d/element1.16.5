// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;
import java.io.Serializable;

public class CentralPivotingStrategy implements PivotingStrategyInterface, Serializable
{
    private static final long serialVersionUID = 20140713L;
    
    public int pivotIndex(final double[] work, final int begin, final int end) throws MathIllegalArgumentException {
        MathArrays.verifyValues(work, begin, end - begin);
        return begin + (end - begin) / 2;
    }
}
