// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KClassImpl$Data$$Lambda$11 implements Function0
{
    private final KClassImpl arg$0;
    
    public KClassImpl$Data$$Lambda$11(final KClassImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return declaredStaticMembers_delegate$lambda$23(this.arg$0);
    }
}
