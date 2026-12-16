// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function1;

class IntegerLiteralTypeConstructor$$Lambda$1 implements Function1
{
    public static final IntegerLiteralTypeConstructor$$Lambda$1 INSTANCE;
    
    public IntegerLiteralTypeConstructor$$Lambda$1() {
    }
    
    static {
        INSTANCE = new IntegerLiteralTypeConstructor$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return valueToString$lambda$4((KotlinType)o);
    }
}
