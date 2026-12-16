// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KPropertyImpl$Getter$$Lambda$0 implements Function0
{
    private final KPropertyImpl.Getter arg$0;
    
    public KPropertyImpl$Getter$$Lambda$0(final KPropertyImpl.Getter arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return descriptor_delegate$lambda$0(this.arg$0);
    }
}
