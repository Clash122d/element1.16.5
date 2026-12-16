// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;

@SourceDebugExtension({ "SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,322:1\n1755#2,3:323\n1755#2,3:326\n1053#2:334\n1557#2:336\n1628#2,3:337\n1148#3:329\n1317#3:330\n1318#3:332\n1149#3:333\n1#4:331\n1#4:335\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor\n*L\n185#1:323,3\n188#1:326,3\n202#1:334\n151#1:336\n151#1:337,3\n200#1:329\n200#1:330\n200#1:332\n200#1:333\n200#1:331\n*E\n" })
public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final LazyJavaResolverContext outerContext;
    @NotNull
    private final JavaClass jClass;
    @Nullable
    private final ClassDescriptor additionalSupertypeClassDescriptor;
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final Lazy moduleAnnotations$delegate;
    @NotNull
    private final ClassKind kind;
    @NotNull
    private final Modality modality;
    @NotNull
    private final Visibility visibility;
    private final boolean isInner;
    @NotNull
    private final LazyJavaClassTypeConstructor typeConstructor;
    @NotNull
    private final LazyJavaClassMemberScope unsubstitutedMemberScope;
    @NotNull
    private final ScopesHolderForClass<LazyJavaClassMemberScope> scopeHolder;
    @NotNull
    private final InnerClassesScopeWrapper innerClassesScope;
    @NotNull
    private final LazyJavaStaticClassScope staticScope;
    @NotNull
    private final Annotations annotations;
    @NotNull
    private final NotNullLazyValue<List<TypeParameterDescriptor>> declaredParameters;
    @NotNull
    private static final Set<String> PUBLIC_METHOD_NAMES_IN_OBJECT;
    
    public LazyJavaClassDescriptor(@NotNull final LazyJavaResolverContext outerContext, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final JavaClass jClass, @Nullable final ClassDescriptor additionalSupertypeClassDescriptor) {
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        super(outerContext.getStorageManager(), containingDeclaration, jClass.getName(), outerContext.getComponents().getSourceElementFactory().source(jClass), false);
        this.outerContext = outerContext;
        this.jClass = jClass;
        this.additionalSupertypeClassDescriptor = additionalSupertypeClassDescriptor;
        this.c = ContextKt.childForClassOrPackage$default(this.outerContext, this, this.jClass, 0, 4, null);
        this.c.getComponents().getJavaResolverCache().recordClass(this.jClass, this);
        final boolean b = this.jClass.getLightClassOriginKind() == null;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Creating LazyJavaClassDescriptor for light class " + this.jClass));
        }
        this.moduleAnnotations$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new LazyJavaClassDescriptor$$Lambda$0(this));
        this.kind = (this.jClass.isAnnotationType() ? ClassKind.ANNOTATION_CLASS : (this.jClass.isInterface() ? ClassKind.INTERFACE : (this.jClass.isEnum() ? ClassKind.ENUM_CLASS : ClassKind.CLASS)));
        this.modality = ((this.jClass.isAnnotationType() || this.jClass.isEnum()) ? Modality.FINAL : Modality.Companion.convertFromFlags(this.jClass.isSealed(), this.jClass.isSealed() || this.jClass.isAbstract() || this.jClass.isInterface(), !this.jClass.isFinal()));
        this.visibility = this.jClass.getVisibility();
        this.isInner = (this.jClass.getOuterClass() != null && !this.jClass.isStatic());
        this.typeConstructor = new LazyJavaClassTypeConstructor();
        this.unsubstitutedMemberScope = new LazyJavaClassMemberScope(this.c, this, this.jClass, this.additionalSupertypeClassDescriptor != null, null, 16, null);
        this.scopeHolder = ScopesHolderForClass.Companion.create((ClassDescriptor)this, this.c.getStorageManager(), this.c.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner(), (Function1<? super KotlinTypeRefiner, ? extends LazyJavaClassMemberScope>)new LazyJavaClassDescriptor$$Lambda$1(this));
        this.innerClassesScope = new InnerClassesScopeWrapper(this.unsubstitutedMemberScope);
        this.staticScope = new LazyJavaStaticClassScope(this.c, this.jClass, this);
        this.annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.c, this.jClass);
        this.declaredParameters = this.c.getStorageManager().createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)new LazyJavaClassDescriptor$$Lambda$2(this));
    }
    
    @NotNull
    public final JavaClass getJClass() {
        return this.jClass;
    }
    
    @Nullable
    public final List<JavaAnnotation> getModuleAnnotations() {
        return this.moduleAnnotations$delegate.getValue();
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
        DescriptorVisibility descriptorVisibility;
        if (Intrinsics.areEqual(this.visibility, DescriptorVisibilities.PRIVATE) && this.jClass.getOuterClass() == null) {
            final DescriptorVisibility package_VISIBILITY = JavaDescriptorVisibilities.PACKAGE_VISIBILITY;
            Intrinsics.checkNotNull(package_VISIBILITY);
            descriptorVisibility = package_VISIBILITY;
        }
        else {
            descriptorVisibility = UtilsKt.toDescriptorVisibility(this.visibility);
        }
        return descriptorVisibility;
    }
    
    @Override
    public boolean isInner() {
        return this.isInner;
    }
    
    @Override
    public boolean isData() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public boolean isFun() {
        return false;
    }
    
    @Override
    public boolean isValue() {
        return false;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }
    
    @NotNull
    @Override
    protected LazyJavaClassMemberScope getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this.scopeHolder.getScope(kotlinTypeRefiner);
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedInnerClassesScope() {
        return this.innerClassesScope;
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        return this.staticScope;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return null;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public LazyJavaClassMemberScope getUnsubstitutedMemberScope() {
        final MemberScope unsubstitutedMemberScope = super.getUnsubstitutedMemberScope();
        Intrinsics.checkNotNull(unsubstitutedMemberScope, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope)unsubstitutedMemberScope;
    }
    
    @NotNull
    @Override
    public List<ClassConstructorDescriptor> getConstructors() {
        return this.unsubstitutedMemberScope.getConstructors$descriptors_jvm().invoke();
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.declaredParameters.invoke();
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.modality:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //     4: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.SEALED:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //     7: if_acmpne       200
        //    10: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage.COMMON:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;
        //    13: iconst_0       
        //    14: iconst_0       
        //    15: aconst_null    
        //    16: bipush          7
        //    18: aconst_null    
        //    19: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributesKt.toAttributes$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;ZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //    22: astore_1        /* attributes */
        //    23: aload_0         /* this */
        //    24: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getPermittedTypes:()Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    32: astore_2       
        //    33: new             Ljava/util/ArrayList;
        //    36: dup            
        //    37: invokespecial   java/util/ArrayList.<init>:()V
        //    40: checkcast       Ljava/util/List;
        //    43: checkcast       Ljava/util/Collection;
        //    46: astore_3       
        //    47: nop            
        //    48: iconst_0       
        //    49: istore          $i$f$mapNotNullTo
        //    51: aload_2         /* $this$mapNotNullTo$iv */
        //    52: astore          $this$forEach$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$forEach
        //    57: aload           $this$forEach$iv$iv
        //    59: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    64: astore          7
        //    66: aload           7
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            171
        //    76: aload           7
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          element$iv$iv
        //    85: aload           element$iv$iv
        //    87: astore          element$iv
        //    89: iconst_0       
        //    90: istore          $i$a$-forEach-SequencesKt___SequencesKt$mapNotNullTo$1$iv
        //    92: aload           element$iv
        //    94: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;
        //    97: astore          it
        //    99: iconst_0       
        //   100: istore          $i$a$-mapNotNullTo-LazyJavaClassDescriptor$getSealedSubclasses$1
        //   102: aload_0         /* this */
        //   103: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   109: aload           it
        //   111: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   114: aload_1         /* attributes */
        //   115: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   118: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   121: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   126: astore          13
        //   128: aload           13
        //   130: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   133: ifeq            144
        //   136: aload           13
        //   138: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   141: goto            145
        //   144: aconst_null    
        //   145: dup            
        //   146: ifnull          166
        //   149: astore          it$iv
        //   151: iconst_0       
        //   152: istore          $i$a$-let-SequencesKt___SequencesKt$mapNotNullTo$1$1$iv
        //   154: aload_3         /* destination$iv */
        //   155: aload           it$iv
        //   157: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   162: pop            
        //   163: goto            167
        //   166: pop            
        //   167: nop            
        //   168: goto            66
        //   171: nop            
        //   172: aload_3         /* destination$iv */
        //   173: checkcast       Ljava/lang/Iterable;
        //   176: astore_2       
        //   177: nop            
        //   178: iconst_0       
        //   179: istore_3        /* $i$f$sortedBy */
        //   180: aload_2         /* $this$sortedBy$iv */
        //   181: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$getSealedSubclasses$$inlined$sortedBy$1;
        //   184: dup            
        //   185: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$getSealedSubclasses$$inlined$sortedBy$1.<init>:()V
        //   188: checkcast       Ljava/util/Comparator;
        //   191: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   194: checkcast       Ljava/util/Collection;
        //   197: goto            206
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   203: checkcast       Ljava/util/Collection;
        //   206: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;>;
        //    StackMapTable: 00 08 FF 00 42 00 08 07 00 02 07 01 C4 00 07 01 BC 00 00 00 07 01 C6 00 00 FB 00 4D 40 07 00 86 54 07 00 86 00 FF 00 03 00 04 00 00 00 07 01 BC 00 00 FF 00 1C 00 00 00 00 45 07 01 BC
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
        return null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.getFqNameUnsafe(this);
    }
    
    @NotNull
    public final LazyJavaClassDescriptor copy$descriptors_jvm(@NotNull final JavaResolverCache javaResolverCache, @Nullable final ClassDescriptor additionalSupertypeClassDescriptor) {
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        final LazyJavaResolverContext replaceComponents = ContextKt.replaceComponents(this.c, this.c.getComponents().replace(javaResolverCache));
        final DeclarationDescriptor containingDeclaration = this.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        return new LazyJavaClassDescriptor(replaceComponents, containingDeclaration, this.jClass, additionalSupertypeClassDescriptor);
    }
    
    private static final List moduleAnnotations_delegate$lambda$2(final LazyJavaClassDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ClassId classId = DescriptorUtilsKt.getClassId(this$0);
        List<JavaAnnotation> annotationsForModuleOwnerOfClass;
        if (classId != null) {
            final ClassId it = classId;
            final int n = 0;
            annotationsForModuleOwnerOfClass = this$0.outerContext.getComponents().getJavaModuleResolver().getAnnotationsForModuleOwnerOfClass(it);
        }
        else {
            annotationsForModuleOwnerOfClass = null;
        }
        return annotationsForModuleOwnerOfClass;
    }
    
    private static final LazyJavaClassMemberScope scopeHolder$lambda$3(final LazyJavaClassDescriptor this$0, final KotlinTypeRefiner it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return new LazyJavaClassMemberScope(this$0.c, this$0, this$0.jClass, this$0.additionalSupertypeClassDescriptor != null, this$0.unsubstitutedMemberScope);
    }
    
    private static final List declaredParameters$lambda$5(final LazyJavaClassDescriptor this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getTypeParameters:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_1        /* $this$map$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$map */
        //    22: aload_1         /* $this$map$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_1         /* $this$map$iv */
        //    29: bipush          10
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    34: invokespecial   java/util/ArrayList.<init>:(I)V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapTo
        //    45: aload_3         /* $this$mapTo$iv$iv */
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          6
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            165
        //    63: aload           6
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;
        //    79: astore          8
        //    81: astore          10
        //    83: iconst_0       
        //    84: istore          $i$a$-map-LazyJavaClassDescriptor$declaredParameters$1$1
        //    86: aload_0         /* this$0 */
        //    87: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    90: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeParameterResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //    93: aload           p
        //    95: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver.resolveTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   100: dup            
        //   101: ifnonnull       153
        //   104: pop            
        //   105: new             Ljava/lang/AssertionError;
        //   108: dup            
        //   109: new             Ljava/lang/StringBuilder;
        //   112: dup            
        //   113: invokespecial   java/lang/StringBuilder.<init>:()V
        //   116: ldc_w           "Parameter "
        //   119: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   122: aload           p
        //   124: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   127: ldc_w           " surely belongs to class "
        //   130: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   133: aload_0         /* this$0 */
        //   134: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   137: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   140: ldc_w           ", so it must be resolved"
        //   143: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   146: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   149: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   152: athrow         
        //   153: aload           10
        //   155: swap           
        //   156: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   161: pop            
        //   162: goto            53
        //   165: aload           destination$iv$iv
        //   167: checkcast       Ljava/util/List;
        //   170: nop            
        //   171: areturn        
        //    StackMapTable: 00 03 FF 00 35 00 07 07 00 02 00 00 00 07 01 BC 00 07 01 C6 00 00 FF 00 63 00 0B 07 00 02 00 00 00 07 01 BC 00 07 01 C6 00 00 00 07 01 BC 00 01 07 02 6D FF 00 0B 00 05 00 00 00 00 07 01 BC 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final /* synthetic */ LazyJavaResolverContext access$getC$p(final LazyJavaClassDescriptor $this) {
        return $this.c;
    }
    
    static {
        Companion = new Companion(null);
        PUBLIC_METHOD_NAMES_IN_OBJECT = SetsKt__SetsKt.setOf(new String[] { "equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString" });
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
    
    @SourceDebugExtension({ "SMAP\nLazyJavaClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n1557#2:323\n1628#2,3:324\n1557#2:327\n1628#2,3:328\n1557#2:331\n1628#2,3:332\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassDescriptor.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor\n*L\n254#1:323\n254#1:324,3\n280#1:327\n280#1:328,3\n285#1:331\n285#1:332,3\n*E\n" })
    private final class LazyJavaClassTypeConstructor extends AbstractClassTypeConstructor
    {
        @NotNull
        private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
        
        public LazyJavaClassTypeConstructor() {
            super(LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this).getStorageManager());
            this.parameters = LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this).getStorageManager().createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)new LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$$Lambda$0(LazyJavaClassDescriptor.this));
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            return this.parameters.invoke();
        }
        
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getJClass:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
            //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getSupertypes:()Ljava/util/Collection;
            //    12: astore_1        /* javaTypes */
            //    13: new             Ljava/util/ArrayList;
            //    16: dup            
            //    17: aload_1         /* javaTypes */
            //    18: invokeinterface java/util/Collection.size:()I
            //    23: invokespecial   java/util/ArrayList.<init>:(I)V
            //    26: astore_2        /* result */
            //    27: new             Ljava/util/ArrayList;
            //    30: dup            
            //    31: iconst_0       
            //    32: invokespecial   java/util/ArrayList.<init>:(I)V
            //    35: astore_3        /* incomplete */
            //    36: aload_0         /* this */
            //    37: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.getPurelyImplementedSupertype:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    40: astore          purelyImplementedSupertype
            //    42: aload_1         /* javaTypes */
            //    43: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
            //    48: astore          5
            //    50: aload           5
            //    52: invokeinterface java/util/Iterator.hasNext:()Z
            //    57: ifeq            200
            //    60: aload           5
            //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    67: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;
            //    70: astore          javaType
            //    72: aload_0         /* this */
            //    73: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
            //    82: aload           javaType
            //    84: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
            //    87: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage.SUPERTYPE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;
            //    90: iconst_0       
            //    91: iconst_0       
            //    92: aconst_null    
            //    93: bipush          7
            //    95: aconst_null    
            //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributesKt.toAttributes$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;ZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
            //    99: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   102: astore          kotlinType
            //   104: aload_0         /* this */
            //   105: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //   111: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
            //   114: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSignatureEnhancement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;
            //   117: aload           kotlinType
            //   119: aload_0         /* this */
            //   120: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //   126: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceSuperType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   129: astore          enhancedKotlinType
            //   131: aload           enhancedKotlinType
            //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   136: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   141: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor;
            //   144: ifeq            154
            //   147: aload_3         /* incomplete */
            //   148: aload           javaType
            //   150: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   153: pop            
            //   154: aload           enhancedKotlinType
            //   156: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   159: aload           purelyImplementedSupertype
            //   161: dup            
            //   162: ifnull          171
            //   165: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   168: goto            173
            //   171: pop            
            //   172: aconst_null    
            //   173: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   176: ifeq            182
            //   179: goto            50
            //   182: aload           enhancedKotlinType
            //   184: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isAnyOrNullableAny:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   187: ifne            50
            //   190: aload_2         /* result */
            //   191: aload           enhancedKotlinType
            //   193: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
            //   196: pop            
            //   197: goto            50
            //   200: aload_2         /* result */
            //   201: checkcast       Ljava/util/Collection;
            //   204: aload_0         /* this */
            //   205: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   208: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getAdditionalSupertypeClassDescriptor$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   211: dup            
            //   212: ifnull          267
            //   215: astore          6
            //   217: aload_0         /* this */
            //   218: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   221: astore          7
            //   223: aload           6
            //   225: astore          8
            //   227: astore          14
            //   229: iconst_0       
            //   230: istore          $i$a$-let-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$computeSupertypes$1
            //   232: aload           it
            //   234: aload           7
            //   236: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   239: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/MappingUtilKt.createMappedTypeParametersSubstitution:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
            //   242: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.buildSubstitutor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
            //   245: aload           it
            //   247: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   252: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   255: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   258: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.substitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   261: aload           14
            //   263: swap           
            //   264: goto            269
            //   267: pop            
            //   268: aconst_null    
            //   269: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
            //   272: aload_2         /* result */
            //   273: checkcast       Ljava/util/Collection;
            //   276: aload           purelyImplementedSupertype
            //   278: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
            //   281: aload_3         /* incomplete */
            //   282: checkcast       Ljava/util/Collection;
            //   285: invokeinterface java/util/Collection.isEmpty:()Z
            //   290: ifne            297
            //   293: iconst_1       
            //   294: goto            298
            //   297: iconst_0       
            //   298: ifeq            447
            //   301: aload_0         /* this */
            //   302: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   305: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //   308: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
            //   311: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
            //   314: aload_0         /* this */
            //   315: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   318: aload_3         /* incomplete */
            //   319: checkcast       Ljava/lang/Iterable;
            //   322: astore          5
            //   324: astore          15
            //   326: astore          14
            //   328: iconst_0       
            //   329: istore          $i$f$map
            //   331: aload           $this$map$iv
            //   333: astore          7
            //   335: new             Ljava/util/ArrayList;
            //   338: dup            
            //   339: aload           $this$map$iv
            //   341: bipush          10
            //   343: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   346: invokespecial   java/util/ArrayList.<init>:(I)V
            //   349: checkcast       Ljava/util/Collection;
            //   352: astore          destination$iv$iv
            //   354: iconst_0       
            //   355: istore          $i$f$mapTo
            //   357: aload           $this$mapTo$iv$iv
            //   359: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   364: astore          10
            //   366: aload           10
            //   368: invokeinterface java/util/Iterator.hasNext:()Z
            //   373: ifeq            428
            //   376: aload           10
            //   378: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   383: astore          item$iv$iv
            //   385: aload           destination$iv$iv
            //   387: aload           item$iv$iv
            //   389: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
            //   392: astore          12
            //   394: astore          16
            //   396: iconst_0       
            //   397: istore          $i$a$-map-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$computeSupertypes$2
            //   399: aload           javaType
            //   401: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType"
            //   403: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   406: aload           javaType
            //   408: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;
            //   411: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getPresentableText:()Ljava/lang/String;
            //   416: aload           16
            //   418: swap           
            //   419: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   424: pop            
            //   425: goto            366
            //   428: aload           destination$iv$iv
            //   430: checkcast       Ljava/util/List;
            //   433: nop            
            //   434: astore          16
            //   436: aload           14
            //   438: aload           15
            //   440: aload           16
            //   442: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.reportIncompleteHierarchy:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)V
            //   447: aload_2         /* result */
            //   448: checkcast       Ljava/util/Collection;
            //   451: invokeinterface java/util/Collection.isEmpty:()Z
            //   456: ifne            463
            //   459: iconst_1       
            //   460: goto            464
            //   463: iconst_0       
            //   464: ifeq            480
            //   467: aload_2         /* result */
            //   468: checkcast       Ljava/lang/Iterable;
            //   471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   474: checkcast       Ljava/util/Collection;
            //   477: goto            504
            //   480: aload_0         /* this */
            //   481: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   484: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //   487: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   490: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
            //   495: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   498: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //   501: checkcast       Ljava/util/Collection;
            //   504: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 11 FF 00 32 00 06 07 00 02 00 07 00 4F 07 00 4F 07 00 62 07 00 64 00 00 FE 00 67 00 00 07 00 62 FF 00 10 00 09 07 00 02 00 07 00 4F 07 00 4F 07 00 62 07 00 64 00 00 07 00 62 00 02 07 00 9B 07 00 62 FF 00 01 00 09 07 00 02 00 07 00 4F 07 00 4F 07 00 62 07 00 64 00 00 07 00 62 00 02 07 00 9B 07 00 9B 08 FF 00 11 00 05 07 00 02 00 07 00 4F 07 00 4F 07 00 62 00 00 FF 00 42 00 05 07 00 02 00 07 00 4F 07 00 4F 07 00 62 00 02 07 00 51 07 00 B7 FF 00 01 00 05 07 00 02 00 07 00 4F 07 00 4F 07 00 62 00 02 07 00 51 07 00 62 FA 00 1B 40 01 FF 00 43 00 10 07 00 02 00 07 00 4F 00 00 00 00 00 07 00 51 00 07 00 64 00 00 00 07 00 EE 07 00 B7 00 00 FF 00 3D 00 10 07 00 02 00 07 00 4F 00 00 00 00 00 07 00 51 00 00 00 00 00 07 00 EE 07 00 B7 00 00 FF 00 12 00 03 07 00 02 00 07 00 4F 00 00 0F 40 01 F9 00 0F FF 00 17 00 00 00 01 07 00 51
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final KotlinType getPurelyImplementedSupertype() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.getPurelyImplementsFqNameFromAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
            //     4: dup            
            //     5: ifnull          50
            //     8: astore_3       
            //     9: aload_3        
            //    10: astore          fqName
            //    12: iconst_0       
            //    13: istore          $i$a$-takeIf-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$getPurelyImplementedSupertype$annotatedPurelyImplementedFqName$1
            //    15: aload           fqName
            //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.isRoot:()Z
            //    20: ifne            38
            //    23: aload           fqName
            //    25: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.BUILT_INS_PACKAGE_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    28: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.startsWith:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Z
            //    31: ifeq            38
            //    34: iconst_1       
            //    35: goto            39
            //    38: iconst_0       
            //    39: ifeq            46
            //    42: aload_3        
            //    43: goto            52
            //    46: aconst_null    
            //    47: goto            52
            //    50: pop            
            //    51: aconst_null    
            //    52: astore_1        /* annotatedPurelyImplementedFqName */
            //    53: aload_1         /* annotatedPurelyImplementedFqName */
            //    54: dup            
            //    55: ifnonnull       82
            //    58: pop            
            //    59: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider;
            //    62: aload_0         /* this */
            //    63: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
            //    72: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/FakePureImplementationsProvider.getPurelyImplementedInterface:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
            //    75: dup            
            //    76: ifnonnull       82
            //    79: pop            
            //    80: aconst_null    
            //    81: areturn        
            //    82: astore_2        /* purelyImplementedFqName */
            //    83: aload_0         /* this */
            //    84: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.access$getC$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
            //    90: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //    93: aload_2         /* purelyImplementedFqName */
            //    94: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_JAVA_LOADER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
            //    97: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
            //   100: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.resolveTopLevelClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   103: dup            
            //   104: ifnonnull       110
            //   107: pop            
            //   108: aconst_null    
            //   109: areturn        
            //   110: astore_3        /* classDescriptor */
            //   111: aload_3         /* classDescriptor */
            //   112: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   117: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   122: invokeinterface java/util/List.size:()I
            //   127: istore          supertypeParameterCount
            //   129: aload_0         /* this */
            //   130: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor$LazyJavaClassTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
            //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   136: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   141: dup            
            //   142: ldc_w           "getParameters(...)"
            //   145: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   148: astore          typeParameters
            //   150: aload           typeParameters
            //   152: invokeinterface java/util/List.size:()I
            //   157: istore          typeParameterCount
            //   159: nop            
            //   160: iload           typeParameterCount
            //   162: iload           supertypeParameterCount
            //   164: if_icmpne       286
            //   167: aload           typeParameters
            //   169: checkcast       Ljava/lang/Iterable;
            //   172: astore          $this$map$iv
            //   174: iconst_0       
            //   175: istore          $i$f$map
            //   177: aload           $this$map$iv
            //   179: astore          10
            //   181: new             Ljava/util/ArrayList;
            //   184: dup            
            //   185: aload           $this$map$iv
            //   187: bipush          10
            //   189: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   192: invokespecial   java/util/ArrayList.<init>:(I)V
            //   195: checkcast       Ljava/util/Collection;
            //   198: astore          destination$iv$iv
            //   200: iconst_0       
            //   201: istore          $i$f$mapTo
            //   203: aload           $this$mapTo$iv$iv
            //   205: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   210: astore          13
            //   212: aload           13
            //   214: invokeinterface java/util/Iterator.hasNext:()Z
            //   219: ifeq            277
            //   222: aload           13
            //   224: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   229: astore          item$iv$iv
            //   231: aload           destination$iv$iv
            //   233: aload           item$iv$iv
            //   235: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   238: astore          15
            //   240: astore          18
            //   242: iconst_0       
            //   243: istore          $i$a$-map-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$getPurelyImplementedSupertype$parametersAsTypeProjections$1
            //   245: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   248: dup            
            //   249: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   252: aload           parameter
            //   254: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   259: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   262: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   265: aload           18
            //   267: swap           
            //   268: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   273: pop            
            //   274: goto            212
            //   277: aload           destination$iv$iv
            //   279: checkcast       Ljava/util/List;
            //   282: nop            
            //   283: goto            439
            //   286: iload           typeParameterCount
            //   288: iconst_1       
            //   289: if_icmpne       437
            //   292: iload           supertypeParameterCount
            //   294: iconst_1       
            //   295: if_icmple       437
            //   298: aload_1         /* annotatedPurelyImplementedFqName */
            //   299: ifnonnull       437
            //   302: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   305: dup            
            //   306: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   309: aload           typeParameters
            //   311: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
            //   314: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   317: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   322: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   325: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   328: astore          parameter
            //   330: new             Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
            //   333: dup            
            //   334: iconst_1       
            //   335: iload           supertypeParameterCount
            //   337: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.<init>:(II)V
            //   340: checkcast       Ljava/lang/Iterable;
            //   343: astore          $this$map$iv
            //   345: iconst_0       
            //   346: istore          $i$f$map
            //   348: aload           $this$map$iv
            //   350: astore          11
            //   352: new             Ljava/util/ArrayList;
            //   355: dup            
            //   356: aload           $this$map$iv
            //   358: bipush          10
            //   360: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   363: invokespecial   java/util/ArrayList.<init>:(I)V
            //   366: checkcast       Ljava/util/Collection;
            //   369: astore          destination$iv$iv
            //   371: iconst_0       
            //   372: istore          $i$f$mapTo
            //   374: aload           $this$mapTo$iv$iv
            //   376: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   381: astore          14
            //   383: aload           14
            //   385: invokeinterface java/util/Iterator.hasNext:()Z
            //   390: ifeq            428
            //   393: aload           14
            //   395: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator;
            //   398: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator.nextInt:()I
            //   401: istore          item$iv$iv
            //   403: aload           destination$iv$iv
            //   405: iload           item$iv$iv
            //   407: istore          16
            //   409: astore          18
            //   411: iconst_0       
            //   412: istore          $i$a$-map-LazyJavaClassDescriptor$LazyJavaClassTypeConstructor$getPurelyImplementedSupertype$parametersAsTypeProjections$2
            //   414: aload           parameter
            //   416: aload           18
            //   418: swap           
            //   419: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   424: pop            
            //   425: goto            383
            //   428: aload           destination$iv$iv
            //   430: checkcast       Ljava/util/List;
            //   433: nop            
            //   434: goto            439
            //   437: aconst_null    
            //   438: areturn        
            //   439: astore          parametersAsTypeProjections
            //   441: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
            //   444: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.getEmpty:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
            //   447: aload_3         /* classDescriptor */
            //   448: aload           parametersAsTypeProjections
            //   450: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleNotNullType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   453: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   456: areturn        
            //    StackMapTable: 00 0E FE 00 26 00 00 07 01 31 40 01 F8 00 06 43 07 01 31 41 07 01 31 FF 00 1D 00 02 07 00 02 07 01 31 00 01 07 01 31 5B 07 00 B7 FF 00 65 00 0E 00 00 00 07 00 B7 00 00 00 00 00 00 00 07 00 51 00 07 00 64 00 00 F9 00 40 FF 00 08 00 07 00 07 01 31 00 07 00 B7 01 07 00 41 01 00 00 FF 00 60 00 0F 00 00 00 07 00 B7 00 00 00 00 07 01 6C 00 00 00 07 00 51 00 07 00 64 00 00 FF 00 2C 00 0D 00 00 00 07 00 B7 00 00 00 00 00 00 00 00 07 00 51 00 00 FF 00 08 00 00 00 00 FF 00 01 00 04 00 00 00 07 00 B7 00 01 07 00 41
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        private final FqName getPurelyImplementsFqNameFromAnnotation() {
            final Annotations annotations = LazyJavaClassDescriptor.this.getAnnotations();
            final FqName purely_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION;
            Intrinsics.checkNotNullExpressionValue(purely_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            final AnnotationDescriptor annotation2 = annotations.findAnnotation(purely_IMPLEMENTS_ANNOTATION);
            if (annotation2 == null) {
                return null;
            }
            final AnnotationDescriptor annotation = annotation2;
            final StringValue singleOrNull = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends StringValue>)annotation.getAllValueArguments().values());
            final StringValue stringValue = (singleOrNull instanceof StringValue) ? singleOrNull : null;
            if (stringValue != null) {
                final String s = stringValue.getValue();
                if (s != null) {
                    final String fqNameString = s;
                    if (!FqNamesUtilKt.isValidJavaFqName(fqNameString)) {
                        return null;
                    }
                    return new FqName(fqNameString);
                }
            }
            return null;
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return LazyJavaClassDescriptor.access$getC$p(LazyJavaClassDescriptor.this).getComponents().getSupertypeLoopChecker();
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public ClassDescriptor getDeclarationDescriptor() {
            return LazyJavaClassDescriptor.this;
        }
        
        @NotNull
        @Override
        public String toString() {
            final String string = LazyJavaClassDescriptor.this.getName().asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            return string;
        }
        
        private static final List parameters$lambda$0(final LazyJavaClassDescriptor this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return TypeParameterUtilsKt.computeConstructorTypeParameters(this$0);
        }
    }
}
