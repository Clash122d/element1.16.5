// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;

public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, AnnotationsContainerWithConstants<? extends A, ? extends C>> implements AnnotationAndConstantLoader<A, C>
{
    @NotNull
    private final MemoizedFunctionToNotNull<KotlinJvmBinaryClass, AnnotationsContainerWithConstants<A, C>> storage;
    
    public AbstractBinaryClassAnnotationAndConstantLoader(@NotNull final StorageManager storageManager, @NotNull final KotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "xyz.jpenilla.announcerplus.lib.kotlinClassFinder");
        super(kotlinClassFinder);
        this.storage = storageManager.createMemoizedFunction((Function1<? super KotlinJvmBinaryClass, ? extends AnnotationsContainerWithConstants<A, C>>)new AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$0(this));
    }
    
    @NotNull
    @Override
    protected AnnotationsContainerWithConstants<A, C> getAnnotationsContainer(@NotNull final KotlinJvmBinaryClass binaryClass) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        return this.storage.invoke(binaryClass);
    }
    
    @Nullable
    protected abstract C loadConstant(@NotNull final String p0, @NotNull final Object p1);
    
    @Nullable
    protected abstract C transformToUnsignedConstant(@NotNull final C p0);
    
    @Nullable
    @Override
    public C loadAnnotationDefaultValue(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto, @NotNull final KotlinType expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return this.loadConstantFromProperty(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$1.INSTANCE);
    }
    
    @Nullable
    @Override
    public C loadPropertyConstant(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto, @NotNull final KotlinType expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return this.loadConstantFromProperty(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$2.INSTANCE);
    }
    
    private final C loadConstantFromProperty(final ProtoContainer container, final ProtoBuf.Property proto, final AnnotatedCallableKind annotatedCallableKind, final KotlinType expectedType, final Function2<? super AnnotationsContainerWithConstants<? extends A, ? extends C>, ? super MemberSignature, ? extends C> loader) {
        final KotlinJvmBinaryClass specialCase = AbstractBinaryClassAnnotationLoader.Companion.getSpecialCaseContainerClass(container, true, true, Flags.IS_CONST.get(proto.getFlags()), JvmProtoBufUtil.isMovedFromInterfaceCompanion(proto), this.getKotlinClassFinder(), this.getJvmMetadataVersion());
        final KotlinJvmBinaryClass classWithAnnotationsAndInitializers = this.findClassWithAnnotationsAndInitializers(container, specialCase);
        if (classWithAnnotationsAndInitializers == null) {
            return null;
        }
        final KotlinJvmBinaryClass kotlinClass = classWithAnnotationsAndInitializers;
        final boolean requireHasFieldFlag = kotlinClass.getClassHeader().getMetadataVersion().isAtLeast(DeserializedDescriptorResolver.Companion.getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm());
        final MemberSignature callableSignature = this.getCallableSignature(proto, container.getNameResolver(), container.getTypeTable(), annotatedCallableKind, requireHasFieldFlag);
        if (callableSignature == null) {
            return null;
        }
        final MemberSignature signature = callableSignature;
        final C invoke = (C)loader.invoke(this.storage.invoke(kotlinClass), signature);
        if (invoke == null) {
            return null;
        }
        final Object result = invoke;
        return (C)(UnsignedTypes.isUnsignedType(expectedType) ? this.transformToUnsignedConstant(result) : result);
    }
    
    private final AnnotationsContainerWithConstants<A, C> loadAnnotationsAndInitializers(final KotlinJvmBinaryClass kotlinClass) {
        final HashMap memberAnnotations = new HashMap();
        final HashMap propertyConstants = new HashMap();
        final HashMap annotationParametersDefaultValues = new HashMap();
        kotlinClass.visitMembers((KotlinJvmBinaryClass.MemberVisitor)new AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1(this, memberAnnotations, kotlinClass, annotationParametersDefaultValues, propertyConstants), this.getCachedFileContent(kotlinClass));
        return new AnnotationsContainerWithConstants<A, C>(memberAnnotations, propertyConstants, annotationParametersDefaultValues);
    }
    
    protected final boolean isRepeatableWithImplicitContainer(@NotNull final ClassId annotationClassId, @NotNull final Map<Name, ? extends ConstantValue<?>> arguments) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!Intrinsics.areEqual(annotationClassId, SpecialJvmAnnotations.INSTANCE.getJAVA_LANG_ANNOTATION_REPEATABLE())) {
            return false;
        }
        final ConstantValue<?> value = (ConstantValue<?>)arguments.get(Name.identifier("value"));
        final KClassValue kClassValue = (value instanceof KClassValue) ? ((KClassValue)value) : null;
        if (kClassValue == null) {
            return false;
        }
        final KClassValue containerKClassValue = kClassValue;
        final KClassValue.Value.NormalClass value2 = ((ConstantValue<KClassValue.Value.NormalClass>)containerKClassValue).getValue();
        final KClassValue.Value.NormalClass normalClass2 = (value2 instanceof KClassValue.Value.NormalClass) ? value2 : null;
        if (normalClass2 == null) {
            return false;
        }
        final KClassValue.Value.NormalClass normalClass = normalClass2;
        return this.isImplicitRepeatableContainer(normalClass.getClassId());
    }
    
    private static final AnnotationsContainerWithConstants storage$lambda$0(final AbstractBinaryClassAnnotationAndConstantLoader this$0, final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(kotlinClass, "xyz.jpenilla.announcerplus.lib.kotlinClass");
        return this$0.loadAnnotationsAndInitializers(kotlinClass);
    }
    
    private static final Object loadAnnotationDefaultValue$lambda$1(final AnnotationsContainerWithConstants $this$loadConstantFromProperty, final MemberSignature it) {
        Intrinsics.checkNotNullParameter($this$loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return $this$loadConstantFromProperty.getAnnotationParametersDefaultValues().get(it);
    }
    
    private static final Object loadPropertyConstant$lambda$2(final AnnotationsContainerWithConstants $this$loadConstantFromProperty, final MemberSignature it) {
        Intrinsics.checkNotNullParameter($this$loadConstantFromProperty, "$this$loadConstantFromProperty");
        Intrinsics.checkNotNullParameter(it, "it");
        return $this$loadConstantFromProperty.getPropertyConstants().get(it);
    }
}
