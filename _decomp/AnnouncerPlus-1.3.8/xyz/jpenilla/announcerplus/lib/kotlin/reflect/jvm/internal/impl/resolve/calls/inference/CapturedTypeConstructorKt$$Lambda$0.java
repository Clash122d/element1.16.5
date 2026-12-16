// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class CapturedTypeConstructorKt$$Lambda$0 implements Function0
{
    private final TypeProjection arg$0;
    
    public CapturedTypeConstructorKt$$Lambda$0(final TypeProjection arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return createCapturedIfNeeded$lambda$1(this.arg$0);
    }
}
