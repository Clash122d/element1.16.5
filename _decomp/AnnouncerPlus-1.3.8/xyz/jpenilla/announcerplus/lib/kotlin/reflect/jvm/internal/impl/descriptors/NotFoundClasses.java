// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class NotFoundClasses
{
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final ModuleDescriptor module;
    @NotNull
    private final MemoizedFunctionToNotNull<FqName, PackageFragmentDescriptor> packageFragments;
    @NotNull
    private final MemoizedFunctionToNotNull<ClassRequest, ClassDescriptor> classes;
    
    public NotFoundClasses(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.storageManager = storageManager;
        this.module = module;
        this.packageFragments = this.storageManager.createMemoizedFunction((Function1<? super FqName, ? extends PackageFragmentDescriptor>)new NotFoundClasses$$Lambda$0(this));
        this.classes = this.storageManager.createMemoizedFunction((Function1<? super ClassRequest, ? extends ClassDescriptor>)new NotFoundClasses$$Lambda$1(this));
    }
    
    @NotNull
    public final ClassDescriptor getClass(@NotNull final ClassId classId, @NotNull final List<Integer> typeParametersCount) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
        return this.classes.invoke(new ClassRequest(classId, typeParametersCount));
    }
    
    private static final PackageFragmentDescriptor packageFragments$lambda$0(final NotFoundClasses this$0, final FqName fqName) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new EmptyPackageFragmentDescriptor(this$0.module, fqName);
    }
    
    private static final ClassDescriptor classes$lambda$2(final NotFoundClasses this$0, final ClassRequest value) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(value, "<destruct>");
        final ClassId classId = value.component1();
        final List typeParametersCount = value.component2();
        if (classId.isLocal()) {
            throw new UnsupportedOperationException("Unresolved local class: " + classId);
        }
        final ClassId outerClassId2 = classId.getOuterClassId();
        ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor = null;
        Label_0111: {
            if (outerClassId2 != null) {
                final ClassId outerClassId = outerClassId2;
                final int n = 0;
                final ClassDescriptor class1 = this$0.getClass(outerClassId, CollectionsKt___CollectionsKt.drop((Iterable<? extends Integer>)typeParametersCount, 1));
                if (class1 != null) {
                    classOrPackageFragmentDescriptor = class1;
                    break Label_0111;
                }
            }
            classOrPackageFragmentDescriptor = this$0.packageFragments.invoke(classId.getPackageFqName());
        }
        final ClassOrPackageFragmentDescriptor container = classOrPackageFragmentDescriptor;
        final boolean isInner = classId.isNestedClass();
        final StorageManager storageManager = this$0.storageManager;
        final DeclarationDescriptor container2 = container;
        final Name shortClassName = classId.getShortClassName();
        final boolean isInner2 = isInner;
        final Integer n2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Integer>)typeParametersCount);
        return new MockClassDescriptor(storageManager, container2, shortClassName, isInner2, (n2 != null) ? n2 : 0);
    }
    
    private static final class ClassRequest
    {
        @NotNull
        private final ClassId classId;
        @NotNull
        private final List<Integer> typeParametersCount;
        
        public ClassRequest(@NotNull final ClassId classId, @NotNull final List<Integer> typeParametersCount) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
            this.classId = classId;
            this.typeParametersCount = typeParametersCount;
        }
        
        @NotNull
        public final ClassId component1() {
            return this.classId;
        }
        
        @NotNull
        public final List<Integer> component2() {
            return this.typeParametersCount;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClassRequest(classId=" + this.classId + ", typeParametersCount=" + this.typeParametersCount + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.classId.hashCode();
            result = result * 31 + this.typeParametersCount.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClassRequest)) {
                return false;
            }
            final ClassRequest classRequest = (ClassRequest)other;
            return Intrinsics.areEqual(this.classId, classRequest.classId) && Intrinsics.areEqual(this.typeParametersCount, classRequest.typeParametersCount);
        }
    }
    
    @SourceDebugExtension({ "SMAP\nNotFoundClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotFoundClasses.kt\norg/jetbrains/kotlin/descriptors/NotFoundClasses$MockClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1557#2:101\n1628#2,3:102\n*S KotlinDebug\n*F\n+ 1 NotFoundClasses.kt\norg/jetbrains/kotlin/descriptors/NotFoundClasses$MockClassDescriptor\n*L\n55#1:101\n55#1:102,3\n*E\n" })
    public static final class MockClassDescriptor extends ClassDescriptorBase
    {
        private final boolean isInner;
        @NotNull
        private final List<TypeParameterDescriptor> declaredTypeParameters;
        @NotNull
        private final ClassTypeConstructorImpl typeConstructor;
        
        public MockClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor container, @NotNull final Name name, final boolean isInner, final int numberOfDeclaredTypeParameters) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "storageManager"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* container */
            //     7: ldc             "container"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* name */
            //    13: ldc             "name"
            //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload_0         /* this */
            //    19: aload_1         /* storageManager */
            //    20: aload_2         /* container */
            //    21: aload_3         /* name */
            //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
            //    25: iconst_0       
            //    26: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;Z)V
            //    29: aload_0         /* this */
            //    30: iload           isInner
            //    32: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.isInner:Z
            //    35: aload_0         /* this */
            //    36: iconst_0       
            //    37: iload           numberOfDeclaredTypeParameters
            //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.until:(II)Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
            //    42: checkcast       Ljava/lang/Iterable;
            //    45: astore          6
            //    47: astore          15
            //    49: iconst_0       
            //    50: istore          $i$f$map
            //    52: aload           $this$map$iv
            //    54: astore          8
            //    56: new             Ljava/util/ArrayList;
            //    59: dup            
            //    60: aload           $this$map$iv
            //    62: bipush          10
            //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    67: invokespecial   java/util/ArrayList.<init>:(I)V
            //    70: checkcast       Ljava/util/Collection;
            //    73: astore          destination$iv$iv
            //    75: iconst_0       
            //    76: istore          $i$f$mapTo
            //    78: aload           $this$mapTo$iv$iv
            //    80: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    85: astore          11
            //    87: aload           11
            //    89: invokeinterface java/util/Iterator.hasNext:()Z
            //    94: ifeq            174
            //    97: aload           11
            //    99: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator;
            //   102: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator.nextInt:()I
            //   105: istore          item$iv$iv
            //   107: aload           destination$iv$iv
            //   109: iload           item$iv$iv
            //   111: istore          13
            //   113: astore          16
            //   115: iconst_0       
            //   116: istore          $i$a$-map-NotFoundClasses$MockClassDescriptor$declaredTypeParameters$1
            //   118: aload_0         /* this */
            //   119: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   122: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   125: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   128: iconst_0       
            //   129: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   132: new             Ljava/lang/StringBuilder;
            //   135: dup            
            //   136: invokespecial   java/lang/StringBuilder.<init>:()V
            //   139: bipush          84
            //   141: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
            //   144: iload           index
            //   146: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
            //   149: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   152: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   155: iload           index
            //   157: aload_1         /* storageManager */
            //   158: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl.createWithDefaultBound:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   161: nop            
            //   162: aload           16
            //   164: swap           
            //   165: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   170: pop            
            //   171: goto            87
            //   174: aload           destination$iv$iv
            //   176: checkcast       Ljava/util/List;
            //   179: nop            
            //   180: aload           15
            //   182: swap           
            //   183: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.declaredTypeParameters:Ljava/util/List;
            //   186: aload_0         /* this */
            //   187: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl;
            //   190: dup            
            //   191: aload_0         /* this */
            //   192: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   195: aload_0         /* this */
            //   196: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;
            //   199: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterUtilsKt.computeConstructorTypeParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptorWithTypeParameters;)Ljava/util/List;
            //   202: aload_0         /* this */
            //   203: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
            //   206: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getModule:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   209: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
            //   214: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   217: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:(Ljava/lang/Object;)Ljava/util/Set;
            //   220: checkcast       Ljava/util/Collection;
            //   223: aload_1         /* storageManager */
            //   224: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;)V
            //   227: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses$MockClassDescriptor.typeConstructor:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl;
            //   230: return         
            //    StackMapTable: 00 02 FF 00 57 00 10 07 00 02 07 00 51 00 00 00 00 00 00 00 07 00 4B 00 07 00 53 00 00 00 07 00 02 00 00 FF 00 56 00 10 07 00 02 07 00 51 00 00 00 00 00 00 00 07 00 4B 00 00 00 00 00 07 00 02 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        @Override
        public ClassKind getKind() {
            return ClassKind.CLASS;
        }
        
        @NotNull
        @Override
        public Modality getModality() {
            return Modality.FINAL;
        }
        
        @NotNull
        @Override
        public DescriptorVisibility getVisibility() {
            final DescriptorVisibility public1 = DescriptorVisibilities.PUBLIC;
            Intrinsics.checkNotNullExpressionValue(public1, "PUBLIC");
            return public1;
        }
        
        @NotNull
        @Override
        public ClassTypeConstructorImpl getTypeConstructor() {
            return this.typeConstructor;
        }
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
            return this.declaredTypeParameters;
        }
        
        @Override
        public boolean isInner() {
            return this.isInner;
        }
        
        @Override
        public boolean isCompanionObject() {
            return false;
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
        public boolean isFun() {
            return false;
        }
        
        @Override
        public boolean isValue() {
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
        public boolean isExternal() {
            return false;
        }
        
        @NotNull
        @Override
        public Annotations getAnnotations() {
            return Annotations.Companion.getEMPTY();
        }
        
        @NotNull
        @Override
        protected MemberScope.Empty getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
            return MemberScope.Empty.INSTANCE;
        }
        
        @NotNull
        @Override
        public MemberScope.Empty getStaticScope() {
            return MemberScope.Empty.INSTANCE;
        }
        
        @NotNull
        @Override
        public Collection<ClassConstructorDescriptor> getConstructors() {
            return (Collection)SetsKt__SetsKt.emptySet();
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
        public Collection<ClassDescriptor> getSealedSubclasses() {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @Nullable
        @Override
        public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
            return null;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "class " + this.getName() + " (not found)";
        }
    }
}
