// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKindExtractor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nfunctionTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n1#2:302\n1557#3:303\n1628#3,3:304\n230#3,2:307\n1557#3:309\n1628#3,3:310\n1557#3:313\n1628#3,3:314\n1598#3,4:317\n*S KotlinDebug\n*F\n+ 1 functionTypes.kt\norg/jetbrains/kotlin/builtins/FunctionTypesKt\n*L\n160#1:303\n160#1:304,3\n195#1:307,2\n200#1:309\n200#1:310,3\n222#1:313\n222#1:314,3\n225#1:317,4\n*E\n" })
public final class FunctionTypesKt
{
    @Nullable
    public static final FunctionTypeKind getFunctionTypeKind(@NotNull final KotlinType $this$functionTypeKind) {
        Intrinsics.checkNotNullParameter($this$functionTypeKind, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$functionTypeKind.getConstructor().getDeclarationDescriptor();
        return (declarationDescriptor != null) ? getFunctionTypeKind(declarationDescriptor) : null;
    }
    
    public static final boolean isFunctionType(@NotNull final KotlinType $this$isFunctionType) {
        Intrinsics.checkNotNullParameter($this$isFunctionType, "<this>");
        return Intrinsics.areEqual(getFunctionTypeKind($this$isFunctionType), FunctionTypeKind.Function.INSTANCE);
    }
    
    public static final boolean isSuspendFunctionType(@NotNull final KotlinType $this$isSuspendFunctionType) {
        Intrinsics.checkNotNullParameter($this$isSuspendFunctionType, "<this>");
        return Intrinsics.areEqual(getFunctionTypeKind($this$isSuspendFunctionType), FunctionTypeKind.SuspendFunction.INSTANCE);
    }
    
    public static final boolean isBuiltinFunctionalType(@NotNull final KotlinType $this$isBuiltinFunctionalType) {
        Intrinsics.checkNotNullParameter($this$isBuiltinFunctionalType, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$isBuiltinFunctionalType.getConstructor().getDeclarationDescriptor();
        return declarationDescriptor != null && isBuiltinFunctionalClassDescriptor(declarationDescriptor);
    }
    
    public static final boolean isBuiltinFunctionalClassDescriptor(@NotNull final DeclarationDescriptor $this$isBuiltinFunctionalClassDescriptor) {
        Intrinsics.checkNotNullParameter($this$isBuiltinFunctionalClassDescriptor, "<this>");
        final FunctionTypeKind functionalClassKind = getFunctionTypeKind($this$isBuiltinFunctionalClassDescriptor);
        return Intrinsics.areEqual(functionalClassKind, FunctionTypeKind.Function.INSTANCE) || Intrinsics.areEqual(functionalClassKind, FunctionTypeKind.SuspendFunction.INSTANCE);
    }
    
    public static final boolean isBuiltinExtensionFunctionalType(@NotNull final KotlinType $this$isBuiltinExtensionFunctionalType) {
        Intrinsics.checkNotNullParameter($this$isBuiltinExtensionFunctionalType, "<this>");
        return isBuiltinFunctionalType($this$isBuiltinExtensionFunctionalType) && isTypeAnnotatedWithExtensionFunctionType($this$isBuiltinExtensionFunctionalType);
    }
    
    private static final boolean isTypeAnnotatedWithExtensionFunctionType(final KotlinType $this$isTypeAnnotatedWithExtensionFunctionType) {
        return $this$isTypeAnnotatedWithExtensionFunctionType.getAnnotations().findAnnotation(StandardNames.FqNames.extensionFunctionType) != null;
    }
    
    @Nullable
    public static final FunctionTypeKind getFunctionTypeKind(@NotNull final DeclarationDescriptor $this$getFunctionTypeKind) {
        Intrinsics.checkNotNullParameter($this$getFunctionTypeKind, "<this>");
        if (!($this$getFunctionTypeKind instanceof ClassDescriptor)) {
            return null;
        }
        if (!KotlinBuiltIns.isUnderKotlinPackage($this$getFunctionTypeKind)) {
            return null;
        }
        return getFunctionTypeKind(DescriptorUtilsKt.getFqNameUnsafe($this$getFunctionTypeKind));
    }
    
    private static final FunctionTypeKind getFunctionTypeKind(final FqNameUnsafe $this$getFunctionTypeKind) {
        if (!$this$getFunctionTypeKind.isSafe() || $this$getFunctionTypeKind.isRoot()) {
            return null;
        }
        final FunctionTypeKindExtractor default1 = FunctionTypeKindExtractor.Companion.getDefault();
        final FqName parent = $this$getFunctionTypeKind.toSafe().parent();
        Intrinsics.checkNotNullExpressionValue(parent, "parent(...)");
        final String string = $this$getFunctionTypeKind.shortName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        return default1.getFunctionalClassKind(parent, string);
    }
    
    public static final int contextFunctionTypeParamsCount(@NotNull final KotlinType $this$contextFunctionTypeParamsCount) {
        Intrinsics.checkNotNullParameter($this$contextFunctionTypeParamsCount, "<this>");
        final AnnotationDescriptor annotation = $this$contextFunctionTypeParamsCount.getAnnotations().findAnnotation(StandardNames.FqNames.contextFunctionTypeParams);
        if (annotation == null) {
            return 0;
        }
        final AnnotationDescriptor annotationDescriptor = annotation;
        final ConstantValue constantValue = MapsKt__MapsKt.getValue((Map<Name, ? extends ConstantValue>)annotationDescriptor.getAllValueArguments(), StandardNames.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME);
        Intrinsics.checkNotNull(constantValue, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return constantValue.getValue().intValue();
    }
    
    @Nullable
    public static final KotlinType getReceiverTypeFromFunctionType(@NotNull final KotlinType $this$getReceiverTypeFromFunctionType) {
        Intrinsics.checkNotNullParameter($this$getReceiverTypeFromFunctionType, "<this>");
        final boolean builtinFunctionalType = isBuiltinFunctionalType($this$getReceiverTypeFromFunctionType);
        if (_Assertions.ENABLED && !builtinFunctionalType) {
            final int n = 0;
            throw new AssertionError((Object)("Not a function type: " + $this$getReceiverTypeFromFunctionType));
        }
        if (!isTypeAnnotatedWithExtensionFunctionType($this$getReceiverTypeFromFunctionType)) {
            return null;
        }
        final int index = contextFunctionTypeParamsCount($this$getReceiverTypeFromFunctionType);
        return $this$getReceiverTypeFromFunctionType.getArguments().get(index).getType();
    }
    
    @NotNull
    public static final List<KotlinType> getContextReceiverTypesFromFunctionType(@NotNull final KotlinType $this$getContextReceiverTypesFromFunctionType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$getContextReceiverTypesFromFunctionType */
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.isBuiltinFunctionalType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    10: istore_1       
        //    11: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //    14: ifeq            53
        //    17: iload_1        
        //    18: ifne            53
        //    21: iconst_0       
        //    22: istore_2        /* $i$a$-assert-FunctionTypesKt$getContextReceiverTypesFromFunctionType$1 */
        //    23: new             Ljava/lang/StringBuilder;
        //    26: dup            
        //    27: invokespecial   java/lang/StringBuilder.<init>:()V
        //    30: ldc_w           "Not a function type: "
        //    33: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    36: aload_0         /* $this$getContextReceiverTypesFromFunctionType */
        //    37: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    40: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    43: astore_2        /* $i$a$-assert-FunctionTypesKt$getContextReceiverTypesFromFunctionType$1 */
        //    44: new             Ljava/lang/AssertionError;
        //    47: dup            
        //    48: aload_2        
        //    49: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //    52: athrow         
        //    53: aload_0         /* $this$getContextReceiverTypesFromFunctionType */
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/FunctionTypesKt.contextFunctionTypeParamsCount:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)I
        //    57: istore_1        /* contextReceiversCount */
        //    58: iload_1         /* contextReceiversCount */
        //    59: ifne            68
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    65: goto            176
        //    68: aload_0         /* $this$getContextReceiverTypesFromFunctionType */
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //    72: iconst_0       
        //    73: iload_1         /* contextReceiversCount */
        //    74: invokeinterface java/util/List.subList:(II)Ljava/util/List;
        //    79: checkcast       Ljava/lang/Iterable;
        //    82: astore_2        /* $this$map$iv */
        //    83: iconst_0       
        //    84: istore_3        /* $i$f$map */
        //    85: aload_2         /* $this$map$iv */
        //    86: astore          4
        //    88: new             Ljava/util/ArrayList;
        //    91: dup            
        //    92: aload_2         /* $this$map$iv */
        //    93: bipush          10
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    98: invokespecial   java/util/ArrayList.<init>:(I)V
        //   101: checkcast       Ljava/util/Collection;
        //   104: astore          destination$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$mapTo
        //   109: aload           $this$mapTo$iv$iv
        //   111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   116: astore          7
        //   118: aload           7
        //   120: invokeinterface java/util/Iterator.hasNext:()Z
        //   125: ifeq            170
        //   128: aload           7
        //   130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   135: astore          item$iv$iv
        //   137: aload           destination$iv$iv
        //   139: aload           item$iv$iv
        //   141: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   144: astore          9
        //   146: astore          11
        //   148: iconst_0       
        //   149: istore          $i$a$-map-FunctionTypesKt$getContextReceiverTypesFromFunctionType$2
        //   151: aload           it
        //   153: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   158: aload           11
        //   160: swap           
        //   161: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   166: pop            
        //   167: goto            118
        //   170: aload           destination$iv$iv
        //   172: checkcast       Ljava/util/List;
        //   175: nop            
        //   176: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 05 35 FC 00 0E 01 FF 00 31 00 08 00 00 00 00 00 07 01 41 00 07 01 47 00 00 F9 00 33 FF 00 05 00 00 00 01 07 01 1A
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final KotlinType getReturnTypeFromFunctionType(@NotNull final KotlinType $this$getReturnTypeFromFunctionType) {
        Intrinsics.checkNotNullParameter($this$getReturnTypeFromFunctionType, "<this>");
        final boolean builtinFunctionalType = isBuiltinFunctionalType($this$getReturnTypeFromFunctionType);
        if (_Assertions.ENABLED && !builtinFunctionalType) {
            final int n = 0;
            throw new AssertionError((Object)("Not a function type: " + $this$getReturnTypeFromFunctionType));
        }
        final KotlinType type = CollectionsKt___CollectionsKt.last((List<? extends TypeProjection>)$this$getReturnTypeFromFunctionType.getArguments()).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
    
    @NotNull
    public static final List<TypeProjection> getValueParameterTypesFromFunctionType(@NotNull final KotlinType $this$getValueParameterTypesFromFunctionType) {
        Intrinsics.checkNotNullParameter($this$getValueParameterTypesFromFunctionType, "<this>");
        final boolean builtinFunctionalType = isBuiltinFunctionalType($this$getValueParameterTypesFromFunctionType);
        if (_Assertions.ENABLED && !builtinFunctionalType) {
            final int n = 0;
            throw new AssertionError((Object)("Not a function type: " + $this$getValueParameterTypesFromFunctionType));
        }
        final List arguments = $this$getValueParameterTypesFromFunctionType.getArguments();
        final int first = contextFunctionTypeParamsCount($this$getValueParameterTypesFromFunctionType) + (isBuiltinExtensionFunctionalType($this$getValueParameterTypesFromFunctionType) ? 1 : 0);
        final int last = arguments.size() - 1;
        final boolean b = first <= last;
        if (_Assertions.ENABLED && !b) {
            final int n2 = 0;
            throw new AssertionError((Object)("Not an exact function type: " + $this$getValueParameterTypesFromFunctionType));
        }
        return arguments.subList(first, last);
    }
    
    @Nullable
    public static final Name extractParameterNameFromFunctionTypeArgument(@NotNull final KotlinType $this$extractParameterNameFromFunctionTypeArgument) {
        Intrinsics.checkNotNullParameter($this$extractParameterNameFromFunctionTypeArgument, "<this>");
        final AnnotationDescriptor annotation2 = $this$extractParameterNameFromFunctionTypeArgument.getAnnotations().findAnnotation(StandardNames.FqNames.parameterName);
        if (annotation2 == null) {
            return null;
        }
        final AnnotationDescriptor annotation = annotation2;
        final StringValue singleOrNull = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends StringValue>)annotation.getAllValueArguments().values());
        final StringValue stringValue = (singleOrNull instanceof StringValue) ? singleOrNull : null;
        if (stringValue != null) {
            final String s = stringValue.getValue();
            if (s != null) {
                final String it = s;
                final int n = 0;
                final String s2 = Name.isValidIdentifier(it) ? it : null;
                if (s2 != null) {
                    final String name = s2;
                    return Name.identifier(name);
                }
            }
        }
        return null;
    }
    
    @NotNull
    public static final List<TypeProjection> getFunctionTypeArgumentProjections(@Nullable final KotlinType receiverType, @NotNull final List<? extends KotlinType> contextReceiverTypes, @NotNull final List<? extends KotlinType> parameterTypes, @Nullable final List<Name> parameterNames, @NotNull final KotlinType returnType, @NotNull final KotlinBuiltIns builtIns) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "contextReceiverTypes"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* parameterTypes */
        //     8: ldc_w           "parameterTypes"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload           returnType
        //    16: ldc_w           "returnType"
        //    19: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    22: aload           builtIns
        //    24: ldc_w           "builtIns"
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    30: new             Ljava/util/ArrayList;
        //    33: dup            
        //    34: aload_2         /* parameterTypes */
        //    35: invokeinterface java/util/List.size:()I
        //    40: aload_1         /* contextReceiverTypes */
        //    41: invokeinterface java/util/List.size:()I
        //    46: iadd           
        //    47: aload_0         /* receiverType */
        //    48: ifnull          55
        //    51: iconst_1       
        //    52: goto            56
        //    55: iconst_0       
        //    56: iadd           
        //    57: iconst_1       
        //    58: iadd           
        //    59: invokespecial   java/util/ArrayList.<init>:(I)V
        //    62: astore          arguments
        //    64: aload           arguments
        //    66: aload_1         /* contextReceiverTypes */
        //    67: checkcast       Ljava/lang/Iterable;
        //    70: astore          7
        //    72: astore          21
        //    74: iconst_0       
        //    75: istore          $i$f$map
        //    77: aload           $this$map$iv
        //    79: astore          9
        //    81: new             Ljava/util/ArrayList;
        //    84: dup            
        //    85: aload           $this$map$iv
        //    87: bipush          10
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    92: invokespecial   java/util/ArrayList.<init>:(I)V
        //    95: checkcast       Ljava/util/Collection;
        //    98: astore          destination$iv$iv
        //   100: iconst_0       
        //   101: istore          $i$f$mapTo
        //   103: aload           $this$mapTo$iv$iv
        //   105: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   110: astore          12
        //   112: aload           12
        //   114: invokeinterface java/util/Iterator.hasNext:()Z
        //   119: ifeq            162
        //   122: aload           12
        //   124: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   129: astore          item$iv$iv
        //   131: aload           destination$iv$iv
        //   133: aload           item$iv$iv
        //   135: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   138: astore          14
        //   140: astore          22
        //   142: iconst_0       
        //   143: istore          $i$a$-map-FunctionTypesKt$getFunctionTypeArgumentProjections$1
        //   145: aload           it
        //   147: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   150: aload           22
        //   152: swap           
        //   153: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   158: pop            
        //   159: goto            112
        //   162: aload           destination$iv$iv
        //   164: checkcast       Ljava/util/List;
        //   167: nop            
        //   168: aload           21
        //   170: swap           
        //   171: checkcast       Ljava/util/Collection;
        //   174: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   177: pop            
        //   178: aload           arguments
        //   180: checkcast       Ljava/util/Collection;
        //   183: aload_0         /* receiverType */
        //   184: dup            
        //   185: ifnull          194
        //   188: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   191: goto            196
        //   194: pop            
        //   195: aconst_null    
        //   196: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
        //   199: aload_2         /* parameterTypes */
        //   200: checkcast       Ljava/lang/Iterable;
        //   203: astore          $this$mapIndexedTo$iv
        //   205: iconst_0       
        //   206: istore          $i$f$mapIndexedTo
        //   208: iconst_0       
        //   209: istore          index$iv
        //   211: aload           $this$mapIndexedTo$iv
        //   213: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   218: astore          10
        //   220: aload           10
        //   222: invokeinterface java/util/Iterator.hasNext:()Z
        //   227: ifeq            422
        //   230: aload           10
        //   232: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   237: astore          item$iv
        //   239: aload           arguments
        //   241: checkcast       Ljava/util/Collection;
        //   244: iload           index$iv
        //   246: iinc            index$iv, 1
        //   249: istore          12
        //   251: iload           12
        //   253: ifge            259
        //   256: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   259: iload           12
        //   261: aload           item$iv
        //   263: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   266: astore          13
        //   268: istore          14
        //   270: astore          21
        //   272: iconst_0       
        //   273: istore          $i$a$-mapIndexedTo-FunctionTypesKt$getFunctionTypeArgumentProjections$2
        //   275: aload_3         /* parameterNames */
        //   276: dup            
        //   277: ifnull          320
        //   280: iload           index
        //   282: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   287: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   290: dup            
        //   291: ifnull          320
        //   294: astore          17
        //   296: aload           17
        //   298: astore          it
        //   300: iconst_0       
        //   301: istore          $i$a$-takeUnless-FunctionTypesKt$getFunctionTypeArgumentProjections$2$name$1
        //   303: aload           it
        //   305: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.isSpecial:()Z
        //   308: ifne            316
        //   311: aload           17
        //   313: goto            322
        //   316: aconst_null    
        //   317: goto            322
        //   320: pop            
        //   321: aconst_null    
        //   322: astore          name
        //   324: aload           name
        //   326: ifnull          401
        //   329: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/BuiltInAnnotationDescriptor;
        //   332: dup            
        //   333: aload           builtIns
        //   335: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.parameterName:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   338: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   341: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue;
        //   344: dup            
        //   345: aload           name
        //   347: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   350: dup            
        //   351: ldc             "asString(...)"
        //   353: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   356: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue.<init>:(Ljava/lang/String;)V
        //   359: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   362: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapOf:(Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Ljava/util/Map;
        //   365: iconst_0       
        //   366: bipush          8
        //   368: aconst_null    
        //   369: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/BuiltInAnnotationDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Ljava/util/Map;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   372: astore          parameterNameAnnotation
        //   374: aload           type
        //   376: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   379: aload           type
        //   381: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   384: checkcast       Ljava/lang/Iterable;
        //   387: aload           parameterNameAnnotation
        //   389: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;
        //   392: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   395: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.replaceAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   398: goto            403
        //   401: aload           type
        //   403: astore          typeToUse
        //   405: aload           typeToUse
        //   407: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   410: aload           21
        //   412: swap           
        //   413: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   418: pop            
        //   419: goto            220
        //   422: aload           arguments
        //   424: checkcast       Ljava/util/Collection;
        //   427: pop            
        //   428: aload           arguments
        //   430: aload           returnType
        //   432: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.asTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   435: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   438: pop            
        //   439: aload           arguments
        //   441: checkcast       Ljava/util/List;
        //   444: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;>;
        //    StackMapTable: 00 0E FF 00 37 00 06 07 00 44 07 01 1A 07 01 1A 07 01 1A 07 00 44 07 00 8B 00 03 08 00 1E 08 00 1E 01 FF 00 00 00 06 07 00 44 07 01 1A 07 01 1A 07 01 1A 07 00 44 07 00 8B 00 04 08 00 1E 08 00 1E 01 01 FF 00 37 00 16 07 00 44 00 07 01 1A 07 01 1A 07 00 44 07 00 8B 07 01 38 00 00 00 07 01 41 00 07 01 47 00 00 00 00 00 00 00 00 07 01 38 00 00 FF 00 31 00 16 07 00 44 00 07 01 1A 07 01 1A 07 00 44 07 00 8B 07 01 38 00 00 00 07 01 41 00 00 00 00 00 00 00 00 00 00 07 01 38 00 00 FF 00 1F 00 07 00 00 07 01 1A 07 01 1A 07 00 44 07 00 8B 07 01 38 00 02 07 01 41 07 00 44 FF 00 01 00 07 00 00 07 01 1A 07 01 1A 07 00 44 07 00 8B 07 01 38 00 02 07 01 41 07 01 20 FF 00 17 00 0B 00 00 00 07 01 1A 07 00 44 07 00 8B 07 01 38 00 00 01 07 01 47 00 00 FF 00 26 00 0D 00 00 00 07 01 1A 07 00 44 07 00 8B 07 01 38 00 00 01 07 01 47 07 00 04 01 00 01 07 01 41 FF 00 38 00 16 00 00 00 07 01 1A 07 00 44 07 00 8B 07 01 38 00 00 01 07 01 47 00 00 07 00 44 00 00 00 00 00 00 00 07 01 41 00 00 43 07 00 04 41 07 00 BC FB 00 4E FF 00 01 00 16 00 00 00 07 01 1A 07 00 44 07 00 8B 07 01 38 00 00 01 07 01 47 00 00 00 00 00 00 00 00 00 00 07 01 41 00 01 07 00 44 FF 00 12 00 07 00 00 00 00 07 00 44 00 07 01 38 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @JvmOverloads
    @NotNull
    public static final SimpleType createFunctionType(@NotNull final KotlinBuiltIns builtIns, @NotNull final Annotations annotations, @Nullable final KotlinType receiverType, @NotNull final List<? extends KotlinType> contextReceiverTypes, @NotNull final List<? extends KotlinType> parameterTypes, @Nullable final List<Name> parameterNames, @NotNull final KotlinType returnType, final boolean suspendFunction) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        final List arguments = getFunctionTypeArgumentProjections(receiverType, contextReceiverTypes, parameterTypes, parameterNames, returnType, builtIns);
        final int parameterCount = parameterTypes.size() + contextReceiverTypes.size() + ((receiverType != null) ? 1 : 0);
        final ClassDescriptor classDescriptor = getFunctionDescriptor(builtIns, parameterCount, suspendFunction);
        Annotations typeAnnotations = annotations;
        if (receiverType != null) {
            typeAnnotations = withExtensionFunctionAnnotation(typeAnnotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            typeAnnotations = withContextReceiversFunctionAnnotation(typeAnnotations, builtIns, contextReceiverTypes.size());
        }
        return KotlinTypeFactory.simpleNotNullType(TypeAttributesKt.toDefaultAttributes(typeAnnotations), classDescriptor, arguments);
    }
    
    @NotNull
    public static final Annotations withExtensionFunctionAnnotation(@NotNull final Annotations $this$withExtensionFunctionAnnotation, @NotNull final KotlinBuiltIns builtIns) {
        Intrinsics.checkNotNullParameter($this$withExtensionFunctionAnnotation, "<this>");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        return $this$withExtensionFunctionAnnotation.hasAnnotation(StandardNames.FqNames.extensionFunctionType) ? $this$withExtensionFunctionAnnotation : Annotations.Companion.create(CollectionsKt___CollectionsKt.plus((Iterable<? extends BuiltInAnnotationDescriptor>)$this$withExtensionFunctionAnnotation, new BuiltInAnnotationDescriptor(builtIns, StandardNames.FqNames.extensionFunctionType, MapsKt__MapsKt.emptyMap(), false, 8, null)));
    }
    
    @NotNull
    public static final Annotations withContextReceiversFunctionAnnotation(@NotNull final Annotations $this$withContextReceiversFunctionAnnotation, @NotNull final KotlinBuiltIns builtIns, final int contextReceiversCount) {
        Intrinsics.checkNotNullParameter($this$withContextReceiversFunctionAnnotation, "<this>");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        return $this$withContextReceiversFunctionAnnotation.hasAnnotation(StandardNames.FqNames.contextFunctionTypeParams) ? $this$withContextReceiversFunctionAnnotation : Annotations.Companion.create(CollectionsKt___CollectionsKt.plus((Iterable<? extends BuiltInAnnotationDescriptor>)$this$withContextReceiversFunctionAnnotation, new BuiltInAnnotationDescriptor(builtIns, StandardNames.FqNames.contextFunctionTypeParams, MapsKt__MapsJVMKt.mapOf((Pair<?, ?>)TuplesKt.to(StandardNames.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME, new IntValue(contextReceiversCount))), false, 8, null)));
    }
    
    @NotNull
    public static final ClassDescriptor getFunctionDescriptor(@NotNull final KotlinBuiltIns builtIns, final int parameterCount, final boolean isSuspendFunction) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        final ClassDescriptor object = isSuspendFunction ? builtIns.getSuspendFunction(parameterCount) : builtIns.getFunction(parameterCount);
        Intrinsics.checkNotNull(object);
        return object;
    }
}
