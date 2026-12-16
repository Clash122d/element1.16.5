// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;

class LazyJavaClassDescriptor$$Lambda$0 implements Function0
{
    private final LazyJavaClassDescriptor arg$0;
    
    public LazyJavaClassDescriptor$$Lambda$0(final LazyJavaClassDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return moduleAnnotations_delegate$lambda$2(this.arg$0);
    }
}
