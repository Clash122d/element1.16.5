// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

class LazyJavaStaticClassScope$$Lambda$3 implements Neighbors
{
    public static final LazyJavaStaticClassScope$$Lambda$3 INSTANCE;
    
    public LazyJavaStaticClassScope$$Lambda$3() {
    }
    
    static {
        INSTANCE = new LazyJavaStaticClassScope$$Lambda$3();
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return flatMapJavaStaticSupertypesScopes$lambda$8((ClassDescriptor)o);
    }
}
