// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;

class AbstractAnnotationTypeQualifierResolver$$Lambda$1 implements Function1
{
    public static final AbstractAnnotationTypeQualifierResolver$$Lambda$1 INSTANCE;
    
    public AbstractAnnotationTypeQualifierResolver$$Lambda$1() {
    }
    
    static {
        INSTANCE = new AbstractAnnotationTypeQualifierResolver$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return extractDefaultQualifiers$lambda$16(o);
    }
}
