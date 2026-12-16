// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.RawType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1557#2:291\n1628#2,3:292\n1557#2:295\n1628#2,3:296\n1557#2:300\n1628#2,3:301\n1755#2,3:304\n1755#2,3:307\n1567#2:310\n1598#2,4:311\n1557#2:315\n1628#2,3:316\n1557#2:319\n1628#2,3:320\n1#3:299\n*S KotlinDebug\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n*L\n55#1:291\n55#1:292,3\n66#1:295\n66#1:296,3\n117#1:300\n117#1:301,3\n138#1:304,3\n144#1:307,3\n150#1:310\n150#1:311,4\n164#1:315\n164#1:316,3\n214#1:319\n214#1:320,3\n*E\n" })
public final class SignatureEnhancement
{
    @NotNull
    private final JavaTypeEnhancement typeEnhancement;
    
    public SignatureEnhancement(@NotNull final JavaTypeEnhancement typeEnhancement) {
        Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
        this.typeEnhancement = typeEnhancement;
    }
    
    @NotNull
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(@NotNull final LazyJavaResolverContext c, @NotNull final Collection<? extends D> platformSignatures) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "c"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* platformSignatures */
        //     7: ldc             "platformSignatures"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* platformSignatures */
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_3        /* $this$map$iv */
        //    17: iconst_0       
        //    18: istore          $i$f$map
        //    20: aload_3         /* $this$map$iv */
        //    21: astore          5
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_3         /* $this$map$iv */
        //    28: bipush          10
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload           $this$mapTo$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          8
        //    53: aload           8
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            105
        //    63: aload           8
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    79: astore          10
        //    81: astore          12
        //    83: iconst_0       
        //    84: istore          $i$a$-map-SignatureEnhancement$enhanceSignatures$1
        //    86: aload_0         /* this */
        //    87: aload           it
        //    89: aload_1         /* c */
        //    90: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    93: aload           12
        //    95: swap           
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            53
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: nop            
        //   111: checkcast       Ljava/util/Collection;
        //   114: areturn        
        //    Signature:
        //  <D::Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Ljava/util/Collection<+TD;>;)Ljava/util/Collection<TD;>;
        //    StackMapTable: 00 02 FF 00 35 00 09 07 00 02 07 00 46 00 00 00 00 07 00 40 00 07 00 48 00 00 FF 00 33 00 07 00 00 00 00 00 00 07 00 40 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <D extends CallableMemberDescriptor> Annotations getDefaultAnnotations(final D $this$getDefaultAnnotations, final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorUtilKt.getTopLevelContainingClassifier:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //     7: dup            
        //     8: ifnonnull       22
        //    11: pop            
        //    12: aload_1         /* $this$getDefaultAnnotations */
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //    16: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    21: areturn        
        //    22: astore_3        /* topLevelClassifier */
        //    23: aload_3         /* topLevelClassifier */
        //    24: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    27: ifeq            37
        //    30: aload_3         /* topLevelClassifier */
        //    31: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    34: goto            38
        //    37: aconst_null    
        //    38: dup            
        //    39: ifnull          48
        //    42: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getModuleAnnotations:()Ljava/util/List;
        //    45: goto            50
        //    48: pop            
        //    49: aconst_null    
        //    50: astore          moduleAnnotations
        //    52: aload           moduleAnnotations
        //    54: checkcast       Ljava/util/Collection;
        //    57: astore          5
        //    59: aload           5
        //    61: ifnull          74
        //    64: aload           5
        //    66: invokeinterface java/util/Collection.isEmpty:()Z
        //    71: ifeq            78
        //    74: iconst_1       
        //    75: goto            79
        //    78: iconst_0       
        //    79: ifeq            92
        //    82: aload_1         /* $this$getDefaultAnnotations */
        //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //    86: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    91: areturn        
        //    92: aload           moduleAnnotations
        //    94: checkcast       Ljava/lang/Iterable;
        //    97: astore          $this$map$iv
        //    99: iconst_0       
        //   100: istore          $i$f$map
        //   102: aload           $this$map$iv
        //   104: astore          8
        //   106: new             Ljava/util/ArrayList;
        //   109: dup            
        //   110: aload           $this$map$iv
        //   112: bipush          10
        //   114: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   117: invokespecial   java/util/ArrayList.<init>:(I)V
        //   120: checkcast       Ljava/util/Collection;
        //   123: astore          destination$iv$iv
        //   125: iconst_0       
        //   126: istore          $i$f$mapTo
        //   128: aload           $this$mapTo$iv$iv
        //   130: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   135: astore          11
        //   137: aload           11
        //   139: invokeinterface java/util/Iterator.hasNext:()Z
        //   144: ifeq            193
        //   147: aload           11
        //   149: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   154: astore          item$iv$iv
        //   156: aload           destination$iv$iv
        //   158: aload           item$iv$iv
        //   160: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation;
        //   163: astore          13
        //   165: astore          15
        //   167: iconst_0       
        //   168: istore          $i$a$-map-SignatureEnhancement$getDefaultAnnotations$moduleAnnotationDescriptors$1
        //   170: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor;
        //   173: dup            
        //   174: aload_2         /* c */
        //   175: aload           it
        //   177: iconst_1       
        //   178: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation;Z)V
        //   181: aload           15
        //   183: swap           
        //   184: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   189: pop            
        //   190: goto            137
        //   193: aload           destination$iv$iv
        //   195: checkcast       Ljava/util/List;
        //   198: nop            
        //   199: astore          moduleAnnotationDescriptors
        //   201: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   204: aload_1         /* $this$getDefaultAnnotations */
        //   205: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   208: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   213: checkcast       Ljava/lang/Iterable;
        //   216: aload           moduleAnnotationDescriptors
        //   218: checkcast       Ljava/lang/Iterable;
        //   221: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   224: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   227: areturn        
        //    Signature:
        //  <D::Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(TD;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    StackMapTable: 00 0B FF 00 16 00 03 00 07 00 11 07 00 46 00 01 07 00 7B 0E 40 07 00 7D 49 07 00 7D 41 07 00 5A FD 00 17 00 07 00 5A 03 40 01 0C FF 00 2C 00 0C 00 07 00 11 07 00 46 00 00 00 00 00 00 07 00 40 00 07 00 48 00 00 FF 00 37 00 0A 00 07 00 11 00 00 00 00 00 00 00 07 00 40 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <D extends CallableMemberDescriptor> D enhanceSignature(final D $this$enhanceSignature, final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //     4: ifne            9
        //     7: aload_1         /* $this$enhanceSignature */
        //     8: areturn        
        //     9: aload_1         /* $this$enhanceSignature */
        //    10: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.FAKE_OVERRIDE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    18: if_acmpne       43
        //    21: aload_1         /* $this$enhanceSignature */
        //    22: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOriginal:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    32: invokeinterface java/util/Collection.size:()I
        //    37: iconst_1       
        //    38: if_icmpne       43
        //    41: aload_1         /* $this$enhanceSignature */
        //    42: areturn        
        //    43: aload_2         /* c */
        //    44: aload_0         /* this */
        //    45: aload_1         /* $this$enhanceSignature */
        //    46: aload_2         /* c */
        //    47: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.getDefaultAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    50: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.copyWithNewDefaultTypeQualifiers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    53: astore_3        /* memberContext */
        //    54: aload_1         /* $this$enhanceSignature */
        //    55: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //    58: ifeq            108
        //    61: aload_1         /* $this$enhanceSignature */
        //    62: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    65: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl.getGetter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //    68: dup            
        //    69: ifnull          86
        //    72: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl.isDefault:()Z
        //    75: ifne            82
        //    78: iconst_1       
        //    79: goto            88
        //    82: iconst_0       
        //    83: goto            88
        //    86: pop            
        //    87: iconst_0       
        //    88: ifeq            108
        //    91: aload_1         /* $this$enhanceSignature */
        //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    95: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl.getGetter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //    98: dup            
        //    99: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   102: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   105: goto            109
        //   108: aload_1         /* $this$enhanceSignature */
        //   109: astore          annotationOwnerForMember
        //   111: aload_1         /* $this$enhanceSignature */
        //   112: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   115: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getExtensionReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   120: ifnull          178
        //   123: aload_0         /* this */
        //   124: aload_1         /* $this$enhanceSignature */
        //   125: aload           annotationOwnerForMember
        //   127: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   130: ifeq            141
        //   133: aload           annotationOwnerForMember
        //   135: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   138: goto            142
        //   141: aconst_null    
        //   142: astore          6
        //   144: aload           6
        //   146: ifnull          165
        //   149: aload           6
        //   151: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   154: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getUserData:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;)Ljava/lang/Object;
        //   159: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   162: goto            166
        //   165: aconst_null    
        //   166: aload_3         /* memberContext */
        //   167: aconst_null    
        //   168: iconst_0       
        //   169: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$0.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$0;
        //   172: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceValueParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   175: goto            179
        //   178: aconst_null    
        //   179: astore          receiverTypeEnhancement
        //   181: aload_1         /* $this$enhanceSignature */
        //   182: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   185: ifeq            195
        //   188: aload_1         /* $this$enhanceSignature */
        //   189: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   192: goto            196
        //   195: aconst_null    
        //   196: astore          7
        //   198: aload           7
        //   200: ifnull          273
        //   203: aload           7
        //   205: astore          $this$enhanceSignature_u24lambda_u243
        //   207: iconst_0       
        //   208: istore          $i$a$-run-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$1
        //   210: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   213: aload           $this$enhanceSignature_u24lambda_u243
        //   215: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   218: dup            
        //   219: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   221: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   224: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   227: aload           $this$enhanceSignature_u24lambda_u243
        //   229: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   232: iconst_0       
        //   233: iconst_0       
        //   234: iconst_3       
        //   235: aconst_null    
        //   236: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   239: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureBuildingUtilsKt.signature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   242: nop            
        //   243: astore          8
        //   245: aload           8
        //   247: ifnull          273
        //   250: aload           8
        //   252: astore          signature
        //   254: iconst_0       
        //   255: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$2
        //   257: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE:()Ljava/util/Map;
        //   260: aload           signature
        //   262: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   267: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
        //   270: goto            274
        //   273: aconst_null    
        //   274: astore          predefinedEnhancementInfo
        //   276: aload           predefinedEnhancementInfo
        //   278: dup            
        //   279: ifnull          415
        //   282: astore          it
        //   284: iconst_0       
        //   285: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$1
        //   287: aload           it
        //   289: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   292: invokeinterface java/util/List.size:()I
        //   297: aload_1         /* $this$enhanceSignature */
        //   298: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getValueParameters:()Ljava/util/List;
        //   304: invokeinterface java/util/List.size:()I
        //   309: if_icmpne       316
        //   312: iconst_1       
        //   313: goto            317
        //   316: iconst_0       
        //   317: istore          10
        //   319: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   322: ifeq            411
        //   325: iload           10
        //   327: ifne            411
        //   330: iconst_0       
        //   331: istore          $i$a$-assert-SignatureEnhancement$enhanceSignature$1$1
        //   333: new             Ljava/lang/StringBuilder;
        //   336: dup            
        //   337: invokespecial   java/lang/StringBuilder.<init>:()V
        //   340: ldc_w           "Predefined enhancement info for "
        //   343: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   346: aload_1         /* $this$enhanceSignature */
        //   347: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   350: ldc_w           " has "
        //   353: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   356: aload           it
        //   358: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   361: invokeinterface java/util/List.size:()I
        //   366: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   369: ldc_w           ", but "
        //   372: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   375: aload_1         /* $this$enhanceSignature */
        //   376: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   379: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getValueParameters:()Ljava/util/List;
        //   382: invokeinterface java/util/List.size:()I
        //   387: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   390: ldc_w           " expected"
        //   393: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   396: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   399: astore          null
        //   401: new             Ljava/lang/AssertionError;
        //   404: dup            
        //   405: aload           11
        //   407: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   410: athrow         
        //   411: nop            
        //   412: goto            417
        //   415: pop            
        //   416: nop            
        //   417: aload_2         /* c */
        //   418: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   421: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getJavaTypeEnhancementState:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;
        //   424: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/UtilsKt.isJspecifyEnabledInStrictMode:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;)Z
        //   427: ifne            445
        //   430: aload_3         /* memberContext */
        //   431: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   434: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSettings:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverSettings;
        //   437: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverSettings.getIgnoreNullabilityForErasedValueParameters:()Z
        //   442: ifeq            456
        //   445: aload_1         /* $this$enhanceSignature */
        //   446: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/UtilsKt.hasErasedValueParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //   449: ifeq            456
        //   452: iconst_1       
        //   453: goto            457
        //   456: iconst_0       
        //   457: istore          ignoreDeclarationNullabilityAnnotations
        //   459: aload           annotationOwnerForMember
        //   461: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   466: dup            
        //   467: ldc_w           "getValueParameters(...)"
        //   470: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   473: checkcast       Ljava/lang/Iterable;
        //   476: astore          $this$map$iv
        //   478: iconst_0       
        //   479: istore          $i$f$map
        //   481: aload           $this$map$iv
        //   483: astore          11
        //   485: new             Ljava/util/ArrayList;
        //   488: dup            
        //   489: aload           $this$map$iv
        //   491: bipush          10
        //   493: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   496: invokespecial   java/util/ArrayList.<init>:(I)V
        //   499: checkcast       Ljava/util/Collection;
        //   502: astore          destination$iv$iv
        //   504: iconst_0       
        //   505: istore          $i$f$mapTo
        //   507: aload           $this$mapTo$iv$iv
        //   509: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   514: astore          14
        //   516: aload           14
        //   518: invokeinterface java/util/Iterator.hasNext:()Z
        //   523: ifeq            620
        //   526: aload           14
        //   528: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   533: astore          item$iv$iv
        //   535: aload           destination$iv$iv
        //   537: aload           item$iv$iv
        //   539: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   542: astore          16
        //   544: astore          26
        //   546: iconst_0       
        //   547: istore          $i$a$-map-SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1
        //   549: aload           predefinedEnhancementInfo
        //   551: dup            
        //   552: ifnull          578
        //   555: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   558: dup            
        //   559: ifnull          578
        //   562: aload           p
        //   564: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   569: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   572: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   575: goto            580
        //   578: pop            
        //   579: aconst_null    
        //   580: astore          predefined
        //   582: aload_0         /* this */
        //   583: aload_1         /* $this$enhanceSignature */
        //   584: aload           p
        //   586: aload_3         /* memberContext */
        //   587: aload           predefined
        //   589: iload           ignoreDeclarationNullabilityAnnotations
        //   591: aload           p
        //   593: astore          29
        //   595: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$1;
        //   598: dup            
        //   599: aload           29
        //   601: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;)V
        //   604: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceValueParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   607: nop            
        //   608: aload           26
        //   610: swap           
        //   611: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   616: pop            
        //   617: goto            516
        //   620: aload           destination$iv$iv
        //   622: checkcast       Ljava/util/List;
        //   625: nop            
        //   626: astore          valueParameterEnhancements
        //   628: aload_0         /* this */
        //   629: aload_1         /* $this$enhanceSignature */
        //   630: aload           annotationOwnerForMember
        //   632: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   635: iconst_1       
        //   636: aload_3         /* memberContext */
        //   637: aload_1         /* $this$enhanceSignature */
        //   638: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   641: ifeq            651
        //   644: aload_1         /* $this$enhanceSignature */
        //   645: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   648: goto            652
        //   651: aconst_null    
        //   652: dup            
        //   653: ifnull          671
        //   656: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JavaDescriptorUtilKt.isJavaField:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Z
        //   659: iconst_1       
        //   660: if_icmpne       667
        //   663: iconst_1       
        //   664: goto            673
        //   667: iconst_0       
        //   668: goto            673
        //   671: pop            
        //   672: iconst_0       
        //   673: ifeq            682
        //   676: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.FIELD:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   679: goto            685
        //   682: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   685: aload           predefinedEnhancementInfo
        //   687: dup            
        //   688: ifnull          697
        //   691: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getReturnTypeInfo:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   694: goto            699
        //   697: pop            
        //   698: aconst_null    
        //   699: iconst_0       
        //   700: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$2.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$2;
        //   703: bipush          32
        //   705: aconst_null    
        //   706: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   709: astore          returnTypeEnhancement
        //   711: aload_0         /* this */
        //   712: aload_1         /* $this$enhanceSignature */
        //   713: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   716: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   721: dup            
        //   722: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   725: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.containsFunctionN:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   728: ifne            888
        //   731: aload_1         /* $this$enhanceSignature */
        //   732: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   735: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getExtensionReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   740: dup            
        //   741: ifnull          761
        //   744: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   749: dup            
        //   750: ifnull          761
        //   753: aload_0         /* this */
        //   754: swap           
        //   755: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.containsFunctionN:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   758: goto            763
        //   761: pop            
        //   762: iconst_0       
        //   763: ifne            888
        //   766: aload_1         /* $this$enhanceSignature */
        //   767: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   770: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getValueParameters:()Ljava/util/List;
        //   775: astore          11
        //   777: aload           11
        //   779: ldc_w           "getValueParameters(...)"
        //   782: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   785: aload           11
        //   787: checkcast       Ljava/lang/Iterable;
        //   790: astore          11
        //   792: nop            
        //   793: iconst_0       
        //   794: istore          $i$f$any
        //   796: aload           $this$any$iv
        //   798: instanceof      Ljava/util/Collection;
        //   801: ifeq            821
        //   804: aload           $this$any$iv
        //   806: checkcast       Ljava/util/Collection;
        //   809: invokeinterface java/util/Collection.isEmpty:()Z
        //   814: ifeq            821
        //   817: iconst_0       
        //   818: goto            885
        //   821: aload           $this$any$iv
        //   823: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   828: astore          13
        //   830: aload           13
        //   832: invokeinterface java/util/Iterator.hasNext:()Z
        //   837: ifeq            884
        //   840: aload           13
        //   842: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   847: astore          element$iv
        //   849: aload           element$iv
        //   851: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   854: astore          it
        //   856: iconst_0       
        //   857: istore          $i$a$-any-SignatureEnhancement$enhanceSignature$containsFunctionN$1
        //   859: aload_0         /* this */
        //   860: aload           it
        //   862: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   867: dup            
        //   868: ldc_w           "getType(...)"
        //   871: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   874: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.containsFunctionN:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   877: ifeq            830
        //   880: iconst_1       
        //   881: goto            885
        //   884: iconst_0       
        //   885: ifeq            892
        //   888: iconst_1       
        //   889: goto            893
        //   892: iconst_0       
        //   893: istore          containsFunctionN
        //   895: iload           containsFunctionN
        //   897: ifeq            920
        //   900: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/deprecation/DescriptorBasedDeprecationInfoKt.getDEPRECATED_FUNCTION_KEY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   903: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/DeprecationCausedByFunctionNInfo;
        //   906: dup            
        //   907: aload_1         /* $this$enhanceSignature */
        //   908: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   911: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/DeprecationCausedByFunctionNInfo.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)V
        //   914: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   917: goto            921
        //   920: aconst_null    
        //   921: astore          additionalUserData
        //   923: aload           receiverTypeEnhancement
        //   925: ifnonnull       1032
        //   928: aload           returnTypeEnhancement
        //   930: ifnonnull       1032
        //   933: aload           valueParameterEnhancements
        //   935: checkcast       Ljava/lang/Iterable;
        //   938: astore          $this$any$iv
        //   940: iconst_0       
        //   941: istore          $i$f$any
        //   943: aload           $this$any$iv
        //   945: instanceof      Ljava/util/Collection;
        //   948: ifeq            968
        //   951: aload           $this$any$iv
        //   953: checkcast       Ljava/util/Collection;
        //   956: invokeinterface java/util/Collection.isEmpty:()Z
        //   961: ifeq            968
        //   964: iconst_0       
        //   965: goto            1024
        //   968: aload           $this$any$iv
        //   970: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   975: astore          14
        //   977: aload           14
        //   979: invokeinterface java/util/Iterator.hasNext:()Z
        //   984: ifeq            1023
        //   987: aload           14
        //   989: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   994: astore          element$iv
        //   996: aload           element$iv
        //   998: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1001: astore          it
        //  1003: iconst_0       
        //  1004: istore          $i$a$-any-SignatureEnhancement$enhanceSignature$2
        //  1006: aload           it
        //  1008: ifnull          1015
        //  1011: iconst_1       
        //  1012: goto            1016
        //  1015: iconst_0       
        //  1016: ifeq            977
        //  1019: iconst_1       
        //  1020: goto            1024
        //  1023: iconst_0       
        //  1024: ifne            1032
        //  1027: aload           additionalUserData
        //  1029: ifnull          1283
        //  1032: aload_1         /* $this$enhanceSignature */
        //  1033: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //  1036: aload           receiverTypeEnhancement
        //  1038: dup            
        //  1039: ifnonnull       1066
        //  1042: pop            
        //  1043: aload_1         /* $this$enhanceSignature */
        //  1044: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //  1047: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getExtensionReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //  1052: dup            
        //  1053: ifnull          1064
        //  1056: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1061: goto            1066
        //  1064: pop            
        //  1065: aconst_null    
        //  1066: aload           valueParameterEnhancements
        //  1068: checkcast       Ljava/lang/Iterable;
        //  1071: astore          13
        //  1073: astore          27
        //  1075: astore          26
        //  1077: iconst_0       
        //  1078: istore          $i$f$mapIndexed
        //  1080: aload           $this$mapIndexed$iv
        //  1082: astore          15
        //  1084: new             Ljava/util/ArrayList;
        //  1087: dup            
        //  1088: aload           $this$mapIndexed$iv
        //  1090: bipush          10
        //  1092: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1095: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1098: checkcast       Ljava/util/Collection;
        //  1101: astore          destination$iv$iv
        //  1103: iconst_0       
        //  1104: istore          $i$f$mapIndexedTo
        //  1106: iconst_0       
        //  1107: istore          index$iv$iv
        //  1109: aload           $this$mapIndexedTo$iv$iv
        //  1111: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1116: astore          19
        //  1118: aload           19
        //  1120: invokeinterface java/util/Iterator.hasNext:()Z
        //  1125: ifeq            1226
        //  1128: aload           19
        //  1130: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1135: astore          item$iv$iv
        //  1137: aload           destination$iv$iv
        //  1139: iload           index$iv$iv
        //  1141: iinc            index$iv$iv, 1
        //  1144: istore          21
        //  1146: iload           21
        //  1148: ifge            1154
        //  1151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //  1154: iload           21
        //  1156: aload           item$iv$iv
        //  1158: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1161: astore          22
        //  1163: istore          23
        //  1165: astore          28
        //  1167: iconst_0       
        //  1168: istore          $i$a$-mapIndexed-SignatureEnhancement$enhanceSignature$3
        //  1170: aload           enhanced
        //  1172: dup            
        //  1173: ifnonnull       1213
        //  1176: pop            
        //  1177: aload_1         /* $this$enhanceSignature */
        //  1178: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //  1181: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getValueParameters:()Ljava/util/List;
        //  1186: iload           index
        //  1188: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //  1193: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //  1196: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1201: astore          25
        //  1203: aload           25
        //  1205: ldc_w           "getType(...)"
        //  1208: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1211: aload           25
        //  1213: nop            
        //  1214: aload           28
        //  1216: swap           
        //  1217: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1222: pop            
        //  1223: goto            1118
        //  1226: aload           destination$iv$iv
        //  1228: checkcast       Ljava/util/List;
        //  1231: nop            
        //  1232: astore          28
        //  1234: aload           26
        //  1236: aload           27
        //  1238: aload           28
        //  1240: aload           returnTypeEnhancement
        //  1242: dup            
        //  1243: ifnonnull       1260
        //  1246: pop            
        //  1247: aload_1         /* $this$enhanceSignature */
        //  1248: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //  1251: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1256: dup            
        //  1257: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //  1260: aload           additionalUserData
        //  1262: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.enhance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //  1267: astore          12
        //  1269: aload           12
        //  1271: ldc_w           "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature"
        //  1274: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1277: aload           12
        //  1279: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //  1282: areturn        
        //  1283: aload_1         /* $this$enhanceSignature */
        //  1284: areturn        
        //    Signature:
        //  <D::Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(TD;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)TD;
        //    StackMapTable: 00 40 09 21 FC 00 26 07 00 46 43 07 00 C7 41 01 13 40 07 00 11 FF 00 1F 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 02 07 00 02 07 00 11 FF 00 00 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 03 07 00 02 07 00 11 07 00 D4 FF 00 16 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 02 07 00 02 07 00 11 FF 00 00 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 03 07 00 02 07 00 11 07 00 E0 0B 40 07 00 EC FC 00 0F 07 00 EC 40 07 00 D6 FB 00 4C 40 07 01 15 FE 00 29 07 01 15 00 07 01 15 40 01 F9 00 5D 43 07 01 15 01 FF 00 1B 00 07 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 00 00 0A 40 01 FF 00 3A 00 0F 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 01 00 00 00 00 07 00 40 00 07 00 48 00 00 FF 00 3D 00 1B 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 01 00 00 00 00 07 00 40 00 07 00 48 00 07 00 E0 00 00 00 00 00 00 00 00 00 07 00 40 00 01 07 00 04 41 07 01 6B FF 00 27 00 0D 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 00 00 00 00 00 07 00 40 00 00 FF 00 1E 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46 FF 00 00 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 72 FF 00 0E 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46 FF 00 03 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 72 FF 00 01 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 01 FF 00 08 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46 FF 00 02 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 7A FF 00 0B 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 00 07 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 7A 07 01 15 FF 00 01 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 00 07 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 7A 07 01 6B FF 00 3D 00 0A 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 01 07 00 75 41 01 FD 00 39 00 07 00 33 FF 00 08 00 0E 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 00 00 07 00 48 00 00 FF 00 35 00 0A 00 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 00 40 01 02 03 40 01 1A 40 07 01 B2 FE 00 2E 00 07 01 B2 07 00 33 FF 00 08 00 0F 00 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 07 01 B2 00 00 07 00 48 00 00 25 40 01 F8 00 06 40 01 07 FF 00 1F 00 0C 00 07 00 11 00 00 00 00 00 00 07 00 5A 07 00 EC 00 07 01 B2 00 02 07 00 A1 07 01 98 FF 00 01 00 0C 00 07 00 11 00 00 00 00 00 00 07 00 5A 07 00 EC 00 07 01 B2 00 02 07 00 A1 07 00 EC FF 00 33 00 1C 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 B2 00 00 00 00 07 00 40 00 01 07 00 48 00 00 00 00 00 00 07 00 A1 07 00 EC 00 00 FF 00 23 00 1C 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 B2 00 00 00 00 07 00 40 00 01 07 00 48 07 00 04 01 00 00 00 00 07 00 A1 07 00 EC 00 01 07 00 40 FF 00 3A 00 1D 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 B2 00 00 00 00 07 00 40 00 01 07 00 48 00 00 00 00 00 00 07 00 A1 07 00 EC 07 00 40 00 01 07 00 EC FF 00 0C 00 1C 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 B2 00 00 00 00 07 00 40 00 00 00 00 00 00 00 00 00 07 00 A1 07 00 EC 00 00 FF 00 21 00 0C 00 00 00 00 00 00 00 00 00 00 00 07 01 B2 00 04 07 00 A1 07 00 EC 07 00 5A 07 00 EC FF 00 16 00 02 00 07 00 11 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final List<KotlinType> enhanceTypeParameterBounds(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final List<? extends KotlinType> bounds, @NotNull final LazyJavaResolverContext context) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "typeParameter"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* bounds */
        //     8: ldc_w           "bounds"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* context */
        //    15: ldc_w           "context"
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload_2         /* bounds */
        //    22: checkcast       Ljava/lang/Iterable;
        //    25: astore          $this$map$iv
        //    27: iconst_0       
        //    28: istore          $i$f$map
        //    30: aload           $this$map$iv
        //    32: astore          6
        //    34: new             Ljava/util/ArrayList;
        //    37: dup            
        //    38: aload           $this$map$iv
        //    40: bipush          10
        //    42: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    45: invokespecial   java/util/ArrayList.<init>:(I)V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapTo
        //    56: aload           $this$mapTo$iv$iv
        //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    63: astore          9
        //    65: aload           9
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            167
        //    75: aload           9
        //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    82: astore          item$iv$iv
        //    84: aload           destination$iv$iv
        //    86: aload           item$iv$iv
        //    88: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    91: astore          11
        //    93: astore          13
        //    95: iconst_0       
        //    96: istore          $i$a$-map-SignatureEnhancement$enhanceTypeParameterBounds$1
        //    98: aload           bound
        //   100: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$3.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$3;
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.contains:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Z
        //   106: ifeq            114
        //   109: aload           bound
        //   111: goto            155
        //   114: aload_0         /* this */
        //   115: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;
        //   118: dup            
        //   119: aload_1         /* typeParameter */
        //   120: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   123: iconst_0       
        //   124: aload_3         /* context */
        //   125: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   128: iconst_0       
        //   129: bipush          16
        //   131: aconst_null    
        //   132: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //   135: aload           bound
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   140: aconst_null    
        //   141: iconst_0       
        //   142: bipush          12
        //   144: aconst_null    
        //   145: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   148: dup            
        //   149: ifnonnull       155
        //   152: pop            
        //   153: aload           bound
        //   155: aload           13
        //   157: swap           
        //   158: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   163: pop            
        //   164: goto            65
        //   167: aload           destination$iv$iv
        //   169: checkcast       Ljava/util/List;
        //   172: nop            
        //   173: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 04 FF 00 41 00 0A 07 00 02 07 01 EE 00 07 00 46 00 00 00 07 00 40 00 07 00 48 00 00 FF 00 30 00 0E 07 00 02 07 01 EE 00 07 00 46 00 00 00 07 00 40 00 07 00 48 00 07 00 EC 00 07 00 40 00 00 FF 00 28 00 0E 07 00 02 07 01 EE 00 07 00 46 00 00 00 07 00 40 00 07 00 48 00 00 00 07 00 40 00 01 07 00 EC FF 00 0B 00 08 00 00 00 00 00 00 00 07 00 40 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final KotlinType enhanceSuperType(@NotNull final KotlinType type, @NotNull final LazyJavaResolverContext context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        KotlinType enhance$default;
        if ((enhance$default = enhance$default(this, new SignatureParts(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, CollectionsKt__CollectionsKt.emptyList(), null, false, 12, null)) == null) {
            enhance$default = type;
        }
        return enhance$default;
    }
    
    private final boolean containsFunctionN(final KotlinType $this$containsFunctionN) {
        return TypeUtils.contains($this$containsFunctionN, SignatureEnhancement$$Lambda$4.INSTANCE);
    }
    
    private final KotlinType enhanceValueParameter(final CallableMemberDescriptor $this$enhanceValueParameter, final ValueParameterDescriptor parameterDescriptor, final LazyJavaResolverContext methodContext, final TypeEnhancementInfo predefined, final boolean ignoreDeclarationNullabilityAnnotations, final Function1<? super CallableMemberDescriptor, ? extends KotlinType> collector) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* $this$enhanceValueParameter */
        //     2: aload_2         /* parameterDescriptor */
        //     3: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //     6: iconst_0       
        //     7: aload_2         /* parameterDescriptor */
        //     8: dup            
        //     9: ifnull          53
        //    12: astore          7
        //    14: istore          12
        //    16: astore          11
        //    18: astore          10
        //    20: astore          9
        //    22: iconst_0       
        //    23: istore          $i$a$-let-SignatureEnhancement$enhanceValueParameter$1
        //    25: aload_3         /* methodContext */
        //    26: aload           it
        //    28: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    33: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.copyWithNewDefaultTypeQualifiers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    36: astore          13
        //    38: aload           9
        //    40: aload           10
        //    42: aload           11
        //    44: iload           12
        //    46: aload           13
        //    48: nop            
        //    49: dup            
        //    50: ifnonnull       55
        //    53: pop            
        //    54: aload_3         /* methodContext */
        //    55: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.VALUE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //    58: aload           predefined
        //    60: iload           ignoreDeclarationNullabilityAnnotations
        //    62: aload           collector
        //    64: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    67: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    StackMapTable: 00 02 FF 00 35 00 07 00 00 00 07 00 46 07 01 6B 01 07 02 21 00 05 07 00 02 07 00 11 07 00 75 01 07 00 04 FF 00 01 00 07 00 00 00 00 07 01 6B 01 07 02 21 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final KotlinType enhance(final CallableMemberDescriptor $this$enhance, final Annotated typeContainer, final boolean isCovariant, final LazyJavaResolverContext containerContext, final AnnotationQualifierApplicabilityType containerApplicabilityType, final TypeEnhancementInfo predefined, final boolean ignoreDeclarationNullabilityAnnotations, final Function1<? super CallableMemberDescriptor, ? extends KotlinType> collector) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;
        //     4: dup            
        //     5: aload_2         /* typeContainer */
        //     6: iload_3         /* isCovariant */
        //     7: aload           containerContext
        //     9: aload           containerApplicabilityType
        //    11: iconst_0       
        //    12: bipush          16
        //    14: aconst_null    
        //    15: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    18: aload           collector
        //    20: aload_1         /* $this$enhance */
        //    21: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    29: aload_1         /* $this$enhance */
        //    30: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    35: dup            
        //    36: ldc_w           "getOverriddenDescriptors(...)"
        //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore          9
        //    47: astore          20
        //    49: astore          19
        //    51: astore          18
        //    53: iconst_0       
        //    54: istore          $i$f$map
        //    56: aload           $this$map$iv
        //    58: astore          11
        //    60: new             Ljava/util/ArrayList;
        //    63: dup            
        //    64: aload           $this$map$iv
        //    66: bipush          10
        //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    71: invokespecial   java/util/ArrayList.<init>:(I)V
        //    74: checkcast       Ljava/util/Collection;
        //    77: astore          destination$iv$iv
        //    79: iconst_0       
        //    80: istore          $i$f$mapTo
        //    82: aload           $this$mapTo$iv$iv
        //    84: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    89: astore          14
        //    91: aload           14
        //    93: invokeinterface java/util/Iterator.hasNext:()Z
        //    98: ifeq            153
        //   101: aload           14
        //   103: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   108: astore          item$iv$iv
        //   110: aload           destination$iv$iv
        //   112: aload           item$iv$iv
        //   114: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   117: astore          16
        //   119: astore          21
        //   121: iconst_0       
        //   122: istore          $i$a$-map-SignatureEnhancement$enhance$1
        //   124: aload           collector
        //   126: aload           it
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   131: aload           it
        //   133: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   138: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   141: aload           21
        //   143: swap           
        //   144: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   149: pop            
        //   150: goto            91
        //   153: aload           destination$iv$iv
        //   155: checkcast       Ljava/util/List;
        //   158: nop            
        //   159: astore          21
        //   161: aload           18
        //   163: aload           19
        //   165: aload           20
        //   167: aload           21
        //   169: aload           predefined
        //   171: iload           ignoreDeclarationNullabilityAnnotations
        //   173: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   176: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    StackMapTable: 00 02 FF 00 5B 00 15 00 00 00 00 00 00 07 01 6B 01 07 02 21 00 00 00 07 00 40 00 07 00 48 00 00 00 07 00 02 07 01 FB 07 00 EC 00 00 FF 00 3D 00 15 00 00 00 00 00 00 07 01 6B 01 00 00 00 00 07 00 40 00 00 00 00 00 07 00 02 07 01 FB 07 00 EC 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final KotlinType enhance(final SignatureParts $this$enhance, final KotlinType type, final List<? extends KotlinType> overrides, final TypeEnhancementInfo predefined, final boolean ignoreDeclarationNullabilityAnnotations) {
        final JavaTypeEnhancement $this$enhance_u24lambda_u2418 = this.typeEnhancement;
        final int n = 0;
        return $this$enhance_u24lambda_u2418.enhance(type, $this$enhance.computeIndexedQualifiers(type, overrides, predefined, ignoreDeclarationNullabilityAnnotations), $this$enhance.getSkipRawTypeArguments());
    }
    
    static /* synthetic */ KotlinType enhance$default(final SignatureEnhancement signatureEnhancement, final SignatureParts $this$enhance, final KotlinType type, final List overrides, TypeEnhancementInfo predefined, boolean ignoreDeclarationNullabilityAnnotations, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            predefined = null;
        }
        if ((n & 0x8) != 0x0) {
            ignoreDeclarationNullabilityAnnotations = false;
        }
        return signatureEnhancement.enhance($this$enhance, type, overrides, predefined, ignoreDeclarationNullabilityAnnotations);
    }
    
    private static final KotlinType enhanceSignature$lambda$2(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ReceiverParameterDescriptor extensionReceiverParameter = it.getExtensionReceiverParameter();
        Intrinsics.checkNotNull(extensionReceiverParameter);
        final KotlinType type = extensionReceiverParameter.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
    
    private static final KotlinType enhanceSignature$lambda$8$lambda$7(final ValueParameterDescriptor $p, final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final KotlinType type = it.getValueParameters().get($p.getIndex()).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
    
    private static final KotlinType enhanceSignature$lambda$9(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final KotlinType returnType = it.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return returnType;
    }
    
    private static final boolean enhanceTypeParameterBounds$lambda$14$lambda$13(final UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof RawType;
    }
    
    private static final Boolean containsFunctionN$lambda$15(final UnwrappedType it) {
        final ClassifierDescriptor declarationDescriptor = it.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            return false;
        }
        final ClassifierDescriptor classifier = declarationDescriptor;
        return Intrinsics.areEqual(classifier.getName(), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME().shortName()) && Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(classifier), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME());
    }
}
