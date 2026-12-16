// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.stat.descriptive;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public interface WeightedEvaluation
{
    double evaluate(final double[] p0, final double[] p1) throws MathIllegalArgumentException;
    
    double evaluate(final double[] p0, final double[] p1, final int p2, final int p3) throws MathIllegalArgumentException;
}
