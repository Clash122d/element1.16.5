// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import java.util.function.Supplier;
import com.sk89q.worldedit.math.BlockVector2;

public class MutableBlockVector2 extends BlockVector2
{
    private static final ThreadLocal<MutableBlockVector2> MUTABLE_CACHE;
    
    public static MutableBlockVector2 get(final int x, final int z) {
        return MutableBlockVector2.MUTABLE_CACHE.get().setComponents(x, z);
    }
    
    public MutableBlockVector2() {
    }
    
    public MutableBlockVector2(final int x, final int z) {
        super(x, z);
    }
    
    @Override
    public MutableBlockVector2 setComponents(final int x, final int z) {
        this.x = x;
        this.z = z;
        return this;
    }
    
    @Override
    public MutableBlockVector2 mutX(final double x) {
        this.x = (int)x;
        return this;
    }
    
    @Override
    public MutableBlockVector2 mutZ(final double z) {
        this.z = (int)z;
        return this;
    }
    
    @Override
    public MutableBlockVector2 mutX(final int x) {
        this.x = x;
        return this;
    }
    
    @Override
    public MutableBlockVector2 mutZ(final int z) {
        this.z = z;
        return this;
    }
    
    static {
        MUTABLE_CACHE = ThreadLocal.withInitial((Supplier<? extends MutableBlockVector2>)MutableBlockVector2::new);
    }
}
