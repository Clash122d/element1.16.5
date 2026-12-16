// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeParameterUtilsKt$$Lambda$2 implements Function1
{
    public static final TypeParameterUtilsKt$$Lambda$2 INSTANCE;
    
    public TypeParameterUtilsKt$$Lambda$2() {
    }
    
    static {
        INSTANCE = new TypeParameterUtilsKt$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeConstructorTypeParameters$lambda$2((DeclarationDescriptor)o);
    }
}
