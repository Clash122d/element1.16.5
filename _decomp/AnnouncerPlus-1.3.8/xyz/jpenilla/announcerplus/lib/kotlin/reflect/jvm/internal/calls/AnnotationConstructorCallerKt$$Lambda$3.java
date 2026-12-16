// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AnnotationConstructorCallerKt$$Lambda$3 implements Function1
{
    public static final AnnotationConstructorCallerKt$$Lambda$3 INSTANCE;
    
    public AnnotationConstructorCallerKt$$Lambda$3() {
    }
    
    static {
        INSTANCE = new AnnotationConstructorCallerKt$$Lambda$3();
    }
    
    @Override
    public Object invoke(final Object o) {
        return createAnnotationInstance$lambda$7$lambda$6$lambda$5((Map.Entry)o);
    }
}
