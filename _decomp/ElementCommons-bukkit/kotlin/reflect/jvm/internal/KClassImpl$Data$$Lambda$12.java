// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KClassImpl$Data$$Lambda$12 implements Function0
{
    private final KClassImpl arg$0;
    
    public KClassImpl$Data$$Lambda$12(final KClassImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return inheritedNonStaticMembers_delegate$lambda$24(this.arg$0);
    }
}
