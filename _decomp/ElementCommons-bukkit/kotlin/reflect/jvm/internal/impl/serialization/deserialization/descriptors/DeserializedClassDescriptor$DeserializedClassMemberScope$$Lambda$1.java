// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;

class DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$1 implements Function0
{
    private final DeserializedClassDescriptor.DeserializedClassMemberScope arg$0;
    
    public DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$1(final DeserializedClassDescriptor.DeserializedClassMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return allDescriptors$lambda$2(this.arg$0);
    }
}
