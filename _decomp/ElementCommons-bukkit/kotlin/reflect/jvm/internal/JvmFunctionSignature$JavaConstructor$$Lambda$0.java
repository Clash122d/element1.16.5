// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;

class JvmFunctionSignature$JavaConstructor$$Lambda$0 implements Function1
{
    public static final JvmFunctionSignature$JavaConstructor$$Lambda$0 INSTANCE;
    
    public JvmFunctionSignature$JavaConstructor$$Lambda$0() {
    }
    
    static {
        INSTANCE = new JvmFunctionSignature$JavaConstructor$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return asString$lambda$0((Class)o);
    }
}
