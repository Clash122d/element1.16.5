// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeUtilsKt$$Lambda$5 implements Function1
{
    public static final TypeUtilsKt$$Lambda$5 INSTANCE;
    
    public TypeUtilsKt$$Lambda$5() {
    }
    
    static {
        INSTANCE = new TypeUtilsKt$$Lambda$5();
    }
    
    @Override
    public Object invoke(final Object o) {
        return shouldBeUpdated$lambda$24((UnwrappedType)o);
    }
}
