// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;

class LazyJavaClassMemberScope$$Lambda$8 implements Function1
{
    private final LazyJavaClassMemberScope arg$0;
    
    public LazyJavaClassMemberScope$$Lambda$8(final LazyJavaClassMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeNonDeclaredProperties$lambda$37(this.arg$0, (Name)o);
    }
}
