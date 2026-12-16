// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KPackageImpl$Data$$Lambda$3 implements Function0
{
    private final KPackageImpl.Data arg$0;
    
    public KPackageImpl$Data$$Lambda$3(final KPackageImpl.Data arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return metadata_delegate$lambda$4(this.arg$0);
    }
}
