// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyJavaAnnotationDescriptor$$Lambda$2 implements Function0
{
    private final LazyJavaAnnotationDescriptor arg$0;
    
    public LazyJavaAnnotationDescriptor$$Lambda$2(final LazyJavaAnnotationDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return allValueArguments_delegate$lambda$5(this.arg$0);
    }
}
