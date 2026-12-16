// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ValueClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlagsUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;

@SourceDebugExtension({ "SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n295#2,2:430\n774#2:432\n865#2,2:433\n1557#2:435\n1628#2,3:436\n1557#2:439\n1628#2,3:440\n1611#2,9:443\n1863#2:452\n1864#2:454\n1620#2:455\n669#2,11:457\n1#3:453\n1#3:456\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor\n*L\n141#1:430,2\n153#1:432\n153#1:433,2\n153#1:435\n153#1:436,3\n159#1:439\n159#1:440,3\n190#1:443,9\n190#1:452\n190#1:454\n190#1:455\n220#1:457,11\n190#1:453\n*E\n" })
public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeserializedDescriptor
{
    @NotNull
    private final ProtoBuf.Class classProto;
    @NotNull
    private final BinaryVersion metadataVersion;
    @NotNull
    private final SourceElement sourceElement;
    @NotNull
    private final ClassId classId;
    @NotNull
    private final Modality modality;
    @NotNull
    private final DescriptorVisibility visibility;
    @NotNull
    private final ClassKind kind;
    @NotNull
    private final DeserializationContext c;
    private final boolean hasEnumEntriesMetadataFlag;
    @NotNull
    private final MemberScopeImpl staticScope;
    @NotNull
    private final DeserializedClassTypeConstructor typeConstructor;
    @NotNull
    private final ScopesHolderForClass<DeserializedClassMemberScope> memberScopeHolder;
    @Nullable
    private final EnumEntryClassDescriptors enumEntries;
    @NotNull
    private final DeclarationDescriptor containingDeclaration;
    @NotNull
    private final NullableLazyValue<ClassConstructorDescriptor> primaryConstructor;
    @NotNull
    private final NotNullLazyValue<Collection<ClassConstructorDescriptor>> constructors;
    @NotNull
    private final NullableLazyValue<ClassDescriptor> companionObjectDescriptor;
    @NotNull
    private final NotNullLazyValue<Collection<ClassDescriptor>> sealedSubclasses;
    @NotNull
    private final NullableLazyValue<ValueClassRepresentation<SimpleType>> valueClassRepresentation;
    @NotNull
    private final ProtoContainer.Class thisAsProtoContainer;
    @NotNull
    private final Annotations annotations;
    
    public DeserializedClassDescriptor(@NotNull final DeserializationContext outerContext, @NotNull final ProtoBuf.Class classProto, @NotNull final NameResolver nameResolver, @NotNull final BinaryVersion metadataVersion, @NotNull final SourceElement sourceElement) {
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        super(outerContext.getStorageManager(), NameResolverUtilKt.getClassId(nameResolver, classProto.getFqName()).getShortClassName());
        this.classProto = classProto;
        this.metadataVersion = metadataVersion;
        this.sourceElement = sourceElement;
        this.classId = NameResolverUtilKt.getClassId(nameResolver, this.classProto.getFqName());
        this.modality = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(this.classProto.getFlags()));
        this.visibility = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(this.classProto.getFlags()));
        this.kind = ProtoEnumFlags.INSTANCE.classKind(Flags.CLASS_KIND.get(this.classProto.getFlags()));
        final DeclarationDescriptor descriptor = this;
        final List<ProtoBuf.TypeParameter> typeParameterList = this.classProto.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "getTypeParameterList(...)");
        final ProtoBuf.TypeTable typeTable = this.classProto.getTypeTable();
        Intrinsics.checkNotNullExpressionValue(typeTable, "getTypeTable(...)");
        final TypeTable typeTable2 = new TypeTable(typeTable);
        final VersionRequirementTable.Companion companion = VersionRequirementTable.Companion;
        final ProtoBuf.VersionRequirementTable versionRequirementTable = this.classProto.getVersionRequirementTable();
        Intrinsics.checkNotNullExpressionValue(versionRequirementTable, "getVersionRequirementTable(...)");
        this.c = outerContext.childContext(descriptor, typeParameterList, nameResolver, typeTable2, companion.create(versionRequirementTable), this.metadataVersion);
        final Boolean value = Flags.HAS_ENUM_ENTRIES.get(this.classProto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        this.hasEnumEntriesMetadataFlag = value;
        MemberScopeImpl staticScope;
        if (this.kind == ClassKind.ENUM_CLASS) {
            final boolean enumEntriesCanBeUsed = this.hasEnumEntriesMetadataFlag || Intrinsics.areEqual(this.c.getComponents().getEnumEntriesDeserializationSupport().canSynthesizeEnumEntries(), true);
            staticScope = new StaticScopeForKotlinEnum(this.c.getStorageManager(), this, enumEntriesCanBeUsed);
        }
        else {
            staticScope = MemberScope.Empty.INSTANCE;
        }
        this.staticScope = staticScope;
        this.typeConstructor = new DeserializedClassTypeConstructor();
        this.memberScopeHolder = ScopesHolderForClass.Companion.create((ClassDescriptor)this, this.c.getStorageManager(), this.c.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner(), (Function1<? super KotlinTypeRefiner, ? extends DeserializedClassMemberScope>)new DeserializedClassDescriptor$memberScopeHolder.DeserializedClassDescriptor$memberScopeHolder$1((Object)this));
        this.enumEntries = ((this.kind == ClassKind.ENUM_CLASS) ? new EnumEntryClassDescriptors() : null);
        this.containingDeclaration = outerContext.getContainingDeclaration();
        this.primaryConstructor = this.c.getStorageManager().createNullableLazyValue((Function0<? extends ClassConstructorDescriptor>)new DeserializedClassDescriptor$$Lambda$0(this));
        this.constructors = this.c.getStorageManager().createLazyValue((Function0<? extends Collection<ClassConstructorDescriptor>>)new DeserializedClassDescriptor$$Lambda$1(this));
        this.companionObjectDescriptor = this.c.getStorageManager().createNullableLazyValue((Function0<? extends ClassDescriptor>)new DeserializedClassDescriptor$$Lambda$2(this));
        this.sealedSubclasses = this.c.getStorageManager().createLazyValue((Function0<? extends Collection<ClassDescriptor>>)new DeserializedClassDescriptor$$Lambda$3(this));
        this.valueClassRepresentation = this.c.getStorageManager().createNullableLazyValue((Function0<? extends ValueClassRepresentation<SimpleType>>)new DeserializedClassDescriptor$$Lambda$4(this));
        final ProtoBuf.Class classProto2 = this.classProto;
        final NameResolver nameResolver2 = this.c.getNameResolver();
        final TypeTable typeTable3 = this.c.getTypeTable();
        final SourceElement sourceElement2 = this.sourceElement;
        final DeclarationDescriptor containingDeclaration = this.containingDeclaration;
        final DeserializedClassDescriptor deserializedClassDescriptor = (containingDeclaration instanceof DeserializedClassDescriptor) ? ((DeserializedClassDescriptor)containingDeclaration) : null;
        this.thisAsProtoContainer = new ProtoContainer.Class(classProto2, nameResolver2, typeTable3, sourceElement2, (deserializedClassDescriptor != null) ? deserializedClassDescriptor.thisAsProtoContainer : null);
        this.annotations = (Flags.HAS_ANNOTATIONS.get(this.classProto.getFlags()) ? new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new DeserializedClassDescriptor$$Lambda$5(this)) : Annotations.Companion.getEMPTY());
    }
    
    @NotNull
    public final ProtoBuf.Class getClassProto() {
        return this.classProto;
    }
    
    @NotNull
    public final BinaryVersion getMetadataVersion() {
        return this.metadataVersion;
    }
    
    @NotNull
    public final DeserializationContext getC() {
        return this.c;
    }
    
    private final DeserializedClassMemberScope getMemberScope() {
        return this.memberScopeHolder.getScope(this.c.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner());
    }
    
    @NotNull
    public final ProtoContainer.Class getThisAsProtoContainer$deserialization() {
        return this.thisAsProtoContainer;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        return this.containingDeclaration;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        return this.kind;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return this.modality;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        return this.visibility;
    }
    
    @Override
    public boolean isInner() {
        final Boolean value = Flags.IS_INNER.get(this.classProto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    @Override
    public boolean isData() {
        final Boolean value = Flags.IS_DATA.get(this.classProto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    @Override
    public boolean isInline() {
        return Flags.IS_VALUE_CLASS.get(this.classProto.getFlags()) && this.metadataVersion.isAtMost(1, 4, 1);
    }
    
    @Override
    public boolean isExpect() {
        final Boolean value = Flags.IS_EXPECT_CLASS.get(this.classProto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public boolean isExternal() {
        final Boolean value = Flags.IS_EXTERNAL_CLASS.get(this.classProto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    @Override
    public boolean isFun() {
        final Boolean value = Flags.IS_FUN_INTERFACE.get(this.classProto.getFlags());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    @Override
    public boolean isValue() {
        return Flags.IS_VALUE_CLASS.get(this.classProto.getFlags()) && this.metadataVersion.isAtLeast(1, 4, 2);
    }
    
    @NotNull
    @Override
    protected MemberScope getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this.memberScopeHolder.getScope(kotlinTypeRefiner);
    }
    
    @NotNull
    @Override
    public MemberScopeImpl getStaticScope() {
        return this.staticScope;
    }
    
    @Override
    public boolean isCompanionObject() {
        return Flags.CLASS_KIND.get(this.classProto.getFlags()) == ProtoBuf.Class.Kind.COMPANION_OBJECT;
    }
    
    private final ClassConstructorDescriptor computePrimaryConstructor() {
        if (this.kind.isSingleton()) {
            final ClassConstructorDescriptorImpl $this$computePrimaryConstructor_u24lambda_u246 = DescriptorFactory.createPrimaryConstructorForObject(this, SourceElement.NO_SOURCE);
            final int n = 0;
            $this$computePrimaryConstructor_u24lambda_u246.setReturnType(this.getDefaultType());
            return $this$computePrimaryConstructor_u24lambda_u246;
        }
        final List<ProtoBuf.Constructor> constructorList = this.classProto.getConstructorList();
        Intrinsics.checkNotNullExpressionValue(constructorList, "getConstructorList(...)");
        final Iterable $this$firstOrNull$iv = constructorList;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object element$iv : $this$firstOrNull$iv) {
                final ProtoBuf.Constructor it = (ProtoBuf.Constructor)element$iv;
                final int n2 = 0;
                if (!Flags.IS_SECONDARY.get(it.getFlags())) {
                    final Object o = element$iv;
                    final ProtoBuf.Constructor constructor = (ProtoBuf.Constructor)o;
                    ClassConstructorDescriptor loadConstructor;
                    if (constructor != null) {
                        final ProtoBuf.Constructor constructorProto = constructor;
                        final int n3 = 0;
                        loadConstructor = this.c.getMemberDeserializer().loadConstructor(constructorProto, true);
                    }
                    else {
                        loadConstructor = null;
                    }
                    return loadConstructor;
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.primaryConstructor.invoke();
    }
    
    private final Collection<ClassConstructorDescriptor> computeConstructors() {
        return (Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)CollectionsKt___CollectionsKt.plus((Collection<?>)this.computeSecondaryConstructors(), (Iterable<?>)CollectionsKt__CollectionsKt.listOfNotNull(this.getUnsubstitutedPrimaryConstructor())), (Iterable<?>)this.c.getComponents().getAdditionalClassPartsProvider().getConstructors(this));
    }
    
    private final List<ClassConstructorDescriptor> computeSecondaryConstructors() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.classProto:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getConstructorList:()Ljava/util/List;
        //     7: dup            
        //     8: ldc_w           "getConstructorList(...)"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_1        /* $this$filter$iv */
        //    18: iconst_0       
        //    19: istore_2        /* $i$f$filter */
        //    20: aload_1         /* $this$filter$iv */
        //    21: astore_3       
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: invokespecial   java/util/ArrayList.<init>:()V
        //    29: checkcast       Ljava/util/Collection;
        //    32: astore          destination$iv$iv
        //    34: iconst_0       
        //    35: istore          $i$f$filterTo
        //    37: aload_3         /* $this$filterTo$iv$iv */
        //    38: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    43: astore          6
        //    45: aload           6
        //    47: invokeinterface java/util/Iterator.hasNext:()Z
        //    52: ifeq            111
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    62: astore          element$iv$iv
        //    64: aload           element$iv$iv
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //    69: astore          it
        //    71: iconst_0       
        //    72: istore          $i$a$-filter-DeserializedClassDescriptor$computeSecondaryConstructors$1
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_SECONDARY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //    77: aload           it
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getFlags:()I
        //    82: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //    85: dup            
        //    86: ldc_w           "get(...)"
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    92: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    95: ifeq            45
        //    98: aload           destination$iv$iv
        //   100: aload           element$iv$iv
        //   102: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   107: pop            
        //   108: goto            45
        //   111: aload           destination$iv$iv
        //   113: checkcast       Ljava/util/List;
        //   116: nop            
        //   117: checkcast       Ljava/lang/Iterable;
        //   120: astore_1       
        //   121: nop            
        //   122: iconst_0       
        //   123: istore_2        /* $i$f$map */
        //   124: aload_1         /* $this$map$iv */
        //   125: astore_3       
        //   126: new             Ljava/util/ArrayList;
        //   129: dup            
        //   130: aload_1         /* $this$map$iv */
        //   131: bipush          10
        //   133: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   136: invokespecial   java/util/ArrayList.<init>:(I)V
        //   139: checkcast       Ljava/util/Collection;
        //   142: astore          destination$iv$iv
        //   144: iconst_0       
        //   145: istore          $i$f$mapTo
        //   147: aload_3         /* $this$mapTo$iv$iv */
        //   148: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   153: astore          6
        //   155: aload           6
        //   157: invokeinterface java/util/Iterator.hasNext:()Z
        //   162: ifeq            218
        //   165: aload           6
        //   167: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   172: astore          item$iv$iv
        //   174: aload           destination$iv$iv
        //   176: aload           item$iv$iv
        //   178: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //   181: astore          8
        //   183: astore          10
        //   185: iconst_0       
        //   186: istore          $i$a$-map-DeserializedClassDescriptor$computeSecondaryConstructors$2
        //   188: aload_0         /* this */
        //   189: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   192: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
        //   195: aload           it
        //   197: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   200: aload           it
        //   202: iconst_0       
        //   203: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   206: aload           10
        //   208: swap           
        //   209: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   214: pop            
        //   215: goto            155
        //   218: aload           destination$iv$iv
        //   220: checkcast       Ljava/util/List;
        //   223: nop            
        //   224: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;>;
        //    StackMapTable: 00 04 FF 00 2D 00 07 07 00 02 00 00 00 07 02 53 00 07 02 20 00 00 F9 00 41 FD 00 2B 00 07 02 20 FF 00 3E 00 05 00 00 00 00 07 02 53 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors() {
        return this.constructors.invoke();
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceivers() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.classProto:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //     4: aload_0         /* this */
        //     5: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.contextReceiverTypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_1        /* $this$map$iv */
        //    18: iconst_0       
        //    19: istore_2        /* $i$f$map */
        //    20: aload_1         /* $this$map$iv */
        //    21: astore_3       
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload_1         /* $this$map$iv */
        //    27: bipush          10
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    32: invokespecial   java/util/ArrayList.<init>:(I)V
        //    35: checkcast       Ljava/util/Collection;
        //    38: astore          destination$iv$iv
        //    40: iconst_0       
        //    41: istore          $i$f$mapTo
        //    43: aload_3         /* $this$mapTo$iv$iv */
        //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    49: astore          6
        //    51: aload           6
        //    53: invokeinterface java/util/Iterator.hasNext:()Z
        //    58: ifeq            149
        //    61: aload           6
        //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    68: astore          item$iv$iv
        //    70: aload           destination$iv$iv
        //    72: aload           item$iv$iv
        //    74: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //    77: astore          8
        //    79: astore          11
        //    81: iconst_0       
        //    82: istore          $i$a$-map-DeserializedClassDescriptor$getContextReceivers$1
        //    84: aload_0         /* this */
        //    85: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //    91: aload           it
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    96: astore          contextReceiverType
        //    98: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl;
        //   101: dup            
        //   102: aload_0         /* this */
        //   103: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getThisAsReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   106: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   109: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ContextClassReceiver;
        //   112: dup            
        //   113: aload_0         /* this */
        //   114: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   117: aload           contextReceiverType
        //   119: aconst_null    
        //   120: aconst_null    
        //   121: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ContextClassReceiver.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ReceiverValue;)V
        //   124: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ReceiverValue;
        //   127: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   133: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ReceiverValue;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)V
        //   136: nop            
        //   137: aload           11
        //   139: swap           
        //   140: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   145: pop            
        //   146: goto            51
        //   149: aload           destination$iv$iv
        //   151: checkcast       Ljava/util/List;
        //   154: nop            
        //   155: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;>;
        //    StackMapTable: 00 02 FF 00 33 00 07 07 00 02 00 00 00 07 02 53 00 07 02 20 00 00 FF 00 61 00 05 00 00 00 00 07 02 53 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final ClassDescriptor computeCompanionObjectDescriptor() {
        if (!this.classProto.hasCompanionObjectName()) {
            return null;
        }
        final Name companionObjectName = NameResolverUtilKt.getName(this.c.getNameResolver(), this.classProto.getCompanionObjectName());
        final ClassifierDescriptor contributedClassifier = this.getMemberScope().getContributedClassifier(companionObjectName, NoLookupLocation.FROM_DESERIALIZATION);
        return (contributedClassifier instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier) : null;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return this.companionObjectDescriptor.invoke();
    }
    
    public final boolean hasNestedClass$deserialization(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.getMemberScope().getClassNames$deserialization().contains(name);
    }
    
    private final Collection<ClassDescriptor> computeSubclassesForSealedClass() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.modality:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //     4: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.SEALED:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //     7: if_acmpeq       17
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    13: checkcast       Ljava/util/Collection;
        //    16: areturn        
        //    17: aload_0         /* this */
        //    18: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.classProto:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getSealedSubclassFqNameList:()Ljava/util/List;
        //    24: astore_1        /* fqNames */
        //    25: aload_1         /* fqNames */
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    29: aload_1         /* fqNames */
        //    30: checkcast       Ljava/util/Collection;
        //    33: invokeinterface java/util/Collection.isEmpty:()Z
        //    38: ifne            45
        //    41: iconst_1       
        //    42: goto            46
        //    45: iconst_0       
        //    46: ifeq            194
        //    49: aload_1         /* fqNames */
        //    50: checkcast       Ljava/lang/Iterable;
        //    53: astore_2        /* $this$mapNotNull$iv */
        //    54: iconst_0       
        //    55: istore_3        /* $i$f$mapNotNull */
        //    56: aload_2         /* $this$mapNotNull$iv */
        //    57: astore          4
        //    59: new             Ljava/util/ArrayList;
        //    62: dup            
        //    63: invokespecial   java/util/ArrayList.<init>:()V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapNotNullTo
        //    74: aload           $this$mapNotNullTo$iv$iv
        //    76: astore          $this$forEach$iv$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$forEach
        //    81: aload           $this$forEach$iv$iv$iv
        //    83: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    88: astore          9
        //    90: aload           9
        //    92: invokeinterface java/util/Iterator.hasNext:()Z
        //    97: ifeq            183
        //   100: aload           9
        //   102: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   107: astore          element$iv$iv$iv
        //   109: aload           element$iv$iv$iv
        //   111: astore          element$iv$iv
        //   113: iconst_0       
        //   114: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   116: aload           element$iv$iv
        //   118: checkcast       Ljava/lang/Integer;
        //   121: astore          index
        //   123: iconst_0       
        //   124: istore          $i$a$-mapNotNull-DeserializedClassDescriptor$computeSubclassesForSealedClass$1
        //   126: aload_0         /* this */
        //   127: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   133: aload_0         /* this */
        //   134: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   140: aload           index
        //   142: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   145: aload           index
        //   147: invokevirtual   java/lang/Integer.intValue:()I
        //   150: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   153: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.deserializeClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   156: dup            
        //   157: ifnull          178
        //   160: astore          it$iv$iv
        //   162: iconst_0       
        //   163: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   165: aload           destination$iv$iv
        //   167: aload           it$iv$iv
        //   169: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   174: pop            
        //   175: goto            179
        //   178: pop            
        //   179: nop            
        //   180: goto            90
        //   183: nop            
        //   184: aload           destination$iv$iv
        //   186: checkcast       Ljava/util/List;
        //   189: nop            
        //   190: checkcast       Ljava/util/Collection;
        //   193: areturn        
        //   194: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/CliSealedClassInheritorsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/CliSealedClassInheritorsProvider;
        //   197: aload_0         /* this */
        //   198: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   201: iconst_0       
        //   202: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/CliSealedClassInheritorsProvider.computeSealedSubclasses:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Z)Ljava/util/Collection;
        //   205: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;>;
        //    StackMapTable: 00 08 11 FC 00 1B 07 02 75 40 01 FF 00 2B 00 0A 07 00 02 00 00 00 00 07 02 53 00 00 00 07 02 20 00 00 F7 00 57 07 01 35 00 FF 00 03 00 06 00 00 00 00 00 07 02 53 00 00 FF 00 0A 00 01 07 00 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        return this.sealedSubclasses.invoke();
    }
    
    @Nullable
    @Override
    public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
        return this.valueClassRepresentation.invoke();
    }
    
    private final ValueClassRepresentation<SimpleType> computeValueClassRepresentation() {
        if (!this.isInline() && !this.isValue()) {
            return null;
        }
        final ValueClassRepresentation<SimpleTypeMarker> loadValueClassRepresentation = ValueClassUtilKt.loadValueClassRepresentation(this.classProto, this.c.getNameResolver(), this.c.getTypeTable(), (Function1<? super ProtoBuf.Type, ? extends SimpleTypeMarker>)new DeserializedClassDescriptor$computeValueClassRepresentation.DeserializedClassDescriptor$computeValueClassRepresentation$1((Object)this.c.getTypeDeserializer()), (Function1<? super Name, ? extends SimpleTypeMarker>)new DeserializedClassDescriptor$computeValueClassRepresentation.DeserializedClassDescriptor$computeValueClassRepresentation$2((Object)this));
        if (loadValueClassRepresentation != null) {
            final ValueClassRepresentation it = loadValueClassRepresentation;
            final int n = 0;
            return it;
        }
        if (this.metadataVersion.isAtLeast(1, 5, 1)) {
            return null;
        }
        final ClassConstructorDescriptor unsubstitutedPrimaryConstructor = this.getUnsubstitutedPrimaryConstructor();
        if (unsubstitutedPrimaryConstructor == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        final ClassConstructorDescriptor constructor = unsubstitutedPrimaryConstructor;
        final List<ValueParameterDescriptor> valueParameters = constructor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        final Name name = CollectionsKt___CollectionsKt.first((List<? extends ValueParameterDescriptor>)valueParameters).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final Name propertyName = name;
        final SimpleType valueClassPropertyType = this.getValueClassPropertyType(propertyName);
        if (valueClassPropertyType == null) {
            throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
        }
        final SimpleType propertyType = valueClassPropertyType;
        return new InlineClassRepresentation<SimpleType>(propertyName, propertyType);
    }
    
    private final SimpleType getValueClassPropertyType(final Name propertyName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope;
        //     4: aload_1         /* propertyName */
        //     5: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_DESERIALIZATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getContributedVariables:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    14: checkcast       Ljava/lang/Iterable;
        //    17: astore_3       
        //    18: nop            
        //    19: iconst_0       
        //    20: istore          $i$f$singleOrNull
        //    22: aconst_null    
        //    23: astore          single$iv
        //    25: iconst_0       
        //    26: istore          found$iv
        //    28: aload_3         /* $this$singleOrNull$iv */
        //    29: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    34: astore          7
        //    36: aload           7
        //    38: invokeinterface java/util/Iterator.hasNext:()Z
        //    43: ifeq            102
        //    46: aload           7
        //    48: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    53: astore          element$iv
        //    55: aload           element$iv
        //    57: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    60: astore          it
        //    62: iconst_0       
        //    63: istore          $i$a$-singleOrNull-DeserializedClassDescriptor$getValueClassPropertyType$1
        //    65: aload           it
        //    67: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getExtensionReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    72: ifnonnull       79
        //    75: iconst_1       
        //    76: goto            80
        //    79: iconst_0       
        //    80: ifeq            36
        //    83: iload           found$iv
        //    85: ifeq            92
        //    88: aconst_null    
        //    89: goto            113
        //    92: aload           element$iv
        //    94: astore          single$iv
        //    96: iconst_1       
        //    97: istore          found$iv
        //    99: goto            36
        //   102: iload           found$iv
        //   104: ifne            111
        //   107: aconst_null    
        //   108: goto            113
        //   111: aload           single$iv
        //   113: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   116: astore_2       
        //   117: aload_2        
        //   118: ifnull          130
        //   121: aload_2        
        //   122: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   127: goto            131
        //   130: aconst_null    
        //   131: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   134: areturn        
        //    StackMapTable: 00 09 FF 00 24 00 08 00 00 00 00 00 07 02 2D 01 07 02 20 00 00 FC 00 2A 07 02 2D 40 01 FF 00 0B 00 09 00 00 00 00 00 00 00 07 02 20 07 02 2D 00 00 FF 00 09 00 07 00 00 00 00 00 07 02 2D 01 00 00 FA 00 08 FF 00 01 00 00 00 01 07 02 2D 10 40 07 02 0B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String toString() {
        return "deserialized " + (this.isExpect() ? "expect " : "") + "class " + this.getName();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        return this.sourceElement;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.c.getTypeDeserializer().getOwnTypeParameters();
    }
    
    private static final ClassConstructorDescriptor primaryConstructor$lambda$0(final DeserializedClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computePrimaryConstructor();
    }
    
    private static final Collection constructors$lambda$1(final DeserializedClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeConstructors();
    }
    
    private static final ClassDescriptor companionObjectDescriptor$lambda$2(final DeserializedClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeCompanionObjectDescriptor();
    }
    
    private static final Collection sealedSubclasses$lambda$3(final DeserializedClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeSubclassesForSealedClass();
    }
    
    private static final ValueClassRepresentation valueClassRepresentation$lambda$4(final DeserializedClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeValueClassRepresentation();
    }
    
    private static final List annotations$lambda$5(final DeserializedClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getAnnotationAndConstantLoader().loadClassAnnotations(this$0.thisAsProtoContainer));
    }
    
    public static final /* synthetic */ EnumEntryClassDescriptors access$getEnumEntries$p(final DeserializedClassDescriptor $this) {
        return $this.enumEntries;
    }
    
    public static final /* synthetic */ ClassId access$getClassId$p(final DeserializedClassDescriptor $this) {
        return $this.classId;
    }
    
    @SourceDebugExtension({ "SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1557#2:430\n1628#2,3:431\n1611#2,9:434\n1863#2:443\n1864#2:445\n1620#2:446\n1557#2:447\n1628#2,3:448\n1#3:444\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor\n*L\n241#1:430\n241#1:431,3\n245#1:434,9\n245#1:443\n245#1:445\n245#1:446\n252#1:447\n252#1:448,3\n245#1:444\n*E\n" })
    private final class DeserializedClassTypeConstructor extends AbstractClassTypeConstructor
    {
        @NotNull
        private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
        
        public DeserializedClassTypeConstructor() {
            super(DeserializedClassDescriptor.this.getC().getStorageManager());
            this.parameters = DeserializedClassDescriptor.this.getC().getStorageManager().createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)new DeserializedClassDescriptor$DeserializedClassTypeConstructor$$Lambda$0(DeserializedClassDescriptor.this));
        }
        
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //     7: aload_0         /* this */
            //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
            //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.supertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
            //    20: checkcast       Ljava/lang/Iterable;
            //    23: astore_2       
            //    24: aload_0         /* this */
            //    25: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    28: astore_3       
            //    29: iconst_0       
            //    30: istore          $i$f$map
            //    32: aload_2         /* $this$map$iv */
            //    33: astore          5
            //    35: new             Ljava/util/ArrayList;
            //    38: dup            
            //    39: aload_2         /* $this$map$iv */
            //    40: bipush          10
            //    42: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    45: invokespecial   java/util/ArrayList.<init>:(I)V
            //    48: checkcast       Ljava/util/Collection;
            //    51: astore          destination$iv$iv
            //    53: iconst_0       
            //    54: istore          $i$f$mapTo
            //    56: aload           $this$mapTo$iv$iv
            //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    63: astore          8
            //    65: aload           8
            //    67: invokeinterface java/util/Iterator.hasNext:()Z
            //    72: ifeq            122
            //    75: aload           8
            //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    82: astore          item$iv$iv
            //    84: aload           destination$iv$iv
            //    86: aload           item$iv$iv
            //    88: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
            //    91: astore          10
            //    93: astore          19
            //    95: iconst_0       
            //    96: istore          $i$a$-map-DeserializedClassDescriptor$DeserializedClassTypeConstructor$computeSupertypes$result$1
            //    98: aload_3        
            //    99: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   102: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
            //   105: aload           supertypeProto
            //   107: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   110: aload           19
            //   112: swap           
            //   113: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   118: pop            
            //   119: goto            65
            //   122: aload           destination$iv$iv
            //   124: checkcast       Ljava/util/List;
            //   127: nop            
            //   128: checkcast       Ljava/util/Collection;
            //   131: aload_0         /* this */
            //   132: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   138: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   141: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getAdditionalClassPartsProvider:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;
            //   144: aload_0         /* this */
            //   145: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   148: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   151: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider.getSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection;
            //   156: checkcast       Ljava/lang/Iterable;
            //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
            //   162: astore_1        /* result */
            //   163: aload_1         /* result */
            //   164: checkcast       Ljava/lang/Iterable;
            //   167: astore_3        /* $this$mapNotNull$iv */
            //   168: iconst_0       
            //   169: istore          $i$f$mapNotNull
            //   171: aload_3         /* $this$mapNotNull$iv */
            //   172: astore          5
            //   174: new             Ljava/util/ArrayList;
            //   177: dup            
            //   178: invokespecial   java/util/ArrayList.<init>:()V
            //   181: checkcast       Ljava/util/Collection;
            //   184: astore          destination$iv$iv
            //   186: iconst_0       
            //   187: istore          $i$f$mapNotNullTo
            //   189: aload           $this$mapNotNullTo$iv$iv
            //   191: astore          $this$forEach$iv$iv$iv
            //   193: iconst_0       
            //   194: istore          $i$f$forEach
            //   196: aload           $this$forEach$iv$iv$iv
            //   198: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   203: astore          10
            //   205: aload           10
            //   207: invokeinterface java/util/Iterator.hasNext:()Z
            //   212: ifeq            297
            //   215: aload           10
            //   217: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   222: astore          element$iv$iv$iv
            //   224: aload           element$iv$iv$iv
            //   226: astore          element$iv$iv
            //   228: iconst_0       
            //   229: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //   231: aload           element$iv$iv
            //   233: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   236: astore          supertype
            //   238: iconst_0       
            //   239: istore          $i$a$-mapNotNull-DeserializedClassDescriptor$DeserializedClassTypeConstructor$computeSupertypes$unresolved$1
            //   241: aload           supertype
            //   243: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   246: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   251: astore          16
            //   253: aload           16
            //   255: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   258: ifeq            269
            //   261: aload           16
            //   263: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   266: goto            270
            //   269: aconst_null    
            //   270: dup            
            //   271: ifnull          292
            //   274: astore          it$iv$iv
            //   276: iconst_0       
            //   277: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //   279: aload           destination$iv$iv
            //   281: aload           it$iv$iv
            //   283: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   288: pop            
            //   289: goto            293
            //   292: pop            
            //   293: nop            
            //   294: goto            205
            //   297: nop            
            //   298: aload           destination$iv$iv
            //   300: checkcast       Ljava/util/List;
            //   303: nop            
            //   304: astore_2        /* unresolved */
            //   305: aload_2         /* unresolved */
            //   306: checkcast       Ljava/util/Collection;
            //   309: invokeinterface java/util/Collection.isEmpty:()Z
            //   314: ifne            321
            //   317: iconst_1       
            //   318: goto            322
            //   321: iconst_0       
            //   322: ifeq            495
            //   325: aload_0         /* this */
            //   326: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   329: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   332: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   335: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getErrorReporter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
            //   338: aload_0         /* this */
            //   339: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   342: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   345: aload_2         /* unresolved */
            //   346: checkcast       Ljava/lang/Iterable;
            //   349: astore_3       
            //   350: astore          20
            //   352: astore          19
            //   354: iconst_0       
            //   355: istore          $i$f$map
            //   357: aload_3         /* $this$map$iv */
            //   358: astore          5
            //   360: new             Ljava/util/ArrayList;
            //   363: dup            
            //   364: aload_3         /* $this$map$iv */
            //   365: bipush          10
            //   367: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   370: invokespecial   java/util/ArrayList.<init>:(I)V
            //   373: checkcast       Ljava/util/Collection;
            //   376: astore          destination$iv$iv
            //   378: iconst_0       
            //   379: istore          $i$f$mapTo
            //   381: aload           $this$mapTo$iv$iv
            //   383: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   388: astore          8
            //   390: aload           8
            //   392: invokeinterface java/util/Iterator.hasNext:()Z
            //   397: ifeq            476
            //   400: aload           8
            //   402: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   407: astore          item$iv$iv
            //   409: aload           destination$iv$iv
            //   411: aload           item$iv$iv
            //   413: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   416: astore          10
            //   418: astore          21
            //   420: iconst_0       
            //   421: istore          $i$a$-map-DeserializedClassDescriptor$DeserializedClassTypeConstructor$computeSupertypes$1
            //   423: aload           it
            //   425: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   428: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //   431: dup            
            //   432: ifnull          449
            //   435: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
            //   438: dup            
            //   439: ifnull          449
            //   442: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
            //   445: dup            
            //   446: ifnonnull       464
            //   449: pop            
            //   450: aload           it
            //   452: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   455: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
            //   458: dup            
            //   459: ldc             "asString(...)"
            //   461: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   464: aload           21
            //   466: swap           
            //   467: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   472: pop            
            //   473: goto            390
            //   476: aload           destination$iv$iv
            //   478: checkcast       Ljava/util/List;
            //   481: nop            
            //   482: astore          21
            //   484: aload           19
            //   486: aload           20
            //   488: aload           21
            //   490: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.reportIncompleteHierarchy:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)V
            //   495: aload_1         /* result */
            //   496: checkcast       Ljava/lang/Iterable;
            //   499: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   502: checkcast       Ljava/util/Collection;
            //   505: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 0F FF 00 41 00 09 07 00 02 00 00 07 00 1C 00 00 07 00 63 00 07 00 69 00 00 FF 00 38 00 07 07 00 02 00 00 00 00 00 07 00 63 00 00 FF 00 52 00 0B 07 00 02 07 00 81 00 00 00 00 07 00 63 00 00 00 07 00 69 00 00 3F 40 07 00 0A 55 07 00 0A 00 FF 00 03 00 07 07 00 02 07 00 81 00 00 00 00 07 00 63 00 00 FF 00 17 00 03 07 00 02 07 00 81 07 00 81 00 00 40 01 FF 00 43 00 15 00 07 00 81 00 00 00 00 07 00 63 00 07 00 69 00 00 00 00 00 00 00 00 00 00 07 00 AE 07 00 8D 00 00 FF 00 3A 00 16 00 07 00 81 00 00 00 00 07 00 63 00 07 00 69 00 07 00 0A 00 00 00 00 00 00 00 00 07 00 AE 07 00 8D 07 00 63 00 01 07 00 C4 FF 00 0E 00 16 00 07 00 81 00 00 00 00 07 00 63 00 07 00 69 00 00 00 00 00 00 00 00 00 00 07 00 AE 07 00 8D 07 00 63 00 01 07 00 D5 FF 00 0B 00 15 00 07 00 81 00 00 00 00 07 00 63 00 00 00 00 00 00 00 00 00 00 00 00 07 00 AE 07 00 8D 00 00 FF 00 12 00 02 00 07 00 81 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            return this.parameters.invoke();
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public DeserializedClassDescriptor getDeclarationDescriptor() {
            return DeserializedClassDescriptor.this;
        }
        
        @NotNull
        @Override
        public String toString() {
            final String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return SupertypeLoopChecker.EMPTY.INSTANCE;
        }
        
        private static final List parameters$lambda$0(final DeserializedClassDescriptor this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return TypeParameterUtilsKt.computeConstructorTypeParameters(this$0);
        }
    }
    
    @SourceDebugExtension({ "SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,429:1\n1557#2:430\n1628#2,3:431\n1454#2,5:435\n1454#2,5:440\n1#3:434\n206#4,5:445\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope\n*L\n274#1:430\n274#1:431,3\n354#1:435,5\n360#1:440,5\n366#1:445,5\n*E\n" })
    private final class DeserializedClassMemberScope extends DeserializedMemberScope
    {
        @NotNull
        private final KotlinTypeRefiner kotlinTypeRefiner;
        @NotNull
        private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
        @NotNull
        private final NotNullLazyValue<Collection<KotlinType>> refinedSupertypes;
        final /* synthetic */ DeserializedClassDescriptor this$0;
        
        public DeserializedClassMemberScope(@NotNull final DeserializedClassDescriptor this$0, final KotlinTypeRefiner kotlinTypeRefiner) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: aload_1         /* this$0 */
            //     8: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    11: aload_0         /* this */
            //    12: aload_1         /* this$0 */
            //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    16: aload_1         /* this$0 */
            //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFunctionList:()Ljava/util/List;
            //    23: dup            
            //    24: ldc             "getFunctionList(...)"
            //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    29: aload_1         /* this$0 */
            //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getPropertyList:()Ljava/util/List;
            //    36: dup            
            //    37: ldc             "getPropertyList(...)"
            //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    42: aload_1         /* this$0 */
            //    43: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    46: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getTypeAliasList:()Ljava/util/List;
            //    49: dup            
            //    50: ldc             "getTypeAliasList(...)"
            //    52: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    55: aload_1         /* this$0 */
            //    56: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    59: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getNestedClassNameList:()Ljava/util/List;
            //    62: dup            
            //    63: ldc             "getNestedClassNameList(...)"
            //    65: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    68: checkcast       Ljava/lang/Iterable;
            //    71: astore_3       
            //    72: aload_1         /* this$0 */
            //    73: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //    76: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //    79: astore          4
            //    81: astore          17
            //    83: astore          16
            //    85: astore          15
            //    87: astore          14
            //    89: astore          13
            //    91: iconst_0       
            //    92: istore          $i$f$map
            //    94: aload_3         /* $this$map$iv */
            //    95: astore          6
            //    97: new             Ljava/util/ArrayList;
            //   100: dup            
            //   101: aload_3         /* $this$map$iv */
            //   102: bipush          10
            //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   107: invokespecial   java/util/ArrayList.<init>:(I)V
            //   110: checkcast       Ljava/util/Collection;
            //   113: astore          destination$iv$iv
            //   115: iconst_0       
            //   116: istore          $i$f$mapTo
            //   118: aload           $this$mapTo$iv$iv
            //   120: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   125: astore          9
            //   127: aload           9
            //   129: invokeinterface java/util/Iterator.hasNext:()Z
            //   134: ifeq            182
            //   137: aload           9
            //   139: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   144: astore          item$iv$iv
            //   146: aload           destination$iv$iv
            //   148: aload           item$iv$iv
            //   150: checkcast       Ljava/lang/Number;
            //   153: invokevirtual   java/lang/Number.intValue:()I
            //   156: istore          11
            //   158: astore          18
            //   160: iconst_0       
            //   161: istore          $i$a$-map-DeserializedClassDescriptor$DeserializedClassMemberScope$1
            //   163: aload           4
            //   165: iload           p0
            //   167: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   170: aload           18
            //   172: swap           
            //   173: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   178: pop            
            //   179: goto            127
            //   182: aload           destination$iv$iv
            //   184: checkcast       Ljava/util/List;
            //   187: nop            
            //   188: astore          18
            //   190: aload           13
            //   192: aload           14
            //   194: aload           15
            //   196: aload           16
            //   198: aload           17
            //   200: aload           18
            //   202: astore          4
            //   204: astore          17
            //   206: astore          16
            //   208: astore          15
            //   210: astore          14
            //   212: astore          13
            //   214: iconst_0       
            //   215: istore          $i$a$-let-DeserializedClassDescriptor$DeserializedClassMemberScope$2
            //   217: aload           it
            //   219: astore          19
            //   221: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$0;
            //   224: dup            
            //   225: aload           19
            //   227: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$0.<init>:(Ljava/util/List;)V
            //   230: astore          18
            //   232: aload           13
            //   234: aload           14
            //   236: aload           15
            //   238: aload           16
            //   240: aload           17
            //   242: aload           18
            //   244: nop            
            //   245: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
            //   248: aload_0         /* this */
            //   249: aload_2         /* kotlinTypeRefiner */
            //   250: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.kotlinTypeRefiner:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;
            //   253: aload_0         /* this */
            //   254: aload_0         /* this */
            //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   258: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   261: aload_0         /* this */
            //   262: astore          19
            //   264: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$1;
            //   267: dup            
            //   268: aload           19
            //   270: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope;)V
            //   273: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   278: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.allDescriptors:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   281: aload_0         /* this */
            //   282: aload_0         /* this */
            //   283: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   286: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   289: aload_0         /* this */
            //   290: astore          19
            //   292: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$2;
            //   295: dup            
            //   296: aload           19
            //   298: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope$$Lambda$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope;)V
            //   301: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   306: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.refinedSupertypes:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   309: return         
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;)V
            //    StackMapTable: 00 02 FF 00 7F 00 12 06 00 07 00 6F 00 07 00 71 00 00 07 00 69 00 07 00 73 00 00 00 06 07 00 58 07 00 75 07 00 75 07 00 75 00 00 FF 00 36 00 12 06 00 07 00 6F 00 00 00 00 07 00 69 00 00 00 00 00 06 07 00 58 07 00 75 07 00 75 07 00 75 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final DeserializedClassDescriptor getClassDescriptor() {
            return this.this$0;
        }
        
        @NotNull
        @Override
        public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            return this.allDescriptors.invoke();
        }
        
        @NotNull
        @Override
        public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            this.recordLookup(name, location);
            return super.getContributedFunctions(name, location);
        }
        
        @NotNull
        @Override
        public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            this.recordLookup(name, location);
            return super.getContributedVariables(name, location);
        }
        
        @Override
        protected boolean isDeclaredFunctionAvailable(@NotNull final SimpleFunctionDescriptor function) {
            Intrinsics.checkNotNullParameter(function, "function");
            return this.getC().getComponents().getPlatformDependentDeclarationFilter().isFunctionAvailable(this.this$0, function);
        }
        
        @Override
        protected void computeNonDeclaredFunctions(@NotNull final Name name, @NotNull final List<SimpleFunctionDescriptor> functions) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(functions, "functions");
            final ArrayList fromSupertypes = new ArrayList();
            for (final KotlinType supertype : this.refinedSupertypes.invoke()) {
                fromSupertypes.addAll(supertype.getMemberScope().getContributedFunctions(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            functions.addAll((Collection<? extends CallableMemberDescriptor>)this.getC().getComponents().getAdditionalClassPartsProvider().getFunctions(name, this.this$0));
            this.generateFakeOverrides(name, fromSupertypes, (List<CallableMemberDescriptor>)functions);
        }
        
        @Override
        protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final List<PropertyDescriptor> descriptors) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            final ArrayList fromSupertypes = new ArrayList();
            for (final KotlinType supertype : this.refinedSupertypes.invoke()) {
                fromSupertypes.addAll(supertype.getMemberScope().getContributedVariables(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            this.generateFakeOverrides(name, fromSupertypes, (List<CallableMemberDescriptor>)descriptors);
        }
        
        private final <D extends CallableMemberDescriptor> void generateFakeOverrides(final Name name, final Collection<? extends D> fromSupertypes, final List<D> result) {
            final ArrayList fromCurrent = new ArrayList((Collection<? extends E>)result);
            this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil().generateOverridesInFunctionGroup(name, fromSupertypes, fromCurrent, this.getClassDescriptor(), (OverridingStrategy)new DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides.DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides$1((List)result));
        }
        
        @NotNull
        @Override
        protected Set<Name> getNonDeclaredFunctionNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getClassDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.access$getTypeConstructor$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor;
            //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.getSupertypes:()Ljava/util/List;
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore_1       
            //    14: new             Ljava/util/LinkedHashSet;
            //    17: dup            
            //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    21: checkcast       Ljava/util/Collection;
            //    24: astore_2        /* destination$iv */
            //    25: iconst_0       
            //    26: istore_3        /* $i$f$flatMapTo */
            //    27: aload_1         /* $this$flatMapTo$iv */
            //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    33: astore          4
            //    35: aload           4
            //    37: invokeinterface java/util/Iterator.hasNext:()Z
            //    42: ifeq            89
            //    45: aload           4
            //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    52: astore          element$iv
            //    54: aload           element$iv
            //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    59: astore          it
            //    61: iconst_0       
            //    62: istore          $i$a$-flatMapTo-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredFunctionNames$1
            //    64: aload           it
            //    66: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    69: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
            //    74: checkcast       Ljava/lang/Iterable;
            //    77: astore          list$iv
            //    79: aload_2         /* destination$iv */
            //    80: aload           list$iv
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    85: pop            
            //    86: goto            35
            //    89: aload_2         /* destination$iv */
            //    90: astore_1        /* $this$flatMapTo$iv */
            //    91: aload_0         /* this */
            //    92: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    95: astore_2       
            //    96: aload_1        
            //    97: checkcast       Ljava/util/LinkedHashSet;
            //   100: astore_3        /* $this$getNonDeclaredFunctionNames_u24lambda_u245 */
            //   101: iconst_0       
            //   102: istore          $i$a$-apply-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredFunctionNames$2
            //   104: aload_3         /* $this$getNonDeclaredFunctionNames_u24lambda_u245 */
            //   105: aload_0         /* this */
            //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   109: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
            //   112: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getAdditionalClassPartsProvider:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;
            //   115: aload_2        
            //   116: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   119: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider.getFunctionsNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection;
            //   124: invokevirtual   java/util/LinkedHashSet.addAll:(Ljava/util/Collection;)Z
            //   127: pop            
            //   128: aload_1        
            //   129: checkcast       Ljava/util/Set;
            //   132: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 02 FF 00 23 00 05 07 00 02 00 07 00 69 00 07 00 73 00 00 F9 00 35
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        protected Set<Name> getNonDeclaredVariableNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getClassDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.access$getTypeConstructor$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor;
            //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.getSupertypes:()Ljava/util/List;
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore_1       
            //    14: new             Ljava/util/LinkedHashSet;
            //    17: dup            
            //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    21: checkcast       Ljava/util/Collection;
            //    24: astore_2        /* destination$iv */
            //    25: iconst_0       
            //    26: istore_3        /* $i$f$flatMapTo */
            //    27: aload_1         /* $this$flatMapTo$iv */
            //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    33: astore          4
            //    35: aload           4
            //    37: invokeinterface java/util/Iterator.hasNext:()Z
            //    42: ifeq            89
            //    45: aload           4
            //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    52: astore          element$iv
            //    54: aload           element$iv
            //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    59: astore          it
            //    61: iconst_0       
            //    62: istore          $i$a$-flatMapTo-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredVariableNames$1
            //    64: aload           it
            //    66: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    69: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getVariableNames:()Ljava/util/Set;
            //    74: checkcast       Ljava/lang/Iterable;
            //    77: astore          list$iv
            //    79: aload_2         /* destination$iv */
            //    80: aload           list$iv
            //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    85: pop            
            //    86: goto            35
            //    89: aload_2         /* destination$iv */
            //    90: checkcast       Ljava/util/Set;
            //    93: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 02 FF 00 23 00 05 00 00 07 00 69 00 07 00 73 00 00 F9 00 35
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        @Override
        protected Set<Name> getNonDeclaredClassifierNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassMemberScope.getClassDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.access$getTypeConstructor$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor;
            //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$DeserializedClassTypeConstructor.getSupertypes:()Ljava/util/List;
            //    10: checkcast       Ljava/lang/Iterable;
            //    13: astore_1       
            //    14: new             Ljava/util/LinkedHashSet;
            //    17: dup            
            //    18: invokespecial   java/util/LinkedHashSet.<init>:()V
            //    21: checkcast       Ljava/util/Collection;
            //    24: astore_2        /* destination$iv */
            //    25: iconst_0       
            //    26: istore_3        /* $i$f$flatMapToNullable */
            //    27: aload_1         /* $this$flatMapToNullable$iv */
            //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    33: astore          4
            //    35: aload           4
            //    37: invokeinterface java/util/Iterator.hasNext:()Z
            //    42: ifeq            98
            //    45: aload           4
            //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    52: astore          element$iv
            //    54: aload           element$iv
            //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    59: astore          it
            //    61: iconst_0       
            //    62: istore          $i$a$-flatMapToNullable-DeserializedClassDescriptor$DeserializedClassMemberScope$getNonDeclaredClassifierNames$1
            //    64: aload           it
            //    66: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    69: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getClassifierNames:()Ljava/util/Set;
            //    74: checkcast       Ljava/lang/Iterable;
            //    77: dup            
            //    78: ifnonnull       86
            //    81: pop            
            //    82: aconst_null    
            //    83: goto            99
            //    86: astore          list$iv
            //    88: aload_2         /* destination$iv */
            //    89: aload           list$iv
            //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
            //    94: pop            
            //    95: goto            35
            //    98: aload_2         /* destination$iv */
            //    99: checkcast       Ljava/util/Set;
            //   102: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 04 FF 00 23 00 05 00 00 07 00 69 00 07 00 73 00 00 72 07 00 56 F9 00 0B FF 00 00 00 00 00 01 07 00 69
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        @Override
        public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            this.recordLookup(name, location);
            final EnumEntryClassDescriptors access$getEnumEntries$p = DeserializedClassDescriptor.access$getEnumEntries$p(this.getClassDescriptor());
            if (access$getEnumEntries$p != null) {
                final ClassDescriptor enumEntry = access$getEnumEntries$p.findEnumEntry(name);
                if (enumEntry != null) {
                    final ClassDescriptor it = enumEntry;
                    final int n = 0;
                    return it;
                }
            }
            return super.getContributedClassifier(name, location);
        }
        
        @NotNull
        @Override
        protected ClassId createClassId(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return DeserializedClassDescriptor.access$getClassId$p(this.this$0).createNestedClassId(name);
        }
        
        @Override
        protected void addEnumEntryDescriptors(@NotNull final Collection<DeclarationDescriptor> result, @NotNull final Function1<? super Name, Boolean> nameFilter) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            final EnumEntryClassDescriptors access$getEnumEntries$p = DeserializedClassDescriptor.access$getEnumEntries$p(this.getClassDescriptor());
            Collection<ClassDescriptor> collection = (access$getEnumEntries$p != null) ? access$getEnumEntries$p.all() : null;
            if (collection == null) {
                collection = (Collection)CollectionsKt__CollectionsKt.emptyList();
            }
            result.addAll(collection);
        }
        
        @Override
        public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.getClassDescriptor(), name);
        }
        
        private static final List _init_$lambda$1$lambda$0(final List $it) {
            Intrinsics.checkNotNullParameter($it, "$it");
            return $it;
        }
        
        private static final Collection allDescriptors$lambda$2(final DeserializedClassMemberScope this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        }
        
        private static final Collection refinedSupertypes$lambda$3(final DeserializedClassMemberScope this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.kotlinTypeRefiner.refineSupertypes(this$0.getClassDescriptor());
        }
    }
    
    @SourceDebugExtension({ "SMAP\nDeserializedClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1202#2,2:430\n1230#2,4:432\n1628#2,3:436\n1628#2,3:439\n1611#2,9:442\n1863#2:451\n1864#2:453\n1620#2:454\n1#3:452\n*S KotlinDebug\n*F\n+ 1 DeserializedClassDescriptor.kt\norg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors\n*L\n389#1:430,2\n389#1:432,4\n421#1:436,3\n422#1:439,3\n426#1:442,9\n426#1:451\n426#1:453\n426#1:454\n426#1:452\n*E\n" })
    private final class EnumEntryClassDescriptors
    {
        @NotNull
        private final Map<Name, ProtoBuf.EnumEntry> enumEntryProtos;
        @NotNull
        private final MemoizedFunctionToNullable<Name, ClassDescriptor> enumEntryByName;
        @NotNull
        private final NotNullLazyValue<Set<Name>> enumMemberNames;
        
        public EnumEntryClassDescriptors(final DeserializedClassDescriptor this$0) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: aload_1         /* this$0 */
            //     2: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //     5: aload_0         /* this */
            //     6: invokespecial   java/lang/Object.<init>:()V
            //     9: aload_0         /* this */
            //    10: aload_0         /* this */
            //    11: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getEnumEntryList:()Ljava/util/List;
            //    20: dup            
            //    21: ldc             "getEnumEntryList(...)"
            //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    26: checkcast       Ljava/lang/Iterable;
            //    29: astore_2       
            //    30: aload_0         /* this */
            //    31: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    34: astore_3       
            //    35: astore          13
            //    37: iconst_0       
            //    38: istore          $i$f$associateBy
            //    40: aload_2         /* $this$associateBy$iv */
            //    41: bipush          10
            //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
            //    49: bipush          16
            //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
            //    54: istore          capacity$iv
            //    56: aload_2         /* $this$associateBy$iv */
            //    57: astore          6
            //    59: new             Ljava/util/LinkedHashMap;
            //    62: dup            
            //    63: iload           capacity$iv
            //    65: invokespecial   java/util/LinkedHashMap.<init>:(I)V
            //    68: checkcast       Ljava/util/Map;
            //    71: astore          destination$iv$iv
            //    73: iconst_0       
            //    74: istore          $i$f$associateByTo
            //    76: aload           $this$associateByTo$iv$iv
            //    78: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    83: astore          9
            //    85: aload           9
            //    87: invokeinterface java/util/Iterator.hasNext:()Z
            //    92: ifeq            147
            //    95: aload           9
            //    97: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   102: astore          element$iv$iv
            //   104: aload           destination$iv$iv
            //   106: aload           element$iv$iv
            //   108: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry;
            //   111: astore          11
            //   113: astore          14
            //   115: iconst_0       
            //   116: istore          $i$a$-associateBy-DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryProtos$1
            //   118: aload_3        
            //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   122: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   125: aload           it
            //   127: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.getName:()I
            //   130: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   133: aload           14
            //   135: swap           
            //   136: aload           element$iv$iv
            //   138: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //   143: pop            
            //   144: goto            85
            //   147: aload           destination$iv$iv
            //   149: nop            
            //   150: aload           13
            //   152: swap           
            //   153: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumEntryProtos:Ljava/util/Map;
            //   156: aload_0         /* this */
            //   157: aload_0         /* this */
            //   158: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   161: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   164: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   167: aload_0         /* this */
            //   168: aload_0         /* this */
            //   169: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   172: astore          15
            //   174: astore          16
            //   176: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$0;
            //   179: dup            
            //   180: aload           16
            //   182: aload           15
            //   184: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;)V
            //   187: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunctionWithNullableValues:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
            //   192: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumEntryByName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
            //   195: aload_0         /* this */
            //   196: aload_0         /* this */
            //   197: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   200: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   203: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
            //   206: aload_0         /* this */
            //   207: astore          15
            //   209: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$1;
            //   212: dup            
            //   213: aload           15
            //   215: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors;)V
            //   218: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   223: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumMemberNames:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
            //   226: return         
            //    Signature:
            //  ()V
            //    StackMapTable: 00 02 FF 00 55 00 0E 07 00 02 00 00 07 00 21 00 00 00 07 00 60 00 07 00 66 00 00 00 07 00 02 00 00 FF 00 3D 00 0E 07 00 02 00 00 00 00 00 00 07 00 60 00 00 00 00 00 07 00 02 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Nullable
        public final ClassDescriptor findEnumEntry(@NotNull final Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.enumEntryByName.invoke(name);
        }
        
        private final Set<Name> computeEnumMemberNames() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: dup            
            //     4: invokespecial   java/util/HashSet.<init>:()V
            //     7: astore_1        /* result */
            //     8: aload_0         /* this */
            //     9: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //    12: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    15: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
            //    20: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    25: astore_2       
            //    26: aload_2        
            //    27: invokeinterface java/util/Iterator.hasNext:()Z
            //    32: ifeq            122
            //    35: aload_2        
            //    36: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    41: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    44: astore_3        /* supertype */
            //    45: aload_3         /* supertype */
            //    46: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
            //    49: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
            //    52: aconst_null    
            //    53: aconst_null    
            //    54: iconst_3       
            //    55: aconst_null    
            //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
            //    59: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    64: astore          4
            //    66: aload           4
            //    68: invokeinterface java/util/Iterator.hasNext:()Z
            //    73: ifeq            26
            //    76: aload           4
            //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    86: astore          descriptor
            //    88: aload           descriptor
            //    90: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
            //    93: ifne            104
            //    96: aload           descriptor
            //    98: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
            //   101: ifeq            66
            //   104: aload_1         /* result */
            //   105: aload           descriptor
            //   107: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
            //   110: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   115: invokevirtual   java/util/HashSet.add:(Ljava/lang/Object;)Z
            //   118: pop            
            //   119: goto            66
            //   122: aload_0         /* this */
            //   123: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   126: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //   129: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFunctionList:()Ljava/util/List;
            //   132: dup            
            //   133: ldc             "getFunctionList(...)"
            //   135: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   138: checkcast       Ljava/lang/Iterable;
            //   141: astore_2       
            //   142: aload_0         /* this */
            //   143: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   146: astore_3       
            //   147: iconst_0       
            //   148: istore          $i$f$mapTo
            //   150: aload_2         /* $this$mapTo$iv */
            //   151: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   156: astore          5
            //   158: aload           5
            //   160: invokeinterface java/util/Iterator.hasNext:()Z
            //   165: ifeq            220
            //   168: aload           5
            //   170: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   175: astore          item$iv
            //   177: aload_1         /* result */
            //   178: checkcast       Ljava/util/Collection;
            //   181: aload           item$iv
            //   183: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
            //   186: astore          7
            //   188: astore          9
            //   190: iconst_0       
            //   191: istore          $i$a$-mapTo-DeserializedClassDescriptor$EnumEntryClassDescriptors$computeEnumMemberNames$1
            //   193: aload_3        
            //   194: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   197: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   200: aload           it
            //   202: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
            //   205: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   208: aload           9
            //   210: swap           
            //   211: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   216: pop            
            //   217: goto            158
            //   220: aload_1         /* result */
            //   221: checkcast       Ljava/util/Collection;
            //   224: checkcast       Ljava/util/Set;
            //   227: aload_0         /* this */
            //   228: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   231: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
            //   234: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getPropertyList:()Ljava/util/List;
            //   237: dup            
            //   238: ldc             "getPropertyList(...)"
            //   240: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   243: checkcast       Ljava/lang/Iterable;
            //   246: astore_2       
            //   247: aload_0         /* this */
            //   248: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
            //   251: astore_3       
            //   252: astore          9
            //   254: iconst_0       
            //   255: istore          $i$f$mapTo
            //   257: aload_2         /* $this$mapTo$iv */
            //   258: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   263: astore          5
            //   265: aload           5
            //   267: invokeinterface java/util/Iterator.hasNext:()Z
            //   272: ifeq            327
            //   275: aload           5
            //   277: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   282: astore          item$iv
            //   284: aload_1         /* result */
            //   285: checkcast       Ljava/util/Collection;
            //   288: aload           item$iv
            //   290: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
            //   293: astore          7
            //   295: astore          10
            //   297: iconst_0       
            //   298: istore          $i$a$-mapTo-DeserializedClassDescriptor$EnumEntryClassDescriptors$computeEnumMemberNames$2
            //   300: aload_3        
            //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
            //   304: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
            //   307: aload           it
            //   309: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getName:()I
            //   312: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   315: aload           10
            //   317: swap           
            //   318: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   323: pop            
            //   324: goto            265
            //   327: aload_1         /* result */
            //   328: checkcast       Ljava/util/Collection;
            //   331: aload           9
            //   333: swap           
            //   334: checkcast       Ljava/lang/Iterable;
            //   337: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
            //   340: areturn        
            //    Signature:
            //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
            //    StackMapTable: 00 08 FD 00 1A 07 00 C8 07 00 66 FD 00 27 00 07 00 66 FC 00 25 07 00 E2 FF 00 11 00 02 07 00 02 07 00 C8 00 00 FF 00 23 00 06 07 00 02 07 00 C8 00 07 00 21 00 07 00 66 00 00 FF 00 3D 00 02 07 00 02 07 00 C8 00 00 FF 00 2C 00 0A 00 07 00 C8 00 07 00 21 00 07 00 66 00 00 00 07 00 F8 00 00 FF 00 3D 00 0A 00 07 00 C8 00 00 00 00 00 00 00 07 00 F8 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        public final Collection<ClassDescriptor> all() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.enumEntryProtos:Ljava/util/Map;
            //     4: invokeinterface java/util/Map.keySet:()Ljava/util/Set;
            //     9: checkcast       Ljava/lang/Iterable;
            //    12: astore_1        /* $this$mapNotNull$iv */
            //    13: iconst_0       
            //    14: istore_2        /* $i$f$mapNotNull */
            //    15: aload_1         /* $this$mapNotNull$iv */
            //    16: astore_3       
            //    17: new             Ljava/util/ArrayList;
            //    20: dup            
            //    21: invokespecial   java/util/ArrayList.<init>:()V
            //    24: checkcast       Ljava/util/Collection;
            //    27: astore          destination$iv$iv
            //    29: iconst_0       
            //    30: istore          $i$f$mapNotNullTo
            //    32: aload_3         /* $this$mapNotNullTo$iv$iv */
            //    33: astore          $this$forEach$iv$iv$iv
            //    35: iconst_0       
            //    36: istore          $i$f$forEach
            //    38: aload           $this$forEach$iv$iv$iv
            //    40: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    45: astore          8
            //    47: aload           8
            //    49: invokeinterface java/util/Iterator.hasNext:()Z
            //    54: ifeq            116
            //    57: aload           8
            //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    64: astore          element$iv$iv$iv
            //    66: aload           element$iv$iv$iv
            //    68: astore          element$iv$iv
            //    70: iconst_0       
            //    71: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
            //    73: aload           element$iv$iv
            //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    78: astore          name
            //    80: iconst_0       
            //    81: istore          $i$a$-mapNotNull-DeserializedClassDescriptor$EnumEntryClassDescriptors$all$1
            //    83: aload_0         /* this */
            //    84: aload           name
            //    86: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor$EnumEntryClassDescriptors.findEnumEntry:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //    89: dup            
            //    90: ifnull          111
            //    93: astore          it$iv$iv
            //    95: iconst_0       
            //    96: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
            //    98: aload           destination$iv$iv
            //   100: aload           it$iv$iv
            //   102: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   107: pop            
            //   108: goto            112
            //   111: pop            
            //   112: nop            
            //   113: goto            47
            //   116: nop            
            //   117: aload           destination$iv$iv
            //   119: checkcast       Ljava/util/List;
            //   122: nop            
            //   123: checkcast       Ljava/util/Collection;
            //   126: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;>;
            //    StackMapTable: 00 04 FF 00 2F 00 09 07 00 02 00 00 00 07 00 D5 00 00 00 07 00 66 00 00 F7 00 3F 07 00 C2 00 FF 00 03 00 05 00 00 00 00 07 00 D5 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private static final List enumEntryByName$lambda$3$lambda$2$lambda$1(final DeserializedClassDescriptor this$0, final ProtoBuf.EnumEntry $proto) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter($proto, "$proto");
            return CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.getC().getComponents().getAnnotationAndConstantLoader().loadEnumEntryAnnotations(this$0.getThisAsProtoContainer$deserialization(), $proto));
        }
        
        private static final ClassDescriptor enumEntryByName$lambda$3(final EnumEntryClassDescriptors this$0, final DeserializedClassDescriptor this$1, final Name name) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Intrinsics.checkNotNullParameter(name, "name");
            final ProtoBuf.EnumEntry enumEntry = this$0.enumEntryProtos.get(name);
            EnumEntrySyntheticClassDescriptor create;
            if (enumEntry != null) {
                final ProtoBuf.EnumEntry proto = enumEntry;
                final int n = 0;
                create = EnumEntrySyntheticClassDescriptor.create(this$1.getC().getStorageManager(), this$1, name, this$0.enumMemberNames, new DeserializedAnnotations(this$1.getC().getStorageManager(), new DeserializedClassDescriptor$EnumEntryClassDescriptors$$Lambda$2(this$1, proto)), SourceElement.NO_SOURCE);
            }
            else {
                create = null;
            }
            return create;
        }
        
        private static final Set enumMemberNames$lambda$4(final EnumEntryClassDescriptors this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.computeEnumMemberNames();
        }
    }
}
