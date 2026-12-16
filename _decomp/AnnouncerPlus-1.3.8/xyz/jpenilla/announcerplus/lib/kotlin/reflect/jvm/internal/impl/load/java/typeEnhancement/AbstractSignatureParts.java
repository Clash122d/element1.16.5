// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractSignatureParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1#2:235\n1#2:258\n1#2:281\n774#3:236\n865#3,2:237\n1734#3,3:239\n1755#3,3:242\n1755#3,3:245\n1611#3,9:248\n1863#3:257\n1864#3:259\n1620#3:260\n1734#3,3:261\n1557#3:264\n1628#3,3:265\n1755#3,3:268\n1611#3,9:271\n1863#3:280\n1864#3:282\n1620#3:283\n1863#3,2:284\n3436#3,7:286\n*S KotlinDebug\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n*L\n162#1:258\n188#1:281\n90#1:236\n90#1:237,2\n159#1:239,3\n161#1:242,3\n162#1:245,3\n162#1:248,9\n162#1:257\n162#1:259\n162#1:260\n165#1:261,3\n175#1:264\n175#1:265,3\n183#1:268,3\n188#1:271,9\n188#1:280\n188#1:282\n188#1:283\n201#1:284,2\n215#1:286,7\n*E\n" })
public abstract class AbstractSignatureParts<TAnnotation>
{
    @NotNull
    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> getAnnotationTypeQualifierResolver();
    
    public abstract boolean getEnableImprovementsInStrictMode();
    
    @NotNull
    public abstract Iterable<TAnnotation> getContainerAnnotations();
    
    @NotNull
    public abstract AnnotationQualifierApplicabilityType getContainerApplicabilityType();
    
    @Nullable
    public abstract JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers();
    
    public abstract boolean getContainerIsVarargParameter();
    
    public abstract boolean isCovariant();
    
    public abstract boolean getSkipRawTypeArguments();
    
    @NotNull
    public abstract TypeSystemContext getTypeSystem();
    
    public boolean getForceOnlyHeadTypeConstructor() {
        return false;
    }
    
    public abstract boolean forceWarning(@NotNull final TAnnotation p0, @Nullable final KotlinTypeMarker p1);
    
    @NotNull
    public abstract Iterable<TAnnotation> getAnnotations(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    public abstract KotlinTypeMarker getEnhancedForWarnings(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    public abstract FqNameUnsafe getFqNameUnsafe(@NotNull final KotlinTypeMarker p0);
    
    public abstract boolean isEqual(@NotNull final KotlinTypeMarker p0, @NotNull final KotlinTypeMarker p1);
    
    public abstract boolean isArrayOrPrimitiveArray(@NotNull final KotlinTypeMarker p0);
    
    public abstract boolean isFromJava(@NotNull final TypeParameterMarker p0);
    
    public boolean isNotNullTypeParameterCompat(@NotNull final KotlinTypeMarker $this$isNotNullTypeParameterCompat) {
        Intrinsics.checkNotNullParameter($this$isNotNullTypeParameterCompat, "<this>");
        return false;
    }
    
    private final NullabilityQualifier getNullabilityQualifier(final KotlinTypeMarker $this$nullabilityQualifier) {
        final TypeSystemContext $this$_get_nullabilityQualifier__u24lambda_u240 = this.getTypeSystem();
        final int n = 0;
        return $this$_get_nullabilityQualifier__u24lambda_u240.isMarkedNullable($this$_get_nullabilityQualifier__u24lambda_u240.lowerBoundIfFlexible($this$nullabilityQualifier)) ? NullabilityQualifier.NULLABLE : ($this$_get_nullabilityQualifier__u24lambda_u240.isMarkedNullable($this$_get_nullabilityQualifier__u24lambda_u240.upperBoundIfFlexible($this$nullabilityQualifier)) ? null : NullabilityQualifier.NOT_NULL);
    }
    
    private final JavaTypeQualifiers extractQualifiers(final KotlinTypeMarker $this$extractQualifiers) {
        final NullabilityQualifier forErrors = this.getNullabilityQualifier($this$extractQualifiers);
        NullabilityQualifier nullabilityQualifier;
        if ((nullabilityQualifier = forErrors) == null) {
            final KotlinTypeMarker enhancedForWarnings = this.getEnhancedForWarnings($this$extractQualifiers);
            nullabilityQualifier = ((enhancedForWarnings != null) ? this.getNullabilityQualifier(enhancedForWarnings) : null);
        }
        final NullabilityQualifier forErrorsOrWarnings = nullabilityQualifier;
        final TypeSystemContext $this$extractQualifiers_u24lambda_u241 = this.getTypeSystem();
        final int n = 0;
        final MutabilityQualifier mutability = JavaToKotlinClassMap.INSTANCE.isReadOnly(this.getFqNameUnsafe($this$extractQualifiers_u24lambda_u241.lowerBoundIfFlexible($this$extractQualifiers))) ? MutabilityQualifier.READ_ONLY : (JavaToKotlinClassMap.INSTANCE.isMutable(this.getFqNameUnsafe($this$extractQualifiers_u24lambda_u241.upperBoundIfFlexible($this$extractQualifiers))) ? MutabilityQualifier.MUTABLE : null);
        final TypeSystemContext $this$extractQualifiers_u24lambda_u242 = this.getTypeSystem();
        final int n2 = 0;
        final boolean isNotNullTypeParameter = $this$extractQualifiers_u24lambda_u242.isDefinitelyNotNullType($this$extractQualifiers) || this.isNotNullTypeParameterCompat($this$extractQualifiers);
        return new JavaTypeQualifiers(forErrorsOrWarnings, mutability, isNotNullTypeParameter, forErrorsOrWarnings != forErrors);
    }
    
    private final JavaTypeQualifiers extractQualifiersFromAnnotations(final TypeAndDefaultQualifiers $this$extractQualifiersFromAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //     4: ifnonnull       49
        //     7: aload_0         /* this */
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getTypeSystem:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //    11: astore_3        /* $this$extractQualifiersFromAnnotations_u24lambda_u243 */
        //    12: iconst_0       
        //    13: istore          $i$a$-with-AbstractSignatureParts$extractQualifiersFromAnnotations$1
        //    15: aload_1         /* $this$extractQualifiersFromAnnotations */
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getTypeParameterForArgument:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //    19: dup            
        //    20: ifnull          33
        //    23: aload_3         /* $this$extractQualifiersFromAnnotations_u24lambda_u243 */
        //    24: swap           
        //    25: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getVariance:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //    30: goto            35
        //    33: pop            
        //    34: aconst_null    
        //    35: nop            
        //    36: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance.IN:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeVariance;
        //    39: if_acmpne       49
        //    42: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers$Companion;
        //    45: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers$Companion.getNONE:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //    48: areturn        
        //    49: aload_1         /* $this$extractQualifiersFromAnnotations */
        //    50: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getTypeParameterForArgument:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //    53: ifnonnull       60
        //    56: iconst_1       
        //    57: goto            61
        //    60: iconst_0       
        //    61: istore_2        /* isHeadTypeConstructor */
        //    62: aload_1         /* $this$extractQualifiersFromAnnotations */
        //    63: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    66: dup            
        //    67: ifnull          79
        //    70: aload_0         /* this */
        //    71: swap           
        //    72: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Ljava/lang/Iterable;
        //    75: dup            
        //    76: ifnonnull       86
        //    79: pop            
        //    80: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    83: checkcast       Ljava/lang/Iterable;
        //    86: astore_3        /* typeAnnotations */
        //    87: aload_0         /* this */
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getTypeSystem:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //    91: astore          $this$extractQualifiersFromAnnotations_u24lambda_u244
        //    93: iconst_0       
        //    94: istore          $i$a$-with-AbstractSignatureParts$extractQualifiersFromAnnotations$typeParameterUse$1
        //    96: aload_1         /* $this$extractQualifiersFromAnnotations */
        //    97: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   100: dup            
        //   101: ifnull          127
        //   104: aload           $this$extractQualifiersFromAnnotations_u24lambda_u244
        //   106: swap           
        //   107: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //   112: dup            
        //   113: ifnull          127
        //   116: aload           $this$extractQualifiersFromAnnotations_u24lambda_u244
        //   118: swap           
        //   119: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getTypeParameterClassifier:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //   124: goto            129
        //   127: pop            
        //   128: aconst_null    
        //   129: nop            
        //   130: astore          typeParameterUse
        //   132: aload_0         /* this */
        //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getContainerApplicabilityType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   136: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   139: if_acmpne       146
        //   142: iconst_1       
        //   143: goto            147
        //   146: iconst_0       
        //   147: istore          typeParameterBounds
        //   149: nop            
        //   150: iload_2         /* isHeadTypeConstructor */
        //   151: ifne            158
        //   154: aload_3         /* typeAnnotations */
        //   155: goto            326
        //   158: iload           typeParameterBounds
        //   160: ifne            315
        //   163: aload_0         /* this */
        //   164: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getEnableImprovementsInStrictMode:()Z
        //   167: ifeq            315
        //   170: aload_1         /* $this$extractQualifiersFromAnnotations */
        //   171: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   174: dup            
        //   175: ifnull          195
        //   178: aload_0         /* this */
        //   179: swap           
        //   180: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.isArrayOrPrimitiveArray:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   183: iconst_1       
        //   184: if_icmpne       191
        //   187: iconst_1       
        //   188: goto            197
        //   191: iconst_0       
        //   192: goto            197
        //   195: pop            
        //   196: iconst_0       
        //   197: ifeq            315
        //   200: aload_0         /* this */
        //   201: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getContainerAnnotations:()Ljava/lang/Iterable;
        //   204: astore          $this$filter$iv
        //   206: iconst_0       
        //   207: istore          $i$f$filter
        //   209: aload           $this$filter$iv
        //   211: astore          9
        //   213: new             Ljava/util/ArrayList;
        //   216: dup            
        //   217: invokespecial   java/util/ArrayList.<init>:()V
        //   220: checkcast       Ljava/util/Collection;
        //   223: astore          destination$iv$iv
        //   225: iconst_0       
        //   226: istore          $i$f$filterTo
        //   228: aload           $this$filterTo$iv$iv
        //   230: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   235: astore          12
        //   237: aload           12
        //   239: invokeinterface java/util/Iterator.hasNext:()Z
        //   244: ifeq            296
        //   247: aload           12
        //   249: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   254: astore          element$iv$iv
        //   256: aload           element$iv$iv
        //   258: astore          it
        //   260: iconst_0       
        //   261: istore          $i$a$-filter-AbstractSignatureParts$extractQualifiersFromAnnotations$composedAnnotation$1
        //   263: aload_0         /* this */
        //   264: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getAnnotationTypeQualifierResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver;
        //   267: aload           it
        //   269: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.isTypeUseAnnotation:(Ljava/lang/Object;)Z
        //   272: ifne            279
        //   275: iconst_1       
        //   276: goto            280
        //   279: iconst_0       
        //   280: ifeq            237
        //   283: aload           destination$iv$iv
        //   285: aload           element$iv$iv
        //   287: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   292: pop            
        //   293: goto            237
        //   296: aload           destination$iv$iv
        //   298: checkcast       Ljava/util/List;
        //   301: nop            
        //   302: checkcast       Ljava/util/Collection;
        //   305: aload_3         /* typeAnnotations */
        //   306: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   309: checkcast       Ljava/lang/Iterable;
        //   312: goto            326
        //   315: aload_0         /* this */
        //   316: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getContainerAnnotations:()Ljava/lang/Iterable;
        //   319: aload_3         /* typeAnnotations */
        //   320: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
        //   323: checkcast       Ljava/lang/Iterable;
        //   326: astore          composedAnnotation
        //   328: aload_0         /* this */
        //   329: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getAnnotationTypeQualifierResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver;
        //   332: aload           composedAnnotation
        //   334: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.extractMutability:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //   337: astore          annotationsMutability
        //   339: aload_0         /* this */
        //   340: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getAnnotationTypeQualifierResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver;
        //   343: aload           composedAnnotation
        //   345: aload_0         /* this */
        //   346: aload_1         /* $this$extractQualifiersFromAnnotations */
        //   347: astore          19
        //   349: astore          20
        //   351: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$$Lambda$0;
        //   354: dup            
        //   355: aload           20
        //   357: aload           19
        //   359: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers;)V
        //   362: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.extractNullability:(Ljava/lang/Iterable;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   365: astore          annotationsNullability
        //   367: aload           annotationsNullability
        //   369: ifnull          413
        //   372: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   375: dup            
        //   376: aload           annotationsNullability
        //   378: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.getQualifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   381: aload           annotationsMutability
        //   383: aload           annotationsNullability
        //   385: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.getQualifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   388: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   391: if_acmpne       403
        //   394: aload           typeParameterUse
        //   396: ifnull          403
        //   399: iconst_1       
        //   400: goto            404
        //   403: iconst_0       
        //   404: aload           annotationsNullability
        //   406: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.isForWarningOnly:()Z
        //   409: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZ)V
        //   412: areturn        
        //   413: nop            
        //   414: iload_2         /* isHeadTypeConstructor */
        //   415: ifne            423
        //   418: iload           typeParameterBounds
        //   420: ifeq            430
        //   423: aload_0         /* this */
        //   424: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getContainerApplicabilityType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   427: goto            433
        //   430: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.TYPE_USE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   433: astore          applicabilityType
        //   435: aload_1         /* $this$extractQualifiersFromAnnotations */
        //   436: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getDefaultQualifiers:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;
        //   439: dup            
        //   440: ifnull          451
        //   443: aload           applicabilityType
        //   445: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDefaultQualifiers;
        //   448: goto            453
        //   451: pop            
        //   452: aconst_null    
        //   453: astore          defaultTypeQualifier
        //   455: aload           typeParameterUse
        //   457: dup            
        //   458: ifnull          469
        //   461: aload_0         /* this */
        //   462: swap           
        //   463: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getBoundsNullability:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   466: goto            471
        //   469: pop            
        //   470: aconst_null    
        //   471: astore          referencedParameterBoundsNullability
        //   473: aload_0         /* this */
        //   474: aload           referencedParameterBoundsNullability
        //   476: aload           defaultTypeQualifier
        //   478: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getDefaultNullability:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDefaultQualifiers;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   481: astore          defaultNullability
        //   483: aload           referencedParameterBoundsNullability
        //   485: dup            
        //   486: ifnull          495
        //   489: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.getQualifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   492: goto            497
        //   495: pop            
        //   496: aconst_null    
        //   497: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   500: if_acmpeq       534
        //   503: aload           typeParameterUse
        //   505: ifnull          538
        //   508: aload           defaultTypeQualifier
        //   510: dup            
        //   511: ifnull          529
        //   514: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDefaultQualifiers.getDefinitelyNotNull:()Z
        //   517: iconst_1       
        //   518: if_icmpne       525
        //   521: iconst_1       
        //   522: goto            531
        //   525: iconst_0       
        //   526: goto            531
        //   529: pop            
        //   530: iconst_0       
        //   531: ifeq            538
        //   534: iconst_1       
        //   535: goto            539
        //   538: iconst_0       
        //   539: istore          definitelyNotNull
        //   541: aload_1         /* $this$extractQualifiersFromAnnotations */
        //   542: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getTypeParameterForArgument:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //   545: astore          15
        //   547: aload           15
        //   549: ifnull          602
        //   552: aload_0         /* this */
        //   553: aload           15
        //   555: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getBoundsNullability:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   558: astore          16
        //   560: aload           16
        //   562: ifnull          602
        //   565: aload           16
        //   567: astore          it
        //   569: iconst_0       
        //   570: istore          $i$a$-let-AbstractSignatureParts$extractQualifiersFromAnnotations$substitutedParameterBoundsNullability$1
        //   572: aload           it
        //   574: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.getQualifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   577: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   580: if_acmpne       597
        //   583: aload           it
        //   585: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.FORCE_FLEXIBILITY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   588: iconst_0       
        //   589: iconst_2       
        //   590: aconst_null    
        //   591: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.copy$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   594: goto            599
        //   597: aload           it
        //   599: goto            603
        //   602: aconst_null    
        //   603: astore          substitutedParameterBoundsNullability
        //   605: aload_0         /* this */
        //   606: aload           substitutedParameterBoundsNullability
        //   608: aload           defaultNullability
        //   610: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.mostSpecific:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   613: astore          result
        //   615: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   618: dup            
        //   619: aload           result
        //   621: dup            
        //   622: ifnull          631
        //   625: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.getQualifier:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   628: goto            633
        //   631: pop            
        //   632: aconst_null    
        //   633: aload           annotationsMutability
        //   635: iload           definitelyNotNull
        //   637: aload           result
        //   639: dup            
        //   640: ifnull          658
        //   643: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.isForWarningOnly:()Z
        //   646: iconst_1       
        //   647: if_icmpne       654
        //   650: iconst_1       
        //   651: goto            660
        //   654: iconst_0       
        //   655: goto            660
        //   658: pop            
        //   659: iconst_0       
        //   660: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;ZZ)V
        //   663: areturn        
        //    StackMapTable: 00 30 61 07 00 A7 41 07 00 A9 0D 0A 40 01 FF 00 11 00 03 07 00 02 07 00 0B 01 00 01 07 00 05 46 07 00 BE FF 00 28 00 04 07 00 02 07 00 0B 01 07 00 BE 00 01 07 00 05 41 07 00 A7 FC 00 10 07 00 A7 40 01 FC 00 0A 01 20 43 07 00 5C 41 01 FF 00 27 00 0D 07 00 02 07 00 0B 01 07 00 BE 07 00 A7 01 00 00 00 00 07 00 D9 00 07 00 DF 00 00 FC 00 29 07 00 05 40 01 F8 00 0F FF 00 12 00 06 07 00 02 07 00 0B 01 07 00 BE 07 00 A7 01 00 00 FF 00 0A 00 06 07 00 02 07 00 0B 01 00 07 00 A7 01 00 01 07 00 BE FF 00 4C 00 09 00 00 00 00 00 00 00 00 07 01 09 00 04 08 01 74 08 01 74 07 00 56 07 00 7B FF 00 00 00 09 00 00 00 00 00 00 00 00 07 01 09 00 05 08 01 74 08 01 74 07 00 56 07 00 7B 01 FF 00 08 00 08 07 00 02 07 00 0B 01 00 07 00 A7 01 00 07 00 7B 00 00 FF 00 09 00 08 07 00 02 07 00 0B 00 00 07 00 A7 00 00 07 00 7B 00 00 06 42 07 00 CA 51 07 01 18 41 07 01 1E FF 00 0F 00 0B 07 00 02 07 00 0B 00 00 07 00 A7 00 00 07 00 7B 00 00 07 01 1E 00 01 07 00 A7 41 07 01 09 FF 00 17 00 0D 07 00 02 07 00 0B 00 00 07 00 A7 00 00 07 00 7B 00 00 07 01 1E 00 07 01 09 00 01 07 01 09 41 07 00 56 FF 00 1B 00 0D 07 00 02 07 00 0B 00 00 00 00 00 07 00 7B 00 00 00 00 07 01 09 00 00 43 07 01 1E 41 01 02 03 40 01 FF 00 39 00 12 07 00 02 00 00 00 00 00 00 07 00 7B 00 00 00 00 07 01 09 01 00 00 00 07 01 09 00 00 FF 00 01 00 0E 07 00 02 00 00 00 00 00 00 07 00 7B 00 00 00 00 07 01 09 01 00 01 07 01 09 02 40 07 01 09 FF 00 1B 00 10 00 00 00 00 00 00 00 07 00 7B 00 00 00 00 00 01 00 07 01 09 00 03 08 02 67 08 02 67 07 01 09 FF 00 01 00 10 00 00 00 00 00 00 00 07 00 7B 00 00 00 00 00 01 00 07 01 09 00 03 08 02 67 08 02 67 07 00 56 FF 00 14 00 00 00 05 08 02 67 08 02 67 07 00 56 07 00 7B 01 FF 00 03 00 00 00 06 08 02 67 08 02 67 07 00 56 07 00 7B 01 07 01 09 FF 00 01 00 00 00 06 08 02 67 08 02 67 07 00 56 07 00 7B 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    protected abstract NullabilityQualifierWithMigrationStatus getDefaultNullability(@Nullable final NullabilityQualifierWithMigrationStatus p0, @Nullable final JavaDefaultQualifiers p1);
    
    private final NullabilityQualifierWithMigrationStatus mostSpecific(final NullabilityQualifierWithMigrationStatus a, final NullabilityQualifierWithMigrationStatus b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        if (a.isForWarningOnly() && !b.isForWarningOnly()) {
            return b;
        }
        if (!a.isForWarningOnly() && b.isForWarningOnly()) {
            return a;
        }
        if (a.getQualifier().compareTo((NullabilityQualifier)b.getQualifier()) < 0) {
            return b;
        }
        if (a.getQualifier().compareTo((NullabilityQualifier)b.getQualifier()) > 0) {
            return a;
        }
        return b;
    }
    
    private final NullabilityQualifierWithMigrationStatus getBoundsNullability(final TypeParameterMarker $this$boundsNullability) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getTypeSystem:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext;
        //     4: astore_2        /* $this$_get_boundsNullability__u24lambda_u2413 */
        //     5: iconst_0       
        //     6: istore_3        /* $i$a$-with-AbstractSignatureParts$boundsNullability$1 */
        //     7: aload_0         /* this */
        //     8: aload_1         /* $this$boundsNullability */
        //     9: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.isFromJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Z
        //    12: ifne            17
        //    15: aconst_null    
        //    16: areturn        
        //    17: aload_2         /* $this$_get_boundsNullability__u24lambda_u2413 */
        //    18: aload_1         /* $this$boundsNullability */
        //    19: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getUpperBounds:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)Ljava/util/List;
        //    24: astore          bounds
        //    26: nop            
        //    27: aload           bounds
        //    29: checkcast       Ljava/lang/Iterable;
        //    32: astore          $this$all$iv
        //    34: iconst_0       
        //    35: istore          $i$f$all
        //    37: aload           $this$all$iv
        //    39: instanceof      Ljava/util/Collection;
        //    42: ifeq            62
        //    45: aload           $this$all$iv
        //    47: checkcast       Ljava/util/Collection;
        //    50: invokeinterface java/util/Collection.isEmpty:()Z
        //    55: ifeq            62
        //    58: iconst_1       
        //    59: goto            116
        //    62: aload           $this$all$iv
        //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    69: astore          7
        //    71: aload           7
        //    73: invokeinterface java/util/Iterator.hasNext:()Z
        //    78: ifeq            115
        //    81: aload           7
        //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    88: astore          element$iv
        //    90: aload           element$iv
        //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    95: astore          it
        //    97: iconst_0       
        //    98: istore          $i$a$-all-AbstractSignatureParts$boundsNullability$1$enhancedBounds$1
        //   100: aload_2         /* $this$_get_boundsNullability__u24lambda_u2413 */
        //   101: aload           it
        //   103: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   108: ifne            71
        //   111: iconst_0       
        //   112: goto            116
        //   115: iconst_1       
        //   116: ifeq            121
        //   119: aconst_null    
        //   120: areturn        
        //   121: aload           bounds
        //   123: checkcast       Ljava/lang/Iterable;
        //   126: astore          $this$any$iv
        //   128: iconst_0       
        //   129: istore          $i$f$any
        //   131: aload           $this$any$iv
        //   133: instanceof      Ljava/util/Collection;
        //   136: ifeq            156
        //   139: aload           $this$any$iv
        //   141: checkcast       Ljava/util/Collection;
        //   144: invokeinterface java/util/Collection.isEmpty:()Z
        //   149: ifeq            156
        //   152: iconst_0       
        //   153: goto            216
        //   156: aload           $this$any$iv
        //   158: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   163: astore          7
        //   165: aload           7
        //   167: invokeinterface java/util/Iterator.hasNext:()Z
        //   172: ifeq            215
        //   175: aload           7
        //   177: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   182: astore          element$iv
        //   184: aload           element$iv
        //   186: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   189: astore          it
        //   191: iconst_0       
        //   192: istore          $i$a$-any-AbstractSignatureParts$boundsNullability$1$enhancedBounds$2
        //   194: aload_0         /* this */
        //   195: aload           it
        //   197: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getNullabilityQualifier:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   200: ifnull          207
        //   203: iconst_1       
        //   204: goto            208
        //   207: iconst_0       
        //   208: ifeq            165
        //   211: iconst_1       
        //   212: goto            216
        //   215: iconst_0       
        //   216: ifeq            224
        //   219: aload           bounds
        //   221: goto            448
        //   224: aload           bounds
        //   226: checkcast       Ljava/lang/Iterable;
        //   229: astore          $this$any$iv
        //   231: iconst_0       
        //   232: istore          $i$f$any
        //   234: aload           $this$any$iv
        //   236: instanceof      Ljava/util/Collection;
        //   239: ifeq            259
        //   242: aload           $this$any$iv
        //   244: checkcast       Ljava/util/Collection;
        //   247: invokeinterface java/util/Collection.isEmpty:()Z
        //   252: ifeq            259
        //   255: iconst_0       
        //   256: goto            319
        //   259: aload           $this$any$iv
        //   261: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   266: astore          7
        //   268: aload           7
        //   270: invokeinterface java/util/Iterator.hasNext:()Z
        //   275: ifeq            318
        //   278: aload           7
        //   280: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   285: astore          element$iv
        //   287: aload           element$iv
        //   289: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   292: astore          it
        //   294: iconst_0       
        //   295: istore          $i$a$-any-AbstractSignatureParts$boundsNullability$1$enhancedBounds$3
        //   297: aload_0         /* this */
        //   298: aload           it
        //   300: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getEnhancedForWarnings:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   303: ifnull          310
        //   306: iconst_1       
        //   307: goto            311
        //   310: iconst_0       
        //   311: ifeq            268
        //   314: iconst_1       
        //   315: goto            319
        //   318: iconst_0       
        //   319: ifeq            446
        //   322: aload           bounds
        //   324: checkcast       Ljava/lang/Iterable;
        //   327: astore          $this$mapNotNull$iv
        //   329: iconst_0       
        //   330: istore          $i$f$mapNotNull
        //   332: aload           $this$mapNotNull$iv
        //   334: astore          7
        //   336: new             Ljava/util/ArrayList;
        //   339: dup            
        //   340: invokespecial   java/util/ArrayList.<init>:()V
        //   343: checkcast       Ljava/util/Collection;
        //   346: astore          destination$iv$iv
        //   348: iconst_0       
        //   349: istore          $i$f$mapNotNullTo
        //   351: aload           $this$mapNotNullTo$iv$iv
        //   353: astore          $this$forEach$iv$iv$iv
        //   355: iconst_0       
        //   356: istore          $i$f$forEach
        //   358: aload           $this$forEach$iv$iv$iv
        //   360: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   365: astore          12
        //   367: aload           12
        //   369: invokeinterface java/util/Iterator.hasNext:()Z
        //   374: ifeq            436
        //   377: aload           12
        //   379: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   384: astore          element$iv$iv$iv
        //   386: aload           element$iv$iv$iv
        //   388: astore          element$iv$iv
        //   390: iconst_0       
        //   391: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   393: aload           element$iv$iv
        //   395: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   398: astore          it
        //   400: iconst_0       
        //   401: istore          $i$a$-mapNotNull-AbstractSignatureParts$boundsNullability$1$enhancedBounds$4
        //   403: aload_0         /* this */
        //   404: aload           it
        //   406: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getEnhancedForWarnings:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   409: dup            
        //   410: ifnull          431
        //   413: astore          it$iv$iv
        //   415: iconst_0       
        //   416: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   418: aload           destination$iv$iv
        //   420: aload           it$iv$iv
        //   422: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   427: pop            
        //   428: goto            432
        //   431: pop            
        //   432: nop            
        //   433: goto            367
        //   436: nop            
        //   437: aload           destination$iv$iv
        //   439: checkcast       Ljava/util/List;
        //   442: nop            
        //   443: goto            448
        //   446: aconst_null    
        //   447: areturn        
        //   448: astore          enhancedBounds
        //   450: aload           enhancedBounds
        //   452: checkcast       Ljava/lang/Iterable;
        //   455: astore          $this$all$iv
        //   457: iconst_0       
        //   458: istore          $i$f$all
        //   460: aload           $this$all$iv
        //   462: instanceof      Ljava/util/Collection;
        //   465: ifeq            485
        //   468: aload           $this$all$iv
        //   470: checkcast       Ljava/util/Collection;
        //   473: invokeinterface java/util/Collection.isEmpty:()Z
        //   478: ifeq            485
        //   481: iconst_1       
        //   482: goto            539
        //   485: aload           $this$all$iv
        //   487: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   492: astore          8
        //   494: aload           8
        //   496: invokeinterface java/util/Iterator.hasNext:()Z
        //   501: ifeq            538
        //   504: aload           8
        //   506: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   511: astore          element$iv
        //   513: aload           element$iv
        //   515: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   518: astore          it
        //   520: iconst_0       
        //   521: istore          $i$a$-all-AbstractSignatureParts$boundsNullability$1$qualifier$1
        //   523: aload_2         /* $this$_get_boundsNullability__u24lambda_u2413 */
        //   524: aload           it
        //   526: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isNullableType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   531: ifne            494
        //   534: iconst_0       
        //   535: goto            539
        //   538: iconst_1       
        //   539: ifeq            548
        //   542: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NULLABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   545: goto            551
        //   548: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier.NOT_NULL:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;
        //   551: astore          qualifier
        //   553: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //   556: dup            
        //   557: aload           qualifier
        //   559: aload           enhancedBounds
        //   561: aload           bounds
        //   563: if_acmpeq       570
        //   566: iconst_1       
        //   567: goto            571
        //   570: iconst_0       
        //   571: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifier;Z)V
        //   574: areturn        
        //    StackMapTable: 00 21 FC 00 11 07 00 4C FF 00 2C 00 06 07 00 02 00 07 00 4C 00 07 00 F3 07 00 BE 00 00 FF 00 08 00 08 07 00 02 00 07 00 4C 00 07 00 F3 00 00 07 00 DF 00 00 F8 00 2B 40 01 04 FC 00 22 07 00 BE FF 00 08 00 08 07 00 02 00 07 00 4C 00 07 00 F3 00 00 07 00 DF 00 00 29 40 01 F8 00 06 40 01 07 FC 00 22 07 00 BE FF 00 08 00 08 07 00 02 00 07 00 4C 00 07 00 F3 00 00 07 00 DF 00 00 29 40 01 F8 00 06 40 01 FF 00 2F 00 0D 07 00 02 00 07 00 4C 00 07 00 F3 00 00 00 07 00 D9 00 00 00 07 00 DF 00 00 F7 00 3F 07 00 5C 00 FF 00 03 00 09 00 00 07 00 4C 00 07 00 F3 00 00 00 07 00 D9 00 00 FF 00 09 00 00 00 00 FF 00 01 00 05 00 00 07 00 4C 00 07 00 F3 00 01 07 00 F3 FF 00 24 00 15 00 00 07 00 4C 00 07 00 F3 00 07 00 BE 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 F3 00 00 FF 00 08 00 15 00 00 07 00 4C 00 07 00 F3 00 00 00 07 00 DF 00 00 00 00 00 00 00 00 00 00 00 07 00 F3 00 00 FF 00 2B 00 15 00 00 00 00 07 00 F3 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 F3 00 00 40 01 08 42 07 00 56 FF 00 12 00 00 00 03 08 02 29 08 02 29 07 00 56 FF 00 00 00 00 00 04 08 02 29 08 02 29 07 00 56 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Function1<Integer, JavaTypeQualifiers> computeIndexedQualifiers(@NotNull final KotlinTypeMarker $this$computeIndexedQualifiers, @NotNull final Iterable<? extends KotlinTypeMarker> overrides, @Nullable final TypeEnhancementInfo predefined, final boolean ignoreDeclarationNullabilityAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* overrides */
        //     7: ldc_w           "overrides"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_0         /* this */
        //    14: aload_1         /* $this$computeIndexedQualifiers */
        //    15: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.toIndexed:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Ljava/util/List;
        //    18: astore          indexedThisType
        //    20: aload_2         /* overrides */
        //    21: astore          $this$map$iv
        //    23: iconst_0       
        //    24: istore          $i$f$map
        //    26: aload           $this$map$iv
        //    28: astore          9
        //    30: new             Ljava/util/ArrayList;
        //    33: dup            
        //    34: aload           $this$map$iv
        //    36: bipush          10
        //    38: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    41: invokespecial   java/util/ArrayList.<init>:(I)V
        //    44: checkcast       Ljava/util/Collection;
        //    47: astore          destination$iv$iv
        //    49: iconst_0       
        //    50: istore          $i$f$mapTo
        //    52: aload           $this$mapTo$iv$iv
        //    54: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    59: astore          12
        //    61: aload           12
        //    63: invokeinterface java/util/Iterator.hasNext:()Z
        //    68: ifeq            112
        //    71: aload           12
        //    73: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    78: astore          item$iv$iv
        //    80: aload           destination$iv$iv
        //    82: aload           item$iv$iv
        //    84: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    87: astore          14
        //    89: astore          30
        //    91: iconst_0       
        //    92: istore          $i$a$-map-AbstractSignatureParts$computeIndexedQualifiers$indexedFromSupertypes$1
        //    94: aload_0         /* this */
        //    95: aload           it
        //    97: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.toIndexed:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Ljava/util/List;
        //   100: aload           30
        //   102: swap           
        //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            61
        //   112: aload           destination$iv$iv
        //   114: checkcast       Ljava/util/List;
        //   117: nop            
        //   118: astore          indexedFromSupertypes
        //   120: aload_0         /* this */
        //   121: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getForceOnlyHeadTypeConstructor:()Z
        //   124: ifne            229
        //   127: aload_0         /* this */
        //   128: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.isCovariant:()Z
        //   131: ifeq            233
        //   134: aload_2         /* overrides */
        //   135: astore          $this$any$iv
        //   137: iconst_0       
        //   138: istore          $i$f$any
        //   140: aload           $this$any$iv
        //   142: instanceof      Ljava/util/Collection;
        //   145: ifeq            165
        //   148: aload           $this$any$iv
        //   150: checkcast       Ljava/util/Collection;
        //   153: invokeinterface java/util/Collection.isEmpty:()Z
        //   158: ifeq            165
        //   161: iconst_0       
        //   162: goto            226
        //   165: aload           $this$any$iv
        //   167: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   172: astore          10
        //   174: aload           10
        //   176: invokeinterface java/util/Iterator.hasNext:()Z
        //   181: ifeq            225
        //   184: aload           10
        //   186: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   191: astore          element$iv
        //   193: aload           element$iv
        //   195: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   198: astore          it
        //   200: iconst_0       
        //   201: istore          $i$a$-any-AbstractSignatureParts$computeIndexedQualifiers$onlyHeadTypeConstructor$1
        //   203: aload_0         /* this */
        //   204: aload_1         /* $this$computeIndexedQualifiers */
        //   205: aload           it
        //   207: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.isEqual:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //   210: ifne            217
        //   213: iconst_1       
        //   214: goto            218
        //   217: iconst_0       
        //   218: ifeq            174
        //   221: iconst_1       
        //   222: goto            226
        //   225: iconst_0       
        //   226: ifeq            233
        //   229: iconst_1       
        //   230: goto            234
        //   233: iconst_0       
        //   234: istore          onlyHeadTypeConstructor
        //   236: iload           onlyHeadTypeConstructor
        //   238: ifeq            245
        //   241: iconst_1       
        //   242: goto            252
        //   245: aload           indexedThisType
        //   247: invokeinterface java/util/List.size:()I
        //   252: istore          treeSize
        //   254: iconst_0       
        //   255: istore          10
        //   257: iload           treeSize
        //   259: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   262: astore          11
        //   264: iload           10
        //   266: iload           treeSize
        //   268: if_icmpge       510
        //   271: iload           10
        //   273: istore          12
        //   275: aload           11
        //   277: iload           12
        //   279: aload_0         /* this */
        //   280: aload           indexedThisType
        //   282: iload           12
        //   284: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   289: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers;
        //   292: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.extractQualifiersFromAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   295: astore          qualifiers
        //   297: aload           indexedFromSupertypes
        //   299: checkcast       Ljava/lang/Iterable;
        //   302: astore          15
        //   304: istore          31
        //   306: astore          30
        //   308: iconst_0       
        //   309: istore          $i$f$mapNotNull
        //   311: aload           $this$mapNotNull$iv
        //   313: astore          17
        //   315: new             Ljava/util/ArrayList;
        //   318: dup            
        //   319: invokespecial   java/util/ArrayList.<init>:()V
        //   322: checkcast       Ljava/util/Collection;
        //   325: astore          destination$iv$iv
        //   327: iconst_0       
        //   328: istore          $i$f$mapNotNullTo
        //   330: aload           $this$mapNotNullTo$iv$iv
        //   332: astore          $this$forEach$iv$iv$iv
        //   334: iconst_0       
        //   335: istore          $i$f$forEach
        //   337: aload           $this$forEach$iv$iv$iv
        //   339: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   344: astore          22
        //   346: aload           22
        //   348: invokeinterface java/util/Iterator.hasNext:()Z
        //   353: ifeq            440
        //   356: aload           22
        //   358: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   363: astore          element$iv$iv$iv
        //   365: aload           element$iv$iv$iv
        //   367: astore          element$iv$iv
        //   369: iconst_0       
        //   370: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   372: aload           element$iv$iv
        //   374: checkcast       Ljava/util/List;
        //   377: astore          it
        //   379: iconst_0       
        //   380: istore          $i$a$-mapNotNull-AbstractSignatureParts$computeIndexedQualifiers$computedResult$1$superQualifiers$1
        //   382: aload           it
        //   384: iload           12
        //   386: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
        //   389: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers;
        //   392: dup            
        //   393: ifnull          411
        //   396: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   399: dup            
        //   400: ifnull          411
        //   403: aload_0         /* this */
        //   404: swap           
        //   405: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.extractQualifiers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   408: goto            413
        //   411: pop            
        //   412: aconst_null    
        //   413: dup            
        //   414: ifnull          435
        //   417: astore          it$iv$iv
        //   419: iconst_0       
        //   420: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   422: aload           destination$iv$iv
        //   424: aload           it$iv$iv
        //   426: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   431: pop            
        //   432: goto            436
        //   435: pop            
        //   436: nop            
        //   437: goto            346
        //   440: nop            
        //   441: aload           destination$iv$iv
        //   443: checkcast       Ljava/util/List;
        //   446: nop            
        //   447: astore          32
        //   449: aload           30
        //   451: iload           31
        //   453: aload           32
        //   455: astore          superQualifiers
        //   457: aload           qualifiers
        //   459: aload           superQualifiers
        //   461: checkcast       Ljava/util/Collection;
        //   464: iload           12
        //   466: ifne            480
        //   469: aload_0         /* this */
        //   470: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.isCovariant:()Z
        //   473: ifeq            480
        //   476: iconst_1       
        //   477: goto            481
        //   480: iconst_0       
        //   481: iload           12
        //   483: ifne            497
        //   486: aload_0         /* this */
        //   487: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getContainerIsVarargParameter:()Z
        //   490: ifeq            497
        //   493: iconst_1       
        //   494: goto            498
        //   497: iconst_0       
        //   498: iload           ignoreDeclarationNullabilityAnnotations
        //   500: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementUtilsKt.computeQualifiersForOverride:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;Ljava/util/Collection;ZZZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
        //   503: aastore        
        //   504: iinc            10, 1
        //   507: goto            264
        //   510: aload           11
        //   512: astore          computedResult
        //   514: aload_3         /* predefined */
        //   515: aload           computedResult
        //   517: astore          33
        //   519: astore          34
        //   521: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$$Lambda$1;
        //   524: dup            
        //   525: aload           34
        //   527: aload           33
        //   529: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$$Lambda$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;)V
        //   532: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Ljava/lang/Iterable<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<Ljava/lang/Integer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;>;
        //    StackMapTable: 00 19 FF 00 3D 00 0D 07 00 02 07 00 5C 07 00 BE 07 01 9E 01 07 00 F3 00 00 00 00 07 00 D9 00 07 00 DF 00 00 F9 00 32 FF 00 34 00 09 07 00 02 07 00 5C 00 07 01 9E 01 07 00 F3 07 00 F3 00 07 00 BE 00 00 FF 00 08 00 0B 07 00 02 07 00 5C 00 07 01 9E 01 07 00 F3 07 00 F3 00 00 00 07 00 DF 00 00 2A 40 01 FF 00 06 00 07 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 00 40 01 02 03 40 01 0A 46 01 FF 00 0B 00 0C 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 00 00 FF 00 51 00 20 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 01 07 00 10 00 00 00 00 07 00 D9 00 00 00 07 00 DF 00 00 00 00 00 00 00 07 01 AA 01 00 00 F7 00 40 07 00 05 41 07 00 10 55 07 00 10 00 FF 00 03 00 20 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 01 07 00 10 00 00 00 00 07 00 D9 00 00 00 00 00 00 00 00 00 00 00 07 01 AA 01 00 00 FF 00 27 00 0D 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 01 00 04 07 01 AA 01 07 00 10 07 00 D9 FF 00 00 00 0D 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 01 00 05 07 01 AA 01 07 00 10 07 00 D9 01 FF 00 0F 00 0C 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 00 05 07 01 AA 01 07 00 10 07 00 D9 01 FF 00 00 00 0C 07 00 02 00 00 07 01 9E 01 07 00 F3 07 00 F3 00 01 00 01 07 01 AA 00 06 07 01 AA 01 07 00 10 07 00 D9 01 01 FF 00 0B 00 0C 00 00 00 07 01 9E 00 00 00 00 00 00 00 07 01 AA 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final <T> void flattenTree(final T $this$flattenTree, final List<T> result, final Function1<? super T, ? extends Iterable<? extends T>> children) {
        result.add($this$flattenTree);
        final Iterable iterable = (Iterable)children.invoke($this$flattenTree);
        if (iterable != null) {
            final Iterable $this$forEach$iv = iterable;
            final int $i$f$forEach = 0;
            for (final Object it : $this$forEach$iv) {
                final Object element$iv = it;
                final int n = 0;
                this.flattenTree(it, (List<Object>)result, (Function1<? super Object, ? extends Iterable<?>>)children);
            }
        }
    }
    
    private final <T> List<T> flattenTree(final T $this$flattenTree, final Function1<? super T, ? extends Iterable<? extends T>> children) {
        final ArrayList it = new ArrayList(1);
        final int n = 0;
        this.flattenTree($this$flattenTree, it, children);
        return it;
    }
    
    private final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(final KotlinTypeMarker $this$extractAndMergeDefaultQualifiers, final JavaTypeQualifiersByElementType oldQualifiers) {
        return this.getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(oldQualifiers, this.getAnnotations($this$extractAndMergeDefaultQualifiers));
    }
    
    private final List<TypeAndDefaultQualifiers> toIndexed(final KotlinTypeMarker $this$toIndexed) {
        final TypeSystemContext $this$toIndexed_u24lambda_u2423 = this.getTypeSystem();
        final int n = 0;
        return this.flattenTree(new TypeAndDefaultQualifiers($this$toIndexed, this.extractAndMergeDefaultQualifiers($this$toIndexed, this.getContainerDefaultTypeQualifiers()), null), new AbstractSignatureParts$$Lambda$2(this, $this$toIndexed_u24lambda_u2423));
    }
    
    private static final boolean extractQualifiersFromAnnotations$lambda$6(final AbstractSignatureParts this$0, final TypeAndDefaultQualifiers $this_extractQualifiersFromAnnotations, final Object $this$extractNullability) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this_extractQualifiersFromAnnotations, "$this_extractQualifiersFromAnnotations");
        Intrinsics.checkNotNullParameter($this$extractNullability, "$this$extractNullability");
        return this$0.forceWarning($this$extractNullability, $this_extractQualifiersFromAnnotations.getType());
    }
    
    private static final JavaTypeQualifiers computeIndexedQualifiers$lambda$18(final TypeEnhancementInfo $predefined, final JavaTypeQualifiers[] $computedResult, final int index) {
        Intrinsics.checkNotNullParameter($computedResult, "$computedResult");
        if ($predefined != null) {
            final Map<Integer, JavaTypeQualifiers> map = $predefined.getMap();
            final JavaTypeQualifiers none;
            if (map != null && (none = map.get(index)) != null) {
                return none;
            }
        }
        JavaTypeQualifiers none;
        if (0 <= index && index < $computedResult.length) {
            none = $computedResult[index];
        }
        else {
            final int it = index;
            final int n = 0;
            none = JavaTypeQualifiers.Companion.getNONE();
        }
        return none;
    }
    
    private static final Iterable toIndexed$lambda$23$lambda$22(final AbstractSignatureParts this$0, final TypeSystemContext $this_with, final TypeAndDefaultQualifiers it) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* $this_with */
        //     8: ldc_w           "$this_with"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_2         /* it */
        //    15: ldc_w           "it"
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload_0         /* this$0 */
        //    22: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.getSkipRawTypeArguments:()Z
        //    25: ifeq            62
        //    28: aload_2         /* it */
        //    29: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    32: dup            
        //    33: ifnull          55
        //    36: aload_1         /* $this_with */
        //    37: swap           
        //    38: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isRawType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Z
        //    43: iconst_1       
        //    44: if_icmpne       51
        //    47: iconst_1       
        //    48: goto            57
        //    51: iconst_0       
        //    52: goto            57
        //    55: pop            
        //    56: iconst_0       
        //    57: ifeq            62
        //    60: aconst_null    
        //    61: areturn        
        //    62: aload_2         /* it */
        //    63: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //    66: dup            
        //    67: ifnull          285
        //    70: aload_1         /* $this_with */
        //    71: swap           
        //    72: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.typeConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;
        //    77: dup            
        //    78: ifnull          285
        //    81: aload_1         /* $this_with */
        //    82: swap           
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeConstructorMarker;)Ljava/util/List;
        //    88: dup            
        //    89: ifnull          285
        //    92: checkcast       Ljava/lang/Iterable;
        //    95: astore_3       
        //    96: aload_1         /* $this_with */
        //    97: aload_2         /* it */
        //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   101: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getArguments:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;)Ljava/util/List;
        //   106: checkcast       Ljava/lang/Iterable;
        //   109: astore          other$iv
        //   111: iconst_0       
        //   112: istore          $i$f$zip
        //   114: aload_3         /* $this$zip$iv */
        //   115: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   120: astore          first$iv
        //   122: aload           other$iv
        //   124: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   129: astore          second$iv
        //   131: new             Ljava/util/ArrayList;
        //   134: dup            
        //   135: aload_3         /* $this$zip$iv */
        //   136: bipush          10
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   141: aload           other$iv
        //   143: bipush          10
        //   145: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   148: invokestatic    java/lang/Math.min:(II)I
        //   151: invokespecial   java/util/ArrayList.<init>:(I)V
        //   154: astore          list$iv
        //   156: aload           first$iv
        //   158: invokeinterface java/util/Iterator.hasNext:()Z
        //   163: ifeq            277
        //   166: aload           second$iv
        //   168: invokeinterface java/util/Iterator.hasNext:()Z
        //   173: ifeq            277
        //   176: aload           list$iv
        //   178: aload           first$iv
        //   180: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   185: aload           second$iv
        //   187: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   192: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;
        //   195: astore          9
        //   197: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;
        //   200: astore          10
        //   202: astore          13
        //   204: iconst_0       
        //   205: istore          $i$a$-zip-AbstractSignatureParts$toIndexed$1$1$1
        //   207: aload_1         /* $this_with */
        //   208: aload           arg
        //   210: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.isStarProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Z
        //   215: ifeq            235
        //   218: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers;
        //   221: dup            
        //   222: aconst_null    
        //   223: aload_2         /* it */
        //   224: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getDefaultQualifiers:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;
        //   227: aload           parameter
        //   229: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)V
        //   232: goto            266
        //   235: aload_1         /* $this_with */
        //   236: aload           arg
        //   238: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeSystemContext.getType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeArgumentMarker;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;
        //   243: astore          type
        //   245: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers;
        //   248: dup            
        //   249: aload           type
        //   251: aload_0         /* this$0 */
        //   252: aload           type
        //   254: aload_2         /* it */
        //   255: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.getDefaultQualifiers:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;
        //   258: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts.extractAndMergeDefaultQualifiers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;
        //   261: aload           parameter
        //   263: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/AbstractSignatureParts$TypeAndDefaultQualifiers.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/KotlinTypeMarker;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/model/TypeParameterMarker;)V
        //   266: nop            
        //   267: aload           13
        //   269: swap           
        //   270: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   273: pop            
        //   274: goto            156
        //   277: aload           list$iv
        //   279: checkcast       Ljava/util/List;
        //   282: goto            287
        //   285: pop            
        //   286: aconst_null    
        //   287: checkcast       Ljava/lang/Iterable;
        //   290: areturn        
        //    StackMapTable: 00 0A 33 43 07 00 5C 41 01 04 FF 00 5D 00 09 07 00 02 07 00 4C 07 00 0B 00 00 00 07 00 DF 07 00 DF 07 00 D6 00 00 FF 00 4E 00 0E 07 00 02 07 00 4C 07 00 0B 00 00 00 07 00 DF 07 00 DF 07 00 D6 07 02 3D 07 00 A7 00 00 07 00 D6 00 00 FF 00 1E 00 0E 07 00 02 07 00 4C 07 00 0B 00 00 00 07 00 DF 07 00 DF 07 00 D6 00 00 00 00 07 00 D6 00 01 07 00 0B FF 00 0A 00 09 00 00 00 00 00 00 00 00 07 00 D6 00 00 FF 00 07 00 00 00 01 07 00 05 41 07 00 F3
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final class TypeAndDefaultQualifiers
    {
        @Nullable
        private final KotlinTypeMarker type;
        @Nullable
        private final JavaTypeQualifiersByElementType defaultQualifiers;
        @Nullable
        private final TypeParameterMarker typeParameterForArgument;
        
        public TypeAndDefaultQualifiers(@Nullable final KotlinTypeMarker type, @Nullable final JavaTypeQualifiersByElementType defaultQualifiers, @Nullable final TypeParameterMarker typeParameterForArgument) {
            this.type = type;
            this.defaultQualifiers = defaultQualifiers;
            this.typeParameterForArgument = typeParameterForArgument;
        }
        
        @Nullable
        public final KotlinTypeMarker getType() {
            return this.type;
        }
        
        @Nullable
        public final JavaTypeQualifiersByElementType getDefaultQualifiers() {
            return this.defaultQualifiers;
        }
        
        @Nullable
        public final TypeParameterMarker getTypeParameterForArgument() {
            return this.typeParameterForArgument;
        }
    }
}
