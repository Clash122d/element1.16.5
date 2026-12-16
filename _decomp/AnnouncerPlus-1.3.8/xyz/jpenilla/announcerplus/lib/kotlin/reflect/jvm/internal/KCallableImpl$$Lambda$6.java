// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KCallableImpl$$Lambda$6 implements Function0
{
    private final ReceiverParameterDescriptor arg$0;
    
    public KCallableImpl$$Lambda$6(final ReceiverParameterDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return _parameters$lambda$5$lambda$1(this.arg$0);
    }
}
