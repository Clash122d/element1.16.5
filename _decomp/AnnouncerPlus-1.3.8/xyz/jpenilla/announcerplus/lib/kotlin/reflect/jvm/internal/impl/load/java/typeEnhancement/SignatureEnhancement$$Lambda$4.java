// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class SignatureEnhancement$$Lambda$4 implements Function1
{
    public static final SignatureEnhancement$$Lambda$4 INSTANCE;
    
    public SignatureEnhancement$$Lambda$4() {
    }
    
    static {
        INSTANCE = new SignatureEnhancement$$Lambda$4();
    }
    
    @Override
    public Object invoke(final Object o) {
        return containsFunctionN$lambda$15((UnwrappedType)o);
    }
}
