// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;

class LazyJavaStaticClassScope$$Lambda$2 implements Function1
{
    private final Name arg$0;
    
    public LazyJavaStaticClassScope$$Lambda$2(final Name arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return computeNonDeclaredProperties$lambda$4(this.arg$0, (MemberScope)o);
    }
}
