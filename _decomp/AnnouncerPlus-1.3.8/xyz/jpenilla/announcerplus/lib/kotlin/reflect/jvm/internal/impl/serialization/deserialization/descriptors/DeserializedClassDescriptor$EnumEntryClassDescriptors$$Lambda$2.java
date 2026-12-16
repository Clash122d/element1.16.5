// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$2 implements Function0
{
    private final DeserializedClassDescriptor arg$0;
    private final ProtoBuf.EnumEntry arg$1;
    
    public DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$2(final DeserializedClassDescriptor arg$0, final ProtoBuf.EnumEntry arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke() {
        return enumEntryByName$lambda$3$lambda$2$lambda$1(this.arg$0, this.arg$1);
    }
}
