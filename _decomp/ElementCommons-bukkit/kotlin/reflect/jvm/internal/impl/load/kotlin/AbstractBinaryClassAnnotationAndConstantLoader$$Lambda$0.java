// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function1;

class AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$0 implements Function1
{
    private final AbstractBinaryClassAnnotationAndConstantLoader arg$0;
    
    public AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$0(final AbstractBinaryClassAnnotationAndConstantLoader arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return storage$lambda$0(this.arg$0, (KotlinJvmBinaryClass)o);
    }
}
