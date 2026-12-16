// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KFunctionImpl$$Lambda$0 implements Function0
{
    private final KFunctionImpl arg$0;
    private final String arg$1;
    
    public KFunctionImpl$$Lambda$0(final KFunctionImpl arg$0, final String arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return descriptor_delegate$lambda$0(this.arg$0, this.arg$1);
    }
}
