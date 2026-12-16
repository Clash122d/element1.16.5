// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.FieldElement;

public interface FieldDecompositionSolver<T extends FieldElement<T>>
{
    FieldVector<T> solve(final FieldVector<T> p0);
    
    FieldMatrix<T> solve(final FieldMatrix<T> p0);
    
    boolean isNonSingular();
    
    FieldMatrix<T> getInverse();
}
