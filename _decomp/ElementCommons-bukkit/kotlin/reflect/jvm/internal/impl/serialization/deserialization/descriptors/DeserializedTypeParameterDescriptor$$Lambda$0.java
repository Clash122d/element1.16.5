// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedTypeParameterDescriptor$$Lambda$0 implements Function0
{
    private final DeserializedTypeParameterDescriptor arg$0;
    
    public DeserializedTypeParameterDescriptor$$Lambda$0(final DeserializedTypeParameterDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return annotations$lambda$0(this.arg$0);
    }
}
