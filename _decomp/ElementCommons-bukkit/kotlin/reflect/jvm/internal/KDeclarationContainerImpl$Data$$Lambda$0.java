// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;

class KDeclarationContainerImpl$Data$$Lambda$0 implements Function0
{
    private final KDeclarationContainerImpl arg$0;
    
    public KDeclarationContainerImpl$Data$$Lambda$0(final KDeclarationContainerImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return moduleData_delegate$lambda$0(this.arg$0);
    }
}
