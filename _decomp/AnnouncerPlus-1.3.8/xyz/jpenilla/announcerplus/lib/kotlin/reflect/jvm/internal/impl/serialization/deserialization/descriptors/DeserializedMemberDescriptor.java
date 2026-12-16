// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;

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
