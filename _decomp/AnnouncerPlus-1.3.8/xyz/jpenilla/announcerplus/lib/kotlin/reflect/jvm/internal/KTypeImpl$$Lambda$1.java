// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KTypeImpl$$Lambda$1 implements Function0
{
    private final KTypeImpl arg$0;
    private final Function0 arg$1;
    
    public KTypeImpl$$Lambda$1(final KTypeImpl arg$0, final Function0 arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return arguments_delegate$lambda$5(this.arg$0, this.arg$1);
    }
}
