// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KParameterImpl$$Lambda$0 implements Function0
{
    private final KParameterImpl arg$0;
    
    public KParameterImpl$$Lambda$0(final KParameterImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return annotations_delegate$lambda$0(this.arg$0);
    }
}
