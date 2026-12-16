// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.functions.Function1;

class DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$0 implements Function1
{
    private final DeserializedClassDescriptor.EnumEntryClassDescriptors arg$0;
    private final DeserializedClassDescriptor arg$1;
    
    public DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$0(final DeserializedClassDescriptor.EnumEntryClassDescriptors arg$0, final DeserializedClassDescriptor arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o) {
        return enumEntryByName$lambda$3(this.arg$0, this.arg$1, (Name)o);
    }
}
