// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.jvm.functions.Function1;

class LazyJavaPackageScope$$Lambda$1 implements Function1
{
    private final LazyJavaPackageScope arg$0;
    private final LazyJavaResolverContext arg$1;
    
    public LazyJavaPackageScope$$Lambda$1(final LazyJavaPackageScope arg$0, final LazyJavaResolverContext arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o) {
        return classes$lambda$1(this.arg$0, this.arg$1, (LazyJavaPackageScope.FindClassRequest)o);
    }
}
