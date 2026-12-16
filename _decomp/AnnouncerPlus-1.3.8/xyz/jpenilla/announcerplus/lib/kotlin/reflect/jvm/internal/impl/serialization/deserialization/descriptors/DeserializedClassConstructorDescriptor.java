// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;

public final class DeserializedClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements DeserializedCallableMemberDescriptor
{
    @NotNull
    private final ProtoBuf.Constructor proto;
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @NotNull
    private final VersionRequirementTable versionRequirementTable;
    @Nullable
    private final DeserializedContainerSource containerSource;
    
    public DeserializedClassConstructorDescriptor(@NotNull final ClassDescriptor containingDeclaration, @Nullable final ConstructorDescriptor original, @NotNull final Annotations annotations, final boolean isPrimary, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final ProtoBuf.Constructor proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final VersionRequirementTable versionRequirementTable, @Nullable final DeserializedContainerSource containerSource, @Nullable final SourceElement source) {
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        SourceElement no_SOURCE = source;
        if (source == null) {
            no_SOURCE = SourceElement.NO_SOURCE;
        }
        super(containingDeclaration, original, annotations, isPrimary, kind, no_SOURCE);
        this.proto = proto;
        this.nameResolver = nameResolver;
        this.typeTable = typeTable;
        this.versionRequirementTable = versionRequirementTable;
        this.containerSource = containerSource;
    }
    
    @NotNull
    @Override
    public ProtoBuf.Constructor getProto() {
        return this.proto;
    }
    
    @NotNull
    @Override
    public NameResolver getNameResolver() {
        return this.nameResolver;
    }
    
    @NotNull
    @Override
    public TypeTable getTypeTable() {
        return this.typeTable;
    }
    
    @NotNull
    public VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable;
    }
    
    @Nullable
    @Override
    public DeserializedContainerSource getContainerSource() {
        return this.containerSource;
    }
    
    @NotNull
    @Override
    protected DeserializedClassConstructorDescriptor createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        final DeserializedClassConstructorDescriptor it = new DeserializedClassConstructorDescriptor((ClassDescriptor)newOwner, (ConstructorDescriptor)original, annotations, super.isPrimary, kind, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource(), source);
        final int n = 0;
        it.setHasStableParameterNames(this.hasStableParameterNames());
        return it;
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isTailrec() {
        return false;
    }
    
    @Override
    public boolean isSuspend() {
        return false;
    }
}
