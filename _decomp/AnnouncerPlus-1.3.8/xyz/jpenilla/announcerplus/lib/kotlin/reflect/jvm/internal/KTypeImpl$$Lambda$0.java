// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KTypeImpl$$Lambda$0 implements Function0
{
    private final KTypeImpl arg$0;
    
    public KTypeImpl$$Lambda$0(final KTypeImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return classifier_delegate$lambda$0(this.arg$0);
    }
}
