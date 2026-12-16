// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedClassDescriptor$$Lambda$1 implements Function0
{
    private final DeserializedClassDescriptor arg$0;
    
    public DeserializedClassDescriptor$$Lambda$1(final DeserializedClassDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return constructors$lambda$1(this.arg$0);
    }
}
