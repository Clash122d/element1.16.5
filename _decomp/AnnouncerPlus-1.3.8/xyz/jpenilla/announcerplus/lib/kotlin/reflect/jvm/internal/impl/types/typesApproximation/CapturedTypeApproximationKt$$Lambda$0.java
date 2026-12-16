// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class CapturedTypeApproximationKt$$Lambda$0 implements Function1
{
    public static final CapturedTypeApproximationKt$$Lambda$0 INSTANCE;
    
    public CapturedTypeApproximationKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new CapturedTypeApproximationKt$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return toTypeProjection$lambda$1$lambda$0((DescriptorRendererOptions)o);
    }
}
