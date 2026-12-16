// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AbstractSignatureParts$$Lambda$0 implements Function1
{
    private final AbstractSignatureParts arg$0;
    private final AbstractSignatureParts.TypeAndDefaultQualifiers arg$1;
    
    public AbstractSignatureParts$$Lambda$0(final AbstractSignatureParts arg$0, final AbstractSignatureParts.TypeAndDefaultQualifiers arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o) {
        return extractQualifiersFromAnnotations$lambda$6(this.arg$0, this.arg$1, o);
    }
}
