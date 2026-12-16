// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class JvmBuiltInsCustomizer$$Lambda$3 implements Function0
{
    private final JvmBuiltInsCustomizer arg$0;
    
    public JvmBuiltInsCustomizer$$Lambda$3(final JvmBuiltInsCustomizer arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return createMockJavaIoSerializableType$lambda$3(this.arg$0);
    }
}
