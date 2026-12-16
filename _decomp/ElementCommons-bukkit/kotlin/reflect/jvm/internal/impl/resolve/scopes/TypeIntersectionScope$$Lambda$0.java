// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.jvm.functions.Function1;

class TypeIntersectionScope$$Lambda$0 implements Function1
{
    public static final TypeIntersectionScope$$Lambda$0 INSTANCE;
    
    public TypeIntersectionScope$$Lambda$0() {
    }
    
    static {
        INSTANCE = new TypeIntersectionScope$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getContributedFunctions$lambda$0((SimpleFunctionDescriptor)o);
    }
}
