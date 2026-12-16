// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeUtilsKt$$Lambda$2 implements Function1
{
    public static final TypeUtilsKt$$Lambda$2 INSTANCE;
    
    public TypeUtilsKt$$Lambda$2() {
    }
    
    static {
        INSTANCE = new TypeUtilsKt$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return containsTypeAliasParameters$lambda$14((UnwrappedType)o);
    }
}
