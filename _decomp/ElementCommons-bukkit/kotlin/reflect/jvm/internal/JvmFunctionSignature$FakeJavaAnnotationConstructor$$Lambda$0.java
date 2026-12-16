// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;

class JvmFunctionSignature$FakeJavaAnnotationConstructor$$Lambda$0 implements Function1
{
    public static final JvmFunctionSignature$FakeJavaAnnotationConstructor$$Lambda$0 INSTANCE;
    
    public JvmFunctionSignature$FakeJavaAnnotationConstructor$$Lambda$0() {
    }
    
    static {
        INSTANCE = new JvmFunctionSignature$FakeJavaAnnotationConstructor$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return asString$lambda$1((Method)o);
    }
}
