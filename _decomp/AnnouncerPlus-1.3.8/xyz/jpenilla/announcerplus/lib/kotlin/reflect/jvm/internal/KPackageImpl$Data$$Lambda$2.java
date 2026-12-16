// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class KPackageImpl$Data$$Lambda$2 implements Function0
{
    private final KPackageImpl.Data arg$0;
    private final KPackageImpl arg$1;
    
    public KPackageImpl$Data$$Lambda$2(final KPackageImpl.Data arg$0, final KPackageImpl arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return multifileFacade_delegate$lambda$2(this.arg$0, this.arg$1);
    }
}
