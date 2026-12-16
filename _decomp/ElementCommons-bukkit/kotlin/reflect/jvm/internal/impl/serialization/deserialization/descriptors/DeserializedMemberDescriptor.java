// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;

public interface DeserializedMemberDescriptor extends DeserializedDescriptor, DescriptorWithContainerSource
{
    @NotNull
    MessageLite getProto();
    
    @NotNull
    NameResolver getNameResolver();
    
    @NotNull
    TypeTable getTypeTable();
    
    @Nullable
    DeserializedContainerSource getContainerSource();
}
