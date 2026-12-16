// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.functions.Function1;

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
