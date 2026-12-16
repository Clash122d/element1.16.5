// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.jvm.functions.Function1;

class TypeDeserializer$$Lambda$3 implements Function1
{
    private final TypeDeserializer arg$0;
    
    public TypeDeserializer$$Lambda$3(final TypeDeserializer arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return typeConstructor$notFoundClass$lambda$8(this.arg$0, (ProtoBuf.Type)o);
    }
}
