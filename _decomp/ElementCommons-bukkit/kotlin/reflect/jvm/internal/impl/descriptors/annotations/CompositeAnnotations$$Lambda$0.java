// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.functions.Function1;

class CompositeAnnotations$$Lambda$0 implements Function1
{
    private final FqName arg$0;
    
    public CompositeAnnotations$$Lambda$0(final FqName arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return findAnnotation$lambda$2(this.arg$0, (Annotations)o);
    }
}
