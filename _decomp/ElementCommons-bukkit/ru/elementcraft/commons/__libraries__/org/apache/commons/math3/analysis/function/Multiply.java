// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.function;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.analysis.BivariateFunction;

public class Multiply implements BivariateFunction
{
    public double value(final double x, final double y) {
        return x * y;
    }
}
