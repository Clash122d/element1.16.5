// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaStaticClassScope$$Lambda$0 implements Function1
{
    public static final LazyJavaStaticClassScope$$Lambda$0 INSTANCE;
    
    public LazyJavaStaticClassScope$$Lambda$0() {
    }
    
    static {
        INSTANCE = new LazyJavaStaticClassScope$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeMemberIndex$lambda$0((JavaMember)o);
    }
}
