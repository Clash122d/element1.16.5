// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;

class LazyJavaPackageFragment$$Lambda$2 implements Function0
{
    private final LazyJavaPackageFragment arg$0;
    
    public LazyJavaPackageFragment$$Lambda$2(final LazyJavaPackageFragment arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return partToFacade_delegate$lambda$4(this.arg$0);
    }
}
