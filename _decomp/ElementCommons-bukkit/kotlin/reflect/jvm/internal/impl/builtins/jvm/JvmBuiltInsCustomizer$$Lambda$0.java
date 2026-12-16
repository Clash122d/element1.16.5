// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.jvm.functions.Function0;

class JvmBuiltInsCustomizer$$Lambda$0 implements Function0
{
    private final JvmBuiltInsCustomizer arg$0;
    private final StorageManager arg$1;
    
    public JvmBuiltInsCustomizer$$Lambda$0(final JvmBuiltInsCustomizer arg$0, final StorageManager arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return cloneableType_delegate$lambda$0(this.arg$0, this.arg$1);
    }
}
