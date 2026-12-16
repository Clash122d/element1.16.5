// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedClassDescriptor$$Lambda$2 implements Function0
{
    private final DeserializedClassDescriptor arg$0;
    
    public DeserializedClassDescriptor$$Lambda$2(final DeserializedClassDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return companionObjectDescriptor$lambda$2(this.arg$0);
    }
}
