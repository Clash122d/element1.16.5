// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class SignatureEnhancement$$Lambda$3 implements Function1
{
    public static final SignatureEnhancement$$Lambda$3 INSTANCE;
    
    public SignatureEnhancement$$Lambda$3() {
    }
    
    static {
        INSTANCE = new SignatureEnhancement$$Lambda$3();
    }
    
    @Override
    public Object invoke(final Object o) {
        return enhanceTypeParameterBounds$lambda$14$lambda$13((UnwrappedType)o);
    }
}
