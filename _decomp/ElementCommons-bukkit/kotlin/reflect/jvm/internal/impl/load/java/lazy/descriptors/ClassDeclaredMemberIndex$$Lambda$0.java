// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.jvm.functions.Function1;

class ClassDeclaredMemberIndex$$Lambda$0 implements Function1
{
    private final ClassDeclaredMemberIndex arg$0;
    
    public ClassDeclaredMemberIndex$$Lambda$0(final ClassDeclaredMemberIndex arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return methodFilter$lambda$0(this.arg$0, (JavaMethod)o);
    }
}
