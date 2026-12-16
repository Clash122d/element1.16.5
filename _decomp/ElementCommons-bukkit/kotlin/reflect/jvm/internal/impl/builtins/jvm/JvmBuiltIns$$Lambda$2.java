// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;

class JvmBuiltIns$$Lambda$2 implements Function0
{
    private final JvmBuiltIns arg$0;
    
    public JvmBuiltIns$$Lambda$2(final JvmBuiltIns arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return customizer_delegate$lambda$5$lambda$4(this.arg$0);
    }
}
