// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class ContextKt$$Lambda$1 implements Function0
{
    private final LazyJavaResolverContext arg$0;
    private final Annotations arg$1;
    
    public ContextKt$$Lambda$1(final LazyJavaResolverContext arg$0, final Annotations arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return copyWithNewDefaultTypeQualifiers$lambda$2(this.arg$0, this.arg$1);
    }
}
