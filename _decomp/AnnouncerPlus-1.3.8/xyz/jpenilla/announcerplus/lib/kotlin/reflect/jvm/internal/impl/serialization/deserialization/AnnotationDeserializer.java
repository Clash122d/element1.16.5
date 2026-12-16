// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.IntIterator;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAnnotationDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n121#1:147\n121#1:148\n121#1:149\n121#1:150\n1202#2,2:128\n1230#2,4:130\n1611#2,9:134\n1863#2:143\n1864#2:145\n1620#2:146\n1557#2:151\n1628#2,3:152\n1734#2,3:155\n1#3:144\n*S KotlinDebug\n*F\n+ 1 AnnotationDeserializer.kt\norg/jetbrains/kotlin/serialization/deserialization/AnnotationDeserializer\n*L\n74#1:147\n76#1:148\n77#1:149\n78#1:150\n47#1:128,2\n47#1:130,4\n48#1:134,9\n48#1:143\n48#1:145\n48#1:146\n87#1:151\n87#1:152,3\n112#1:155,3\n48#1:144\n*E\n" })
public final class AnnotationDeserializer
{
    @NotNull
    private final ModuleDescriptor module;
    @NotNull
    private final NotFoundClasses notFoundClasses;
    
    public AnnotationDeserializer(@NotNull final ModuleDescriptor module, @NotNull final NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.module = module;
        this.notFoundClasses = notFoundClasses;
    }
    
    private final KotlinBuiltIns getBuiltIns() {
        return this.module.getBuiltIns();
    }
    
    @NotNull
    public final AnnotationDescriptor deserializeAnnotation(@NotNull final ProtoBuf.Annotation proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc             "nameResolver"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_2         /* nameResolver */
        //    14: aload_1         /* proto */
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.getId:()I
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //    21: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.resolveClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    24: astore_3        /* annotationClass */
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //    28: astore          arguments
        //    30: aload_1         /* proto */
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.getArgumentCount:()I
        //    34: ifeq            357
        //    37: aload_3         /* annotationClass */
        //    38: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    41: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    44: ifne            357
        //    47: aload_3         /* annotationClass */
        //    48: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.isAnnotationClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //    54: ifeq            357
        //    57: aload_3         /* annotationClass */
        //    58: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getConstructors:()Ljava/util/Collection;
        //    63: dup            
        //    64: ldc             "getConstructors(...)"
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.singleOrNull:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //    78: astore          constructor
        //    80: aload           constructor
        //    82: ifnull          357
        //    85: aload           constructor
        //    87: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getValueParameters:()Ljava/util/List;
        //    92: dup            
        //    93: ldc             "getValueParameters(...)"
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    98: checkcast       Ljava/lang/Iterable;
        //   101: astore          $this$associateBy$iv
        //   103: iconst_0       
        //   104: istore          $i$f$associateBy
        //   106: aload           $this$associateBy$iv
        //   108: bipush          10
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //   116: bipush          16
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   121: istore          capacity$iv
        //   123: aload           $this$associateBy$iv
        //   125: astore          10
        //   127: new             Ljava/util/LinkedHashMap;
        //   130: dup            
        //   131: iload           capacity$iv
        //   133: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   136: checkcast       Ljava/util/Map;
        //   139: astore          destination$iv$iv
        //   141: iconst_0       
        //   142: istore          $i$f$associateByTo
        //   144: aload           $this$associateByTo$iv$iv
        //   146: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   151: astore          13
        //   153: aload           13
        //   155: invokeinterface java/util/Iterator.hasNext:()Z
        //   160: ifeq            207
        //   163: aload           13
        //   165: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   170: astore          element$iv$iv
        //   172: aload           destination$iv$iv
        //   174: aload           element$iv$iv
        //   176: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   179: astore          15
        //   181: astore          22
        //   183: iconst_0       
        //   184: istore          $i$a$-associateBy-AnnotationDeserializer$deserializeAnnotation$parameterByName$1
        //   186: aload           it
        //   188: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   193: aload           22
        //   195: swap           
        //   196: aload           element$iv$iv
        //   198: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   203: pop            
        //   204: goto            153
        //   207: aload           destination$iv$iv
        //   209: nop            
        //   210: astore          parameterByName
        //   212: aload_1         /* proto */
        //   213: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation.getArgumentList:()Ljava/util/List;
        //   216: dup            
        //   217: ldc             "getArgumentList(...)"
        //   219: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: checkcast       Ljava/lang/Iterable;
        //   225: astore          $this$mapNotNull$iv
        //   227: iconst_0       
        //   228: istore          $i$f$mapNotNull
        //   230: aload           $this$mapNotNull$iv
        //   232: astore          9
        //   234: new             Ljava/util/ArrayList;
        //   237: dup            
        //   238: invokespecial   java/util/ArrayList.<init>:()V
        //   241: checkcast       Ljava/util/Collection;
        //   244: astore          destination$iv$iv
        //   246: iconst_0       
        //   247: istore          $i$f$mapNotNullTo
        //   249: aload           $this$mapNotNullTo$iv$iv
        //   251: astore          $this$forEach$iv$iv$iv
        //   253: iconst_0       
        //   254: istore          $i$f$forEach
        //   256: aload           $this$forEach$iv$iv$iv
        //   258: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   263: astore          14
        //   265: aload           14
        //   267: invokeinterface java/util/Iterator.hasNext:()Z
        //   272: ifeq            342
        //   275: aload           14
        //   277: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   282: astore          element$iv$iv$iv
        //   284: aload           element$iv$iv$iv
        //   286: astore          element$iv$iv
        //   288: iconst_0       
        //   289: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   291: aload           element$iv$iv
        //   293: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument;
        //   296: astore          it
        //   298: iconst_0       
        //   299: istore          $i$a$-mapNotNull-AnnotationDeserializer$deserializeAnnotation$1
        //   301: aload_0         /* this */
        //   302: aload           it
        //   304: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   307: aload           it
        //   309: aload           parameterByName
        //   311: aload_2         /* nameResolver */
        //   312: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.resolveArgument:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument;Ljava/util/Map;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   315: dup            
        //   316: ifnull          337
        //   319: astore          it$iv$iv
        //   321: iconst_0       
        //   322: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   324: aload           destination$iv$iv
        //   326: aload           it$iv$iv
        //   328: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   333: pop            
        //   334: goto            338
        //   337: pop            
        //   338: nop            
        //   339: goto            265
        //   342: nop            
        //   343: aload           destination$iv$iv
        //   345: checkcast       Ljava/util/List;
        //   348: nop            
        //   349: checkcast       Ljava/lang/Iterable;
        //   352: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   355: astore          arguments
        //   357: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl;
        //   360: dup            
        //   361: aload_3         /* annotationClass */
        //   362: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   367: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   370: aload           arguments
        //   372: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement.NO_SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   375: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/Map;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   378: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   381: areturn        
        //    StackMapTable: 00 07 FF 00 99 00 0E 07 00 02 07 00 0A 07 00 A1 07 00 6D 00 00 00 00 00 00 00 07 00 9B 00 07 00 A3 00 00 F9 00 35 FF 00 39 00 0F 07 00 02 00 07 00 A1 07 00 6D 00 00 07 00 9B 00 00 00 07 00 BF 00 00 00 07 00 A3 00 00 F7 00 47 07 00 CD 00 FF 00 03 00 0B 00 00 00 07 00 6D 00 00 00 00 00 00 07 00 BF 00 00 FF 00 0E 00 05 00 00 00 07 00 6D 07 00 9B 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Pair<Name, ConstantValue<?>> resolveArgument(final ProtoBuf.Annotation.Argument proto, final Map<Name, ? extends ValueParameterDescriptor> parameterByName, final NameResolver nameResolver) {
        final ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)parameterByName.get(NameResolverUtilKt.getName(nameResolver, proto.getNameId()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        final ValueParameterDescriptor parameter = valueParameterDescriptor;
        final Name name = NameResolverUtilKt.getName(nameResolver, proto.getNameId());
        final KotlinType type = parameter.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final ProtoBuf.Annotation.Argument.Value value = proto.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return new Pair<Name, ConstantValue<?>>(name, this.resolveValueAndCheckExpectedType(type, value, nameResolver));
    }
    
    private final ConstantValue<?> resolveValueAndCheckExpectedType(final KotlinType expectedType, final ProtoBuf.Annotation.Argument.Value value, final NameResolver nameResolver) {
        final ConstantValue it;
        final ConstantValue constantValue = it = this.resolveValue(expectedType, value, nameResolver);
        final int n = 0;
        ConstantValue constantValue2 = this.doesValueConformToExpectedType(it, expectedType, value) ? constantValue : null;
        if (constantValue2 == null) {
            constantValue2 = ErrorValue.Companion.create("Unexpected argument value: actual type " + value.getType() + " != expected type " + expectedType);
        }
        return constantValue2;
    }
    
    @NotNull
    public final ConstantValue<?> resolveValue(@NotNull final KotlinType expectedType, @NotNull final ProtoBuf.Annotation.Argument.Value value, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "expectedType"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* value */
        //     8: ldc_w           "value"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* nameResolver */
        //    15: ldc             "nameResolver"
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags.IS_UNSIGNED:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField;
        //    23: aload_2         /* value */
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getFlags:()I
        //    27: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField.get:(I)Ljava/lang/Boolean;
        //    30: dup            
        //    31: ldc_w           "get(...)"
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    37: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    40: istore          isUnsigned
        //    42: aload_2         /* value */
        //    43: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type;
        //    46: dup            
        //    47: ifnonnull       55
        //    50: pop            
        //    51: iconst_m1      
        //    52: goto            63
        //    55: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer$WhenMappings.$EnumSwitchMapping$0:[I
        //    58: swap           
        //    59: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type.ordinal:()I
        //    62: iaload         
        //    63: tableswitch {
        //                2: 128
        //                3: 189
        //                4: 208
        //                5: 269
        //                6: 329
        //                7: 388
        //                8: 405
        //                9: 422
        //               10: 449
        //               11: 472
        //               12: 497
        //               13: 526
        //               14: 555
        //          default: 707
        //        }
        //   128: aload_0         /* this */
        //   129: astore          5
        //   131: aload_2         /* value */
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   135: l2i            
        //   136: i2b            
        //   137: istore          $this$letIf$iv
        //   139: iconst_0       
        //   140: istore          $i$f$letIf
        //   142: iload           isUnsigned
        //   144: ifeq            166
        //   147: iload           $this$letIf$iv
        //   149: istore          p0
        //   151: iconst_0       
        //   152: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$1
        //   154: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/UByteValue;
        //   157: dup            
        //   158: iload           p0
        //   160: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/UByteValue.<init>:(B)V
        //   163: goto            183
        //   166: iload           $this$letIf$iv
        //   168: istore          p0
        //   170: iconst_0       
        //   171: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$2
        //   173: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ByteValue;
        //   176: dup            
        //   177: iload           p0
        //   179: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ByteValue.<init>:(B)V
        //   182: nop            
        //   183: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   186: goto            756
        //   189: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/CharValue;
        //   192: dup            
        //   193: aload_2         /* value */
        //   194: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   197: l2i            
        //   198: i2c            
        //   199: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/CharValue.<init>:(C)V
        //   202: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   205: goto            756
        //   208: aload_0         /* this */
        //   209: astore          5
        //   211: aload_2         /* value */
        //   212: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   215: l2i            
        //   216: i2s            
        //   217: istore          $this$letIf$iv
        //   219: iconst_0       
        //   220: istore          $i$f$letIf
        //   222: iload           isUnsigned
        //   224: ifeq            246
        //   227: iload           $this$letIf$iv
        //   229: istore          p0
        //   231: iconst_0       
        //   232: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$3
        //   234: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/UShortValue;
        //   237: dup            
        //   238: iload           p0
        //   240: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/UShortValue.<init>:(S)V
        //   243: goto            263
        //   246: iload           $this$letIf$iv
        //   248: istore          p0
        //   250: iconst_0       
        //   251: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$4
        //   253: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ShortValue;
        //   256: dup            
        //   257: iload           p0
        //   259: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ShortValue.<init>:(S)V
        //   262: nop            
        //   263: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   266: goto            756
        //   269: aload_0         /* this */
        //   270: astore          5
        //   272: aload_2         /* value */
        //   273: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   276: l2i            
        //   277: istore          $this$letIf$iv
        //   279: iconst_0       
        //   280: istore          $i$f$letIf
        //   282: iload           isUnsigned
        //   284: ifeq            306
        //   287: iload           $this$letIf$iv
        //   289: istore          p0
        //   291: iconst_0       
        //   292: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$5
        //   294: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/UIntValue;
        //   297: dup            
        //   298: iload           p0
        //   300: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/UIntValue.<init>:(I)V
        //   303: goto            323
        //   306: iload           $this$letIf$iv
        //   308: istore          p0
        //   310: iconst_0       
        //   311: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$6
        //   313: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntValue;
        //   316: dup            
        //   317: iload           p0
        //   319: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/IntValue.<init>:(I)V
        //   322: nop            
        //   323: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   326: goto            756
        //   329: aload_0         /* this */
        //   330: astore          5
        //   332: aload_2         /* value */
        //   333: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   336: lstore          $this$letIf$iv
        //   338: iconst_0       
        //   339: istore          $i$f$letIf
        //   341: iload           isUnsigned
        //   343: ifeq            365
        //   346: lload           $this$letIf$iv
        //   348: lstore          p0
        //   350: iconst_0       
        //   351: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$7
        //   353: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ULongValue;
        //   356: dup            
        //   357: lload           p0
        //   359: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ULongValue.<init>:(J)V
        //   362: goto            382
        //   365: lload           $this$letIf$iv
        //   367: lstore          p0
        //   369: iconst_0       
        //   370: istore          $i$a$-letIf-AnnotationDeserializer$resolveValue$8
        //   372: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/LongValue;
        //   375: dup            
        //   376: lload           p0
        //   378: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/LongValue.<init>:(J)V
        //   381: nop            
        //   382: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   385: goto            756
        //   388: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/FloatValue;
        //   391: dup            
        //   392: aload_2         /* value */
        //   393: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getFloatValue:()F
        //   396: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/FloatValue.<init>:(F)V
        //   399: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   402: goto            756
        //   405: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/DoubleValue;
        //   408: dup            
        //   409: aload_2         /* value */
        //   410: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getDoubleValue:()D
        //   413: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/DoubleValue.<init>:(D)V
        //   416: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   419: goto            756
        //   422: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/BooleanValue;
        //   425: dup            
        //   426: aload_2         /* value */
        //   427: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getIntValue:()J
        //   430: lconst_0       
        //   431: lcmp           
        //   432: ifeq            439
        //   435: iconst_1       
        //   436: goto            440
        //   439: iconst_0       
        //   440: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/BooleanValue.<init>:(Z)V
        //   443: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   446: goto            756
        //   449: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue;
        //   452: dup            
        //   453: aload_3         /* nameResolver */
        //   454: aload_2         /* value */
        //   455: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getStringValue:()I
        //   458: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //   463: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue.<init>:(Ljava/lang/String;)V
        //   466: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   469: goto            756
        //   472: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue;
        //   475: dup            
        //   476: aload_3         /* nameResolver */
        //   477: aload_2         /* value */
        //   478: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getClassId:()I
        //   481: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   484: aload_2         /* value */
        //   485: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getArrayDimensionCount:()I
        //   488: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;I)V
        //   491: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   494: goto            756
        //   497: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   500: dup            
        //   501: aload_3         /* nameResolver */
        //   502: aload_2         /* value */
        //   503: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getClassId:()I
        //   506: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   509: aload_3         /* nameResolver */
        //   510: aload_2         /* value */
        //   511: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getEnumValueId:()I
        //   514: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   517: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
        //   520: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   523: goto            756
        //   526: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue;
        //   529: dup            
        //   530: aload_0         /* this */
        //   531: aload_2         /* value */
        //   532: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   535: dup            
        //   536: ldc_w           "getAnnotation(...)"
        //   539: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   542: aload_3         /* nameResolver */
        //   543: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.deserializeAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   546: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/AnnotationValue.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)V
        //   549: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   552: goto            756
        //   555: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory;
        //   558: aload_2         /* value */
        //   559: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getArrayElementList:()Ljava/util/List;
        //   562: dup            
        //   563: ldc_w           "getArrayElementList(...)"
        //   566: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   569: checkcast       Ljava/lang/Iterable;
        //   572: astore          5
        //   574: astore          15
        //   576: iconst_0       
        //   577: istore          $i$f$map
        //   579: aload           $this$map$iv
        //   581: astore          8
        //   583: new             Ljava/util/ArrayList;
        //   586: dup            
        //   587: aload           $this$map$iv
        //   589: bipush          10
        //   591: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   594: invokespecial   java/util/ArrayList.<init>:(I)V
        //   597: checkcast       Ljava/util/Collection;
        //   600: astore          destination$iv$iv
        //   602: iconst_0       
        //   603: istore          $i$f$mapTo
        //   605: aload           $this$mapTo$iv$iv
        //   607: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   612: astore          11
        //   614: aload           11
        //   616: invokeinterface java/util/Iterator.hasNext:()Z
        //   621: ifeq            688
        //   624: aload           11
        //   626: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   631: astore          item$iv$iv
        //   633: aload           destination$iv$iv
        //   635: aload           item$iv$iv
        //   637: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;
        //   640: astore          13
        //   642: astore          16
        //   644: iconst_0       
        //   645: istore          $i$a$-map-AnnotationDeserializer$resolveValue$9
        //   647: aload_0         /* this */
        //   648: aload_0         /* this */
        //   649: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   652: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getAnyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   655: dup            
        //   656: ldc_w           "getAnyType(...)"
        //   659: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   662: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   665: aload           it
        //   667: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   670: aload           it
        //   672: aload_3         /* nameResolver */
        //   673: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationDeserializer.resolveValue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   676: aload           16
        //   678: swap           
        //   679: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   684: pop            
        //   685: goto            614
        //   688: aload           destination$iv$iv
        //   690: checkcast       Ljava/util/List;
        //   693: nop            
        //   694: aload           15
        //   696: swap           
        //   697: aload_1         /* expectedType */
        //   698: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.createArrayValue:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   701: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   704: goto            756
        //   707: new             Ljava/lang/IllegalStateException;
        //   710: dup            
        //   711: new             Ljava/lang/StringBuilder;
        //   714: dup            
        //   715: invokespecial   java/lang/StringBuilder.<init>:()V
        //   718: ldc_w           "Unsupported annotation argument type: "
        //   721: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   724: aload_2         /* value */
        //   725: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value$Type;
        //   728: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   731: ldc_w           " (expected "
        //   734: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   737: aload_1         /* expectedType */
        //   738: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   741: bipush          41
        //   743: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   746: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   749: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   752: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   755: athrow         
        //   756: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation$Argument$Value;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;
        //    StackMapTable: 00 1D FF 00 37 00 05 07 00 02 07 00 DB 07 00 12 07 00 A1 01 00 01 07 00 15 47 01 FF 00 40 00 05 07 00 02 00 07 00 12 00 01 00 00 FF 00 25 00 07 00 00 00 00 00 00 01 00 00 FF 00 10 00 00 00 01 07 01 32 FE 00 05 00 00 07 00 12 FF 00 12 00 05 07 00 02 00 07 00 12 00 01 00 00 FF 00 25 00 07 00 00 00 00 00 00 01 00 00 FF 00 10 00 00 00 01 07 01 32 FF 00 05 00 05 07 00 02 00 07 00 12 00 01 00 00 FF 00 24 00 07 00 00 00 00 00 00 01 00 00 FF 00 10 00 00 00 01 07 01 32 FF 00 05 00 05 07 00 02 00 07 00 12 00 01 00 00 FF 00 23 00 07 00 00 00 00 00 00 04 00 00 FF 00 10 00 00 00 01 07 01 32 FE 00 05 00 00 07 00 12 10 10 FF 00 10 00 00 00 02 08 01 A6 08 01 A6 FF 00 00 00 00 00 03 08 01 A6 08 01 A6 01 FF 00 08 00 04 00 00 07 00 12 07 00 A1 00 00 16 18 FF 00 1C 00 04 07 00 02 00 07 00 12 07 00 A1 00 00 FF 00 1C 00 04 07 00 02 07 00 DB 07 00 12 07 00 A1 00 00 FF 00 3A 00 10 07 00 02 07 00 DB 00 07 00 A1 00 00 00 00 00 07 00 BF 00 07 00 A3 00 00 00 07 01 D8 00 00 FF 00 49 00 10 00 07 00 DB 00 00 00 00 00 00 00 07 00 BF 00 00 00 00 00 07 01 D8 00 00 FF 00 12 00 03 00 07 00 DB 07 00 12 00 00 FF 00 30 00 00 00 01 07 01 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean doesValueConformToExpectedType(final ConstantValue<?> result, final KotlinType expectedType, final ProtoBuf.Annotation.Argument.Value value) {
        final ProtoBuf.Annotation.Argument.Value.Type type = value.getType();
        boolean equal = false;
        Label_0344: {
            switch ((type == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 10: {
                    final ClassifierDescriptor declarationDescriptor = expectedType.getConstructor().getDeclarationDescriptor();
                    final ClassDescriptor expectedClass = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
                    equal = (expectedClass == null || KotlinBuiltIns.isKClass(expectedClass));
                    break;
                }
                case 13: {
                    if (!(result instanceof ArrayValue) || ((ConstantValue<List>)result).getValue().size() != value.getArrayElementList().size()) {
                        final int n = 0;
                        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + result).toString());
                    }
                    final KotlinType arrayElementType = this.getBuiltIns().getArrayElementType(expectedType);
                    Intrinsics.checkNotNullExpressionValue(arrayElementType, "getArrayElementType(...)");
                    final KotlinType expectedElementType = arrayElementType;
                    final Iterable $this$all$iv = CollectionsKt__CollectionsKt.getIndices(((ConstantValue<Collection<?>>)result).getValue());
                    final int $i$f$all = 0;
                    if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                        equal = true;
                        break;
                    }
                    final Iterator iterator = $this$all$iv.iterator();
                    while (iterator.hasNext()) {
                        final int i;
                        final int element$iv = i = ((IntIterator)iterator).nextInt();
                        final int n2 = 0;
                        final ConstantValue result2 = ((ConstantValue<List<ConstantValue>>)result).getValue().get(i);
                        final KotlinType expectedType2 = expectedElementType;
                        final ProtoBuf.Annotation.Argument.Value arrayElement = value.getArrayElement(i);
                        Intrinsics.checkNotNullExpressionValue(arrayElement, "getArrayElement(...)");
                        if (!this.doesValueConformToExpectedType(result2, expectedType2, arrayElement)) {
                            equal = false;
                            break Label_0344;
                        }
                    }
                    equal = true;
                    break;
                }
                default: {
                    equal = Intrinsics.areEqual(result.getType(this.module), expectedType);
                    break;
                }
            }
        }
        return equal;
    }
    
    private final ClassDescriptor resolveClass(final ClassId classId) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, classId, this.notFoundClasses);
    }
}
