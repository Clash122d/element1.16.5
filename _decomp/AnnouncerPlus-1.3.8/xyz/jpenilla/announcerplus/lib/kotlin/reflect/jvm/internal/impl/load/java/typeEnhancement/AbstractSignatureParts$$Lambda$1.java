// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AbstractSignatureParts$$Lambda$1 implements Function1
{
    private final TypeEnhancementInfo arg$0;
    private final JavaTypeQualifiers[] arg$1;
    
    public AbstractSignatureParts$$Lambda$1(final TypeEnhancementInfo arg$0, final JavaTypeQualifiers[] arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeIndexedQualifiers$lambda$18(this.arg$0, this.arg$1, ((Number)o).intValue());
    }
}
