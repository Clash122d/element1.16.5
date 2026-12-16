// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KClassImpl$Data$$Lambda$5 implements Function0
{
    private final KClassImpl.Data arg$0;
    
    public KClassImpl$Data$$Lambda$5(final KClassImpl.Data arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return nestedClasses_delegate$lambda$10(this.arg$0);
    }
}
