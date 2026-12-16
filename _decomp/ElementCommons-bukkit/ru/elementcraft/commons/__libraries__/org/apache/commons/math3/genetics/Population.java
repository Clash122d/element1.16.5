// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.genetics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.NumberIsTooLargeException;

public interface Population extends Iterable<Chromosome>
{
    int getPopulationSize();
    
    int getPopulationLimit();
    
    Population nextGeneration();
    
    void addChromosome(final Chromosome p0) throws NumberIsTooLargeException;
    
    Chromosome getFittestChromosome();
}
