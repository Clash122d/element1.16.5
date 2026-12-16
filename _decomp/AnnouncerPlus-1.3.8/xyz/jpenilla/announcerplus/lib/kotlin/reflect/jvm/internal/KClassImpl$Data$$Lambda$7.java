// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KClassImpl$Data$$Lambda$7 implements Function0
{
    private final KClassImpl.Data arg$0;
    private final KClassImpl arg$1;
    
    public KClassImpl$Data$$Lambda$7(final KClassImpl.Data arg$0, final KClassImpl arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return typeParameters_delegate$lambda$13(this.arg$0, this.arg$1);
    }
}
