// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KMutableProperty1Impl$$Lambda$0 implements Function0
{
    private final KMutableProperty1Impl arg$0;
    
    public KMutableProperty1Impl$$Lambda$0(final KMutableProperty1Impl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _setter$lambda$0(this.arg$0);
    }
}
