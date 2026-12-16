// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeIntersectionScope$$Lambda$2 implements Function1
{
    public static final TypeIntersectionScope$$Lambda$2 INSTANCE;
    
    public TypeIntersectionScope$$Lambda$2() {
    }
    
    static {
        INSTANCE = new TypeIntersectionScope$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getContributedDescriptors$lambda$3((CallableDescriptor)o);
    }
}
