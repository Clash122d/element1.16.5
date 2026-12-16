// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.functions.Function1;

class ReturnsCheck$ReturnsBoolean$$Lambda$0 implements Function1
{
    public static final ReturnsCheck$ReturnsBoolean$$Lambda$0 INSTANCE;
    
    public ReturnsCheck$ReturnsBoolean$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ReturnsCheck$ReturnsBoolean$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _init_$lambda$0((KotlinBuiltIns)o);
    }
}
