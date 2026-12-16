// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaStaticClassScope$$Lambda$4 implements Function1
{
    public static final LazyJavaStaticClassScope$$Lambda$4 INSTANCE;
    
    public LazyJavaStaticClassScope$$Lambda$4() {
    }
    
    static {
        INSTANCE = new LazyJavaStaticClassScope$$Lambda$4();
    }
    
    @Override
    public Object invoke(final Object o) {
        return flatMapJavaStaticSupertypesScopes$lambda$8$lambda$7((KotlinType)o);
    }
}
