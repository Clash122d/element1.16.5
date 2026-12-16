// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.functions.Function0;

class JvmBuiltIns$$Lambda$1 implements Function0
{
    private final ModuleDescriptor arg$0;
    private final boolean arg$1;
    
    public JvmBuiltIns$$Lambda$1(final ModuleDescriptor arg$0, final boolean arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return initialize$lambda$1(this.arg$0, this.arg$1);
    }
}
