// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

class KClasses$$Lambda$1 implements Neighbors
{
    public static final KClasses$$Lambda$1 INSTANCE;
    
    public KClasses$$Lambda$1() {
    }
    
    static {
        INSTANCE = new KClasses$$Lambda$1();
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return _get_allSupertypes_$lambda$15((KType)o);
    }
}
