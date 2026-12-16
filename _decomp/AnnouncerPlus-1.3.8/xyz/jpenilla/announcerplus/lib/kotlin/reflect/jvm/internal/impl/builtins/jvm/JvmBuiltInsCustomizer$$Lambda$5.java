// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class JvmBuiltInsCustomizer$$Lambda$5 implements Function0
{
    private final LazyJavaClassDescriptor arg$0;
    private final ClassDescriptor arg$1;
    
    public JvmBuiltInsCustomizer$$Lambda$5(final LazyJavaClassDescriptor arg$0, final ClassDescriptor arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return getAdditionalFunctions$lambda$9(this.arg$0, this.arg$1);
    }
}
