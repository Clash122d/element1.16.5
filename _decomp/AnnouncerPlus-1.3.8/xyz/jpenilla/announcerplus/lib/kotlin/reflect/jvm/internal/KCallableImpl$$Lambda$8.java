// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KCallableImpl$$Lambda$8 implements Function0
{
    private final CallableMemberDescriptor arg$0;
    private final int arg$1;
    
    public KCallableImpl$$Lambda$8(final CallableMemberDescriptor arg$0, final int arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return _parameters$lambda$5$lambda$3(this.arg$0, this.arg$1);
    }
}
