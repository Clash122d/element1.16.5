// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KPropertyImpl$$Lambda$0 implements Function0
{
    private final KPropertyImpl arg$0;
    
    public KPropertyImpl$$Lambda$0(final KPropertyImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _javaField$lambda$2(this.arg$0);
    }
}
