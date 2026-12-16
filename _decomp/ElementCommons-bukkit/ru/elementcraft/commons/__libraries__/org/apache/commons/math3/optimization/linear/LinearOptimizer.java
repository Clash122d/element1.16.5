// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.linear;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalStateException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.PointValuePair;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.optimization.GoalType;
import java.util.Collection;

@Deprecated
public interface LinearOptimizer
{
    void setMaxIterations(final int p0);
    
    int getMaxIterations();
    
    int getIterations();
    
    PointValuePair optimize(final LinearObjectiveFunction p0, final Collection<LinearConstraint> p1, final GoalType p2, final boolean p3) throws MathIllegalStateException;
}
