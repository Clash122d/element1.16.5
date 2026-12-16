// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeAliasConstructorDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n1#2:239\n1557#3:240\n1628#3,3:241\n*S KotlinDebug\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl\n*L\n87#1:240\n87#1:241,3\n*E\n" })
public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final TypeAliasDescriptor typeAliasDescriptor;
    @NotNull
    private final NullableLazyValue withDispatchReceiver$delegate;
    @NotNull
    private ClassConstructorDescriptor underlyingConstructorDescriptor;
    
    private TypeAliasConstructorDescriptorImpl(final StorageManager storageManager, final TypeAliasDescriptor typeAliasDescriptor, final ClassConstructorDescriptor underlyingConstructorDescriptor, final TypeAliasConstructorDescriptor original, final Annotations annotations, final CallableMemberDescriptor.Kind kind, final SourceElement source) {
        super(typeAliasDescriptor, original, annotations, SpecialNames.INIT, kind, source);
        this.storageManager = storageManager;
        this.typeAliasDescriptor = typeAliasDescriptor;
        this.setActual(this.getTypeAliasDescriptor().isActual());
        this.withDispatchReceiver$delegate = this.storageManager.createNullableLazyValue((Function0<?>)new TypeAliasConstructorDescriptorImpl$$Lambda$0(this, underlyingConstructorDescriptor));
        this.underlyingConstructorDescriptor = underlyingConstructorDescriptor;
    }
    
    @NotNull
    public TypeAliasDescriptor getTypeAliasDescriptor() {
        return this.typeAliasDescriptor;
    }
    
    @NotNull
    @Override
    public ClassConstructorDescriptor getUnderlyingConstructorDescriptor() {
        return this.underlyingConstructorDescriptor;
    }
    
    @Override
    public boolean isPrimary() {
        return this.getUnderlyingConstructorDescriptor().isPrimary();
    }
    
    @NotNull
    @Override
    public TypeAliasDescriptor getContainingDeclaration() {
        return this.getTypeAliasDescriptor();
    }
    
    @NotNull
    @Override
    public ClassDescriptor getConstructedClass() {
        final ClassDescriptor constructedClass = this.getUnderlyingConstructorDescriptor().getConstructedClass();
        Intrinsics.checkNotNullExpressionValue(constructedClass, "getConstructedClass(...)");
        return constructedClass;
    }
    
    @NotNull
    @Override
    public KotlinType getReturnType() {
        final KotlinType returnType = super.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return returnType;
    }
    
    @NotNull
    @Override
    public TypeAliasConstructorDescriptor getOriginal() {
        final FunctionDescriptor original = super.getOriginal();
        Intrinsics.checkNotNull(original, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor)original;
    }
    
    @Nullable
    @Override
    public TypeAliasConstructorDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        final FunctionDescriptor substitute = super.substitute(substitutor);
        Intrinsics.checkNotNull(substitute, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        final TypeAliasConstructorDescriptorImpl substitutedTypeAliasConstructor = (TypeAliasConstructorDescriptorImpl)substitute;
        final TypeSubstitutor create = TypeSubstitutor.create(substitutedTypeAliasConstructor.getReturnType());
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        final TypeSubstitutor underlyingConstructorSubstitutor = create;
        final ClassConstructorDescriptor substitute2 = this.getUnderlyingConstructorDescriptor().getOriginal().substitute(underlyingConstructorSubstitutor);
        if (substitute2 == null) {
            return null;
        }
        final ClassConstructorDescriptor substitutedUnderlyingConstructor = substitute2;
        substitutedTypeAliasConstructor.underlyingConstructorDescriptor = substitutedUnderlyingConstructor;
        return substitutedTypeAliasConstructor;
    }
    
    @NotNull
    @Override
    public TypeAliasConstructorDescriptor copy(@NotNull final DeclarationDescriptor newOwner, @NotNull final Modality modality, @NotNull final DescriptorVisibility visibility, @NotNull final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        final FunctionDescriptor build = (FunctionDescriptor)this.newCopyBuilder().setOwner(newOwner).setModality(modality).setVisibility(visibility).setKind(kind).setCopyOverrides(copyOverrides).build();
        Intrinsics.checkNotNull(build, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor)build;
    }
    
    @NotNull
    @Override
    protected TypeAliasConstructorDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        final boolean b = kind == CallableMemberDescriptor.Kind.DECLARATION || kind == CallableMemberDescriptor.Kind.SYNTHESIZED;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Creating a type alias constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + newOwner + "\nkind: " + kind));
        }
        final boolean b2 = newName == null;
        if (_Assertions.ENABLED && !b2) {
            final int n2 = 0;
            throw new AssertionError((Object)("Renaming type alias constructor: " + this));
        }
        return new TypeAliasConstructorDescriptorImpl(this.storageManager, this.getTypeAliasDescriptor(), this.getUnderlyingConstructorDescriptor(), this, annotations, CallableMemberDescriptor.Kind.DECLARATION, source);
    }
    
    private static final TypeAliasConstructorDescriptorImpl withDispatchReceiver_delegate$lambda$2(final TypeAliasConstructorDescriptorImpl this$0, final ClassConstructorDescriptor $underlyingConstructorDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* this$0 */
        //     5: getfield        kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //     8: aload_0         /* this$0 */
        //     9: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //    12: aload_1         /* $underlyingConstructorDescriptor */
        //    13: aload_0         /* this$0 */
        //    14: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;
        //    17: aload_1         /* $underlyingConstructorDescriptor */
        //    18: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    23: aload_1         /* $underlyingConstructorDescriptor */
        //    24: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    29: dup            
        //    30: ldc_w           "getKind(...)"
        //    33: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    36: aload_0         /* this$0 */
        //    37: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //    40: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getSource:()Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    45: dup            
        //    46: ldc_w           "getSource(...)"
        //    49: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    52: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //    55: astore_2       
        //    56: aload_2        
        //    57: astore_3        /* typeAliasConstructor */
        //    58: iconst_0       
        //    59: istore          $i$a$-also-TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2$1
        //    61: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion;
        //    64: aload_0         /* this$0 */
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //    68: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion.access$getTypeSubstitutorForUnderlyingClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //    71: dup            
        //    72: ifnonnull       78
        //    75: pop            
        //    76: aconst_null    
        //    77: areturn        
        //    78: astore          substitutorForUnderlyingClass
        //    80: aload_3         /* typeAliasConstructor */
        //    81: aconst_null    
        //    82: aload_1         /* $underlyingConstructorDescriptor */
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getDispatchReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    88: dup            
        //    89: ifnull          102
        //    92: aload           substitutorForUnderlyingClass
        //    94: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    99: goto            104
        //   102: pop            
        //   103: aconst_null    
        //   104: aload_1         /* $underlyingConstructorDescriptor */
        //   105: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getContextReceiverParameters:()Ljava/util/List;
        //   110: dup            
        //   111: ldc_w           "getContextReceiverParameters(...)"
        //   114: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   117: checkcast       Ljava/lang/Iterable;
        //   120: astore          6
        //   122: astore          7
        //   124: astore          8
        //   126: astore          9
        //   128: iconst_0       
        //   129: istore          $i$f$map
        //   131: aload           $this$map$iv
        //   133: astore          11
        //   135: new             Ljava/util/ArrayList;
        //   138: dup            
        //   139: aload           $this$map$iv
        //   141: bipush          10
        //   143: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   146: invokespecial   java/util/ArrayList.<init>:(I)V
        //   149: checkcast       Ljava/util/Collection;
        //   152: astore          destination$iv$iv
        //   154: iconst_0       
        //   155: istore          $i$f$mapTo
        //   157: aload           $this$mapTo$iv$iv
        //   159: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   164: astore          14
        //   166: aload           14
        //   168: invokeinterface java/util/Iterator.hasNext:()Z
        //   173: ifeq            220
        //   176: aload           14
        //   178: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   183: astore          item$iv$iv
        //   185: aload           destination$iv$iv
        //   187: aload           item$iv$iv
        //   189: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   192: astore          16
        //   194: astore          17
        //   196: iconst_0       
        //   197: istore          $i$a$-map-TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2$1$1
        //   199: aload           it
        //   201: aload           substitutorForUnderlyingClass
        //   203: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   208: aload           17
        //   210: swap           
        //   211: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   216: pop            
        //   217: goto            166
        //   220: aload           destination$iv$iv
        //   222: checkcast       Ljava/util/List;
        //   225: nop            
        //   226: astore          17
        //   228: aload           9
        //   230: aload           8
        //   232: aload           7
        //   234: aload           17
        //   236: aload_0         /* this$0 */
        //   237: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   240: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   245: aload_0         /* this$0 */
        //   246: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getValueParameters:()Ljava/util/List;
        //   249: aload_0         /* this$0 */
        //   250: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   253: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Modality.FINAL:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //   256: aload_0         /* this$0 */
        //   257: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   260: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   265: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.initialize:(Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl;
        //   268: pop            
        //   269: nop            
        //   270: aload_2        
        //   271: areturn        
        //    StackMapTable: 00 05 FF 00 4E 00 04 07 00 02 07 00 63 07 00 02 07 00 02 00 01 07 00 93 FF 00 17 00 06 07 00 02 07 00 63 07 00 02 00 00 07 00 93 00 03 07 00 02 05 07 01 21 FF 00 01 00 06 07 00 02 07 00 63 07 00 02 00 00 07 00 93 00 03 07 00 02 05 07 01 21 FF 00 3D 00 0F 07 00 02 00 07 00 02 00 00 07 00 93 00 07 01 21 05 07 00 02 00 00 07 01 39 00 07 01 3F 00 00 FF 00 35 00 0D 07 00 02 00 07 00 02 00 00 00 00 07 01 21 05 07 00 02 00 00 07 01 39 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(TypeAliasConstructorDescriptorImpl.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0)) };
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nTypeAliasConstructorDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n1567#2:239\n1598#2,4:240\n*S KotlinDebug\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion\n*L\n209#1:239\n209#1:240,4\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        private final TypeSubstitutor getTypeSubstitutorForUnderlyingClass(final TypeAliasDescriptor $this$getTypeSubstitutorForUnderlyingClass) {
            if ($this$getTypeSubstitutorForUnderlyingClass.getClassDescriptor() == null) {
                return null;
            }
            return TypeSubstitutor.create($this$getTypeSubstitutorForUnderlyingClass.getExpandedType());
        }
        
        @Nullable
        public final TypeAliasConstructorDescriptor createIfAvailable(@NotNull final StorageManager storageManager, @NotNull final TypeAliasDescriptor typeAliasDescriptor, @NotNull final ClassConstructorDescriptor constructor) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "storageManager"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* typeAliasDescriptor */
            //     7: ldc             "typeAliasDescriptor"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* constructor */
            //    13: ldc             "constructor"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload_0         /* this */
            //    19: aload_2         /* typeAliasDescriptor */
            //    20: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion.getTypeSubstitutorForUnderlyingClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;)Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
            //    23: dup            
            //    24: ifnonnull       30
            //    27: pop            
            //    28: aconst_null    
            //    29: areturn        
            //    30: astore          substitutorForUnderlyingClass
            //    32: aload_3         /* constructor */
            //    33: aload           substitutorForUnderlyingClass
            //    35: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
            //    40: dup            
            //    41: ifnonnull       47
            //    44: pop            
            //    45: aconst_null    
            //    46: areturn        
            //    47: astore          substitutedConstructor
            //    49: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl;
            //    52: dup            
            //    53: aload_1         /* storageManager */
            //    54: aload_2         /* typeAliasDescriptor */
            //    55: aload           substitutedConstructor
            //    57: aconst_null    
            //    58: aload_3         /* constructor */
            //    59: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //    64: aload_3         /* constructor */
            //    65: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
            //    70: dup            
            //    71: ldc             "getKind(...)"
            //    73: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    76: aload_2         /* typeAliasDescriptor */
            //    77: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getSource:()Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
            //    82: dup            
            //    83: ldc             "getSource(...)"
            //    85: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    88: aconst_null    
            //    89: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
            //    92: astore          typeAliasConstructor
            //    94: aload           typeAliasConstructor
            //    96: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
            //    99: aload_3         /* constructor */
            //   100: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
            //   105: aload           substitutorForUnderlyingClass
            //   107: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl.getSubstitutedValueParameters:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Ljava/util/List;
            //   110: dup            
            //   111: ifnonnull       117
            //   114: pop            
            //   115: aconst_null    
            //   116: areturn        
            //   117: astore          valueParameters
            //   119: aload           substitutedConstructor
            //   121: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   126: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lkotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //   129: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   132: invokestatic    kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   135: aload_2         /* typeAliasDescriptor */
            //   136: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   141: dup            
            //   142: ldc             "getDefaultType(...)"
            //   144: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   147: invokestatic    kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.withAbbreviation:(Lkotlin/reflect/jvm/internal/impl/types/SimpleType;Lkotlin/reflect/jvm/internal/impl/types/SimpleType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   150: astore          returnType
            //   152: aload_3         /* constructor */
            //   153: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getDispatchReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   158: dup            
            //   159: ifnull          200
            //   162: astore          it
            //   164: iconst_0       
            //   165: istore          $i$a$-let-TypeAliasConstructorDescriptorImpl$Companion$createIfAvailable$receiverParameter$1
            //   167: aload           typeAliasConstructor
            //   169: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
            //   172: aload           substitutorForUnderlyingClass
            //   174: aload           it
            //   176: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   181: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   184: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   187: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   190: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   193: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createExtensionReceiverParameterForCallable:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   196: nop            
            //   197: goto            202
            //   200: pop            
            //   201: aconst_null    
            //   202: astore          receiverParameter
            //   204: aload_2         /* typeAliasDescriptor */
            //   205: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getClassDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   210: astore          classDescriptor
            //   212: aload           classDescriptor
            //   214: dup            
            //   215: ifnull          406
            //   218: astore          it
            //   220: iconst_0       
            //   221: istore          $i$a$-let-TypeAliasConstructorDescriptorImpl$Companion$createIfAvailable$contextReceiverParameters$1
            //   223: aload_3         /* constructor */
            //   224: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getContextReceiverParameters:()Ljava/util/List;
            //   229: dup            
            //   230: ldc             "getContextReceiverParameters(...)"
            //   232: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   235: checkcast       Ljava/lang/Iterable;
            //   238: astore          $this$mapIndexed$iv
            //   240: iconst_0       
            //   241: istore          $i$f$mapIndexed
            //   243: aload           $this$mapIndexed$iv
            //   245: astore          18
            //   247: new             Ljava/util/ArrayList;
            //   250: dup            
            //   251: aload           $this$mapIndexed$iv
            //   253: bipush          10
            //   255: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   258: invokespecial   java/util/ArrayList.<init>:(I)V
            //   261: checkcast       Ljava/util/Collection;
            //   264: astore          destination$iv$iv
            //   266: iconst_0       
            //   267: istore          $i$f$mapIndexedTo
            //   269: iconst_0       
            //   270: istore          index$iv$iv
            //   272: aload           $this$mapIndexedTo$iv$iv
            //   274: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   279: astore          22
            //   281: aload           22
            //   283: invokeinterface java/util/Iterator.hasNext:()Z
            //   288: ifeq            395
            //   291: aload           22
            //   293: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   298: astore          item$iv$iv
            //   300: aload           destination$iv$iv
            //   302: iload           index$iv$iv
            //   304: iinc            index$iv$iv, 1
            //   307: istore          24
            //   309: iload           24
            //   311: ifge            317
            //   314: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
            //   317: iload           24
            //   319: aload           item$iv$iv
            //   321: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   324: astore          25
            //   326: istore          26
            //   328: astore          27
            //   330: iconst_0       
            //   331: istore          $i$a$-mapIndexed-TypeAliasConstructorDescriptorImpl$Companion$createIfAvailable$contextReceiverParameters$1$1
            //   333: aload           classDescriptor
            //   335: aload           substitutorForUnderlyingClass
            //   337: aload           contextReceiver
            //   339: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   344: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
            //   347: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   350: aload           contextReceiver
            //   352: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getValue:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ReceiverValue;
            //   357: dup            
            //   358: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"
            //   360: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   363: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ImplicitContextReceiver;
            //   366: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ImplicitContextReceiver.getCustomLabelName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   371: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   374: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   377: iload           index
            //   379: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createContextReceiverParameterForClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;I)Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   382: nop            
            //   383: aload           27
            //   385: swap           
            //   386: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   391: pop            
            //   392: goto            281
            //   395: aload           destination$iv$iv
            //   397: checkcast       Ljava/util/List;
            //   400: nop            
            //   401: nop            
            //   402: nop            
            //   403: goto            410
            //   406: pop            
            //   407: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //   410: astore          contextReceiverParameters
            //   412: aload           typeAliasConstructor
            //   414: aload           receiverParameter
            //   416: aconst_null    
            //   417: aload           contextReceiverParameters
            //   419: aload_2         /* typeAliasDescriptor */
            //   420: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
            //   425: aload           valueParameters
            //   427: aload           returnType
            //   429: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   432: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Modality.FINAL:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
            //   435: aload_2         /* typeAliasDescriptor */
            //   436: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
            //   441: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.initialize:(Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl;
            //   444: pop            
            //   445: aload           typeAliasConstructor
            //   447: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;
            //   450: areturn        
            //    StackMapTable: 00 0A FF 00 1E 00 04 00 07 00 44 07 00 1E 07 00 46 00 01 07 00 2A FF 00 10 00 05 00 07 00 44 07 00 1E 07 00 46 07 00 2A 00 01 07 00 46 FF 00 45 00 07 00 00 07 00 1E 07 00 46 07 00 2A 07 00 46 07 00 14 00 01 07 00 6E FF 00 52 00 09 00 00 07 00 1E 07 00 46 07 00 2A 00 07 00 14 07 00 6E 07 00 AA 00 01 07 00 8F 41 07 00 8F FF 00 4E 00 17 00 00 07 00 1E 00 07 00 2A 00 07 00 14 07 00 6E 07 00 AA 07 00 8F 07 00 C4 00 00 00 00 00 00 00 00 07 00 BE 00 01 07 00 C6 00 00 FF 00 23 00 19 00 00 07 00 1E 00 07 00 2A 00 07 00 14 07 00 6E 07 00 AA 07 00 8F 07 00 C4 00 00 00 00 00 00 00 00 07 00 BE 00 01 07 00 C6 07 00 04 01 00 01 07 00 BE FF 00 4D 00 14 00 00 07 00 1E 00 00 00 07 00 14 07 00 6E 07 00 AA 07 00 8F 00 00 00 00 00 00 00 00 00 07 00 BE 00 00 FF 00 0A 00 0A 00 00 07 00 1E 00 00 00 07 00 14 07 00 6E 07 00 AA 07 00 8F 00 01 07 00 C4 43 07 00 6E
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
