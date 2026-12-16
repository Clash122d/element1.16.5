// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;

class DeserializedMemberScope$OptimizedImplementation$$Lambda$1 implements Function1
{
    private final DeserializedMemberScope.OptimizedImplementation arg$0;
    
    public DeserializedMemberScope$OptimizedImplementation$$Lambda$1(final DeserializedMemberScope.OptimizedImplementation arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return properties$lambda$6(this.arg$0, (Name)o);
    }
}
