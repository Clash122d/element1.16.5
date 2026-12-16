// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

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
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $underlyingConstructorDescriptor */
        //     8: ldc_w           "$underlyingConstructorDescriptor"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl;
        //    17: dup            
        //    18: aload_0         /* this$0 */
        //    19: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.storageManager:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    22: aload_0         /* this$0 */
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //    26: aload_1         /* $underlyingConstructorDescriptor */
        //    27: aload_0         /* this$0 */
        //    28: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;
        //    31: aload_1         /* $underlyingConstructorDescriptor */
        //    32: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    37: aload_1         /* $underlyingConstructorDescriptor */
        //    38: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    43: dup            
        //    44: ldc_w           "getKind(...)"
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    50: aload_0         /* this$0 */
        //    51: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //    54: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    59: dup            
        //    60: ldc_w           "getSource(...)"
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    66: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //    69: astore_2       
        //    70: aload_2        
        //    71: astore_3        /* typeAliasConstructor */
        //    72: iconst_0       
        //    73: istore          $i$a$-also-TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2$1
        //    75: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion;
        //    78: aload_0         /* this$0 */
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion.access$getTypeSubstitutorForUnderlyingClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //    85: dup            
        //    86: ifnonnull       92
        //    89: pop            
        //    90: aconst_null    
        //    91: areturn        
        //    92: astore          substitutorForUnderlyingClass
        //    94: aload_3         /* typeAliasConstructor */
        //    95: aconst_null    
        //    96: aload_1         /* $underlyingConstructorDescriptor */
        //    97: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   102: dup            
        //   103: ifnull          116
        //   106: aload           substitutorForUnderlyingClass
        //   108: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.substitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   113: goto            118
        //   116: pop            
        //   117: aconst_null    
        //   118: aload_1         /* $underlyingConstructorDescriptor */
        //   119: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getContextReceiverParameters:()Ljava/util/List;
        //   124: dup            
        //   125: ldc_w           "getContextReceiverParameters(...)"
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   131: checkcast       Ljava/lang/Iterable;
        //   134: astore          6
        //   136: astore          7
        //   138: astore          8
        //   140: astore          9
        //   142: iconst_0       
        //   143: istore          $i$f$map
        //   145: aload           $this$map$iv
        //   147: astore          11
        //   149: new             Ljava/util/ArrayList;
        //   152: dup            
        //   153: aload           $this$map$iv
        //   155: bipush          10
        //   157: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   160: invokespecial   java/util/ArrayList.<init>:(I)V
        //   163: checkcast       Ljava/util/Collection;
        //   166: astore          destination$iv$iv
        //   168: iconst_0       
        //   169: istore          $i$f$mapTo
        //   171: aload           $this$mapTo$iv$iv
        //   173: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   178: astore          14
        //   180: aload           14
        //   182: invokeinterface java/util/Iterator.hasNext:()Z
        //   187: ifeq            234
        //   190: aload           14
        //   192: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   197: astore          item$iv$iv
        //   199: aload           destination$iv$iv
        //   201: aload           item$iv$iv
        //   203: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   206: astore          16
        //   208: astore          17
        //   210: iconst_0       
        //   211: istore          $i$a$-map-TypeAliasConstructorDescriptorImpl$withDispatchReceiver$2$1$1
        //   213: aload           it
        //   215: aload           substitutorForUnderlyingClass
        //   217: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.substitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   222: aload           17
        //   224: swap           
        //   225: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   230: pop            
        //   231: goto            180
        //   234: aload           destination$iv$iv
        //   236: checkcast       Ljava/util/List;
        //   239: nop            
        //   240: astore          17
        //   242: aload           9
        //   244: aload           8
        //   246: aload           7
        //   248: aload           17
        //   250: aload_0         /* this$0 */
        //   251: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   254: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   259: aload_0         /* this$0 */
        //   260: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getValueParameters:()Ljava/util/List;
        //   263: aload_0         /* this$0 */
        //   264: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   267: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.FINAL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //   270: aload_0         /* this$0 */
        //   271: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.getTypeAliasDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   274: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   279: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl;
        //   282: pop            
        //   283: nop            
        //   284: aload_2        
        //   285: areturn        
        //    StackMapTable: 00 05 FF 00 5C 00 04 07 00 02 07 00 63 07 00 02 07 00 02 00 01 07 00 93 FF 00 17 00 06 07 00 02 07 00 63 07 00 02 00 00 07 00 93 00 03 07 00 02 05 07 01 25 FF 00 01 00 06 07 00 02 07 00 63 07 00 02 00 00 07 00 93 00 03 07 00 02 05 07 01 25 FF 00 3D 00 0F 07 00 02 00 07 00 02 00 00 07 00 93 00 07 01 25 05 07 00 02 00 00 07 01 3D 00 07 01 43 00 00 FF 00 35 00 0D 07 00 02 00 07 00 02 00 00 00 00 07 01 25 05 07 00 02 00 00 07 01 3D 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;")) };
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
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* typeAliasDescriptor */
            //     7: ldc             "typeAliasDescriptor"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* constructor */
            //    13: ldc             "constructor"
            //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload_0         /* this */
            //    19: aload_2         /* typeAliasDescriptor */
            //    20: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion.getTypeSubstitutorForUnderlyingClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
            //    23: dup            
            //    24: ifnonnull       30
            //    27: pop            
            //    28: aconst_null    
            //    29: areturn        
            //    30: astore          substitutorForUnderlyingClass
            //    32: aload_3         /* constructor */
            //    33: aload           substitutorForUnderlyingClass
            //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.substitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
            //    40: dup            
            //    41: ifnonnull       47
            //    44: pop            
            //    45: aconst_null    
            //    46: areturn        
            //    47: astore          substitutedConstructor
            //    49: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl;
            //    52: dup            
            //    53: aload_1         /* storageManager */
            //    54: aload_2         /* typeAliasDescriptor */
            //    55: aload           substitutedConstructor
            //    57: aconst_null    
            //    58: aload_3         /* constructor */
            //    59: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //    64: aload_3         /* constructor */
            //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
            //    70: dup            
            //    71: ldc             "getKind(...)"
            //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    76: aload_2         /* typeAliasDescriptor */
            //    77: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getSource:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
            //    82: dup            
            //    83: ldc             "getSource(...)"
            //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    88: aconst_null    
            //    89: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
            //    92: astore          typeAliasConstructor
            //    94: aload           typeAliasConstructor
            //    96: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
            //    99: aload_3         /* constructor */
            //   100: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
            //   105: aload           substitutorForUnderlyingClass
            //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl.getSubstitutedValueParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Ljava/util/List;
            //   110: dup            
            //   111: ifnonnull       117
            //   114: pop            
            //   115: aconst_null    
            //   116: areturn        
            //   117: astore          valueParameters
            //   119: aload           substitutedConstructor
            //   121: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   126: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //   129: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   132: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleTypesKt.lowerIfFlexible:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   135: aload_2         /* typeAliasDescriptor */
            //   136: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   141: dup            
            //   142: ldc             "getDefaultType(...)"
            //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   147: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.withAbbreviation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   150: astore          returnType
            //   152: aload_3         /* constructor */
            //   153: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   158: dup            
            //   159: ifnull          200
            //   162: astore          it
            //   164: iconst_0       
            //   165: istore          $i$a$-let-TypeAliasConstructorDescriptorImpl$Companion$createIfAvailable$receiverParameter$1
            //   167: aload           typeAliasConstructor
            //   169: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
            //   172: aload           substitutorForUnderlyingClass
            //   174: aload           it
            //   176: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   181: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   184: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   187: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   190: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   193: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createExtensionReceiverParameterForCallable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   196: nop            
            //   197: goto            202
            //   200: pop            
            //   201: aconst_null    
            //   202: astore          receiverParameter
            //   204: aload_2         /* typeAliasDescriptor */
            //   205: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getClassDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   210: astore          classDescriptor
            //   212: aload           classDescriptor
            //   214: dup            
            //   215: ifnull          406
            //   218: astore          it
            //   220: iconst_0       
            //   221: istore          $i$a$-let-TypeAliasConstructorDescriptorImpl$Companion$createIfAvailable$contextReceiverParameters$1
            //   223: aload_3         /* constructor */
            //   224: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getContextReceiverParameters:()Ljava/util/List;
            //   229: dup            
            //   230: ldc             "getContextReceiverParameters(...)"
            //   232: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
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
            //   255: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
            //   314: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
            //   317: iload           24
            //   319: aload           item$iv$iv
            //   321: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
            //   324: astore          25
            //   326: istore          26
            //   328: astore          27
            //   330: iconst_0       
            //   331: istore          $i$a$-mapIndexed-TypeAliasConstructorDescriptorImpl$Companion$createIfAvailable$contextReceiverParameters$1$1
            //   333: aload           classDescriptor
            //   335: aload           substitutorForUnderlyingClass
            //   337: aload           contextReceiver
            //   339: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   344: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //   347: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   350: aload           contextReceiver
            //   352: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getValue:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ReceiverValue;
            //   357: dup            
            //   358: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"
            //   360: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   363: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ImplicitContextReceiver;
            //   366: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ImplicitContextReceiver.getCustomLabelName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   371: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   374: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   377: iload           index
            //   379: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createContextReceiverParameterForClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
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
            //   407: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //   410: astore          contextReceiverParameters
            //   412: aload           typeAliasConstructor
            //   414: aload           receiverParameter
            //   416: aconst_null    
            //   417: aload           contextReceiverParameters
            //   419: aload_2         /* typeAliasDescriptor */
            //   420: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
            //   425: aload           valueParameters
            //   427: aload           returnType
            //   429: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   432: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.FINAL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
            //   435: aload_2         /* typeAliasDescriptor */
            //   436: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
            //   441: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptorImpl.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl;
            //   444: pop            
            //   445: aload           typeAliasConstructor
            //   447: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeAliasConstructorDescriptor;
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
