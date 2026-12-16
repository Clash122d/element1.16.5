// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames.iteration;

public class InverseIterationHandlerImpl implements FrameIterationHandler
{
    public static final InverseIterationHandlerImpl DEFAULT;
    public static final InverseIterationHandlerImpl REVERSE;
    private final boolean reverse;
    
    private InverseIterationHandlerImpl(final boolean reverse) {
        this.reverse = reverse;
    }
    
    private InverseIterationHandlerImpl() {
        this.reverse = false;
    }
    
    @Override
    public int startPositionX(final int maxX) {
        return maxX - 1;
    }
    
    @Override
    public int startPositionZ(final int maxZ) {
        return maxZ - 1;
    }
    
    @Override
    public boolean hasNextX(final int x, final int maxX) {
        return x >= 0;
    }
    
    @Override
    public boolean hasNextZ(final int z, final int maxZ) {
        return z >= 0;
    }
    
    @Override
    public int manipulateX(final int x) {
        return x - 1;
    }
    
    @Override
    public int manipulateZ(final int z) {
        return z - 1;
    }
    
    @Override
    public boolean isReverse() {
        return this.reverse;
    }
    
    static {
        DEFAULT = new InverseIterationHandlerImpl(false);
        REVERSE = new InverseIterationHandlerImpl(true);
    }
}
