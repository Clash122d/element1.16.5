// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AbstractSignatureParts$$Lambda$2 implements Function1
{
    private final AbstractSignatureParts arg$0;
    private final TypeSystemContext arg$1;
    
    public AbstractSignatureParts$$Lambda$2(final AbstractSignatureParts arg$0, final TypeSystemContext arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o) {
        return toIndexed$lambda$23$lambda$22(this.arg$0, this.arg$1, (AbstractSignatureParts.TypeAndDefaultQualifiers)o);
    }
}
