// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class LazyJavaScope$$Lambda$9 implements Function1
{
    public static final LazyJavaScope$$Lambda$9 INSTANCE;
    
    public LazyJavaScope$$Lambda$9() {
    }
    
    static {
        INSTANCE = new LazyJavaScope$$Lambda$9();
    }
    
    @Override
    public Object invoke(final Object o) {
        return retainMostSpecificMethods$lambda$6((SimpleFunctionDescriptor)o);
    }
}
