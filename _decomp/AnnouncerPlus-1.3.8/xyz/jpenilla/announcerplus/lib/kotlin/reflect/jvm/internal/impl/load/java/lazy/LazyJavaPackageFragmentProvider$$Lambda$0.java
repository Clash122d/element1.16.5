// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyJavaPackageFragmentProvider$$Lambda$0 implements Function0
{
    private final LazyJavaPackageFragmentProvider arg$0;
    private final JavaPackage arg$1;
    
    public LazyJavaPackageFragmentProvider$$Lambda$0(final LazyJavaPackageFragmentProvider arg$0, final JavaPackage arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return getPackageFragment$lambda$0(this.arg$0, this.arg$1);
    }
}
