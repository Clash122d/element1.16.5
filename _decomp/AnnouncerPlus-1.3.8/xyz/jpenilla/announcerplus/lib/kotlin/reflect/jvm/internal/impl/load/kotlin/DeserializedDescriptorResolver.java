// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDeserializedDescriptorResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n125#1,14:154\n125#1,14:168\n1#2:182\n*S KotlinDebug\n*F\n+ 1 DeserializedDescriptorResolver.kt\norg/jetbrains/kotlin/load/kotlin/DeserializedDescriptorResolver\n*L\n56#1:154,14\n68#1:168,14\n*E\n" })
public final class DeserializedDescriptorResolver
{
    @NotNull
    public static final Companion Companion;
    public DeserializationComponents components;
    @NotNull
    private static final Set<KotlinClassHeader.Kind> KOTLIN_CLASS;
    @NotNull
    private static final Set<KotlinClassHeader.Kind> KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART;
    @NotNull
    private static final JvmMetadataVersion KOTLIN_1_1_EAP_METADATA_VERSION;
    @NotNull
    private static final JvmMetadataVersion KOTLIN_1_3_M1_METADATA_VERSION;
    @NotNull
    private static final JvmMetadataVersion KOTLIN_1_3_RC_METADATA_VERSION;
    
    @NotNull
    public final DeserializationComponents getComponents() {
        final DeserializationComponents components = this.components;
        if (components != null) {
            return components;
        }
        Intrinsics.throwUninitializedPropertyAccessException("components");
        return null;
    }
    
    public final void setComponents(@NotNull final DeserializationComponents <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.components = <set-?>;
    }
    
    private final JvmMetadataVersion getOwnMetadataVersion() {
        return DeserializationHelpersKt.jvmMetadataVersionOrDefault(this.getComponents().getConfiguration());
    }
    
    public final void setComponents(@NotNull final DeserializationComponentsForJava components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.setComponents(components.getComponents());
    }
    
    private final boolean getSkipMetadataVersionCheck() {
        return this.getComponents().getConfiguration().getSkipMetadataVersionCheck();
    }
    
    @Nullable
    public final ClassDescriptor resolveClass(@NotNull final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "xyz.jpenilla.announcerplus.lib.kotlinClass");
        final ClassData classData$descriptors_jvm = this.readClassData$descriptors_jvm(kotlinClass);
        if (classData$descriptors_jvm == null) {
            return null;
        }
        final ClassData classData = classData$descriptors_jvm;
        return this.getComponents().getClassDeserializer().deserializeClass(kotlinClass.getClassId(), classData);
    }
    
    @Nullable
    public final ClassData readClassData$descriptors_jvm(@NotNull final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "xyz.jpenilla.announcerplus.lib.kotlinClass");
        final String[] data2 = this.readData(kotlinClass, DeserializedDescriptorResolver.KOTLIN_CLASS);
        if (data2 == null) {
            return null;
        }
        final String[] data = data2;
        final String[] strings2 = kotlinClass.getClassHeader().getStrings();
        if (strings2 == null) {
            return null;
        }
        final String[] strings = strings2;
        final DeserializedDescriptorResolver this_$iv = this;
        final int $i$f$parseProto = 0;
        Pair<JvmNameResolver, ProtoBuf.Class> pair;
        try {
            Pair<JvmNameResolver, ProtoBuf.Class> classData;
            try {
                final int n = 0;
                classData = JvmProtoBufUtil.readClassDataFrom(data, strings);
            }
            catch (final InvalidProtocolBufferException e$iv) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e$iv);
            }
            pair = classData;
        }
        catch (final Throwable e$iv2) {
            if (this_$iv.getSkipMetadataVersionCheck() || kotlinClass.getClassHeader().getMetadataVersion().isCompatible(this_$iv.getOwnMetadataVersion())) {
                throw e$iv2;
            }
            pair = null;
        }
        final Pair<JvmNameResolver, ProtoBuf.Class> pair2 = pair;
        if (pair2 == null) {
            return null;
        }
        final Pair<JvmNameResolver, ProtoBuf.Class> pair3 = pair2;
        final JvmNameResolver nameResolver = pair3.component1();
        final ProtoBuf.Class classProto = pair3.component2();
        final KotlinJvmBinarySourceElement source = new KotlinJvmBinarySourceElement(kotlinClass, this.getIncompatibility(kotlinClass), this.isPreReleaseInvisible(kotlinClass), this.getAbiStability(kotlinClass));
        return new ClassData(nameResolver, classProto, kotlinClass.getClassHeader().getMetadataVersion(), source);
    }
    
    @Nullable
    public final MemberScope createKotlinPackagePartScope(@NotNull final PackageFragmentDescriptor descriptor, @NotNull final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(kotlinClass, "xyz.jpenilla.announcerplus.lib.kotlinClass");
        final String[] data2 = this.readData(kotlinClass, DeserializedDescriptorResolver.KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART);
        if (data2 == null) {
            return null;
        }
        final String[] data = data2;
        final String[] strings2 = kotlinClass.getClassHeader().getStrings();
        if (strings2 == null) {
            return null;
        }
        final String[] strings = strings2;
        final DeserializedDescriptorResolver this_$iv = this;
        final int $i$f$parseProto = 0;
        Pair<JvmNameResolver, ProtoBuf.Package> pair;
        try {
            Pair<JvmNameResolver, ProtoBuf.Package> packageData;
            try {
                final int n = 0;
                packageData = JvmProtoBufUtil.readPackageDataFrom(data, strings);
            }
            catch (final InvalidProtocolBufferException e$iv) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e$iv);
            }
            pair = packageData;
        }
        catch (final Throwable e$iv2) {
            if (this_$iv.getSkipMetadataVersionCheck() || kotlinClass.getClassHeader().getMetadataVersion().isCompatible(this_$iv.getOwnMetadataVersion())) {
                throw e$iv2;
            }
            pair = null;
        }
        final Pair<JvmNameResolver, ProtoBuf.Package> pair2 = pair;
        if (pair2 == null) {
            return null;
        }
        final Pair<JvmNameResolver, ProtoBuf.Package> pair3 = pair2;
        final JvmNameResolver nameResolver = pair3.component1();
        final ProtoBuf.Package packageProto = pair3.component2();
        final JvmPackagePartSource source = new JvmPackagePartSource(kotlinClass, packageProto, nameResolver, this.getIncompatibility(kotlinClass), this.isPreReleaseInvisible(kotlinClass), this.getAbiStability(kotlinClass));
        return new DeserializedPackageMemberScope(descriptor, packageProto, nameResolver, kotlinClass.getClassHeader().getMetadataVersion(), source, this.getComponents(), "scope for " + source + " in " + descriptor, DeserializedDescriptorResolver$$Lambda$0.INSTANCE);
    }
    
    private final IncompatibleVersionErrorData<JvmMetadataVersion> getIncompatibility(final KotlinJvmBinaryClass $this$incompatibility) {
        if (this.getSkipMetadataVersionCheck() || $this$incompatibility.getClassHeader().getMetadataVersion().isCompatible(this.getOwnMetadataVersion())) {
            return null;
        }
        return new IncompatibleVersionErrorData<JvmMetadataVersion>($this$incompatibility.getClassHeader().getMetadataVersion(), JvmMetadataVersion.INSTANCE, this.getOwnMetadataVersion(), this.getOwnMetadataVersion().lastSupportedVersionWithThisLanguageVersion($this$incompatibility.getClassHeader().getMetadataVersion().isStrictSemantics()), $this$incompatibility.getLocation(), $this$incompatibility.getClassId());
    }
    
    private final boolean isPreReleaseInvisible(final KotlinJvmBinaryClass $this$isPreReleaseInvisible) {
        return (this.getComponents().getConfiguration().getReportErrorsOnPreReleaseDependencies() && ($this$isPreReleaseInvisible.getClassHeader().isPreRelease() || Intrinsics.areEqual($this$isPreReleaseInvisible.getClassHeader().getMetadataVersion(), DeserializedDescriptorResolver.KOTLIN_1_1_EAP_METADATA_VERSION))) || this.isCompiledWith13M1($this$isPreReleaseInvisible);
    }
    
    private final boolean isCompiledWith13M1(final KotlinJvmBinaryClass $this$isCompiledWith13M1) {
        return !this.getComponents().getConfiguration().getSkipPrereleaseCheck() && $this$isCompiledWith13M1.getClassHeader().isPreRelease() && Intrinsics.areEqual($this$isCompiledWith13M1.getClassHeader().getMetadataVersion(), DeserializedDescriptorResolver.KOTLIN_1_3_M1_METADATA_VERSION);
    }
    
    private final DeserializedContainerAbiStability getAbiStability(final KotlinJvmBinaryClass $this$abiStability) {
        return this.getComponents().getConfiguration().getAllowUnstableDependencies() ? DeserializedContainerAbiStability.STABLE : ($this$abiStability.getClassHeader().isUnstableJvmIrBinary() ? DeserializedContainerAbiStability.UNSTABLE : DeserializedContainerAbiStability.STABLE);
    }
    
    private final String[] readData(final KotlinJvmBinaryClass kotlinClass, final Set<? extends KotlinClassHeader.Kind> expectedKinds) {
        final KotlinClassHeader header = kotlinClass.getClassHeader();
        String[] data;
        String[] incompatibleData;
        if ((incompatibleData = (data = header.getData())) == null) {
            data = (incompatibleData = header.getIncompatibleData());
        }
        String[] array;
        if (incompatibleData != null) {
            final String[] it = data;
            final int n = 0;
            array = (String[])(expectedKinds.contains(header.getKind()) ? it : null);
        }
        else {
            array = null;
        }
        return array;
    }
    
    private static final Collection createKotlinPackagePartScope$lambda$2() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    public static final /* synthetic */ JvmMetadataVersion access$getKOTLIN_1_3_RC_METADATA_VERSION$cp() {
        return DeserializedDescriptorResolver.KOTLIN_1_3_RC_METADATA_VERSION;
    }
    
    static {
        Companion = new Companion(null);
        KOTLIN_CLASS = SetsKt__SetsJVMKt.setOf(KotlinClassHeader.Kind.CLASS);
        KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART = SetsKt__SetsKt.setOf(new KotlinClassHeader.Kind[] { KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART });
        KOTLIN_1_1_EAP_METADATA_VERSION = new JvmMetadataVersion(new int[] { 1, 1, 2 });
        KOTLIN_1_3_M1_METADATA_VERSION = new JvmMetadataVersion(new int[] { 1, 1, 11 });
        KOTLIN_1_3_RC_METADATA_VERSION = new JvmMetadataVersion(new int[] { 1, 1, 13 });
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final JvmMetadataVersion getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm() {
            return DeserializedDescriptorResolver.access$getKOTLIN_1_3_RC_METADATA_VERSION$cp();
        }
    }
}
