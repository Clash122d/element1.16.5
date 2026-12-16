// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class JvmBuiltIns$$Lambda$0 implements Function0
{
    private final JvmBuiltIns arg$0;
    private final StorageManager arg$1;
    
    public JvmBuiltIns$$Lambda$0(final JvmBuiltIns arg$0, final StorageManager arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return customizer_delegate$lambda$5(this.arg$0, this.arg$1);
    }
}
