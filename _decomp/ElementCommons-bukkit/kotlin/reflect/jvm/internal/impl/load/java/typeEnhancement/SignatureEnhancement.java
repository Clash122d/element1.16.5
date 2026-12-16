// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1557#2:297\n1628#2,3:298\n1557#2:301\n1628#2,3:302\n1557#2:306\n1628#2,3:307\n1755#2,3:310\n1755#2,3:313\n1567#2:316\n1598#2,4:317\n1557#2:321\n1628#2,3:322\n1557#2:325\n1628#2,3:326\n1#3:305\n*S KotlinDebug\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancement\n*L\n55#1:297\n55#1:298,3\n66#1:301\n66#1:302,3\n123#1:306\n123#1:307,3\n144#1:310,3\n150#1:313,3\n156#1:316\n156#1:317,4\n170#1:321\n170#1:322,3\n220#1:325\n220#1:326,3\n*E\n" })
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
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* platformSignatures */
        //     7: ldc             "platformSignatures"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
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
        //    30: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //    76: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    79: astore          10
        //    81: astore          12
        //    83: iconst_0       
        //    84: istore          $i$a$-map-SignatureEnhancement$enhanceSignatures$1
        //    86: aload_0         /* this */
        //    87: aload           it
        //    89: aload_1         /* c */
        //    90: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceSignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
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
        //  <D::Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Ljava/util/Collection<+TD;>;)Ljava/util/Collection<TD;>;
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
        //     1: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //     4: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/DescriptorUtilKt.getTopLevelContainingClassifier:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //     7: dup            
        //     8: ifnonnull       22
        //    11: pop            
        //    12: aload_1         /* $this$getDefaultAnnotations */
        //    13: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //    16: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    21: areturn        
        //    22: astore_3        /* topLevelClassifier */
        //    23: aload_3         /* topLevelClassifier */
        //    24: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    27: ifeq            37
        //    30: aload_3         /* topLevelClassifier */
        //    31: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    34: goto            38
        //    37: aconst_null    
        //    38: dup            
        //    39: ifnull          48
        //    42: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getModuleAnnotations:()Ljava/util/List;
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
        //    83: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //    86: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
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
        //   114: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //   160: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation;
        //   163: astore          13
        //   165: astore          15
        //   167: iconst_0       
        //   168: istore          $i$a$-map-SignatureEnhancement$getDefaultAnnotations$moduleAnnotationDescriptors$1
        //   170: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor;
        //   173: dup            
        //   174: aload_2         /* c */
        //   175: aload           it
        //   177: iconst_1       
        //   178: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaAnnotationDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotation;Z)V
        //   181: aload           15
        //   183: swap           
        //   184: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   189: pop            
        //   190: goto            137
        //   193: aload           destination$iv$iv
        //   195: checkcast       Ljava/util/List;
        //   198: nop            
        //   199: astore          moduleAnnotationDescriptors
        //   201: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   204: aload_1         /* $this$getDefaultAnnotations */
        //   205: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   208: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   213: checkcast       Ljava/lang/Iterable;
        //   216: aload           moduleAnnotationDescriptors
        //   218: checkcast       Ljava/lang/Iterable;
        //   221: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   224: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.create:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   227: areturn        
        //    Signature:
        //  <D::Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(TD;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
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
        //     1: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //     4: ifne            9
        //     7: aload_1         /* $this$enhanceSignature */
        //     8: areturn        
        //     9: aload_1         /* $this$enhanceSignature */
        //    10: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getKind:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    15: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.FAKE_OVERRIDE:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //    18: if_acmpne       43
        //    21: aload_1         /* $this$enhanceSignature */
        //    22: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOriginal:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    27: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    32: invokeinterface java/util/Collection.size:()I
        //    37: iconst_1       
        //    38: if_icmpne       43
        //    41: aload_1         /* $this$enhanceSignature */
        //    42: areturn        
        //    43: aload_2         /* c */
        //    44: aload_0         /* this */
        //    45: aload_1         /* $this$enhanceSignature */
        //    46: aload_2         /* c */
        //    47: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.getDefaultAnnotations:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    50: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.copyWithNewDefaultTypeQualifiers:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    53: astore_3        /* memberContext */
        //    54: aload_1         /* $this$enhanceSignature */
        //    55: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor;
        //    58: ifeq            108
        //    61: aload_1         /* $this$enhanceSignature */
        //    62: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    65: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl.getGetter:()Lkotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //    68: dup            
        //    69: ifnull          86
        //    72: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl.isDefault:()Z
        //    75: ifne            82
        //    78: iconst_1       
        //    79: goto            88
        //    82: iconst_0       
        //    83: goto            88
        //    86: pop            
        //    87: iconst_0       
        //    88: ifeq            108
        //    91: aload_1         /* $this$enhanceSignature */
        //    92: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    95: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl.getGetter:()Lkotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl;
        //    98: dup            
        //    99: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   102: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   105: goto            109
        //   108: aload_1         /* $this$enhanceSignature */
        //   109: astore          annotationOwnerForMember
        //   111: aload_1         /* $this$enhanceSignature */
        //   112: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   115: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getExtensionReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   120: ifnull          178
        //   123: aload_0         /* this */
        //   124: aload_1         /* $this$enhanceSignature */
        //   125: aload           annotationOwnerForMember
        //   127: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   130: ifeq            141
        //   133: aload           annotationOwnerForMember
        //   135: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   138: goto            142
        //   141: aconst_null    
        //   142: astore          6
        //   144: aload           6
        //   146: ifnull          165
        //   149: aload           6
        //   151: getstatic       kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   154: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getUserData:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;)Ljava/lang/Object;
        //   159: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   162: goto            166
        //   165: aconst_null    
        //   166: aload_3         /* memberContext */
        //   167: aconst_null    
        //   168: iconst_0       
        //   169: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$0.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$0;
        //   172: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   175: goto            179
        //   178: aconst_null    
        //   179: astore          receiverTypeEnhancement
        //   181: aload_1         /* $this$enhanceSignature */
        //   182: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   185: ifeq            195
        //   188: aload_1         /* $this$enhanceSignature */
        //   189: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   192: goto            196
        //   195: aconst_null    
        //   196: astore          7
        //   198: aload           7
        //   200: ifnull          368
        //   203: aload           7
        //   205: astore          $this$enhanceSignature_u24lambda_u243
        //   207: iconst_0       
        //   208: istore          $i$a$-run-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$1
        //   210: getstatic       kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   213: aload           $this$enhanceSignature_u24lambda_u243
        //   215: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   218: dup            
        //   219: ldc             "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   221: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   224: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   227: aload           $this$enhanceSignature_u24lambda_u243
        //   229: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   232: iconst_0       
        //   233: iconst_0       
        //   234: iconst_3       
        //   235: aconst_null    
        //   236: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   239: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureBuildingUtilsKt.signature:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   242: nop            
        //   243: astore          8
        //   245: aload           8
        //   247: ifnull          368
        //   250: aload           8
        //   252: astore          signature
        //   254: iconst_0       
        //   255: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$2
        //   257: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE:()Ljava/util/Map;
        //   260: aload           signature
        //   262: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   267: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
        //   270: dup            
        //   271: ifnull          362
        //   274: astore          it
        //   276: iconst_0       
        //   277: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$predefinedEnhancementInfo$2$1
        //   279: aload           it
        //   281: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getErrorsSinceLanguageVersion:()Ljava/lang/String;
        //   284: ifnull          322
        //   287: aload           it
        //   289: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getErrorsSinceLanguageVersion:()Ljava/lang/String;
        //   292: dup            
        //   293: ifnull          317
        //   296: ldc_w           "2."
        //   299: iconst_0       
        //   300: iconst_2       
        //   301: aconst_null    
        //   302: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   305: iconst_1       
        //   306: if_icmpne       313
        //   309: iconst_1       
        //   310: goto            319
        //   313: iconst_0       
        //   314: goto            319
        //   317: pop            
        //   318: iconst_0       
        //   319: ifeq            326
        //   322: iconst_1       
        //   323: goto            327
        //   326: iconst_0       
        //   327: ifne            341
        //   330: new             Ljava/lang/IllegalStateException;
        //   333: dup            
        //   334: ldc_w           "Check failed."
        //   337: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   340: athrow         
        //   341: aload           it
        //   343: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getErrorsSinceLanguageVersion:()Ljava/lang/String;
        //   346: ifnonnull       354
        //   349: aload           it
        //   351: goto            359
        //   354: aload           it
        //   356: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getWarningModeClone:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
        //   359: goto            364
        //   362: pop            
        //   363: aconst_null    
        //   364: nop            
        //   365: goto            369
        //   368: aconst_null    
        //   369: astore          predefinedEnhancementInfo
        //   371: aload           predefinedEnhancementInfo
        //   373: dup            
        //   374: ifnull          510
        //   377: astore          it
        //   379: iconst_0       
        //   380: istore          $i$a$-let-SignatureEnhancement$enhanceSignature$1
        //   382: aload           it
        //   384: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   387: invokeinterface java/util/List.size:()I
        //   392: aload_1         /* $this$enhanceSignature */
        //   393: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   396: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getValueParameters:()Ljava/util/List;
        //   399: invokeinterface java/util/List.size:()I
        //   404: if_icmpne       411
        //   407: iconst_1       
        //   408: goto            412
        //   411: iconst_0       
        //   412: istore          10
        //   414: getstatic       kotlin/_Assertions.ENABLED:Z
        //   417: ifeq            506
        //   420: iload           10
        //   422: ifne            506
        //   425: iconst_0       
        //   426: istore          $i$a$-assert-SignatureEnhancement$enhanceSignature$1$1
        //   428: new             Ljava/lang/StringBuilder;
        //   431: dup            
        //   432: invokespecial   java/lang/StringBuilder.<init>:()V
        //   435: ldc_w           "Predefined enhancement info for "
        //   438: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   441: aload_1         /* $this$enhanceSignature */
        //   442: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   445: ldc_w           " has "
        //   448: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   451: aload           it
        //   453: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   456: invokeinterface java/util/List.size:()I
        //   461: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   464: ldc_w           ", but "
        //   467: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   470: aload_1         /* $this$enhanceSignature */
        //   471: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   474: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.getValueParameters:()Ljava/util/List;
        //   477: invokeinterface java/util/List.size:()I
        //   482: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   485: ldc_w           " expected"
        //   488: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   491: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   494: astore          null
        //   496: new             Ljava/lang/AssertionError;
        //   499: dup            
        //   500: aload           11
        //   502: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   505: athrow         
        //   506: nop            
        //   507: goto            512
        //   510: pop            
        //   511: nop            
        //   512: aload_2         /* c */
        //   513: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   516: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getJavaTypeEnhancementState:()Lkotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;
        //   519: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/UtilsKt.isJspecifyEnabledInStrictMode:(Lkotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;)Z
        //   522: ifne            540
        //   525: aload_3         /* memberContext */
        //   526: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   529: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSettings:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverSettings;
        //   532: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverSettings.getIgnoreNullabilityForErasedValueParameters:()Z
        //   537: ifeq            551
        //   540: aload_1         /* $this$enhanceSignature */
        //   541: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/UtilsKt.hasErasedValueParameters:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //   544: ifeq            551
        //   547: iconst_1       
        //   548: goto            552
        //   551: iconst_0       
        //   552: istore          ignoreDeclarationNullabilityAnnotations
        //   554: aload           annotationOwnerForMember
        //   556: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getValueParameters:()Ljava/util/List;
        //   561: dup            
        //   562: ldc_w           "getValueParameters(...)"
        //   565: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   568: checkcast       Ljava/lang/Iterable;
        //   571: astore          $this$map$iv
        //   573: iconst_0       
        //   574: istore          $i$f$map
        //   576: aload           $this$map$iv
        //   578: astore          11
        //   580: new             Ljava/util/ArrayList;
        //   583: dup            
        //   584: aload           $this$map$iv
        //   586: bipush          10
        //   588: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   591: invokespecial   java/util/ArrayList.<init>:(I)V
        //   594: checkcast       Ljava/util/Collection;
        //   597: astore          destination$iv$iv
        //   599: iconst_0       
        //   600: istore          $i$f$mapTo
        //   602: aload           $this$mapTo$iv$iv
        //   604: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   609: astore          14
        //   611: aload           14
        //   613: invokeinterface java/util/Iterator.hasNext:()Z
        //   618: ifeq            715
        //   621: aload           14
        //   623: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   628: astore          item$iv$iv
        //   630: aload           destination$iv$iv
        //   632: aload           item$iv$iv
        //   634: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   637: astore          16
        //   639: astore          26
        //   641: iconst_0       
        //   642: istore          $i$a$-map-SignatureEnhancement$enhanceSignature$valueParameterEnhancements$1
        //   644: aload           predefinedEnhancementInfo
        //   646: dup            
        //   647: ifnull          673
        //   650: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getParametersInfo:()Ljava/util/List;
        //   653: dup            
        //   654: ifnull          673
        //   657: aload           p
        //   659: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getIndex:()I
        //   664: invokestatic    kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   667: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   670: goto            675
        //   673: pop            
        //   674: aconst_null    
        //   675: astore          predefined
        //   677: aload_0         /* this */
        //   678: aload_1         /* $this$enhanceSignature */
        //   679: aload           p
        //   681: aload_3         /* memberContext */
        //   682: aload           predefined
        //   684: iload           ignoreDeclarationNullabilityAnnotations
        //   686: aload           p
        //   688: astore          29
        //   690: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$1;
        //   693: dup            
        //   694: aload           29
        //   696: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$1.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;)V
        //   699: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhanceValueParameter:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   702: nop            
        //   703: aload           26
        //   705: swap           
        //   706: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   711: pop            
        //   712: goto            611
        //   715: aload           destination$iv$iv
        //   717: checkcast       Ljava/util/List;
        //   720: nop            
        //   721: astore          valueParameterEnhancements
        //   723: aload_0         /* this */
        //   724: aload_1         /* $this$enhanceSignature */
        //   725: aload           annotationOwnerForMember
        //   727: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   730: iconst_1       
        //   731: aload_3         /* memberContext */
        //   732: aload_1         /* $this$enhanceSignature */
        //   733: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   736: ifeq            746
        //   739: aload_1         /* $this$enhanceSignature */
        //   740: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   743: goto            747
        //   746: aconst_null    
        //   747: dup            
        //   748: ifnull          766
        //   751: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JavaDescriptorUtilKt.isJavaField:(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Z
        //   754: iconst_1       
        //   755: if_icmpne       762
        //   758: iconst_1       
        //   759: goto            768
        //   762: iconst_0       
        //   763: goto            768
        //   766: pop            
        //   767: iconst_0       
        //   768: ifeq            777
        //   771: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.FIELD:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   774: goto            780
        //   777: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   780: aload           predefinedEnhancementInfo
        //   782: dup            
        //   783: ifnull          792
        //   786: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.getReturnTypeInfo:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   789: goto            794
        //   792: pop            
        //   793: aconst_null    
        //   794: iconst_0       
        //   795: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$2.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$2;
        //   798: bipush          32
        //   800: aconst_null    
        //   801: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   804: astore          returnTypeEnhancement
        //   806: aload_0         /* this */
        //   807: aload_1         /* $this$enhanceSignature */
        //   808: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   811: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   816: dup            
        //   817: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   820: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.containsFunctionN:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   823: ifne            983
        //   826: aload_1         /* $this$enhanceSignature */
        //   827: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   830: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getExtensionReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   835: dup            
        //   836: ifnull          856
        //   839: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   844: dup            
        //   845: ifnull          856
        //   848: aload_0         /* this */
        //   849: swap           
        //   850: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.containsFunctionN:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   853: goto            858
        //   856: pop            
        //   857: iconst_0       
        //   858: ifne            983
        //   861: aload_1         /* $this$enhanceSignature */
        //   862: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   865: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getValueParameters:()Ljava/util/List;
        //   870: astore          11
        //   872: aload           11
        //   874: ldc_w           "getValueParameters(...)"
        //   877: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   880: aload           11
        //   882: checkcast       Ljava/lang/Iterable;
        //   885: astore          11
        //   887: nop            
        //   888: iconst_0       
        //   889: istore          $i$f$any
        //   891: aload           $this$any$iv
        //   893: instanceof      Ljava/util/Collection;
        //   896: ifeq            916
        //   899: aload           $this$any$iv
        //   901: checkcast       Ljava/util/Collection;
        //   904: invokeinterface java/util/Collection.isEmpty:()Z
        //   909: ifeq            916
        //   912: iconst_0       
        //   913: goto            980
        //   916: aload           $this$any$iv
        //   918: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   923: astore          13
        //   925: aload           13
        //   927: invokeinterface java/util/Iterator.hasNext:()Z
        //   932: ifeq            979
        //   935: aload           13
        //   937: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   942: astore          element$iv
        //   944: aload           element$iv
        //   946: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   949: astore          it
        //   951: iconst_0       
        //   952: istore          $i$a$-any-SignatureEnhancement$enhanceSignature$containsFunctionN$1
        //   954: aload_0         /* this */
        //   955: aload           it
        //   957: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   962: dup            
        //   963: ldc_w           "getType(...)"
        //   966: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   969: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.containsFunctionN:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   972: ifeq            925
        //   975: iconst_1       
        //   976: goto            980
        //   979: iconst_0       
        //   980: ifeq            987
        //   983: iconst_1       
        //   984: goto            988
        //   987: iconst_0       
        //   988: istore          containsFunctionN
        //   990: iload           containsFunctionN
        //   992: ifeq            1015
        //   995: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/deprecation/DescriptorBasedDeprecationInfoKt.getDEPRECATED_FUNCTION_KEY:()Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   998: new             Lkotlin/reflect/jvm/internal/impl/load/java/DeprecationCausedByFunctionNInfo;
        //  1001: dup            
        //  1002: aload_1         /* $this$enhanceSignature */
        //  1003: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //  1006: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/DeprecationCausedByFunctionNInfo.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)V
        //  1009: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //  1012: goto            1016
        //  1015: aconst_null    
        //  1016: astore          additionalUserData
        //  1018: aload           receiverTypeEnhancement
        //  1020: ifnonnull       1127
        //  1023: aload           returnTypeEnhancement
        //  1025: ifnonnull       1127
        //  1028: aload           valueParameterEnhancements
        //  1030: checkcast       Ljava/lang/Iterable;
        //  1033: astore          $this$any$iv
        //  1035: iconst_0       
        //  1036: istore          $i$f$any
        //  1038: aload           $this$any$iv
        //  1040: instanceof      Ljava/util/Collection;
        //  1043: ifeq            1063
        //  1046: aload           $this$any$iv
        //  1048: checkcast       Ljava/util/Collection;
        //  1051: invokeinterface java/util/Collection.isEmpty:()Z
        //  1056: ifeq            1063
        //  1059: iconst_0       
        //  1060: goto            1119
        //  1063: aload           $this$any$iv
        //  1065: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1070: astore          14
        //  1072: aload           14
        //  1074: invokeinterface java/util/Iterator.hasNext:()Z
        //  1079: ifeq            1118
        //  1082: aload           14
        //  1084: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1089: astore          element$iv
        //  1091: aload           element$iv
        //  1093: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1096: astore          it
        //  1098: iconst_0       
        //  1099: istore          $i$a$-any-SignatureEnhancement$enhanceSignature$2
        //  1101: aload           it
        //  1103: ifnull          1110
        //  1106: iconst_1       
        //  1107: goto            1111
        //  1110: iconst_0       
        //  1111: ifeq            1072
        //  1114: iconst_1       
        //  1115: goto            1119
        //  1118: iconst_0       
        //  1119: ifne            1127
        //  1122: aload           additionalUserData
        //  1124: ifnull          1378
        //  1127: aload_1         /* $this$enhanceSignature */
        //  1128: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //  1131: aload           receiverTypeEnhancement
        //  1133: dup            
        //  1134: ifnonnull       1161
        //  1137: pop            
        //  1138: aload_1         /* $this$enhanceSignature */
        //  1139: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //  1142: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getExtensionReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //  1147: dup            
        //  1148: ifnull          1159
        //  1151: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1156: goto            1161
        //  1159: pop            
        //  1160: aconst_null    
        //  1161: aload           valueParameterEnhancements
        //  1163: checkcast       Ljava/lang/Iterable;
        //  1166: astore          13
        //  1168: astore          27
        //  1170: astore          26
        //  1172: iconst_0       
        //  1173: istore          $i$f$mapIndexed
        //  1175: aload           $this$mapIndexed$iv
        //  1177: astore          15
        //  1179: new             Ljava/util/ArrayList;
        //  1182: dup            
        //  1183: aload           $this$mapIndexed$iv
        //  1185: bipush          10
        //  1187: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1190: invokespecial   java/util/ArrayList.<init>:(I)V
        //  1193: checkcast       Ljava/util/Collection;
        //  1196: astore          destination$iv$iv
        //  1198: iconst_0       
        //  1199: istore          $i$f$mapIndexedTo
        //  1201: iconst_0       
        //  1202: istore          index$iv$iv
        //  1204: aload           $this$mapIndexedTo$iv$iv
        //  1206: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1211: astore          19
        //  1213: aload           19
        //  1215: invokeinterface java/util/Iterator.hasNext:()Z
        //  1220: ifeq            1321
        //  1223: aload           19
        //  1225: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1230: astore          item$iv$iv
        //  1232: aload           destination$iv$iv
        //  1234: iload           index$iv$iv
        //  1236: iinc            index$iv$iv, 1
        //  1239: istore          21
        //  1241: iload           21
        //  1243: ifge            1249
        //  1246: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //  1249: iload           21
        //  1251: aload           item$iv$iv
        //  1253: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1256: astore          22
        //  1258: istore          23
        //  1260: astore          28
        //  1262: iconst_0       
        //  1263: istore          $i$a$-mapIndexed-SignatureEnhancement$enhanceSignature$3
        //  1265: aload           enhanced
        //  1267: dup            
        //  1268: ifnonnull       1308
        //  1271: pop            
        //  1272: aload_1         /* $this$enhanceSignature */
        //  1273: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //  1276: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getValueParameters:()Ljava/util/List;
        //  1281: iload           index
        //  1283: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //  1288: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //  1291: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1296: astore          25
        //  1298: aload           25
        //  1300: ldc_w           "getType(...)"
        //  1303: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1306: aload           25
        //  1308: nop            
        //  1309: aload           28
        //  1311: swap           
        //  1312: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //  1317: pop            
        //  1318: goto            1213
        //  1321: aload           destination$iv$iv
        //  1323: checkcast       Ljava/util/List;
        //  1326: nop            
        //  1327: astore          28
        //  1329: aload           26
        //  1331: aload           27
        //  1333: aload           28
        //  1335: aload           returnTypeEnhancement
        //  1337: dup            
        //  1338: ifnonnull       1355
        //  1341: pop            
        //  1342: aload_1         /* $this$enhanceSignature */
        //  1343: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //  1346: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //  1351: dup            
        //  1352: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //  1355: aload           additionalUserData
        //  1357: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor.enhance:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/Pair;)Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaCallableMemberDescriptor;
        //  1362: astore          12
        //  1364: aload           12
        //  1366: ldc_w           "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature"
        //  1369: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1372: aload           12
        //  1374: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //  1377: areturn        
        //  1378: aload_1         /* $this$enhanceSignature */
        //  1379: areturn        
        //    Signature:
        //  <D::Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;>(TD;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)TD;
        //    StackMapTable: 00 4B 09 21 FC 00 26 07 00 46 43 07 00 C7 41 01 13 40 07 00 11 FF 00 1F 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 02 07 00 02 07 00 11 FF 00 00 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 03 07 00 02 07 00 11 07 00 D4 FF 00 16 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 02 07 00 02 07 00 11 FF 00 00 00 05 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 00 03 07 00 02 07 00 11 07 00 E0 0B 40 07 00 EC FC 00 0F 07 00 EC 40 07 00 D6 FF 00 74 00 0D 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 07 00 EC 00 00 00 00 00 00 07 01 15 00 00 43 07 01 23 41 01 02 03 40 01 0D 0C FF 00 04 00 06 07 00 02 07 00 11 07 00 46 07 00 46 07 00 11 07 00 EC 00 01 07 01 15 42 07 01 15 41 07 01 15 03 40 07 01 15 FE 00 29 07 01 15 00 07 01 15 40 01 F9 00 5D 43 07 01 15 01 FF 00 1B 00 07 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 00 00 0A 40 01 FF 00 3A 00 0F 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 01 00 00 00 00 07 00 40 00 07 00 48 00 00 FF 00 3D 00 1B 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 01 00 00 00 00 07 00 40 00 07 00 48 00 07 00 E0 00 00 00 00 00 00 00 00 00 07 00 40 00 01 07 00 04 41 07 01 83 FF 00 27 00 0D 07 00 02 07 00 11 00 07 00 46 07 00 11 07 00 EC 07 01 15 00 00 00 00 00 07 00 40 00 00 FF 00 1E 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46 FF 00 00 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 8A FF 00 0E 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46 FF 00 03 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 8A FF 00 01 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 01 FF 00 08 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46 FF 00 02 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 07 01 15 00 07 00 5A 00 06 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 92 FF 00 0B 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 00 07 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 92 07 01 15 FF 00 01 00 09 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 00 07 07 00 02 07 00 11 07 00 75 01 07 00 46 07 01 92 07 01 83 FF 00 3D 00 0A 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 01 07 00 75 41 01 FD 00 39 00 07 00 33 FF 00 08 00 0E 07 00 02 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 00 00 07 00 48 00 00 FF 00 35 00 0A 00 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 00 40 01 02 03 40 01 1A 40 07 01 CA FE 00 2E 00 07 01 CA 07 00 33 FF 00 08 00 0F 00 07 00 11 00 00 00 07 00 EC 00 00 07 00 5A 07 00 EC 00 07 01 CA 00 00 07 00 48 00 00 25 40 01 F8 00 06 40 01 07 FF 00 1F 00 0C 00 07 00 11 00 00 00 00 00 00 07 00 5A 07 00 EC 00 07 01 CA 00 02 07 00 A1 07 01 B0 FF 00 01 00 0C 00 07 00 11 00 00 00 00 00 00 07 00 5A 07 00 EC 00 07 01 CA 00 02 07 00 A1 07 00 EC FF 00 33 00 1C 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 CA 00 00 00 00 07 00 40 00 01 07 00 48 00 00 00 00 00 00 07 00 A1 07 00 EC 00 00 FF 00 23 00 1C 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 CA 00 00 00 00 07 00 40 00 01 07 00 48 07 00 04 01 00 00 00 00 07 00 A1 07 00 EC 00 01 07 00 40 FF 00 3A 00 1D 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 CA 00 00 00 00 07 00 40 00 01 07 00 48 00 00 00 00 00 00 07 00 A1 07 00 EC 07 00 40 00 01 07 00 EC FF 00 0C 00 1C 00 07 00 11 00 00 00 00 00 00 00 07 00 EC 00 07 01 CA 00 00 00 00 07 00 40 00 00 00 00 00 00 00 00 00 07 00 A1 07 00 EC 00 00 FF 00 21 00 0C 00 00 00 00 00 00 00 00 00 00 00 07 01 CA 00 04 07 00 A1 07 00 EC 07 00 5A 07 00 EC FF 00 16 00 02 00 07 00 11 00 00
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
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* bounds */
        //     8: ldc_w           "bounds"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* context */
        //    15: ldc_w           "context"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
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
        //    42: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //    88: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    91: astore          11
        //    93: astore          13
        //    95: iconst_0       
        //    96: istore          $i$a$-map-SignatureEnhancement$enhanceTypeParameterBounds$1
        //    98: aload           bound
        //   100: getstatic       kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$3.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement$$Lambda$3;
        //   103: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.contains:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function1;)Z
        //   106: ifeq            114
        //   109: aload           bound
        //   111: goto            155
        //   114: aload_0         /* this */
        //   115: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;
        //   118: dup            
        //   119: aload_1         /* typeParameter */
        //   120: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
        //   123: iconst_0       
        //   124: aload_3         /* context */
        //   125: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   128: iconst_0       
        //   129: bipush          16
        //   131: aconst_null    
        //   132: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   135: aload           bound
        //   137: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   140: aconst_null    
        //   141: iconst_0       
        //   142: bipush          12
        //   144: aconst_null    
        //   145: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance$default:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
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
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 04 FF 00 41 00 0A 07 00 02 07 02 07 00 07 00 46 00 00 00 07 00 40 00 07 00 48 00 00 FF 00 30 00 0E 07 00 02 07 02 07 00 07 00 46 00 00 00 07 00 40 00 07 00 48 00 07 00 EC 00 07 00 40 00 00 FF 00 28 00 0E 07 00 02 07 02 07 00 07 00 46 00 00 00 07 00 40 00 07 00 48 00 00 00 07 00 40 00 01 07 00 EC FF 00 0B 00 08 00 00 00 00 00 00 00 07 00 40 00 00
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
        //     3: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;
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
        //    28: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getAnnotations:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    33: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.copyWithNewDefaultTypeQualifiers:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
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
        //    55: getstatic       kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.VALUE_PARAMETER:Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //    58: aload           predefined
        //    60: iload           ignoreDeclarationNullabilityAnnotations
        //    62: aload           collector
        //    64: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    67: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    StackMapTable: 00 02 FF 00 35 00 07 00 00 00 07 00 46 07 01 83 01 07 02 3A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 04 FF 00 01 00 07 00 00 00 00 07 01 83 01 07 02 3A 00 05 07 00 02 07 00 11 07 00 75 01 07 00 46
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
        //     1: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;
        //     4: dup            
        //     5: aload_2         /* typeContainer */
        //     6: iload_3         /* isCovariant */
        //     7: aload           containerContext
        //     9: aload           containerApplicabilityType
        //    11: iconst_0       
        //    12: bipush          16
        //    14: aconst_null    
        //    15: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    18: aload           collector
        //    20: aload_1         /* $this$enhance */
        //    21: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    26: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    29: aload_1         /* $this$enhance */
        //    30: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    35: dup            
        //    36: ldc_w           "getOverriddenDescriptors(...)"
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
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
        //    68: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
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
        //   114: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   117: astore          16
        //   119: astore          21
        //   121: iconst_0       
        //   122: istore          $i$a$-map-SignatureEnhancement$enhance$1
        //   124: aload           collector
        //   126: aload           it
        //   128: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   131: aload           it
        //   133: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   138: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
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
        //   173: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancement.enhance:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureParts;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Z)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   176: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;ZLkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;ZLkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;+Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    StackMapTable: 00 02 FF 00 5B 00 15 00 00 00 00 00 00 07 01 83 01 07 02 3A 00 00 00 07 00 40 00 07 00 48 00 00 00 07 00 02 07 02 14 07 00 EC 00 00 FF 00 3D 00 15 00 00 00 00 00 00 07 01 83 01 00 00 00 00 07 00 40 00 00 00 00 00 07 00 02 07 02 14 07 00 EC 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final KotlinType enhance(final SignatureParts $this$enhance, final KotlinType type, final List<? extends KotlinType> overrides, final TypeEnhancementInfo predefined, final boolean ignoreDeclarationNullabilityAnnotations) {
        final JavaTypeEnhancement $this$enhance_u24lambda_u2419 = this.typeEnhancement;
        final int n = 0;
        return $this$enhance_u24lambda_u2419.enhance(type, $this$enhance.computeIndexedQualifiers(type, overrides, predefined, ignoreDeclarationNullabilityAnnotations), $this$enhance.getSkipRawTypeArguments());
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
    
    private static final KotlinType enhanceSignature$lambda$9$lambda$8(final ValueParameterDescriptor $p, final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final KotlinType type = it.getValueParameters().get($p.getIndex()).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
    
    private static final KotlinType enhanceSignature$lambda$10(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final KotlinType returnType = it.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return returnType;
    }
    
    private static final boolean enhanceTypeParameterBounds$lambda$15$lambda$14(final UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof RawType;
    }
    
    private static final Boolean containsFunctionN$lambda$16(final UnwrappedType it) {
        final ClassifierDescriptor declarationDescriptor = it.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            return false;
        }
        final ClassifierDescriptor classifier = declarationDescriptor;
        return Intrinsics.areEqual(classifier.getName(), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME().shortName()) && Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(classifier), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME());
    }
}
