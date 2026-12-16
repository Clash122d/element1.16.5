// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;

@SourceDebugExtension({ "SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1557#2:147\n1628#2,3:148\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n*L\n54#1:147\n54#1:148,3\n*E\n" })
public final class FunctionClassDescriptor extends AbstractClassDescriptor
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final PackageFragmentDescriptor containingDeclaration;
    @NotNull
    private final FunctionTypeKind functionTypeKind;
    private final int arity;
    @NotNull
    private final FunctionTypeConstructor typeConstructor;
    @NotNull
    private final FunctionClassScope memberScope;
    @NotNull
    private final List<TypeParameterDescriptor> parameters;
    @NotNull
    private final FunctionClassKind functionKind;
    @NotNull
    private static final ClassId functionClassId;
    @NotNull
    private static final ClassId kFunctionClassId;
    
    public FunctionClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final PackageFragmentDescriptor containingDeclaration, @NotNull final FunctionTypeKind functionTypeKind, final int arity) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "storageManager"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* containingDeclaration */
        //     7: ldc             "containingDeclaration"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* functionTypeKind */
        //    13: ldc             "functionTypeKind"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_1         /* storageManager */
        //    20: aload_3         /* functionTypeKind */
        //    21: iload           arity
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind.numberedClassName:(I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    26: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* storageManager */
        //    31: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    34: aload_0         /* this */
        //    35: aload_2         /* containingDeclaration */
        //    36: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.containingDeclaration:Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    39: aload_0         /* this */
        //    40: aload_3         /* functionTypeKind */
        //    41: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionTypeKind:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //    44: aload_0         /* this */
        //    45: iload           arity
        //    47: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.arity:I
        //    50: aload_0         /* this */
        //    51: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor;
        //    54: dup            
        //    55: aload_0         /* this */
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.<init>:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)V
        //    59: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.typeConstructor:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor;
        //    62: aload_0         /* this */
        //    63: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope;
        //    66: dup            
        //    67: aload_0         /* this */
        //    68: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    71: aload_0         /* this */
        //    72: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)V
        //    75: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.memberScope:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope;
        //    78: nop            
        //    79: new             Ljava/util/ArrayList;
        //    82: dup            
        //    83: invokespecial   java/util/ArrayList.<init>:()V
        //    86: astore          result
        //    88: new             Lkotlin/ranges/IntRange;
        //    91: dup            
        //    92: iconst_1       
        //    93: aload_0         /* this */
        //    94: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.arity:I
        //    97: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   100: checkcast       Ljava/lang/Iterable;
        //   103: astore          $this$map$iv
        //   105: iconst_0       
        //   106: istore          $i$f$map
        //   108: aload           $this$map$iv
        //   110: astore          8
        //   112: new             Ljava/util/ArrayList;
        //   115: dup            
        //   116: aload           $this$map$iv
        //   118: bipush          10
        //   120: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   123: invokespecial   java/util/ArrayList.<init>:(I)V
        //   126: checkcast       Ljava/util/Collection;
        //   129: astore          destination$iv$iv
        //   131: iconst_0       
        //   132: istore          $i$f$mapTo
        //   134: aload           $this$mapTo$iv$iv
        //   136: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   141: astore          11
        //   143: aload           11
        //   145: invokeinterface java/util/Iterator.hasNext:()Z
        //   150: ifeq            218
        //   153: aload           11
        //   155: checkcast       Lkotlin/collections/IntIterator;
        //   158: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   161: istore          item$iv$iv
        //   163: aload           destination$iv$iv
        //   165: iload           item$iv$iv
        //   167: istore          13
        //   169: astore          15
        //   171: iconst_0       
        //   172: istore          $i$a$-map-FunctionClassDescriptor$1
        //   174: aload           result
        //   176: aload_0         /* this */
        //   177: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   180: new             Ljava/lang/StringBuilder;
        //   183: dup            
        //   184: invokespecial   java/lang/StringBuilder.<init>:()V
        //   187: bipush          80
        //   189: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   192: iload           i
        //   194: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   197: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   200: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor._init_$typeParameter:(Ljava/util/ArrayList;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;Lkotlin/reflect/jvm/internal/impl/types/Variance;Ljava/lang/String;)V
        //   203: nop            
        //   204: aload           15
        //   206: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   209: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   214: pop            
        //   215: goto            143
        //   218: aload           destination$iv$iv
        //   220: checkcast       Ljava/util/List;
        //   223: nop            
        //   224: pop            
        //   225: aload           result
        //   227: aload_0         /* this */
        //   228: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   231: ldc             "R"
        //   233: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor._init_$typeParameter:(Ljava/util/ArrayList;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;Lkotlin/reflect/jvm/internal/impl/types/Variance;Ljava/lang/String;)V
        //   236: aload_0         /* this */
        //   237: aload           result
        //   239: checkcast       Ljava/lang/Iterable;
        //   242: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   245: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.parameters:Ljava/util/List;
        //   248: nop            
        //   249: aload_0         /* this */
        //   250: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind.Companion:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind$Companion;
        //   253: aload_0         /* this */
        //   254: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionTypeKind:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //   257: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind$Companion.getFunctionClassKind:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;)Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind;
        //   260: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionKind:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind;
        //   263: return         
        //    StackMapTable: 00 02 FF 00 8F 00 0C 07 00 02 00 00 00 00 07 00 5B 00 00 00 07 00 70 00 07 00 76 00 00 F9 00 4A
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final FunctionTypeKind getFunctionTypeKind() {
        return this.functionTypeKind;
    }
    
    public final int getArity() {
        return this.arity;
    }
    
    @NotNull
    @Override
    public PackageFragmentDescriptor getContainingDeclaration() {
        return this.containingDeclaration;
    }
    
    @NotNull
    @Override
    public MemberScope.Empty getStaticScope() {
        return MemberScope.Empty.INSTANCE;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }
    
    @NotNull
    @Override
    protected FunctionClassScope getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.memberScope;
    }
    
    @Nullable
    public Void getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public List<ClassConstructorDescriptor> getConstructors() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        return ClassKind.INTERFACE;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return Modality.ABSTRACT;
    }
    
    @Nullable
    public Void getUnsubstitutedPrimaryConstructor() {
        return null;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility public1 = DescriptorVisibilities.PUBLIC;
        Intrinsics.checkNotNullExpressionValue(public1, "PUBLIC");
        return public1;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isInner() {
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
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkNotNullExpressionValue(no_SOURCE, "NO_SOURCE");
        return no_SOURCE;
    }
    
    @NotNull
    @Override
    public List<ClassDescriptor> getSealedSubclasses() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    @Override
    public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
        return null;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.parameters;
    }
    
    @NotNull
    @Override
    public String toString() {
        final String string = this.getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        return string;
    }
    
    private static final void _init_$typeParameter(final ArrayList<TypeParameterDescriptor> result, final FunctionClassDescriptor this$0, final Variance variance, final String name) {
        result.add(TypeParameterDescriptorImpl.createWithDefaultBound(this$0, Annotations.Companion.getEMPTY(), false, variance, Name.identifier(name), result.size(), this$0.storageManager));
    }
    
    public static final /* synthetic */ StorageManager access$getStorageManager$p(final FunctionClassDescriptor $this) {
        return $this.storageManager;
    }
    
    public static final /* synthetic */ List access$getParameters$p(final FunctionClassDescriptor $this) {
        return $this.parameters;
    }
    
    static {
        Companion = new Companion(null);
        final FqName built_INS_PACKAGE_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier = Name.identifier("Function");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        functionClassId = new ClassId(built_INS_PACKAGE_FQ_NAME, identifier);
        final FqName kotlin_REFLECT_FQ_NAME = StandardNames.KOTLIN_REFLECT_FQ_NAME;
        final Name identifier2 = Name.identifier("KFunction");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        kFunctionClassId = new ClassId(kotlin_REFLECT_FQ_NAME, identifier2);
    }
    
    @SourceDebugExtension({ "SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1557#2:147\n1628#2,2:148\n1557#2:150\n1628#2,3:151\n1630#2:154\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor\n*L\n113#1:147\n113#1:148,2\n117#1:150\n117#1:151,3\n113#1:154\n*E\n" })
    private final class FunctionTypeConstructor extends AbstractClassTypeConstructor
    {
        public FunctionTypeConstructor() {
            super(FunctionClassDescriptor.access$getStorageManager$p(FunctionClassDescriptor.this));
        }
        
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getFunctionTypeKind:()Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
            //     7: astore_2       
            //     8: aload_2        
            //     9: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
            //    12: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    15: ifeq            27
            //    18: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    21: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //    24: goto            169
            //    27: aload_2        
            //    28: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction;
            //    31: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    34: ifeq            81
            //    37: iconst_2       
            //    38: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    41: astore_3       
            //    42: aload_3        
            //    43: iconst_0       
            //    44: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getKFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    47: aastore        
            //    48: aload_3        
            //    49: iconst_1       
            //    50: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    53: dup            
            //    54: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames.BUILT_INS_PACKAGE_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //    57: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
            //    60: aload_0         /* this */
            //    61: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //    64: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getArity:()I
            //    67: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.numberedClassName:(I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //    70: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
            //    73: aastore        
            //    74: aload_3        
            //    75: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //    78: goto            169
            //    81: aload_2        
            //    82: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
            //    85: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    88: ifeq            100
            //    91: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    94: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //    97: goto            169
            //   100: aload_2        
            //   101: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
            //   104: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   107: ifeq            154
            //   110: iconst_2       
            //   111: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   114: astore_3       
            //   115: aload_3        
            //   116: iconst_0       
            //   117: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getKFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   120: aastore        
            //   121: aload_3        
            //   122: iconst_1       
            //   123: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   126: dup            
            //   127: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames.COROUTINES_PACKAGE_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   130: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
            //   133: aload_0         /* this */
            //   134: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //   137: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getArity:()I
            //   140: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.numberedClassName:(I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   143: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
            //   146: aastore        
            //   147: aload_3        
            //   148: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //   151: goto            169
            //   154: aconst_null    
            //   155: iconst_1       
            //   156: aconst_null    
            //   157: invokestatic    kotlin/reflect/jvm/internal/impl/utils/addToStdlib/AddToStdlibKt.shouldNotBeCalled$default:(Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
            //   160: pop            
            //   161: new             Lkotlin/KotlinNothingValueException;
            //   164: dup            
            //   165: invokespecial   kotlin/KotlinNothingValueException.<init>:()V
            //   168: athrow         
            //   169: astore_1        /* supertypes */
            //   170: aload_0         /* this */
            //   171: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //   174: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getContainingDeclaration$p:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
            //   177: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   182: astore_2        /* moduleDescriptor */
            //   183: aload_1         /* supertypes */
            //   184: checkcast       Ljava/lang/Iterable;
            //   187: astore_3        /* $this$map$iv */
            //   188: iconst_0       
            //   189: istore          $i$f$map
            //   191: aload_3         /* $this$map$iv */
            //   192: astore          5
            //   194: new             Ljava/util/ArrayList;
            //   197: dup            
            //   198: aload_3         /* $this$map$iv */
            //   199: bipush          10
            //   201: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   204: invokespecial   java/util/ArrayList.<init>:(I)V
            //   207: checkcast       Ljava/util/Collection;
            //   210: astore          destination$iv$iv
            //   212: iconst_0       
            //   213: istore          $i$f$mapTo
            //   215: aload           $this$mapTo$iv$iv
            //   217: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   222: astore          8
            //   224: aload           8
            //   226: invokeinterface java/util/Iterator.hasNext:()Z
            //   231: ifeq            468
            //   234: aload           8
            //   236: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   241: astore          item$iv$iv
            //   243: aload           destination$iv$iv
            //   245: aload           item$iv$iv
            //   247: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   250: astore          10
            //   252: astore          24
            //   254: iconst_0       
            //   255: istore          $i$a$-map-FunctionClassDescriptor$FunctionTypeConstructor$computeSupertypes$1
            //   257: aload_2         /* moduleDescriptor */
            //   258: aload           id
            //   260: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/FindClassInModuleKt.findClassAcrossModuleDependencies:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   263: dup            
            //   264: ifnonnull       304
            //   267: pop            
            //   268: new             Ljava/lang/IllegalStateException;
            //   271: dup            
            //   272: new             Ljava/lang/StringBuilder;
            //   275: dup            
            //   276: invokespecial   java/lang/StringBuilder.<init>:()V
            //   279: ldc             "Built-in class "
            //   281: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   284: aload           id
            //   286: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   289: ldc             " not found"
            //   291: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   294: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   297: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   300: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //   303: athrow         
            //   304: astore          descriptor
            //   306: aload_0         /* this */
            //   307: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.getParameters:()Ljava/util/List;
            //   310: aload           descriptor
            //   312: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   317: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   322: invokeinterface java/util/List.size:()I
            //   327: invokestatic    kotlin/collections/CollectionsKt.takeLast:(Ljava/util/List;I)Ljava/util/List;
            //   330: checkcast       Ljava/lang/Iterable;
            //   333: astore          $this$map$iv
            //   335: iconst_0       
            //   336: istore          $i$f$map
            //   338: aload           $this$map$iv
            //   340: astore          15
            //   342: new             Ljava/util/ArrayList;
            //   345: dup            
            //   346: aload           $this$map$iv
            //   348: bipush          10
            //   350: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   353: invokespecial   java/util/ArrayList.<init>:(I)V
            //   356: checkcast       Ljava/util/Collection;
            //   359: astore          destination$iv$iv
            //   361: iconst_0       
            //   362: istore          $i$f$mapTo
            //   364: aload           $this$mapTo$iv$iv
            //   366: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   371: astore          18
            //   373: aload           18
            //   375: invokeinterface java/util/Iterator.hasNext:()Z
            //   380: ifeq            435
            //   383: aload           18
            //   385: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   390: astore          item$iv$iv
            //   392: aload           destination$iv$iv
            //   394: aload           item$iv$iv
            //   396: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   399: astore          20
            //   401: astore          21
            //   403: iconst_0       
            //   404: istore          $i$a$-map-FunctionClassDescriptor$FunctionTypeConstructor$computeSupertypes$1$arguments$1
            //   406: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   409: dup            
            //   410: aload           it
            //   412: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   417: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   420: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   423: aload           21
            //   425: swap           
            //   426: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   431: pop            
            //   432: goto            373
            //   435: aload           destination$iv$iv
            //   437: checkcast       Ljava/util/List;
            //   440: nop            
            //   441: astore          arguments
            //   443: getstatic       kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
            //   446: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.getEmpty:()Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;
            //   449: aload           descriptor
            //   451: aload           arguments
            //   453: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleNotNullType:(Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   456: aload           24
            //   458: swap           
            //   459: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   464: pop            
            //   465: goto            224
            //   468: aload           destination$iv$iv
            //   470: checkcast       Ljava/util/List;
            //   473: nop            
            //   474: checkcast       Ljava/lang/Iterable;
            //   477: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   480: checkcast       Ljava/util/Collection;
            //   483: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 0A FD 00 1B 00 07 00 0F 35 12 F8 00 35 FF 00 0E 00 01 07 00 02 00 01 07 00 81 FF 00 36 00 09 07 00 02 00 07 00 9E 00 00 00 07 00 98 00 07 00 A0 00 00 FF 00 4F 00 19 07 00 02 00 07 00 9E 00 00 00 07 00 98 00 07 00 A0 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 98 00 01 07 00 CA FF 00 44 00 19 07 00 02 00 07 00 9E 00 00 00 07 00 98 00 07 00 A0 00 00 00 07 00 CA 00 00 00 07 00 98 00 07 00 A0 00 00 00 00 00 07 00 98 00 00 FF 00 3D 00 19 07 00 02 00 07 00 9E 00 00 00 07 00 98 00 07 00 A0 00 00 00 07 00 CA 00 00 00 07 00 98 00 00 00 00 00 00 00 07 00 98 00 00 FF 00 20 00 07 00 00 00 00 00 00 07 00 98 00 00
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
            return FunctionClassDescriptor.access$getParameters$p(FunctionClassDescriptor.this);
        }
        
        @NotNull
        @Override
        public FunctionClassDescriptor getDeclarationDescriptor() {
            return FunctionClassDescriptor.this;
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.getDeclarationDescriptor().toString();
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return SupertypeLoopChecker.EMPTY.INSTANCE;
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
