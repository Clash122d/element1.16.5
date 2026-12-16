// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;

class LazyJavaScope$$Lambda$4 implements Function1
{
    private final LazyJavaScope arg$0;
    
    public LazyJavaScope$$Lambda$4(final LazyJavaScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return functions$lambda$4(this.arg$0, (Name)o);
    }
}
