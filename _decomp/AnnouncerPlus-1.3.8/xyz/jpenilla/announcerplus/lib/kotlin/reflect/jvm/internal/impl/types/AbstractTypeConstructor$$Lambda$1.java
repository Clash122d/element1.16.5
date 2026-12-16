// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AbstractTypeConstructor$$Lambda$1 implements Function1
{
    public static final AbstractTypeConstructor$$Lambda$1 INSTANCE;
    
    public AbstractTypeConstructor$$Lambda$1() {
    }
    
    static {
        INSTANCE = new AbstractTypeConstructor$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return supertypes$lambda$1((boolean)o);
    }
}
