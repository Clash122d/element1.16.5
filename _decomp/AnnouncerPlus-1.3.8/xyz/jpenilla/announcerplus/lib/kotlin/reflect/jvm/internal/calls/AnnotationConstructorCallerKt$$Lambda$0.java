// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class AnnotationConstructorCallerKt$$Lambda$0 implements Function0
{
    private final Map arg$0;
    
    public AnnotationConstructorCallerKt$$Lambda$0(final Map arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return createAnnotationInstance$lambda$3(this.arg$0);
    }
}
