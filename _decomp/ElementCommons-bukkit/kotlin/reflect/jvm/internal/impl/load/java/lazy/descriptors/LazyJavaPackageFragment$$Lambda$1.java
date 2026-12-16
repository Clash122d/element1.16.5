// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;

class LazyJavaPackageFragment$$Lambda$1 implements Function0
{
    private final LazyJavaPackageFragment arg$0;
    
    public LazyJavaPackageFragment$$Lambda$1(final LazyJavaPackageFragment arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return subPackages$lambda$3(this.arg$0);
    }
}
