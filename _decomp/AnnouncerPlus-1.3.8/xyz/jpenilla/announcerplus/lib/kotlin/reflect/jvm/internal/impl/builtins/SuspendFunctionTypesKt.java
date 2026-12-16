// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nsuspendFunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1557#2:66\n1628#2,3:67\n1#3:70\n*S KotlinDebug\n*F\n+ 1 suspendFunctionTypes.kt\norg/jetbrains/kotlin/builtins/SuspendFunctionTypesKt\n*L\n54#1:66\n54#1:67,3\n*E\n" })
public final class SuspendFunctionTypesKt
{
    @NotNull
    private static final MutableClassDescriptor FAKE_CONTINUATION_CLASS_DESCRIPTOR;
    
    @NotNull
    public static final SimpleType transformSuspendFunctionToRuntimeFunctionType(@NotNull final KotlinType suspendFunType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "suspendFunType"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* suspendFunType */
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.isSuspendFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    10: istore_1       
        //    11: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    14: ifeq            52
        //    17: iload_1        
        //    18: ifne            52
        //    21: iconst_0       
        //    22: istore_2        /* $i$a$-assert-SuspendFunctionTypesKt$transformSuspendFunctionToRuntimeFunctionType$1 */
        //    23: new             Ljava/lang/StringBuilder;
        //    26: dup            
        //    27: invokespecial   java/lang/StringBuilder.<init>:()V
        //    30: ldc             "This type should be suspend function type: "
        //    32: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    35: aload_0         /* suspendFunType */
        //    36: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    39: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    42: astore_2        /* $i$a$-assert-SuspendFunctionTypesKt$transformSuspendFunctionToRuntimeFunctionType$1 */
        //    43: new             Ljava/lang/AssertionError;
        //    46: dup            
        //    47: aload_2        
        //    48: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    51: athrow         
        //    52: aload_0         /* suspendFunType */
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    56: aload_0         /* suspendFunType */
        //    57: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    60: aload_0         /* suspendFunType */
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReceiverTypeFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    64: aload_0         /* suspendFunType */
        //    65: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getContextReceiverTypesFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //    68: aload_0         /* suspendFunType */
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getValueParameterTypesFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List;
        //    72: checkcast       Ljava/lang/Iterable;
        //    75: astore_1       
        //    76: astore          13
        //    78: astore          12
        //    80: astore          11
        //    82: astore          10
        //    84: iconst_0       
        //    85: istore_2        /* $i$f$map */
        //    86: aload_1         /* $this$map$iv */
        //    87: astore_3       
        //    88: new             Ljava/util/ArrayList;
        //    91: dup            
        //    92: aload_1         /* $this$map$iv */
        //    93: bipush          10
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    98: invokespecial   java/util/ArrayList.<init>:(I)V
        //   101: checkcast       Ljava/util/Collection;
        //   104: astore          destination$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$mapTo
        //   109: aload_3         /* $this$mapTo$iv$iv */
        //   110: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   115: astore          6
        //   117: aload           6
        //   119: invokeinterface java/util/Iterator.hasNext:()Z
        //   124: ifeq            169
        //   127: aload           6
        //   129: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   134: astore          item$iv$iv
        //   136: aload           destination$iv$iv
        //   138: aload           item$iv$iv
        //   140: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   143: astore          8
        //   145: astore          14
        //   147: iconst_0       
        //   148: istore          $i$a$-map-SuspendFunctionTypesKt$transformSuspendFunctionToRuntimeFunctionType$2
        //   150: aload           p0
        //   152: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   157: aload           14
        //   159: swap           
        //   160: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   165: pop            
        //   166: goto            117
        //   169: aload           destination$iv$iv
        //   171: checkcast       Ljava/util/List;
        //   174: nop            
        //   175: astore          14
        //   177: aload           10
        //   179: aload           11
        //   181: aload           12
        //   183: aload           13
        //   185: aload           14
        //   187: checkcast       Ljava/util/Collection;
        //   190: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //   193: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.getEmpty:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   196: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/SuspendFunctionTypesKt.FAKE_CONTINUATION_CLASS_DESCRIPTOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor;
        //   199: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   202: dup            
        //   203: ldc             "getTypeConstructor(...)"
        //   205: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   208: aload_0         /* suspendFunType */
        //   209: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.getReturnTypeFromFunctionType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   212: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   215: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   218: iconst_0       
        //   219: aconst_null    
        //   220: bipush          16
        //   222: aconst_null    
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleType$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/KotlinTypeRefiner;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   226: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   229: aconst_null    
        //   230: aload_0         /* suspendFunType */
        //   231: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.getBuiltIns:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   234: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNullableAnyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   237: dup            
        //   238: ldc             "getNullableAnyType(...)"
        //   240: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   243: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   246: iconst_0       
        //   247: sipush          128
        //   250: aconst_null    
        //   251: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.createFunctionType$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   254: aload_0         /* suspendFunType */
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //   258: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.makeNullableAsSpecified:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   261: areturn        
        //    StackMapTable: 00 03 34 FF 00 40 00 0E 07 00 4A 00 00 00 07 00 68 00 07 00 6E 00 00 00 07 00 70 07 00 0C 07 00 4A 07 00 72 00 00 FF 00 33 00 0E 07 00 4A 00 00 00 07 00 68 00 00 00 00 00 07 00 70 07 00 0C 07 00 4A 07 00 72 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/EmptyPackageFragmentDescriptor;
        //     7: dup            
        //     8: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.getErrorModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //    14: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.COROUTINES_PACKAGE_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/EmptyPackageFragmentDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)V
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    23: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.INTERFACE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    26: iconst_0       
        //    27: iconst_0       
        //    28: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.CONTINUATION_INTERFACE_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    34: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    37: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager.NO_LOCKS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    40: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;ZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;)V
        //    43: astore_0       
        //    44: aload_0        
        //    45: astore_1        /* $this$FAKE_CONTINUATION_CLASS_DESCRIPTOR_u24lambda_u240 */
        //    46: iconst_0       
        //    47: istore_2        /* $i$a$-apply-SuspendFunctionTypesKt$FAKE_CONTINUATION_CLASS_DESCRIPTOR$1 */
        //    48: aload_1         /* $this$FAKE_CONTINUATION_CLASS_DESCRIPTOR_u24lambda_u240 */
        //    49: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.ABSTRACT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //    52: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.setModality:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;)V
        //    55: aload_1         /* $this$FAKE_CONTINUATION_CLASS_DESCRIPTOR_u24lambda_u240 */
        //    56: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities.PUBLIC:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //    59: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.setVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;)V
        //    62: aload_1         /* $this$FAKE_CONTINUATION_CLASS_DESCRIPTOR_u24lambda_u240 */
        //    63: aload_1         /* $this$FAKE_CONTINUATION_CLASS_DESCRIPTOR_u24lambda_u240 */
        //    64: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    67: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    73: iconst_0       
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //    77: ldc_w           "T"
        //    80: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    83: iconst_0       
        //    84: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager.NO_LOCKS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl.createWithDefaultBound:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    90: astore_3       
        //    91: astore          4
        //    93: iconst_0       
        //    94: istore          $i$a$-let-SuspendFunctionTypesKt$FAKE_CONTINUATION_CLASS_DESCRIPTOR$1$1
        //    96: aload_3         /* p0 */
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   100: aload           4
        //   102: swap           
        //   103: nop            
        //   104: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.setTypeParameterDescriptors:(Ljava/util/List;)V
        //   107: aload_1         /* $this$FAKE_CONTINUATION_CLASS_DESCRIPTOR_u24lambda_u240 */
        //   108: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor.createTypeConstructor:()V
        //   111: nop            
        //   112: aload_0        
        //   113: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/SuspendFunctionTypesKt.FAKE_CONTINUATION_CLASS_DESCRIPTOR:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor;
        //   116: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
