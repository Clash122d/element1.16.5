// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeRefinementSupport;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.sequences.Sequence;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.jvm.functions.Function1;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDescriptorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorUtils.kt\norg/jetbrains/kotlin/resolve/descriptorUtil/DescriptorUtilsKt\n+ 2 ClassKind.kt\norg/jetbrains/kotlin/descriptors/ClassKindKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,469:1\n34#2:470\n827#3:471\n855#3,2:472\n1611#3,9:474\n1863#3:483\n1864#3:485\n1620#3:486\n827#3:487\n855#3,2:488\n827#3:492\n855#3,2:493\n360#3,7:496\n1755#3,3:503\n2632#3,3:506\n1557#3:509\n1628#3,3:510\n1#4:484\n1#4:495\n1310#5,2:490\n*S KotlinDebug\n*F\n+ 1 DescriptorUtils.kt\norg/jetbrains/kotlin/resolve/descriptorUtil/DescriptorUtilsKt\n*L\n148#1:470\n167#1:471\n167#1:472,2\n168#1:474,9\n168#1:483\n168#1:485\n168#1:486\n175#1:487\n175#1:488,2\n236#1:492\n236#1:493,2\n306#1:496,7\n452#1:503,3\n458#1:506,3\n208#1:509\n208#1:510,3\n168#1:484\n229#1:490,2\n*E\n" })
public final class DescriptorUtilsKt
{
    @NotNull
    private static final Name RETENTION_PARAMETER_NAME;
    
    @NotNull
    public static final FqNameUnsafe getFqNameUnsafe(@NotNull final DeclarationDescriptor $this$fqNameUnsafe) {
        Intrinsics.checkNotNullParameter($this$fqNameUnsafe, "<this>");
        final FqNameUnsafe fqName = DescriptorUtils.getFqName($this$fqNameUnsafe);
        Intrinsics.checkNotNullExpressionValue(fqName, "getFqName(...)");
        return fqName;
    }
    
    @NotNull
    public static final FqName getFqNameSafe(@NotNull final DeclarationDescriptor $this$fqNameSafe) {
        Intrinsics.checkNotNullParameter($this$fqNameSafe, "<this>");
        final FqName fqNameSafe = DescriptorUtils.getFqNameSafe($this$fqNameSafe);
        Intrinsics.checkNotNullExpressionValue(fqNameSafe, "getFqNameSafe(...)");
        return fqNameSafe;
    }
    
    @NotNull
    public static final ModuleDescriptor getModule(@NotNull final DeclarationDescriptor $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "<this>");
        final ModuleDescriptor containingModule = DescriptorUtils.getContainingModule($this$module);
        Intrinsics.checkNotNullExpressionValue(containingModule, "getContainingModule(...)");
        return containingModule;
    }
    
    @Nullable
    public static final ClassDescriptor resolveTopLevelClass(@NotNull final ModuleDescriptor $this$resolveTopLevelClass, @NotNull final FqName topLevelClassFqName, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter($this$resolveTopLevelClass, "<this>");
        Intrinsics.checkNotNullParameter(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics.checkNotNullParameter(location, "location");
        final boolean b = !topLevelClassFqName.isRoot();
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        final ClassifierDescriptor contributedClassifier = $this$resolveTopLevelClass.getPackage(topLevelClassFqName.parent()).getMemberScope().getContributedClassifier(topLevelClassFqName.shortName(), location);
        return (contributedClassifier instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier) : null;
    }
    
    @Nullable
    public static final ClassId getClassId(@Nullable final ClassifierDescriptor $this$classId) {
        if ($this$classId != null) {
            final DeclarationDescriptor containingDeclaration = $this$classId.getContainingDeclaration();
            if (containingDeclaration != null) {
                final DeclarationDescriptor owner = containingDeclaration;
                final int n = 0;
                final DeclarationDescriptor declarationDescriptor = owner;
                ClassId nestedClassId;
                if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                    final FqName fqName;
                    final Name name;
                    nestedClassId = new ClassId(fqName, name);
                    fqName = ((PackageFragmentDescriptor)owner).getFqName();
                    name = $this$classId.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                }
                else if (declarationDescriptor instanceof ClassifierDescriptorWithTypeParameters) {
                    final ClassId classId = getClassId((ClassifierDescriptor)owner);
                    if (classId != null) {
                        final Name name2 = $this$classId.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        nestedClassId = classId.createNestedClassId(name2);
                    }
                    else {
                        nestedClassId = null;
                    }
                }
                else {
                    nestedClassId = null;
                }
                return nestedClassId;
            }
        }
        return null;
    }
    
    @Nullable
    public static final ClassDescriptor getSuperClassNotAny(@NotNull final ClassDescriptor $this$getSuperClassNotAny) {
        Intrinsics.checkNotNullParameter($this$getSuperClassNotAny, "<this>");
        for (final KotlinType supertype : $this$getSuperClassNotAny.getDefaultType().getConstructor().getSupertypes()) {
            if (!KotlinBuiltIns.isAnyOrNullableAny(supertype)) {
                final ClassifierDescriptor superClassifier = supertype.getConstructor().getDeclarationDescriptor();
                if (DescriptorUtils.isClassOrEnumClass(superClassifier)) {
                    Intrinsics.checkNotNull(superClassifier, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (ClassDescriptor)superClassifier;
                }
                continue;
            }
        }
        return null;
    }
    
    @NotNull
    public static final KotlinBuiltIns getBuiltIns(@NotNull final DeclarationDescriptor $this$builtIns) {
        Intrinsics.checkNotNullParameter($this$builtIns, "<this>");
        return getModule($this$builtIns).getBuiltIns();
    }
    
    public static final boolean declaresOrInheritsDefaultValue(@NotNull final ValueParameterDescriptor $this$declaresOrInheritsDefaultValue) {
        Intrinsics.checkNotNullParameter($this$declaresOrInheritsDefaultValue, "<this>");
        final Boolean ifAny = DFS.ifAny((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf($this$declaresOrInheritsDefaultValue), DescriptorUtilsKt$$Lambda$0.INSTANCE, (Function1<Object, Boolean>)DescriptorUtilsKt$declaresOrInheritsDefaultValue.DescriptorUtilsKt$declaresOrInheritsDefaultValue$2.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(ifAny, "ifAny(...)");
        return ifAny;
    }
    
    @NotNull
    public static final Sequence<DeclarationDescriptor> getParentsWithSelf(@NotNull final DeclarationDescriptor $this$parentsWithSelf) {
        Intrinsics.checkNotNullParameter($this$parentsWithSelf, "<this>");
        return SequencesKt__SequencesKt.generateSequence($this$parentsWithSelf, DescriptorUtilsKt$$Lambda$1.INSTANCE);
    }
    
    @NotNull
    public static final Sequence<DeclarationDescriptor> getParents(@NotNull final DeclarationDescriptor $this$parents) {
        Intrinsics.checkNotNullParameter($this$parents, "<this>");
        return SequencesKt___SequencesKt.drop((Sequence<? extends DeclarationDescriptor>)getParentsWithSelf($this$parents), 1);
    }
    
    @NotNull
    public static final CallableMemberDescriptor getPropertyIfAccessor(@NotNull final CallableMemberDescriptor $this$propertyIfAccessor) {
        Intrinsics.checkNotNullParameter($this$propertyIfAccessor, "<this>");
        CallableMemberDescriptor callableMemberDescriptor;
        if ($this$propertyIfAccessor instanceof PropertyAccessorDescriptor) {
            final PropertyDescriptor correspondingProperty = ((PropertyAccessorDescriptor)$this$propertyIfAccessor).getCorrespondingProperty();
            Intrinsics.checkNotNullExpressionValue(correspondingProperty, "getCorrespondingProperty(...)");
            callableMemberDescriptor = correspondingProperty;
        }
        else {
            callableMemberDescriptor = $this$propertyIfAccessor;
        }
        return callableMemberDescriptor;
    }
    
    @Nullable
    public static final FqName fqNameOrNull(@NotNull final DeclarationDescriptor $this$fqNameOrNull) {
        Intrinsics.checkNotNullParameter($this$fqNameOrNull, "<this>");
        final FqNameUnsafe it = getFqNameUnsafe($this$fqNameOrNull);
        final int n = 0;
        final FqNameUnsafe fqNameUnsafe = it.isSafe() ? it : null;
        return (fqNameUnsafe != null) ? fqNameUnsafe.toSafe() : null;
    }
    
    @Nullable
    public static final CallableMemberDescriptor firstOverridden(@NotNull final CallableMemberDescriptor $this$firstOverridden, final boolean useOriginal, @NotNull final Function1<? super CallableMemberDescriptor, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$firstOverridden, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        final Ref.ObjectRef result = new Ref.ObjectRef();
        return DFS.dfs((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf($this$firstOverridden), new DescriptorUtilsKt$$Lambda$2(useOriginal), (DFS.NodeHandler<Object, CallableMemberDescriptor>)new DescriptorUtilsKt$firstOverridden.DescriptorUtilsKt$firstOverridden$2(result, (Function1)predicate));
    }
    
    @NotNull
    public static final Sequence<CallableMemberDescriptor> overriddenTreeAsSequence(@NotNull final CallableMemberDescriptor $this$overriddenTreeAsSequence, final boolean useOriginal) {
        Intrinsics.checkNotNullParameter($this$overriddenTreeAsSequence, "<this>");
        final CallableMemberDescriptor $this$overriddenTreeAsSequence_u24lambda_u2412 = useOriginal ? $this$overriddenTreeAsSequence.getOriginal() : $this$overriddenTreeAsSequence;
        final int n = 0;
        final Sequence<CallableMemberDescriptor> sequence = SequencesKt__SequencesKt.sequenceOf($this$overriddenTreeAsSequence_u24lambda_u2412);
        final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = $this$overriddenTreeAsSequence_u24lambda_u2412.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
        return (Sequence<CallableMemberDescriptor>)SequencesKt___SequencesKt.plus((Sequence<?>)sequence, (Sequence<?>)SequencesKt___SequencesKt.flatMap((Sequence<?>)CollectionsKt___CollectionsKt.asSequence((Iterable<?>)overriddenDescriptors), (Function1<? super Object, ? extends Sequence<?>>)new DescriptorUtilsKt$$Lambda$3(useOriginal)));
    }
    
    @Nullable
    public static final ClassDescriptor getAnnotationClass(@NotNull final AnnotationDescriptor $this$annotationClass) {
        Intrinsics.checkNotNullParameter($this$annotationClass, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$annotationClass.getType().getConstructor().getDeclarationDescriptor();
        return (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
    }
    
    @NotNull
    public static final KotlinTypeRefiner getKotlinTypeRefiner(@NotNull final ModuleDescriptor $this$getKotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter($this$getKotlinTypeRefiner, "<this>");
        final kotlin.reflect.jvm.internal.impl.types.checker.Ref<TypeRefinementSupport> ref = $this$getKotlinTypeRefiner.getCapability(KotlinTypeRefinerKt.getREFINER_CAPABILITY());
        final TypeRefinementSupport refinerCapability = (ref != null) ? ref.getValue() : null;
        return (refinerCapability instanceof TypeRefinementSupport.Enabled) ? ((TypeRefinementSupport.Enabled)refinerCapability).getTypeRefiner() : KotlinTypeRefiner.Default.INSTANCE;
    }
    
    public static final boolean isTypeRefinementEnabled(@NotNull final ModuleDescriptor $this$isTypeRefinementEnabled) {
        Intrinsics.checkNotNullParameter($this$isTypeRefinementEnabled, "<this>");
        final kotlin.reflect.jvm.internal.impl.types.checker.Ref<TypeRefinementSupport> ref = $this$isTypeRefinementEnabled.getCapability(KotlinTypeRefinerKt.getREFINER_CAPABILITY());
        if (ref != null) {
            final TypeRefinementSupport typeRefinementSupport = ref.getValue();
            if (typeRefinementSupport != null) {
                return typeRefinementSupport.isEnabled();
            }
        }
        return false;
    }
    
    @Nullable
    public static final InlineClassRepresentation<SimpleType> getInlineClassRepresentation(@Nullable final ClassDescriptor $this$inlineClassRepresentation) {
        final ValueClassRepresentation<SimpleType> valueClassRepresentation = ($this$inlineClassRepresentation != null) ? $this$inlineClassRepresentation.getValueClassRepresentation() : null;
        return (valueClassRepresentation instanceof InlineClassRepresentation) ? ((InlineClassRepresentation<SimpleType>)valueClassRepresentation) : null;
    }
    
    @Nullable
    public static final MultiFieldValueClassRepresentation<SimpleType> getMultiFieldValueClassRepresentation(@Nullable final ClassDescriptor $this$multiFieldValueClassRepresentation) {
        final ValueClassRepresentation<SimpleType> valueClassRepresentation = ($this$multiFieldValueClassRepresentation != null) ? $this$multiFieldValueClassRepresentation.getValueClassRepresentation() : null;
        return (valueClassRepresentation instanceof MultiFieldValueClassRepresentation) ? ((MultiFieldValueClassRepresentation<SimpleType>)valueClassRepresentation) : null;
    }
    
    private static final Iterable declaresOrInheritsDefaultValue$lambda$5(final ValueParameterDescriptor current) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //     6: checkcast       Ljava/lang/Iterable;
        //     9: astore_1        /* $this$map$iv */
        //    10: iconst_0       
        //    11: istore_2        /* $i$f$map */
        //    12: aload_1         /* $this$map$iv */
        //    13: astore_3       
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: aload_1         /* $this$map$iv */
        //    19: bipush          10
        //    21: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload_3         /* $this$mapTo$iv$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            95
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          item$iv$iv
        //    62: aload           destination$iv$iv
        //    64: aload           item$iv$iv
        //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    69: astore          8
        //    71: astore          10
        //    73: iconst_0       
        //    74: istore          $i$a$-map-DescriptorUtilsKt$declaresOrInheritsDefaultValue$1$1
        //    76: aload           p0
        //    78: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getOriginal:()Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //    83: aload           10
        //    85: swap           
        //    86: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: goto            43
        //    95: aload           destination$iv$iv
        //    97: checkcast       Ljava/util/List;
        //   100: nop            
        //   101: checkcast       Ljava/lang/Iterable;
        //   104: areturn        
        //    StackMapTable: 00 02 FF 00 2B 00 07 00 00 00 00 07 00 C9 00 07 00 CF 00 00 F9 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final DeclarationDescriptor _get_parentsWithSelf_$lambda$8(final DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContainingDeclaration();
    }
    
    private static final Iterable firstOverridden$lambda$10(final boolean $useOriginal, final CallableMemberDescriptor current) {
        final CallableMemberDescriptor callableMemberDescriptor;
        final CallableMemberDescriptor descriptor = callableMemberDescriptor = ($useOriginal ? ((current != null) ? current.getOriginal() : null) : current);
        if (callableMemberDescriptor != null) {
            final Collection<? extends CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.getOverriddenDescriptors();
            if (overriddenDescriptors != null) {
                return overriddenDescriptors;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    private static final Sequence overriddenTreeAsSequence$lambda$12$lambda$11(final boolean $useOriginal, final CallableMemberDescriptor it) {
        Intrinsics.checkNotNull(it);
        return overriddenTreeAsSequence(it, $useOriginal);
    }
    
    static {
        final Name identifier = Name.identifier("value");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        RETENTION_PARAMETER_NAME = identifier;
    }
}
