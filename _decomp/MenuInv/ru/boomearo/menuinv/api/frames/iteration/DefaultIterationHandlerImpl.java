// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames.iteration;

public class DefaultIterationHandlerImpl implements FrameIterationHandler
{
    public static final DefaultIterationHandlerImpl DEFAULT;
    public static final DefaultIterationHandlerImpl REVERSE;
    private final boolean reverse;
    
    private DefaultIterationHandlerImpl(final boolean reverse) {
        this.reverse = reverse;
    }
    
    private DefaultIterationHandlerImpl() {
        this.reverse = false;
    }
    
    @Override
    public int startPositionX(final int maxX) {
        return 0;
    }
    
    @Override
    public int startPositionZ(final int maxZ) {
        return 0;
    }
    
    @Override
    public boolean hasNextX(final int x, final int maxX) {
        return x < maxX;
    }
    
    @Override
    public boolean hasNextZ(final int z, final int maxZ) {
        return z < maxZ;
    }
    
    @Override
    public int manipulateX(final int x) {
        return x + 1;
    }
    
    @Override
    public int manipulateZ(final int z) {
        return z + 1;
    }
    
    @Override
    public boolean isReverse() {
        return this.reverse;
    }
    
    static {
        DEFAULT = new DefaultIterationHandlerImpl(false);
        REVERSE = new DefaultIterationHandlerImpl(true);
    }
}
