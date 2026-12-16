// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;

class LazyJavaAnnotationDescriptor$$Lambda$0 implements Function0
{
    private final LazyJavaAnnotationDescriptor arg$0;
    
    public LazyJavaAnnotationDescriptor$$Lambda$0(final LazyJavaAnnotationDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return fqName_delegate$lambda$0(this.arg$0);
    }
}
