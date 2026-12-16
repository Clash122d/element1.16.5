// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeParameterUtilsKt$$Lambda$0 implements Function1
{
    public static final TypeParameterUtilsKt$$Lambda$0 INSTANCE;
    
    public TypeParameterUtilsKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new TypeParameterUtilsKt$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeConstructorTypeParameters$lambda$0((DeclarationDescriptor)o);
    }
}
