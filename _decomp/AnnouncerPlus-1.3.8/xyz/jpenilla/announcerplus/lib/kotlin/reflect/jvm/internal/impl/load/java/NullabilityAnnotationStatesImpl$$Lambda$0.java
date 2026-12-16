// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class NullabilityAnnotationStatesImpl$$Lambda$0 implements Function1
{
    private final NullabilityAnnotationStatesImpl arg$0;
    
    public NullabilityAnnotationStatesImpl$$Lambda$0(final NullabilityAnnotationStatesImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return cache$lambda$0(this.arg$0, (FqName)o);
    }
}
