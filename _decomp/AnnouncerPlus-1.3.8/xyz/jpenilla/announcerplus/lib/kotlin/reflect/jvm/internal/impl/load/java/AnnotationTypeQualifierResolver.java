// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

@SourceDebugExtension({ "SMAP\nAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AnnotationTypeQualifierResolver\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n77#2:55\n97#2,5:56\n1368#3:61\n1454#3,5:62\n*S KotlinDebug\n*F\n+ 1 AnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AnnotationTypeQualifierResolver\n*L\n40#1:55\n40#1:56,5\n49#1:61\n49#1:62,5\n*E\n" })
public final class AnnotationTypeQualifierResolver extends AbstractAnnotationTypeQualifierResolver<AnnotationDescriptor>
{
    public AnnotationTypeQualifierResolver(@NotNull final JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        super(javaTypeEnhancementState);
    }
    
    @NotNull
    @Override
    protected Iterable<AnnotationDescriptor> getMetaAnnotations(@NotNull final AnnotationDescriptor $this$metaAnnotations) {
        Intrinsics.checkNotNullParameter($this$metaAnnotations, "<this>");
        final ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass($this$metaAnnotations);
        if (annotationClass != null) {
            final Annotations annotations = annotationClass.getAnnotations();
            if (annotations != null) {
                return annotations;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    protected Object getKey(@NotNull final AnnotationDescriptor $this$key) {
        Intrinsics.checkNotNullParameter($this$key, "<this>");
        final ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass($this$key);
        Intrinsics.checkNotNull(annotationClass);
        return annotationClass;
    }
    
    @Nullable
    @Override
    protected FqName getFqName(@NotNull final AnnotationDescriptor $this$fqName) {
        Intrinsics.checkNotNullParameter($this$fqName, "<this>");
        return $this$fqName.getFqName();
    }
    
    @NotNull
    @Override
    protected Iterable<String> enumArguments(@NotNull final AnnotationDescriptor $this$enumArguments, final boolean onlyValue) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* $this$enumArguments */
        //     7: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getAllValueArguments:()Ljava/util/Map;
        //    12: astore_3        /* $this$flatMap$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$flatMap
        //    16: aload_3         /* $this$flatMap$iv */
        //    17: astore          5
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: invokespecial   java/util/ArrayList.<init>:()V
        //    26: checkcast       Ljava/util/Collection;
        //    29: astore          destination$iv$iv
        //    31: iconst_0       
        //    32: istore          $i$f$flatMapTo
        //    34: aload           $this$flatMapTo$iv$iv
        //    36: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    41: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    46: astore          8
        //    48: aload           8
        //    50: invokeinterface java/util/Iterator.hasNext:()Z
        //    55: ifeq            144
        //    58: aload           8
        //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    65: checkcast       Ljava/util/Map$Entry;
        //    68: astore          element$iv$iv
        //    70: aload           element$iv$iv
        //    72: astore          10
        //    74: iconst_0       
        //    75: istore          $i$a$-flatMap-AnnotationTypeQualifierResolver$enumArguments$1
        //    77: aload           10
        //    79: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    84: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    87: astore          parameter
        //    89: aload           10
        //    91: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    96: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //    99: astore          argument
        //   101: iload_2         /* onlyValue */
        //   102: ifeq            116
        //   105: aload           parameter
        //   107: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   113: ifeq            125
        //   116: aload_0         /* this */
        //   117: aload           argument
        //   119: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.toEnumNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/util/List;
        //   122: goto            128
        //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: astore          list$iv$iv
        //   133: aload           destination$iv$iv
        //   135: aload           list$iv$iv
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   140: pop            
        //   141: goto            48
        //   144: aload           destination$iv$iv
        //   146: checkcast       Ljava/util/List;
        //   149: nop            
        //   150: checkcast       Ljava/lang/Iterable;
        //   153: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;Z)Ljava/lang/Iterable<Ljava/lang/String;>;
        //    StackMapTable: 00 05 FF 00 30 00 09 07 00 02 00 01 00 00 00 07 00 59 00 07 00 65 00 00 FF 00 43 00 0E 07 00 02 00 01 00 00 00 07 00 59 00 07 00 65 00 00 00 00 07 00 76 00 00 FF 00 08 00 09 07 00 02 00 01 00 00 00 07 00 59 00 07 00 65 00 00 42 07 00 86 FF 00 0F 00 07 00 00 00 00 00 00 07 00 59 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final List<String> toEnumNames(final ConstantValue<?> $this$toEnumNames) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: aload_2        
        //     3: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //     6: ifeq            110
        //     9: aload_1         /* $this$toEnumNames */
        //    10: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.getValue:()Ljava/lang/Object;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$flatMap$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$flatMap
        //    23: aload_3         /* $this$flatMap$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$flatMapTo
        //    41: aload           $this$flatMapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            101
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-flatMap-AnnotationTypeQualifierResolver$toEnumNames$1
        //    79: aload_0         /* this */
        //    80: aload           it
        //    82: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationTypeQualifierResolver.toEnumNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;)Ljava/util/List;
        //    85: checkcast       Ljava/lang/Iterable;
        //    88: astore          list$iv$iv
        //    90: aload           destination$iv$iv
        //    92: aload           list$iv$iv
        //    94: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    97: pop            
        //    98: goto            50
        //   101: aload           destination$iv$iv
        //   103: checkcast       Ljava/util/List;
        //   106: nop            
        //   107: goto            136
        //   110: aload_2        
        //   111: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   114: ifeq            133
        //   117: aload_1         /* $this$toEnumNames */
        //   118: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   121: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.getEnumEntryName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   124: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.getIdentifier:()Ljava/lang/String;
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   130: goto            136
        //   133: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   136: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 05 FF 00 32 00 09 07 00 02 00 00 00 00 00 07 00 59 00 07 00 65 00 00 FF 00 32 00 07 00 00 00 00 00 00 07 00 59 00 00 FF 00 08 00 03 00 07 00 76 07 00 76 00 00 F8 00 16 42 07 00 86
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
