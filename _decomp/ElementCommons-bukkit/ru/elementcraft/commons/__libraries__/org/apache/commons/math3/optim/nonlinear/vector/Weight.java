// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.nonlinear.vector;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.NonSquareMatrixException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.DiagonalMatrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear.RealMatrix;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

@Deprecated
public class Weight implements OptimizationData
{
    private final RealMatrix weightMatrix;
    
    public Weight(final double[] weight) {
        this.weightMatrix = new DiagonalMatrix(weight);
    }
    
    public Weight(final RealMatrix weight) {
        if (weight.getColumnDimension() != weight.getRowDimension()) {
            throw new NonSquareMatrixException(weight.getColumnDimension(), weight.getRowDimension());
        }
        this.weightMatrix = weight.copy();
    }
    
    public RealMatrix getWeight() {
        return this.weightMatrix.copy();
    }
}
