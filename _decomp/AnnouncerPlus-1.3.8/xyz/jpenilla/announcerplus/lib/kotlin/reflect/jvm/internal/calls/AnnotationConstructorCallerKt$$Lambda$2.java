// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import java.util.Map;
import java.lang.reflect.InvocationHandler;

class AnnotationConstructorCallerKt$$Lambda$2 implements InvocationHandler
{
    private final Class arg$0;
    private final Map arg$1;
    private final Lazy arg$2;
    private final Lazy arg$3;
    private final List arg$4;
    
    public AnnotationConstructorCallerKt$$Lambda$2(final Class arg$0, final Map arg$2, final Lazy arg$3, final Lazy arg$4, final List arg$5) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
        this.arg$4 = arg$5;
    }
    
    @Override
    public Object invoke(final Object o, final Method method, final Object[] array) {
        return createAnnotationInstance$lambda$9(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4, o, method, array);
    }
}
