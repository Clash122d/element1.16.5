// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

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
