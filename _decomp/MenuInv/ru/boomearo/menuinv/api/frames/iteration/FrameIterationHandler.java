// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames.iteration;

public interface FrameIterationHandler
{
    int startPositionX(final int p0);
    
    int startPositionZ(final int p0);
    
    boolean hasNextX(final int p0, final int p1);
    
    boolean hasNextZ(final int p0, final int p1);
    
    int manipulateX(final int p0);
    
    int manipulateZ(final int p0);
    
    boolean isReverse();
}
