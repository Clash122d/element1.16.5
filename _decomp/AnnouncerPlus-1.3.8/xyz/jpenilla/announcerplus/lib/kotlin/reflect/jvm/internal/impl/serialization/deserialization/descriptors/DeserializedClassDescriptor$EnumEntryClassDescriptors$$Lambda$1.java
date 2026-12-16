// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$1 implements Function0
{
    private final DeserializedClassDescriptor.EnumEntryClassDescriptors arg$0;
    
    public DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$1(final DeserializedClassDescriptor.EnumEntryClassDescriptors arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return enumMemberNames$lambda$4(this.arg$0);
    }
}
