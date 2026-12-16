// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KCallableImpl$$Lambda$9 implements Function0
{
    private final KCallableImpl arg$0;
    
    public KCallableImpl$$Lambda$9(final KCallableImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _returnType$lambda$7$lambda$6(this.arg$0);
    }
}
