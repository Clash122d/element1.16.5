// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;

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
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* containingDeclaration */
        //     7: ldc             "containingDeclaration"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* functionTypeKind */
        //    13: ldc             "functionTypeKind"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_1         /* storageManager */
        //    20: aload_3         /* functionTypeKind */
        //    21: iload           arity
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind.numberedClassName:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    26: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* storageManager */
        //    31: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.storageManager:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    34: aload_0         /* this */
        //    35: aload_2         /* containingDeclaration */
        //    36: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.containingDeclaration:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    39: aload_0         /* this */
        //    40: aload_3         /* functionTypeKind */
        //    41: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionTypeKind:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //    44: aload_0         /* this */
        //    45: iload           arity
        //    47: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.arity:I
        //    50: aload_0         /* this */
        //    51: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor;
        //    54: dup            
        //    55: aload_0         /* this */
        //    56: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)V
        //    59: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.typeConstructor:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor;
        //    62: aload_0         /* this */
        //    63: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope;
        //    66: dup            
        //    67: aload_0         /* this */
        //    68: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.storageManager:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    71: aload_0         /* this */
        //    72: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)V
        //    75: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.memberScope:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope;
        //    78: nop            
        //    79: new             Ljava/util/ArrayList;
        //    82: dup            
        //    83: invokespecial   java/util/ArrayList.<init>:()V
        //    86: astore          result
        //    88: new             Lxyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange;
        //    91: dup            
        //    92: iconst_1       
        //    93: aload_0         /* this */
        //    94: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.arity:I
        //    97: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/ranges/IntRange.<init>:(II)V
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
        //   120: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //   155: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator;
        //   158: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IntIterator.nextInt:()I
        //   161: istore          item$iv$iv
        //   163: aload           destination$iv$iv
        //   165: iload           item$iv$iv
        //   167: istore          13
        //   169: astore          15
        //   171: iconst_0       
        //   172: istore          $i$a$-map-FunctionClassDescriptor$1
        //   174: aload           result
        //   176: aload_0         /* this */
        //   177: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   180: new             Ljava/lang/StringBuilder;
        //   183: dup            
        //   184: invokespecial   java/lang/StringBuilder.<init>:()V
        //   187: bipush          80
        //   189: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   192: iload           i
        //   194: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   197: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor._init_$typeParameter:(Ljava/util/ArrayList;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Ljava/lang/String;)V
        //   203: nop            
        //   204: aload           15
        //   206: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   209: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   214: pop            
        //   215: goto            143
        //   218: aload           destination$iv$iv
        //   220: checkcast       Ljava/util/List;
        //   223: nop            
        //   224: pop            
        //   225: aload           result
        //   227: aload_0         /* this */
        //   228: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   231: ldc             "R"
        //   233: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor._init_$typeParameter:(Ljava/util/ArrayList;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Ljava/lang/String;)V
        //   236: aload_0         /* this */
        //   237: aload           result
        //   239: checkcast       Ljava/lang/Iterable;
        //   242: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   245: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.parameters:Ljava/util/List;
        //   248: nop            
        //   249: aload_0         /* this */
        //   250: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind$Companion;
        //   253: aload_0         /* this */
        //   254: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionTypeKind:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //   257: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind$Companion.getFunctionClassKind:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind;
        //   260: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionKind:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassKind;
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
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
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
            //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getFunctionTypeKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
            //     7: astore_2       
            //     8: aload_2        
            //     9: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
            //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    15: ifeq            27
            //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getFunctionClassId$cp:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //    24: goto            163
            //    27: aload_2        
            //    28: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction;
            //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    34: ifeq            81
            //    37: iconst_2       
            //    38: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //    41: astore_3       
            //    42: aload_3        
            //    43: iconst_0       
            //    44: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getKFunctionClassId$cp:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //    47: aastore        
            //    48: aload_3        
            //    49: iconst_1       
            //    50: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //    53: dup            
            //    54: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.BUILT_INS_PACKAGE_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
            //    57: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
            //    60: aload_0         /* this */
            //    61: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //    64: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getArity:()I
            //    67: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.numberedClassName:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //    70: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
            //    73: aastore        
            //    74: aload_3        
            //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //    78: goto            163
            //    81: aload_2        
            //    82: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
            //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    88: ifeq            100
            //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getFunctionClassId$cp:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //    94: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //    97: goto            163
            //   100: aload_2        
            //   101: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
            //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   107: ifeq            154
            //   110: iconst_2       
            //   111: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //   114: astore_3       
            //   115: aload_3        
            //   116: iconst_0       
            //   117: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getKFunctionClassId$cp:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //   120: aastore        
            //   121: aload_3        
            //   122: iconst_1       
            //   123: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //   126: dup            
            //   127: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.COROUTINES_PACKAGE_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
            //   130: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
            //   133: aload_0         /* this */
            //   134: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getArity:()I
            //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.numberedClassName:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
            //   143: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
            //   146: aastore        
            //   147: aload_3        
            //   148: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //   151: goto            163
            //   154: aconst_null    
            //   155: iconst_1       
            //   156: aconst_null    
            //   157: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/addToStdlib/AddToStdlibKt.shouldNotBeCalled$default:(Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
            //   160: pop            
            //   161: aconst_null    
            //   162: athrow         
            //   163: astore_1        /* supertypes */
            //   164: aload_0         /* this */
            //   165: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //   168: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getContainingDeclaration$p:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
            //   171: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   176: astore_2        /* moduleDescriptor */
            //   177: aload_1         /* supertypes */
            //   178: checkcast       Ljava/lang/Iterable;
            //   181: astore_3        /* $this$map$iv */
            //   182: iconst_0       
            //   183: istore          $i$f$map
            //   185: aload_3         /* $this$map$iv */
            //   186: astore          5
            //   188: new             Ljava/util/ArrayList;
            //   191: dup            
            //   192: aload_3         /* $this$map$iv */
            //   193: bipush          10
            //   195: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   198: invokespecial   java/util/ArrayList.<init>:(I)V
            //   201: checkcast       Ljava/util/Collection;
            //   204: astore          destination$iv$iv
            //   206: iconst_0       
            //   207: istore          $i$f$mapTo
            //   209: aload           $this$mapTo$iv$iv
            //   211: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   216: astore          8
            //   218: aload           8
            //   220: invokeinterface java/util/Iterator.hasNext:()Z
            //   225: ifeq            462
            //   228: aload           8
            //   230: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   235: astore          item$iv$iv
            //   237: aload           destination$iv$iv
            //   239: aload           item$iv$iv
            //   241: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
            //   244: astore          10
            //   246: astore          24
            //   248: iconst_0       
            //   249: istore          $i$a$-map-FunctionClassDescriptor$FunctionTypeConstructor$computeSupertypes$1
            //   251: aload_2         /* moduleDescriptor */
            //   252: aload           id
            //   254: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FindClassInModuleKt.findClassAcrossModuleDependencies:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   257: dup            
            //   258: ifnonnull       298
            //   261: pop            
            //   262: new             Ljava/lang/IllegalStateException;
            //   265: dup            
            //   266: new             Ljava/lang/StringBuilder;
            //   269: dup            
            //   270: invokespecial   java/lang/StringBuilder.<init>:()V
            //   273: ldc             "Built-in class "
            //   275: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   278: aload           id
            //   280: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   283: ldc             " not found"
            //   285: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   288: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   291: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   294: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //   297: athrow         
            //   298: astore          descriptor
            //   300: aload_0         /* this */
            //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.getParameters:()Ljava/util/List;
            //   304: aload           descriptor
            //   306: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   311: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   316: invokeinterface java/util/List.size:()I
            //   321: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.takeLast:(Ljava/util/List;I)Ljava/util/List;
            //   324: checkcast       Ljava/lang/Iterable;
            //   327: astore          $this$map$iv
            //   329: iconst_0       
            //   330: istore          $i$f$map
            //   332: aload           $this$map$iv
            //   334: astore          15
            //   336: new             Ljava/util/ArrayList;
            //   339: dup            
            //   340: aload           $this$map$iv
            //   342: bipush          10
            //   344: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   347: invokespecial   java/util/ArrayList.<init>:(I)V
            //   350: checkcast       Ljava/util/Collection;
            //   353: astore          destination$iv$iv
            //   355: iconst_0       
            //   356: istore          $i$f$mapTo
            //   358: aload           $this$mapTo$iv$iv
            //   360: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   365: astore          18
            //   367: aload           18
            //   369: invokeinterface java/util/Iterator.hasNext:()Z
            //   374: ifeq            429
            //   377: aload           18
            //   379: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   384: astore          item$iv$iv
            //   386: aload           destination$iv$iv
            //   388: aload           item$iv$iv
            //   390: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   393: astore          20
            //   395: astore          21
            //   397: iconst_0       
            //   398: istore          $i$a$-map-FunctionClassDescriptor$FunctionTypeConstructor$computeSupertypes$1$arguments$1
            //   400: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   403: dup            
            //   404: aload           it
            //   406: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   411: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   414: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   417: aload           21
            //   419: swap           
            //   420: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   425: pop            
            //   426: goto            367
            //   429: aload           destination$iv$iv
            //   431: checkcast       Ljava/util/List;
            //   434: nop            
            //   435: astore          arguments
            //   437: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
            //   440: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.getEmpty:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
            //   443: aload           descriptor
            //   445: aload           arguments
            //   447: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleNotNullType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   450: aload           24
            //   452: swap           
            //   453: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   458: pop            
            //   459: goto            218
            //   462: aload           destination$iv$iv
            //   464: checkcast       Ljava/util/List;
            //   467: nop            
            //   468: checkcast       Ljava/lang/Iterable;
            //   471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   474: checkcast       Ljava/util/Collection;
            //   477: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 0A FD 00 1B 00 07 00 0F 35 12 F8 00 35 FF 00 08 00 01 07 00 02 00 01 07 00 7D FF 00 36 00 09 07 00 02 00 07 00 9A 00 00 00 07 00 94 00 07 00 9C 00 00 FF 00 4F 00 19 07 00 02 00 07 00 9A 00 00 00 07 00 94 00 07 00 9C 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 94 00 01 07 00 C7 FF 00 44 00 19 07 00 02 00 07 00 9A 00 00 00 07 00 94 00 07 00 9C 00 00 00 07 00 C7 00 00 00 07 00 94 00 07 00 9C 00 00 00 00 00 07 00 94 00 00 FF 00 3D 00 19 07 00 02 00 07 00 9A 00 00 00 07 00 94 00 07 00 9C 00 00 00 07 00 C7 00 00 00 07 00 94 00 00 00 00 00 00 00 07 00 94 00 00 FF 00 20 00 07 00 00 00 00 00 00 07 00 94 00 00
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
