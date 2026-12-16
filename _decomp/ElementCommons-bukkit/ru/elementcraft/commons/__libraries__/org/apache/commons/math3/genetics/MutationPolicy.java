// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.genetics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public interface MutationPolicy
{
    Chromosome mutate(final Chromosome p0) throws MathIllegalArgumentException;
}
