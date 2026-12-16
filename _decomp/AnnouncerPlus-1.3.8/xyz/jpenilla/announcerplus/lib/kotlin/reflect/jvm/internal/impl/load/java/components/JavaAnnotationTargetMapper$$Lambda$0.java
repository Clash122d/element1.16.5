// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class JavaAnnotationTargetMapper$$Lambda$0 implements Function1
{
    public static final JavaAnnotationTargetMapper$$Lambda$0 INSTANCE;
    
    public JavaAnnotationTargetMapper$$Lambda$0() {
    }
    
    static {
        INSTANCE = new JavaAnnotationTargetMapper$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return mapJavaTargetArguments$lambda$2((ModuleDescriptor)o);
    }
}
