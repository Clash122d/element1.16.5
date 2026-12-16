// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.jvm.functions.Function1;

class LazyJavaClassDescriptor$$Lambda$1 implements Function1
{
    private final LazyJavaClassDescriptor arg$0;
    
    public LazyJavaClassDescriptor$$Lambda$1(final LazyJavaClassDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return scopeHolder$lambda$3(this.arg$0, (KotlinTypeRefiner)o);
    }
}
