// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.jvm.functions.Function1;

class TypeIntersectionScope$$Lambda$1 implements Function1
{
    public static final TypeIntersectionScope$$Lambda$1 INSTANCE;
    
    public TypeIntersectionScope$$Lambda$1() {
    }
    
    static {
        INSTANCE = new TypeIntersectionScope$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getContributedVariables$lambda$1((PropertyDescriptor)o);
    }
}
