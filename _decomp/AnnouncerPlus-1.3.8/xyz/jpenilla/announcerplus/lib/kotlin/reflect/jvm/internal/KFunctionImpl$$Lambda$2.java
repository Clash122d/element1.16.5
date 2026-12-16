// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KFunctionImpl$$Lambda$2 implements Function0
{
    private final KFunctionImpl arg$0;
    
    public KFunctionImpl$$Lambda$2(final KFunctionImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return defaultCaller_delegate$lambda$10(this.arg$0);
    }
}
