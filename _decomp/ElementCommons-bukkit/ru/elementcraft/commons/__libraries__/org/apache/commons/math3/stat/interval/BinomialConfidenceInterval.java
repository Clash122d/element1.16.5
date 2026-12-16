// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.stat.interval;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.OutOfRangeException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NotPositiveException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NotStrictlyPositiveException;

public interface BinomialConfidenceInterval
{
    ConfidenceInterval createInterval(final int p0, final int p1, final double p2) throws NotStrictlyPositiveException, NotPositiveException, NumberIsTooLargeException, OutOfRangeException;
}
