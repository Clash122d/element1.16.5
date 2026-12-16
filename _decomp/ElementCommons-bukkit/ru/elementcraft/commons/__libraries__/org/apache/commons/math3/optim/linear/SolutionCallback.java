// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.linear;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.PointValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optim.OptimizationData;

public class SolutionCallback implements OptimizationData
{
    private SimplexTableau tableau;
    
    void setTableau(final SimplexTableau tableau) {
        this.tableau = tableau;
    }
    
    public PointValuePair getSolution() {
        return (this.tableau != null) ? this.tableau.getSolution() : null;
    }
    
    public boolean isSolutionOptimal() {
        return this.tableau != null && this.tableau.isOptimal();
    }
}
