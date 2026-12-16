// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DefaultBuiltIns$$Lambda$0 implements Function0
{
    public static final DefaultBuiltIns$$Lambda$0 INSTANCE;
    
    public DefaultBuiltIns$$Lambda$0() {
    }
    
    static {
        INSTANCE = new DefaultBuiltIns$$Lambda$0();
    }
    
    @Override
    public Object invoke() {
        return Instance_delegate$lambda$0();
    }
}
