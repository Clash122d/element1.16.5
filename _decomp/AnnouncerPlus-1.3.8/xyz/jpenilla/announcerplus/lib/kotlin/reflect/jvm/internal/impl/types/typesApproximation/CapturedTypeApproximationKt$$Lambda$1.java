// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class CapturedTypeApproximationKt$$Lambda$1 implements Function1
{
    public static final CapturedTypeApproximationKt$$Lambda$1 INSTANCE;
    
    public CapturedTypeApproximationKt$$Lambda$1() {
    }
    
    static {
        INSTANCE = new CapturedTypeApproximationKt$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return approximateCapturedTypesIfNecessary$lambda$2((UnwrappedType)o);
    }
}
