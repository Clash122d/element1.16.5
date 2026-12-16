// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.calls;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.UtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.lang.reflect.Member;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.lang.reflect.Method;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000l\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a \u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a(\u0010\u000b\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a9\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00110\u0017¢\u0006\u0002\b\u0019H\u0002\u001a\f\u0010\u001a\u001a\u00020\u0011*\u00020\u0015H\u0002\u001a6\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001c0\r\"\n\b\u0000\u0010\u001c*\u0004\u0018\u00010\u0015*\b\u0012\u0004\u0012\u0002H\u001c0\r2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\f\u0010\u001d\u001a\u00020\u0011*\u00020\tH\u0002\u001a\u0018\u0010\u001e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0018\u0010 \u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u0012\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f*\u00020\u0013H\u0002\u001a\u0014\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f*\u0004\u0018\u00010\"H\u0000\u001a\u0018\u0010&\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010'2\u0006\u0010\b\u001a\u00020\tH\u0000\"\u001a\u0010#\u001a\u0004\u0018\u00010\u0013*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006(" }, d2 = { "toJvmDescriptor", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;", "getValueClassUnboxMethods", "", "Ljava/lang/reflect/Method;", "type", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;", "descriptor", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getMfvcUnboxMethods", "checkParametersSize", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/Caller;", "expectedArgsSize", "", "isDefault", "", "makeKotlinParameterTypes", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;", "member", "Ljava/lang/reflect/Member;", "isSpecificClass", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "acceptsBoxedReceiverParameter", "createValueClassAwareCallerIfNeeded", "M", "hasValueClassReceiver", "getInlineClassUnboxMethod", "Ljava/lang/Class;", "getBoxMethod", "toInlineClass", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", "expectedReceiverType", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "coerceToExpectedReceiverType", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nValueClassAwareCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,387:1\n1#2:388\n1557#3:389\n1628#3,3:390\n1557#3:393\n1628#3,3:394\n1628#3,3:397\n1755#3,3:400\n1755#3,3:403\n1368#3:406\n1454#3,2:407\n1557#3:409\n1628#3,3:410\n1456#3,3:413\n*S KotlinDebug\n*F\n+ 1 ValueClassAwareCaller.kt\nkotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt\n*L\n257#1:389\n257#1:390,3\n259#1:393\n259#1:394,3\n303#1:397,3\n323#1:400,3\n324#1:403,3\n252#1:406\n252#1:407,2\n253#1:409\n253#1:410,3\n252#1:413,3\n*E\n" })
public final class ValueClassAwareCallerKt
{
    @NotNull
    public static final String toJvmDescriptor(@NotNull final ClassifierDescriptor $this$toJvmDescriptor) {
        Intrinsics.checkNotNullParameter($this$toJvmDescriptor, "<this>");
        final ClassId classId = DescriptorUtilsKt.getClassId($this$toJvmDescriptor);
        Intrinsics.checkNotNull(classId);
        return ClassMapperLite.mapClass(classId.asString());
    }
    
    private static final List<Method> getValueClassUnboxMethods(final SimpleType type, final CallableMemberDescriptor descriptor) {
        List<Method> list;
        if ((list = getMfvcUnboxMethods(type)) == null) {
            final Class<?> inlineClass = toInlineClass(type);
            if (inlineClass != null) {
                final Method inlineClassUnboxMethod = getInlineClassUnboxMethod(inlineClass, descriptor);
                if (inlineClassUnboxMethod != null) {
                    final Method p0 = inlineClassUnboxMethod;
                    final int n = 0;
                    list = CollectionsKt__CollectionsJVMKt.listOf(p0);
                    return list;
                }
            }
            list = null;
        }
        return list;
    }
    
    @Nullable
    public static final List<Method> getMfvcUnboxMethods(@NotNull final SimpleType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* type */
        //     7: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.getMfvcUnboxMethods$getUnboxMethodNameSuffixes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;
        //    16: dup            
        //    17: ifnull          137
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore          $this$map$iv
        //    25: iconst_0       
        //    26: istore          $i$f$map
        //    28: aload           $this$map$iv
        //    30: astore          6
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: aload           $this$map$iv
        //    38: bipush          10
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    43: invokespecial   java/util/ArrayList.<init>:(I)V
        //    46: checkcast       Ljava/util/Collection;
        //    49: astore          destination$iv$iv
        //    51: iconst_0       
        //    52: istore          $i$f$mapTo
        //    54: aload           $this$mapTo$iv$iv
        //    56: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    61: astore          9
        //    63: aload           9
        //    65: invokeinterface java/util/Iterator.hasNext:()Z
        //    70: ifeq            128
        //    73: aload           9
        //    75: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    80: astore          item$iv$iv
        //    82: aload           destination$iv$iv
        //    84: aload           item$iv$iv
        //    86: checkcast       Ljava/lang/String;
        //    89: astore          11
        //    91: astore          13
        //    93: iconst_0       
        //    94: istore          $i$a$-map-ValueClassAwareCallerKt$getMfvcUnboxMethods$unboxMethodsNames$1
        //    96: new             Ljava/lang/StringBuilder;
        //    99: dup            
        //   100: invokespecial   java/lang/StringBuilder.<init>:()V
        //   103: ldc             "unbox-impl-"
        //   105: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   108: aload           it
        //   110: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   113: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   116: aload           13
        //   118: swap           
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            63
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: goto            140
        //   137: pop            
        //   138: aconst_null    
        //   139: areturn        
        //   140: astore_1        /* unboxMethodsNames */
        //   141: aload_0         /* type */
        //   142: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   145: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   150: dup            
        //   151: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   153: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   156: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/UtilKt.toJavaClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/lang/Class;
        //   162: dup            
        //   163: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   166: astore_2        /* javaClass */
        //   167: aload_1         /* unboxMethodsNames */
        //   168: checkcast       Ljava/lang/Iterable;
        //   171: astore_3        /* $this$map$iv */
        //   172: iconst_0       
        //   173: istore          $i$f$map
        //   175: aload_3         /* $this$map$iv */
        //   176: astore          5
        //   178: new             Ljava/util/ArrayList;
        //   181: dup            
        //   182: aload_3         /* $this$map$iv */
        //   183: bipush          10
        //   185: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   188: invokespecial   java/util/ArrayList.<init>:(I)V
        //   191: checkcast       Ljava/util/Collection;
        //   194: astore          destination$iv$iv
        //   196: iconst_0       
        //   197: istore          $i$f$mapTo
        //   199: aload           $this$mapTo$iv$iv
        //   201: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   206: astore          8
        //   208: aload           8
        //   210: invokeinterface java/util/Iterator.hasNext:()Z
        //   215: ifeq            263
        //   218: aload           8
        //   220: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   225: astore          item$iv$iv
        //   227: aload           destination$iv$iv
        //   229: aload           item$iv$iv
        //   231: checkcast       Ljava/lang/String;
        //   234: astore          10
        //   236: astore          13
        //   238: iconst_0       
        //   239: istore          $i$a$-map-ValueClassAwareCallerKt$getMfvcUnboxMethods$1
        //   241: aload_2         /* javaClass */
        //   242: aload           it
        //   244: iconst_0       
        //   245: anewarray       Ljava/lang/Class;
        //   248: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   251: aload           13
        //   253: swap           
        //   254: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   259: pop            
        //   260: goto            208
        //   263: aload           destination$iv$iv
        //   265: checkcast       Ljava/util/List;
        //   268: nop            
        //   269: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List<Ljava/lang/reflect/Method;>;
        //    StackMapTable: 00 06 FF 00 3F 00 0A 07 00 91 00 00 00 00 00 00 07 00 8B 00 07 00 93 00 00 F9 00 40 FF 00 08 00 00 00 01 07 00 6E FF 00 02 00 01 07 00 91 00 01 07 00 6E FF 00 43 00 09 00 00 07 00 C7 00 00 00 07 00 8B 00 07 00 93 00 00 FF 00 36 00 07 00 00 00 00 00 00 07 00 8B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final void checkParametersSize(final Caller<?> $this$checkParametersSize, final int expectedArgsSize, final CallableMemberDescriptor descriptor, final boolean isDefault) {
        if (CallerKt.getArity($this$checkParametersSize) != expectedArgsSize) {
            throw new KotlinReflectionInternalError("Inconsistent number of parameters in the descriptor and Java reflection object: " + CallerKt.getArity($this$checkParametersSize) + " != " + expectedArgsSize + "\nCalling: " + descriptor + "\nParameter types: " + $this$checkParametersSize.getParameterTypes() + ")\nDefault: " + isDefault);
        }
    }
    
    private static final List<KotlinType> makeKotlinParameterTypes(final CallableMemberDescriptor descriptor, final Member member, final Function1<? super ClassDescriptor, Boolean> isSpecificClass) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/util/ArrayList.<init>:()V
        //     7: astore_3       
        //     8: aload_3        
        //     9: astore          kotlinParameterTypes
        //    11: iconst_0       
        //    12: istore          $i$a$-also-ValueClassAwareCallerKt$makeKotlinParameterTypes$1
        //    14: aload_0         /* descriptor */
        //    15: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getExtensionReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //    20: dup            
        //    21: ifnull          32
        //    24: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    29: goto            34
        //    32: pop            
        //    33: aconst_null    
        //    34: astore          extensionReceiverType
        //    36: aload           extensionReceiverType
        //    38: ifnull          52
        //    41: aload           kotlinParameterTypes
        //    43: aload           extensionReceiverType
        //    45: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //    48: pop            
        //    49: goto            229
        //    52: aload_0         /* descriptor */
        //    53: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //    56: ifeq            117
        //    59: aload_0         /* descriptor */
        //    60: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //    63: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor.getConstructedClass:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    68: dup            
        //    69: ldc_w           "getConstructedClass(...)"
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    75: astore          constructedClass
        //    77: aload           constructedClass
        //    79: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.isInner:()Z
        //    84: ifeq            229
        //    87: aload           kotlinParameterTypes
        //    89: aload           constructedClass
        //    91: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    96: dup            
        //    97: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //    99: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   102: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   105: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   110: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   113: pop            
        //   114: goto            229
        //   117: aload_0         /* descriptor */
        //   118: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   123: dup            
        //   124: ldc_w           "getContainingDeclaration(...)"
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   130: astore          containingDeclaration
        //   132: aload           containingDeclaration
        //   134: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   137: ifeq            229
        //   140: aload_2         /* isSpecificClass */
        //   141: aload           containingDeclaration
        //   143: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   148: checkcast       Ljava/lang/Boolean;
        //   151: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   154: ifeq            229
        //   157: aload_1         /* member */
        //   158: dup            
        //   159: ifnull          177
        //   162: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.acceptsBoxedReceiverParameter:(Ljava/lang/reflect/Member;)Z
        //   165: iconst_1       
        //   166: if_icmpne       173
        //   169: iconst_1       
        //   170: goto            179
        //   173: iconst_0       
        //   174: goto            179
        //   177: pop            
        //   178: iconst_0       
        //   179: ifeq            213
        //   182: aload           kotlinParameterTypes
        //   184: aload           containingDeclaration
        //   186: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   189: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   194: dup            
        //   195: ldc_w           "getDefaultType(...)"
        //   198: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   201: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   204: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.makeNullable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   207: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   210: goto            228
        //   213: aload           kotlinParameterTypes
        //   215: aload           containingDeclaration
        //   217: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   220: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   225: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   228: pop            
        //   229: aload_0         /* descriptor */
        //   230: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   235: dup            
        //   236: ldc_w           "getValueParameters(...)"
        //   239: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   242: checkcast       Ljava/lang/Iterable;
        //   245: astore          $this$mapTo$iv
        //   247: iconst_0       
        //   248: istore          $i$f$mapTo
        //   250: aload           $this$mapTo$iv
        //   252: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   257: astore          9
        //   259: aload           9
        //   261: invokeinterface java/util/Iterator.hasNext:()Z
        //   266: ifeq            314
        //   269: aload           9
        //   271: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   276: astore          item$iv
        //   278: aload           kotlinParameterTypes
        //   280: checkcast       Ljava/util/Collection;
        //   283: aload           item$iv
        //   285: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   288: astore          11
        //   290: astore          12
        //   292: iconst_0       
        //   293: istore          $i$a$-mapTo-ValueClassAwareCallerKt$makeKotlinParameterTypes$1$1
        //   295: aload           p0
        //   297: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   302: aload           12
        //   304: swap           
        //   305: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   310: pop            
        //   311: goto            259
        //   314: aload           kotlinParameterTypes
        //   316: checkcast       Ljava/util/Collection;
        //   319: pop            
        //   320: nop            
        //   321: aload_3        
        //   322: checkcast       Ljava/util/List;
        //   325: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/lang/reflect/Member;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/Boolean;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 0C FF 00 20 00 05 07 01 08 07 01 14 07 01 16 07 00 81 07 00 81 00 01 07 01 0E 41 07 00 5E 11 FB 00 40 FF 00 37 00 08 07 01 08 00 00 07 00 81 07 00 81 00 00 07 01 3E 00 00 43 07 01 14 41 01 21 FF 00 0E 00 05 07 01 08 00 00 07 00 81 07 00 81 00 01 01 00 FF 00 1D 00 0A 00 00 00 07 00 81 07 00 81 00 00 00 00 07 00 93 00 00 FF 00 36 00 05 00 00 00 07 00 81 07 00 81 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean acceptsBoxedReceiverParameter(final Member $this$acceptsBoxedReceiverParameter) {
        final Class<?> declaringClass = $this$acceptsBoxedReceiverParameter.getDeclaringClass();
        if (declaringClass == null) {
            return false;
        }
        final Class clazz = declaringClass;
        return !JvmClassMappingKt.getKotlinClass((Class<Object>)clazz).isValue();
    }
    
    @NotNull
    public static final <M extends Member> Caller<M> createValueClassAwareCallerIfNeeded(@NotNull final Caller<? extends M> $this$createValueClassAwareCallerIfNeeded, @NotNull final CallableMemberDescriptor descriptor, final boolean isDefault) {
        Intrinsics.checkNotNullParameter($this$createValueClassAwareCallerIfNeeded, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        boolean b3 = false;
        Label_0289: {
            if (!InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfValueClass(descriptor)) {
                final List<ReceiverParameterDescriptor> contextReceiverParameters = descriptor.getContextReceiverParameters();
                Intrinsics.checkNotNullExpressionValue(contextReceiverParameters, "getContextReceiverParameters(...)");
                Iterable $this$any$iv = contextReceiverParameters;
                int $i$f$any = 0;
                boolean b = false;
                Label_0132: {
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        b = false;
                    }
                    else {
                        for (final Object element$iv : $this$any$iv) {
                            final ReceiverParameterDescriptor it = (ReceiverParameterDescriptor)element$iv;
                            final int n = 0;
                            final KotlinType type = it.getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            if (InlineClassesUtilsKt.isValueClassType(type)) {
                                b = true;
                                break Label_0132;
                            }
                        }
                        b = false;
                    }
                }
                if (!b) {
                    final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
                    $this$any$iv = valueParameters;
                    $i$f$any = 0;
                    boolean b2 = false;
                    Label_0244: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b2 = false;
                        }
                        else {
                            for (final Object element$iv : $this$any$iv) {
                                final ValueParameterDescriptor it2 = (ValueParameterDescriptor)element$iv;
                                final int n2 = 0;
                                final KotlinType type2 = it2.getType();
                                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                                if (InlineClassesUtilsKt.isValueClassType(type2)) {
                                    b2 = true;
                                    break Label_0244;
                                }
                            }
                            b2 = false;
                        }
                    }
                    if (!b2) {
                        final KotlinType returnType = descriptor.getReturnType();
                        if ((returnType == null || !InlineClassesUtilsKt.isInlineClassType(returnType)) && !hasValueClassReceiver(descriptor)) {
                            b3 = false;
                            break Label_0289;
                        }
                    }
                }
            }
            b3 = true;
        }
        final boolean needsValueClassAwareCaller = b3;
        return (Caller<M>)(needsValueClassAwareCaller ? ((Caller<M>)new ValueClassAwareCaller<M>(descriptor, $this$createValueClassAwareCallerIfNeeded, isDefault)) : $this$createValueClassAwareCallerIfNeeded);
    }
    
    private static final boolean hasValueClassReceiver(final CallableMemberDescriptor $this$hasValueClassReceiver) {
        final KotlinType expectedReceiverType = getExpectedReceiverType($this$hasValueClassReceiver);
        return expectedReceiverType != null && InlineClassesUtilsKt.isValueClassType(expectedReceiverType);
    }
    
    @NotNull
    public static final Method getInlineClassUnboxMethod(@NotNull final Class<?> $this$getInlineClassUnboxMethod, @NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter($this$getInlineClassUnboxMethod, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Method declaredMethod;
        try {
            declaredMethod = $this$getInlineClassUnboxMethod.getDeclaredMethod("unbox-impl", (Class[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + $this$getInlineClassUnboxMethod + " (calling " + descriptor + ')');
        }
        return declaredMethod;
    }
    
    private static final Method getBoxMethod(final Class<?> $this$getBoxMethod, final CallableMemberDescriptor descriptor) {
        Method declaredMethod;
        try {
            declaredMethod = $this$getBoxMethod.getDeclaredMethod("box-impl", getInlineClassUnboxMethod($this$getBoxMethod, descriptor).getReturnType());
        }
        catch (final NoSuchMethodException e) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + $this$getBoxMethod + " (calling " + descriptor + ')');
        }
        return declaredMethod;
    }
    
    private static final Class<?> toInlineClass(final KotlinType $this$toInlineClass) {
        final Class<?> inlineClass = toInlineClass($this$toInlineClass.getConstructor().getDeclarationDescriptor());
        if (inlineClass == null) {
            return null;
        }
        final Class klass = inlineClass;
        if (!TypeUtils.isNullableType($this$toInlineClass)) {
            return klass;
        }
        final KotlinType unsubstitutedUnderlyingType = InlineClassesUtilsKt.unsubstitutedUnderlyingType($this$toInlineClass);
        if (unsubstitutedUnderlyingType == null) {
            return null;
        }
        final KotlinType expandedUnderlyingType = unsubstitutedUnderlyingType;
        if (!TypeUtils.isNullableType(expandedUnderlyingType) && !KotlinBuiltIns.isPrimitiveType(expandedUnderlyingType)) {
            return klass;
        }
        return null;
    }
    
    @Nullable
    public static final Class<?> toInlineClass(@Nullable final DeclarationDescriptor $this$toInlineClass) {
        Class<?> javaClass;
        if ($this$toInlineClass instanceof ClassDescriptor && InlineClassesUtilsKt.isInlineClass($this$toInlineClass)) {
            if ((javaClass = UtilKt.toJavaClass((ClassDescriptor)$this$toInlineClass)) == null) {
                throw new KotlinReflectionInternalError("Class object for the class " + $this$toInlineClass.getName() + " cannot be found (classId=" + DescriptorUtilsKt.getClassId((ClassifierDescriptor)$this$toInlineClass) + ')');
            }
        }
        else {
            javaClass = null;
        }
        return javaClass;
    }
    
    private static final KotlinType getExpectedReceiverType(final CallableMemberDescriptor $this$expectedReceiverType) {
        final ReceiverParameterDescriptor extensionReceiver = $this$expectedReceiverType.getExtensionReceiverParameter();
        final ReceiverParameterDescriptor dispatchReceiver = $this$expectedReceiverType.getDispatchReceiverParameter();
        final ReceiverParameterDescriptor receiverParameterDescriptor = extensionReceiver;
        KotlinType kotlinType;
        if (receiverParameterDescriptor != null) {
            kotlinType = receiverParameterDescriptor.getType();
        }
        else if (dispatchReceiver == null) {
            kotlinType = null;
        }
        else if ($this$expectedReceiverType instanceof ConstructorDescriptor) {
            kotlinType = dispatchReceiver.getType();
        }
        else {
            final DeclarationDescriptor containingDeclaration = $this$expectedReceiverType.getContainingDeclaration();
            final ClassDescriptor classDescriptor = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
            kotlinType = ((classDescriptor != null) ? classDescriptor.getDefaultType() : null);
        }
        return kotlinType;
    }
    
    @Nullable
    public static final Object coerceToExpectedReceiverType(@Nullable final Object $this$coerceToExpectedReceiverType, @NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor instanceof PropertyDescriptor && InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass((VariableDescriptor)descriptor)) {
            return $this$coerceToExpectedReceiverType;
        }
        final KotlinType expectedReceiverType2;
        final KotlinType expectedReceiverType = expectedReceiverType2 = getExpectedReceiverType(descriptor);
        if (expectedReceiverType2 != null) {
            final Class<?> inlineClass = toInlineClass(expectedReceiverType2);
            if (inlineClass != null) {
                final Method inlineClassUnboxMethod = getInlineClassUnboxMethod(inlineClass, descriptor);
                if (inlineClassUnboxMethod != null) {
                    final Method unboxMethod = inlineClassUnboxMethod;
                    return unboxMethod.invoke($this$coerceToExpectedReceiverType, new Object[0]);
                }
            }
        }
        return $this$coerceToExpectedReceiverType;
    }
    
    private static final List<String> getMfvcUnboxMethods$getUnboxMethodNameSuffixes(final SimpleType type) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/InlineClassesUtilsKt.needsMfvcFlattening:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //     7: ifeq            286
        //    10: aload_0         /* type */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    14: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    19: dup            
        //    20: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getMultiFieldValueClassRepresentation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation;
        //    31: dup            
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/MultiFieldValueClassRepresentation.getUnderlyingPropertyNamesToTypes:()Ljava/util/List;
        //    38: checkcast       Ljava/lang/Iterable;
        //    41: astore_1        /* $this$flatMap$iv */
        //    42: iconst_0       
        //    43: istore_2        /* $i$f$flatMap */
        //    44: aload_1         /* $this$flatMap$iv */
        //    45: astore_3       
        //    46: new             Ljava/util/ArrayList;
        //    49: dup            
        //    50: invokespecial   java/util/ArrayList.<init>:()V
        //    53: checkcast       Ljava/util/Collection;
        //    56: astore          destination$iv$iv
        //    58: iconst_0       
        //    59: istore          $i$f$flatMapTo
        //    61: aload_3         /* $this$flatMapTo$iv$iv */
        //    62: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    67: astore          6
        //    69: aload           6
        //    71: invokeinterface java/util/Iterator.hasNext:()Z
        //    76: ifeq            277
        //    79: aload           6
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          element$iv$iv
        //    88: aload           element$iv$iv
        //    90: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    93: astore          8
        //    95: iconst_0       
        //    96: istore          $i$a$-flatMap-ValueClassAwareCallerKt$getMfvcUnboxMethods$getUnboxMethodNameSuffixes$1
        //    98: aload           8
        //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   103: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   106: astore          name
        //   108: aload           8
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   113: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   116: astore          innerType
        //   118: aload           innerType
        //   120: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/calls/ValueClassAwareCallerKt.getMfvcUnboxMethods$getUnboxMethodNameSuffixes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List;
        //   123: dup            
        //   124: ifnull          252
        //   127: checkcast       Ljava/lang/Iterable;
        //   130: astore          $this$map$iv
        //   132: iconst_0       
        //   133: istore          $i$f$map
        //   135: aload           $this$map$iv
        //   137: astore          14
        //   139: new             Ljava/util/ArrayList;
        //   142: dup            
        //   143: aload           $this$map$iv
        //   145: bipush          10
        //   147: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   150: invokespecial   java/util/ArrayList.<init>:(I)V
        //   153: checkcast       Ljava/util/Collection;
        //   156: astore          destination$iv$iv
        //   158: iconst_0       
        //   159: istore          $i$f$mapTo
        //   161: aload           $this$mapTo$iv$iv
        //   163: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   168: astore          17
        //   170: aload           17
        //   172: invokeinterface java/util/Iterator.hasNext:()Z
        //   177: ifeq            243
        //   180: aload           17
        //   182: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   187: astore          item$iv$iv
        //   189: aload           destination$iv$iv
        //   191: aload           item$iv$iv
        //   193: checkcast       Ljava/lang/String;
        //   196: astore          19
        //   198: astore          20
        //   200: iconst_0       
        //   201: istore          $i$a$-map-ValueClassAwareCallerKt$getMfvcUnboxMethods$getUnboxMethodNameSuffixes$1$1
        //   203: new             Ljava/lang/StringBuilder;
        //   206: dup            
        //   207: invokespecial   java/lang/StringBuilder.<init>:()V
        //   210: aload           name
        //   212: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.getIdentifier:()Ljava/lang/String;
        //   215: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   218: bipush          45
        //   220: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   223: aload           it
        //   225: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   228: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   231: aload           20
        //   233: swap           
        //   234: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   239: pop            
        //   240: goto            170
        //   243: aload           destination$iv$iv
        //   245: checkcast       Ljava/util/List;
        //   248: nop            
        //   249: goto            261
        //   252: pop            
        //   253: aload           name
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.getIdentifier:()Ljava/lang/String;
        //   258: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   261: checkcast       Ljava/lang/Iterable;
        //   264: astore          list$iv$iv
        //   266: aload           destination$iv$iv
        //   268: aload           list$iv$iv
        //   270: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   273: pop            
        //   274: goto            69
        //   277: aload           destination$iv$iv
        //   279: checkcast       Ljava/util/List;
        //   282: nop            
        //   283: goto            287
        //   286: aconst_null    
        //   287: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 08 FF 00 45 00 07 00 00 00 00 07 00 8B 00 07 00 93 00 00 FF 00 64 00 12 00 00 00 00 07 00 8B 00 07 00 93 00 00 00 07 02 05 00 00 00 00 07 00 8B 00 07 00 93 00 00 FF 00 48 00 10 00 00 00 00 07 00 8B 00 07 00 93 00 00 00 00 00 00 00 00 07 00 8B 00 00 FF 00 08 00 0B 00 00 00 00 07 00 8B 00 07 00 93 00 00 00 07 02 05 00 01 07 00 6E FF 00 08 00 07 00 00 00 00 07 00 8B 00 07 00 93 00 01 07 00 6E F9 00 0F FF 00 08 00 00 00 00 40 07 00 6E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
