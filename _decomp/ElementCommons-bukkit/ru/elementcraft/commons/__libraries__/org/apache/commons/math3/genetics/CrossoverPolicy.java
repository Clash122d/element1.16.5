// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.genetics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public interface CrossoverPolicy
{
    ChromosomePair crossover(final Chromosome p0, final Chromosome p1) throws MathIllegalArgumentException;
}
