// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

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
