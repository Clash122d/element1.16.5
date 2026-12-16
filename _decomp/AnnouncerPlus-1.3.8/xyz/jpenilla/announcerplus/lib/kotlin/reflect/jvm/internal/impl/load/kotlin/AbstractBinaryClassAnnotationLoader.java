// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader;

@SourceDebugExtension({ "SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,338:1\n1557#2:339\n1628#2,3:340\n1557#2:343\n1628#2,3:344\n*S KotlinDebug\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader\n*L\n197#1:339\n197#1:340,3\n201#1:343\n201#1:344,3\n*E\n" })
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends AnnotationsContainer<? extends A>> implements AnnotationLoader<A>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final KotlinClassFinder kotlinClassFinder;
    
    public AbstractBinaryClassAnnotationLoader(@NotNull final KotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "xyz.jpenilla.announcerplus.lib.kotlinClassFinder");
        this.kotlinClassFinder = kotlinClassFinder;
    }
    
    @NotNull
    protected final KotlinClassFinder getKotlinClassFinder() {
        return this.kotlinClassFinder;
    }
    
    @NotNull
    public abstract JvmMetadataVersion getJvmMetadataVersion();
    
    @NotNull
    protected abstract S getAnnotationsContainer(@NotNull final KotlinJvmBinaryClass p0);
    
    @Nullable
    protected abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(@NotNull final ClassId p0, @NotNull final SourceElement p1, @NotNull final List<A> p2);
    
    @NotNull
    @Override
    public abstract A loadAnnotation(@NotNull final ProtoBuf.Annotation p0, @NotNull final NameResolver p1);
    
    @Nullable
    protected final KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotationIfNotSpecial(@NotNull final ClassId annotationClassId, @NotNull final SourceElement source, @NotNull final List<A> result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        if (SpecialJvmAnnotations.INSTANCE.getSPECIAL_ANNOTATIONS().contains(annotationClassId)) {
            return null;
        }
        return this.loadAnnotation(annotationClassId, source, result);
    }
    
    private final KotlinJvmBinaryClass toBinaryClass(final ProtoContainer.Class $this$toBinaryClass) {
        final SourceElement source = $this$toBinaryClass.getSource();
        final KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = (source instanceof KotlinJvmBinarySourceElement) ? ((KotlinJvmBinarySourceElement)source) : null;
        return (kotlinJvmBinarySourceElement != null) ? kotlinJvmBinarySourceElement.getBinaryClass() : null;
    }
    
    @Nullable
    protected byte[] getCachedFileContent(@NotNull final KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "xyz.jpenilla.announcerplus.lib.kotlinClass");
        return null;
    }
    
    @NotNull
    @Override
    public List<A> loadClassAnnotations(@NotNull final ProtoContainer.Class container) {
        Intrinsics.checkNotNullParameter(container, "container");
        final KotlinJvmBinaryClass binaryClass = this.toBinaryClass(container);
        if (binaryClass == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + container.debugFqName()).toString());
        }
        final KotlinJvmBinaryClass kotlinClass = binaryClass;
        final ArrayList result = new ArrayList(1);
        kotlinClass.loadClassAnnotations((KotlinJvmBinaryClass.AnnotationVisitor)new AbstractBinaryClassAnnotationLoader$loadClassAnnotations.AbstractBinaryClassAnnotationLoader$loadClassAnnotations$1(this, result), this.getCachedFileContent(kotlinClass));
        return result;
    }
    
    @NotNull
    @Override
    public List<A> loadCallableAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return this.loadPropertyAnnotations(container, (ProtoBuf.Property)proto, PropertyRelatedElement.PROPERTY);
        }
        final MemberSignature callableSignature$default = getCallableSignature$default(this, proto, container.getNameResolver(), container.getTypeTable(), kind, false, 16, null);
        if (callableSignature$default == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final MemberSignature signature = callableSignature$default;
        return findClassAndLoadMemberAnnotations$default(this, container, signature, false, false, null, false, 60, null);
    }
    
    @NotNull
    @Override
    public List<A> loadPropertyBackingFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return this.loadPropertyAnnotations(container, proto, PropertyRelatedElement.BACKING_FIELD);
    }
    
    @NotNull
    @Override
    public List<A> loadPropertyDelegateFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return this.loadPropertyAnnotations(container, proto, PropertyRelatedElement.DELEGATE_FIELD);
    }
    
    private final List<A> loadPropertyAnnotations(final ProtoContainer container, final ProtoBuf.Property proto, final PropertyRelatedElement element) {
        final Boolean value = Flags.IS_CONST.get(proto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        final boolean isConst = value;
        final boolean isMovedFromInterfaceCompanion = JvmProtoBufUtil.isMovedFromInterfaceCompanion(proto);
        if (element == PropertyRelatedElement.PROPERTY) {
            final MemberSignature propertySignature$default = AbstractBinaryClassAnnotationLoaderKt.getPropertySignature$default(proto, container.getNameResolver(), container.getTypeTable(), false, true, false, 40, null);
            if (propertySignature$default == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            final MemberSignature syntheticFunctionSignature = propertySignature$default;
            return findClassAndLoadMemberAnnotations$default(this, container, syntheticFunctionSignature, true, false, isConst, isMovedFromInterfaceCompanion, 8, null);
        }
        else {
            final MemberSignature propertySignature$default2 = AbstractBinaryClassAnnotationLoaderKt.getPropertySignature$default(proto, container.getNameResolver(), container.getTypeTable(), true, false, false, 48, null);
            if (propertySignature$default2 == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            final MemberSignature fieldSignature = propertySignature$default2;
            final boolean isDelegated = StringsKt__StringsKt.contains$default(fieldSignature.getSignature(), "$delegate", false, 2, null);
            if (isDelegated != (element == PropertyRelatedElement.DELEGATE_FIELD)) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return this.findClassAndLoadMemberAnnotations(container, fieldSignature, true, true, isConst, isMovedFromInterfaceCompanion);
        }
    }
    
    @NotNull
    @Override
    public List<A> loadEnumEntryAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.EnumEntry proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        final MemberSignature signature = MemberSignature.Companion.fromFieldNameAndDesc(container.getNameResolver().getString(proto.getName()), ClassMapperLite.mapClass(((ProtoContainer.Class)container).getClassId().asString()));
        return findClassAndLoadMemberAnnotations$default(this, container, signature, false, false, null, false, 60, null);
    }
    
    private final List<A> findClassAndLoadMemberAnnotations(final ProtoContainer container, final MemberSignature signature, final boolean property, final boolean field, final Boolean isConst, final boolean isMovedFromInterfaceCompanion) {
        final KotlinJvmBinaryClass classWithAnnotationsAndInitializers = this.findClassWithAnnotationsAndInitializers(container, AbstractBinaryClassAnnotationLoader.Companion.getSpecialCaseContainerClass(container, property, field, isConst, isMovedFromInterfaceCompanion, this.kotlinClassFinder, this.getJvmMetadataVersion()));
        if (classWithAnnotationsAndInitializers == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final KotlinJvmBinaryClass kotlinClass = classWithAnnotationsAndInitializers;
        List<A> emptyList;
        if ((emptyList = (List)this.getAnnotationsContainer(kotlinClass).getMemberAnnotations().get(signature)) == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return emptyList;
    }
    
    static /* synthetic */ List findClassAndLoadMemberAnnotations$default(final AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, final ProtoContainer container, final MemberSignature signature, boolean property, boolean field, Boolean isConst, boolean isMovedFromInterfaceCompanion, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((n & 0x4) != 0x0) {
            property = false;
        }
        if ((n & 0x8) != 0x0) {
            field = false;
        }
        if ((n & 0x10) != 0x0) {
            isConst = null;
        }
        if ((n & 0x20) != 0x0) {
            isMovedFromInterfaceCompanion = false;
        }
        return abstractBinaryClassAnnotationLoader.findClassAndLoadMemberAnnotations(container, signature, property, field, isConst, isMovedFromInterfaceCompanion);
    }
    
    @NotNull
    @Override
    public List<A> loadValueParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite callableProto, @NotNull final AnnotatedCallableKind kind, final int parameterIndex, @NotNull final ProtoBuf.ValueParameter proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        final MemberSignature methodSignature = getCallableSignature$default(this, callableProto, container.getNameResolver(), container.getTypeTable(), kind, false, 16, null);
        if (methodSignature != null) {
            final int index = parameterIndex + this.computeJvmParameterIndexShift(container, callableProto);
            final MemberSignature paramSignature = MemberSignature.Companion.fromMethodSignatureAndParameterIndex(methodSignature, index);
            return findClassAndLoadMemberAnnotations$default(this, container, paramSignature, false, false, null, false, 60, null);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    private final int computeJvmParameterIndexShift(final ProtoContainer container, final MessageLite message) {
        int n;
        if (message instanceof ProtoBuf.Function) {
            n = (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Function)message) ? 1 : 0);
        }
        else if (message instanceof ProtoBuf.Property) {
            n = (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Property)message) ? 1 : 0);
        }
        else {
            if (!(message instanceof ProtoBuf.Constructor)) {
                throw new UnsupportedOperationException("Unsupported message: " + message.getClass());
            }
            Intrinsics.checkNotNull(container, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            n = ((((ProtoContainer.Class)container).getKind() == ProtoBuf.Class.Kind.ENUM_CLASS) ? 2 : (((ProtoContainer.Class)container).isInner() ? 1 : 0));
        }
        return n;
    }
    
    @NotNull
    @Override
    public List<A> loadExtensionReceiverParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        final MemberSignature methodSignature = getCallableSignature$default(this, proto, container.getNameResolver(), container.getTypeTable(), kind, false, 16, null);
        if (methodSignature != null) {
            final MemberSignature paramSignature = MemberSignature.Companion.fromMethodSignatureAndParameterIndex(methodSignature, 0);
            return findClassAndLoadMemberAnnotations$default(this, container, paramSignature, false, false, null, false, 60, null);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<A> loadTypeAnnotations(@NotNull final ProtoBuf.Type proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc_w           "nameResolver"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_1         /* proto */
        //    14: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.typeAnnotation:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    20: dup            
        //    21: ldc_w           "getExtension(...)"
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: astore_3        /* $this$map$iv */
        //    31: iconst_0       
        //    32: istore          $i$f$map
        //    34: aload_3         /* $this$map$iv */
        //    35: astore          5
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: aload_3         /* $this$map$iv */
        //    42: bipush          10
        //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    47: invokespecial   java/util/ArrayList.<init>:(I)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$mapTo
        //    58: aload           $this$mapTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          8
        //    67: aload           8
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            124
        //    77: aload           8
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          item$iv$iv
        //    86: aload           destination$iv$iv
        //    88: aload           item$iv$iv
        //    90: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    93: astore          10
        //    95: astore          12
        //    97: iconst_0       
        //    98: istore          $i$a$-map-AbstractBinaryClassAnnotationLoader$loadTypeAnnotations$1
        //   100: aload_0         /* this */
        //   101: aload           it
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   106: aload           it
        //   108: aload_2         /* nameResolver */
        //   109: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   112: aload           12
        //   114: swap           
        //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: goto            67
        //   124: aload           destination$iv$iv
        //   126: checkcast       Ljava/util/List;
        //   129: nop            
        //   130: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 02 FF 00 43 00 09 07 00 02 00 07 01 69 00 00 00 07 01 ED 00 07 01 F3 00 00 FF 00 38 00 07 00 00 00 00 00 00 07 01 ED 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadTypeParameterAnnotations(@NotNull final ProtoBuf.TypeParameter proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc_w           "nameResolver"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_1         /* proto */
        //    14: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.typeParameterAnnotation:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    20: dup            
        //    21: ldc_w           "getExtension(...)"
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: astore_3        /* $this$map$iv */
        //    31: iconst_0       
        //    32: istore          $i$f$map
        //    34: aload_3         /* $this$map$iv */
        //    35: astore          5
        //    37: new             Ljava/util/ArrayList;
        //    40: dup            
        //    41: aload_3         /* $this$map$iv */
        //    42: bipush          10
        //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    47: invokespecial   java/util/ArrayList.<init>:(I)V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: iconst_0       
        //    56: istore          $i$f$mapTo
        //    58: aload           $this$mapTo$iv$iv
        //    60: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    65: astore          8
        //    67: aload           8
        //    69: invokeinterface java/util/Iterator.hasNext:()Z
        //    74: ifeq            124
        //    77: aload           8
        //    79: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    84: astore          item$iv$iv
        //    86: aload           destination$iv$iv
        //    88: aload           item$iv$iv
        //    90: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    93: astore          10
        //    95: astore          12
        //    97: iconst_0       
        //    98: istore          $i$a$-map-AbstractBinaryClassAnnotationLoader$loadTypeParameterAnnotations$1
        //   100: aload_0         /* this */
        //   101: aload           it
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   106: aload           it
        //   108: aload_2         /* nameResolver */
        //   109: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/AbstractBinaryClassAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   112: aload           12
        //   114: swap           
        //   115: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: goto            67
        //   124: aload           destination$iv$iv
        //   126: checkcast       Ljava/util/List;
        //   129: nop            
        //   130: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 02 FF 00 43 00 09 07 00 02 00 07 01 69 00 00 00 07 01 ED 00 07 01 F3 00 00 FF 00 38 00 07 00 00 00 00 00 00 07 01 ED 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    protected final KotlinJvmBinaryClass findClassWithAnnotationsAndInitializers(@NotNull final ProtoContainer container, @Nullable final KotlinJvmBinaryClass specialCase) {
        Intrinsics.checkNotNullParameter(container, "container");
        KotlinJvmBinaryClass kotlinJvmBinaryClass = specialCase;
        if (specialCase == null) {
            kotlinJvmBinaryClass = ((container instanceof ProtoContainer.Class) ? this.toBinaryClass((ProtoContainer.Class)container) : null);
        }
        return kotlinJvmBinaryClass;
    }
    
    @Nullable
    protected final MemberSignature getCallableSignature(@NotNull final MessageLite proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final AnnotatedCallableKind kind, final boolean requireHasFieldFlagForField) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        MemberSignature memberSignature;
        if (proto instanceof ProtoBuf.Constructor) {
            final MemberSignature.Companion companion = MemberSignature.Companion;
            final JvmMemberSignature.Method jvmConstructorSignature = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)proto, nameResolver, typeTable);
            if (jvmConstructorSignature == null) {
                return null;
            }
            memberSignature = companion.fromJvmMemberSignature(jvmConstructorSignature);
        }
        else if (proto instanceof ProtoBuf.Function) {
            final MemberSignature.Companion companion2 = MemberSignature.Companion;
            final JvmMemberSignature.Method jvmMethodSignature = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)proto, nameResolver, typeTable);
            if (jvmMethodSignature == null) {
                return null;
            }
            memberSignature = companion2.fromJvmMemberSignature(jvmMethodSignature);
        }
        else if (proto instanceof ProtoBuf.Property) {
            final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)proto;
            final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            final JvmProtoBuf.JvmPropertySignature jvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
            if (jvmPropertySignature == null) {
                return null;
            }
            final JvmProtoBuf.JvmPropertySignature signature = jvmPropertySignature;
            memberSignature = switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1 -> {
                    if (signature.hasGetter()) {
                        final MemberSignature.Companion companion3 = MemberSignature.Companion;
                        final JvmProtoBuf.JvmMethodSignature getter = signature.getGetter();
                        Intrinsics.checkNotNullExpressionValue(getter, "getGetter(...)");
                        yield companion3.fromMethod(nameResolver, getter);
                    }
                    yield null;
                }
                case 2 -> {
                    if (signature.hasSetter()) {
                        final MemberSignature.Companion companion4 = MemberSignature.Companion;
                        final JvmProtoBuf.JvmMethodSignature setter = signature.getSetter();
                        Intrinsics.checkNotNullExpressionValue(setter, "getSetter(...)");
                        yield companion4.fromMethod(nameResolver, setter);
                    }
                    yield null;
                }
                case 3 -> AbstractBinaryClassAnnotationLoaderKt.getPropertySignature((ProtoBuf.Property)proto, nameResolver, typeTable, true, true, requireHasFieldFlagForField);
                default -> null;
            };
        }
        else {
            memberSignature = null;
        }
        return memberSignature;
    }
    
    public static /* synthetic */ MemberSignature getCallableSignature$default(final AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, final MessageLite proto, final NameResolver nameResolver, final TypeTable typeTable, final AnnotatedCallableKind kind, boolean requireHasFieldFlagForField, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((n & 0x10) != 0x0) {
            requireHasFieldFlagForField = false;
        }
        return abstractBinaryClassAnnotationLoader.getCallableSignature(proto, nameResolver, typeTable, kind, requireHasFieldFlagForField);
    }
    
    protected final boolean isImplicitRepeatableContainer(@NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (classId.getOuterClassId() == null || !Intrinsics.areEqual(classId.getShortClassName().asString(), "Container")) {
            return false;
        }
        final KotlinJvmBinaryClass klass = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, classId, this.getJvmMetadataVersion());
        return klass != null && SpecialJvmAnnotations.INSTANCE.isAnnotatedWithContainerMetaAnnotation(klass);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    private enum PropertyRelatedElement
    {
        PROPERTY, 
        BACKING_FIELD, 
        DELEGATE_FIELD;
        
        private static final /* synthetic */ PropertyRelatedElement[] $VALUES;
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])PropertyRelatedElement.$VALUES);
        }
    }
    
    public abstract static class AnnotationsContainer<A>
    {
        @NotNull
        public abstract Map<MemberSignature, List<A>> getMemberAnnotations();
    }
    
    @SourceDebugExtension({ "SMAP\nAbstractBinaryClassAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractBinaryClassAnnotationLoader.kt\norg/jetbrains/kotlin/load/kotlin/AbstractBinaryClassAnnotationLoader$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final KotlinJvmBinaryClass getSpecialCaseContainerClass(@NotNull final ProtoContainer container, final boolean property, final boolean field, @Nullable final Boolean isConst, final boolean isMovedFromInterfaceCompanion, @NotNull final KotlinClassFinder kotlinClassFinder, @NotNull final JvmMetadataVersion jvmMetadataVersion) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(kotlinClassFinder, "xyz.jpenilla.announcerplus.lib.kotlinClassFinder");
            Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
            if (property) {
                if (isConst == null) {
                    final int n = 0;
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof ProtoContainer.Class && ((ProtoContainer.Class)container).getKind() == ProtoBuf.Class.Kind.INTERFACE) {
                    final ClassId classId = ((ProtoContainer.Class)container).getClassId();
                    final Name identifier = Name.identifier("DefaultImpls");
                    Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
                    return KotlinClassFinderKt.findKotlinClass(kotlinClassFinder, classId.createNestedClassId(identifier), jvmMetadataVersion);
                }
                if (isConst && container instanceof ProtoContainer.Package) {
                    final SourceElement source = container.getSource();
                    final JvmPackagePartSource jvmPackagePartSource2 = (source instanceof JvmPackagePartSource) ? ((JvmPackagePartSource)source) : null;
                    final JvmClassName facadeClassName = (jvmPackagePartSource2 != null) ? jvmPackagePartSource2.getFacadeClassName() : null;
                    if (facadeClassName != null) {
                        final ClassId.Companion companion = ClassId.Companion;
                        final String internalName = facadeClassName.getInternalName();
                        Intrinsics.checkNotNullExpressionValue(internalName, "getInternalName(...)");
                        return KotlinClassFinderKt.findKotlinClass(kotlinClassFinder, companion.topLevel(new FqName(StringsKt__StringsJVMKt.replace$default(internalName, '/', '.', false, 4, null))), jvmMetadataVersion);
                    }
                }
            }
            if (field && container instanceof ProtoContainer.Class && ((ProtoContainer.Class)container).getKind() == ProtoBuf.Class.Kind.COMPANION_OBJECT) {
                final ProtoContainer.Class outerClass = ((ProtoContainer.Class)container).getOuterClass();
                if (outerClass != null && (outerClass.getKind() == ProtoBuf.Class.Kind.CLASS || outerClass.getKind() == ProtoBuf.Class.Kind.ENUM_CLASS || (isMovedFromInterfaceCompanion && (outerClass.getKind() == ProtoBuf.Class.Kind.INTERFACE || outerClass.getKind() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)))) {
                    final SourceElement source2 = outerClass.getSource();
                    final KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = (source2 instanceof KotlinJvmBinarySourceElement) ? ((KotlinJvmBinarySourceElement)source2) : null;
                    return (kotlinJvmBinarySourceElement != null) ? kotlinJvmBinarySourceElement.getBinaryClass() : null;
                }
            }
            if (container instanceof ProtoContainer.Package && container.getSource() instanceof JvmPackagePartSource) {
                final SourceElement source3 = container.getSource();
                Intrinsics.checkNotNull(source3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                final JvmPackagePartSource jvmPackagePartSource = (JvmPackagePartSource)source3;
                KotlinJvmBinaryClass kotlinJvmBinaryClass;
                if ((kotlinJvmBinaryClass = jvmPackagePartSource.getKnownJvmBinaryClass()) == null) {
                    kotlinJvmBinaryClass = KotlinClassFinderKt.findKotlinClass(kotlinClassFinder, jvmPackagePartSource.getClassId(), jvmMetadataVersion);
                }
                return kotlinJvmBinaryClass;
            }
            return null;
        }
    }
}
