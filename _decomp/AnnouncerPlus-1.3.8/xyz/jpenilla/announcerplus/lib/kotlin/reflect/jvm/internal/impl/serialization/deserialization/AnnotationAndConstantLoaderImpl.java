// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class AnnotationAndConstantLoaderImpl extends AbstractAnnotationLoader<AnnotationDescriptor> implements AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>>
{
    @NotNull
    private final AnnotationDeserializer deserializer;
    
    public AnnotationAndConstantLoaderImpl(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses, @NotNull final SerializerExtensionProtocol protocol) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        super(protocol);
        this.deserializer = new AnnotationDeserializer(module, notFoundClasses);
    }
    
    @NotNull
    @Override
    public AnnotationDescriptor loadAnnotation(@NotNull final ProtoBuf.Annotation proto, @NotNull final NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        return this.deserializer.deserializeAnnotation(proto, nameResolver);
    }
    
    @Nullable
    @Override
    public ConstantValue<?> loadPropertyConstant(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto, @NotNull final KotlinType expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        final ProtoBuf.Annotation.Argument.Value value2 = ProtoBufUtilKt.getExtensionOrNull(proto, this.getProtocol().getCompileTimeValue());
        if (value2 == null) {
            return null;
        }
        final ProtoBuf.Annotation.Argument.Value value = value2;
        return this.deserializer.resolveValue(expectedType, value, container.getNameResolver());
    }
    
    @Nullable
    @Override
    public ConstantValue<?> loadAnnotationDefaultValue(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto, @NotNull final KotlinType expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return null;
    }
}
