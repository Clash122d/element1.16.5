// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$2 implements Function0
{
    private final DeserializedClassDescriptor.DeserializedClassMemberScope arg$0;
    
    public DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$2(final DeserializedClassDescriptor.DeserializedClassMemberScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return refinedSupertypes$lambda$3(this.arg$0);
    }
}
