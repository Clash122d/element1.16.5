// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class AnnotationConstructorCallerKt$$Lambda$1 implements Function0
{
    private final Class arg$0;
    private final Map arg$1;
    
    public AnnotationConstructorCallerKt$$Lambda$1(final Class arg$0, final Map arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return createAnnotationInstance$lambda$7(this.arg$0, this.arg$1);
    }
}
