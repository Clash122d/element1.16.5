// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractAnnotationTypeQualifierResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,214:1\n1#2:215\n1#2:221\n1#2:226\n1#2:248\n1755#3,3:216\n295#3,2:222\n1619#3:224\n1863#3:225\n1864#3:227\n1620#3:228\n1755#3,3:229\n1797#3,3:232\n1797#3,3:235\n1611#3,9:238\n1863#3:247\n1864#3:249\n1620#3:250\n72#4,2:219\n381#5,7:251\n*S KotlinDebug\n*F\n+ 1 AbstractAnnotationTypeQualifierResolver.kt\norg/jetbrains/kotlin/load/java/AbstractAnnotationTypeQualifierResolver\n*L\n40#1:221\n81#1:226\n162#1:248\n30#1:216,3\n79#1:222,2\n81#1:224\n81#1:225\n81#1:227\n81#1:228\n88#1:229,3\n124#1:232,3\n136#1:235,3\n162#1:238,9\n162#1:247\n162#1:249\n162#1:250\n40#1:219,2\n209#1:251,7\n*E\n" })
public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation>
{
    @NotNull
    private static final Companion Companion;
    @NotNull
    private final JavaTypeEnhancementState javaTypeEnhancementState;
    @NotNull
    private final ConcurrentHashMap<Object, TAnnotation> resolvedNicknames;
    @NotNull
    private static final Map<String, AnnotationQualifierApplicabilityType> JAVA_APPLICABILITY_TYPES;
    
    public AbstractAnnotationTypeQualifierResolver(@NotNull final JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.javaTypeEnhancementState = javaTypeEnhancementState;
        this.resolvedNicknames = new ConcurrentHashMap<Object, TAnnotation>();
    }
    
    @NotNull
    protected abstract Iterable<TAnnotation> getMetaAnnotations(@NotNull final TAnnotation p0);
    
    @NotNull
    protected abstract Object getKey(@NotNull final TAnnotation p0);
    
    @Nullable
    protected abstract FqName getFqName(@NotNull final TAnnotation p0);
    
    @NotNull
    protected abstract Iterable<String> enumArguments(@NotNull final TAnnotation p0, final boolean p1);
    
    private final TAnnotation findAnnotation(final TAnnotation $this$findAnnotation, final FqName fqName) {
        for (final Object it : this.getMetaAnnotations($this$findAnnotation)) {
            final TAnnotation tAnnotation = (TAnnotation)it;
            final int n = 0;
            if (Intrinsics.areEqual(this.getFqName(it), fqName)) {
                final Object o = tAnnotation;
                return (TAnnotation)o;
            }
        }
        final Object o = null;
        return (TAnnotation)o;
    }
    
    private final boolean hasAnnotation(final TAnnotation $this$hasAnnotation, final FqName fqName) {
        final Iterable $this$any$iv = this.getMetaAnnotations($this$hasAnnotation);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object it : $this$any$iv) {
                final Object element$iv = it;
                final int n = 0;
                if (Intrinsics.areEqual(this.getFqName(it), fqName)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    @Nullable
    public final TAnnotation resolveTypeQualifierAnnotation(@NotNull final TAnnotation annotation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "annotation"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.javaTypeEnhancementState:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;
        //    10: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState.getJsr305:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings;
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.isDisabled:()Z
        //    16: ifeq            21
        //    19: aconst_null    
        //    20: areturn        
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifiersFqNamesKt.getBUILT_IN_TYPE_QUALIFIER_FQ_NAMES:()Ljava/util/Set;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: aload_0         /* this */
        //    28: aload_1         /* annotation */
        //    29: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.getFqName:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.contains:(Ljava/lang/Iterable;Ljava/lang/Object;)Z
        //    35: ifne            49
        //    38: aload_0         /* this */
        //    39: aload_1         /* annotation */
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_FQNAME:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    43: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.hasAnnotation:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Z
        //    46: ifeq            51
        //    49: aload_1         /* annotation */
        //    50: areturn        
        //    51: aload_0         /* this */
        //    52: aload_1         /* annotation */
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_NICKNAME_FQNAME:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    56: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.hasAnnotation:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Z
        //    59: ifne            64
        //    62: aconst_null    
        //    63: areturn        
        //    64: aload_0         /* this */
        //    65: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.resolvedNicknames:Ljava/util/concurrent/ConcurrentHashMap;
        //    68: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //    71: astore_2       
        //    72: aload_0         /* this */
        //    73: aload_1         /* annotation */
        //    74: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.getKey:(Ljava/lang/Object;)Ljava/lang/Object;
        //    77: astore_3        /* key$iv */
        //    78: iconst_0       
        //    79: istore          $i$f$getOrPut
        //    81: aload_2         /* $this$getOrPut$iv */
        //    82: aload_3         /* key$iv */
        //    83: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    88: dup            
        //    89: ifnonnull       178
        //    92: pop            
        //    93: iconst_0       
        //    94: istore          $i$a$-getOrPut-AbstractAnnotationTypeQualifierResolver$resolveTypeQualifierAnnotation$1
        //    96: aload_0         /* this */
        //    97: aload_1         /* annotation */
        //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.getMetaAnnotations:(Ljava/lang/Object;)Ljava/lang/Iterable;
        //   101: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   106: astore          6
        //   108: aload           6
        //   110: invokeinterface java/util/Iterator.hasNext:()Z
        //   115: ifeq            148
        //   118: aload           6
        //   120: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   125: astore          p0
        //   127: iconst_0       
        //   128: istore          $i$a$-firstNotNullOfOrNull-AbstractAnnotationTypeQualifierResolver$resolveTypeQualifierAnnotation$1$1
        //   130: aload_0         /* this */
        //   131: aload           p0
        //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.resolveTypeQualifierAnnotation:(Ljava/lang/Object;)Ljava/lang/Object;
        //   136: astore          null
        //   138: aload           7
        //   140: ifnull          108
        //   143: aload           7
        //   145: goto            149
        //   148: aconst_null    
        //   149: dup            
        //   150: ifnonnull       156
        //   153: pop            
        //   154: aconst_null    
        //   155: areturn        
        //   156: astore          default$iv
        //   158: iconst_0       
        //   159: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //   161: aload_2         /* $this$getOrPut$iv */
        //   162: aload_3         /* key$iv */
        //   163: aload           default$iv
        //   165: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   170: dup            
        //   171: ifnonnull       177
        //   174: pop            
        //   175: aload           default$iv
        //   177: nop            
        //   178: nop            
        //   179: areturn        
        //    Signature:
        //  (TTAnnotation;)TTAnnotation;
        //    StackMapTable: 00 0A 15 FF 00 1B 00 02 00 07 00 05 00 00 FF 00 01 00 02 07 00 02 07 00 05 00 00 0C FF 00 2B 00 07 07 00 02 00 07 00 95 07 00 05 00 00 07 00 4C 00 00 FF 00 27 00 04 00 00 07 00 95 07 00 05 00 00 40 07 00 05 46 07 00 05 FF 00 14 00 00 00 01 07 00 05 40 07 00 05
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final JavaDefaultQualifiers resolveQualifierBuiltInDefaultAnnotation(final TAnnotation annotation) {
        if (this.javaTypeEnhancementState.getDisabledDefaultAnnotations()) {
            return null;
        }
        final JavaDefaultQualifiers javaDefaultQualifiers = AnnotationQualifiersFqNamesKt.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(this.getFqName(annotation));
        JavaDefaultQualifiers copy$default;
        if (javaDefaultQualifiers != null) {
            final JavaDefaultQualifiers qualifierForDefaultingAnnotation = javaDefaultQualifiers;
            final int n = 0;
            final ReportLevel it = this.resolveDefaultAnnotationState(annotation);
            final int n2 = 0;
            final ReportLevel reportLevel = (it != ReportLevel.IGNORE) ? it : null;
            if (reportLevel == null) {
                return null;
            }
            final ReportLevel state = reportLevel;
            copy$default = JavaDefaultQualifiers.copy$default(qualifierForDefaultingAnnotation, NullabilityQualifierWithMigrationStatus.copy$default(qualifierForDefaultingAnnotation.getNullabilityQualifier(), null, state.isWarning(), 1, null), null, false, 6, null);
        }
        else {
            copy$default = null;
        }
        return copy$default;
    }
    
    private final ReportLevel resolveDefaultAnnotationState(final TAnnotation annotation) {
        final FqName annotationFqname = this.getFqName(annotation);
        if (annotationFqname != null && AnnotationQualifiersFqNamesKt.getJSPECIFY_DEFAULT_ANNOTATIONS().containsKey(annotationFqname)) {
            return this.javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(annotationFqname);
        }
        return this.resolveJsr305AnnotationState(annotation);
    }
    
    private final Set<AnnotationQualifierApplicabilityType> allIfTypeUse(final Set<? extends AnnotationQualifierApplicabilityType> $this$allIfTypeUse) {
        return (Set<AnnotationQualifierApplicabilityType>)($this$allIfTypeUse.contains(AnnotationQualifierApplicabilityType.TYPE_USE) ? SetsKt___SetsKt.plus((Set<? extends AnnotationQualifierApplicabilityType>)SetsKt___SetsKt.minus((Set<? extends T>)ArraysKt___ArraysKt.toSet(AnnotationQualifierApplicabilityType.values()), (T)AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), (Iterable<? extends AnnotationQualifierApplicabilityType>)$this$allIfTypeUse) : $this$allIfTypeUse);
    }
    
    private final Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> resolveTypeQualifierDefaultAnnotation(final TAnnotation annotation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.javaTypeEnhancementState:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;
        //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState.getJsr305:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings;
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/Jsr305Settings.isDisabled:()Z
        //    10: ifeq            15
        //    13: aconst_null    
        //    14: areturn        
        //    15: aload_0         /* this */
        //    16: aload_1         /* annotation */
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_DEFAULT_FQNAME:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    20: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.findAnnotation:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/lang/Object;
        //    23: dup            
        //    24: ifnonnull       30
        //    27: pop            
        //    28: aconst_null    
        //    29: areturn        
        //    30: astore_2        /* typeQualifierDefault */
        //    31: aload_0         /* this */
        //    32: aload_1         /* annotation */
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.getMetaAnnotations:(Ljava/lang/Object;)Ljava/lang/Iterable;
        //    36: astore          $this$firstOrNull$iv
        //    38: iconst_0       
        //    39: istore          $i$f$firstOrNull
        //    41: aload           $this$firstOrNull$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          7
        //    50: aload           7
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            98
        //    60: aload           7
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv
        //    69: aload           element$iv
        //    71: astore          it
        //    73: iconst_0       
        //    74: istore          $i$a$-firstOrNull-AbstractAnnotationTypeQualifierResolver$resolveTypeQualifierDefaultAnnotation$typeQualifier$1
        //    76: aload_0         /* this */
        //    77: aload           it
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.resolveTypeQualifierAnnotation:(Ljava/lang/Object;)Ljava/lang/Object;
        //    82: ifnull          89
        //    85: iconst_1       
        //    86: goto            90
        //    89: iconst_0       
        //    90: ifeq            50
        //    93: aload           element$iv
        //    95: goto            99
        //    98: aconst_null    
        //    99: dup            
        //   100: ifnonnull       106
        //   103: pop            
        //   104: aconst_null    
        //   105: areturn        
        //   106: astore_3        /* typeQualifier */
        //   107: aload_0         /* this */
        //   108: aload_2         /* typeQualifierDefault */
        //   109: iconst_1       
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.enumArguments:(Ljava/lang/Object;Z)Ljava/lang/Iterable;
        //   113: astore          5
        //   115: new             Ljava/util/LinkedHashSet;
        //   118: dup            
        //   119: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   122: checkcast       Ljava/util/Set;
        //   125: checkcast       Ljava/util/Collection;
        //   128: astore          6
        //   130: nop            
        //   131: iconst_0       
        //   132: istore          $i$f$mapNotNullTo
        //   134: aload           $this$mapNotNullTo$iv
        //   136: astore          $this$forEach$iv$iv
        //   138: iconst_0       
        //   139: istore          $i$f$forEach
        //   141: aload           $this$forEach$iv$iv
        //   143: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   148: astore          10
        //   150: aload           10
        //   152: invokeinterface java/util/Iterator.hasNext:()Z
        //   157: ifeq            226
        //   160: aload           10
        //   162: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   167: astore          element$iv$iv
        //   169: aload           element$iv$iv
        //   171: astore          element$iv
        //   173: iconst_0       
        //   174: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv
        //   176: aload           element$iv
        //   178: checkcast       Ljava/lang/String;
        //   181: astore          it
        //   183: iconst_0       
        //   184: istore          $i$a$-mapNotNullTo-AbstractAnnotationTypeQualifierResolver$resolveTypeQualifierDefaultAnnotation$applicability$1
        //   186: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.JAVA_APPLICABILITY_TYPES:Ljava/util/Map;
        //   189: aload           it
        //   191: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   196: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   199: dup            
        //   200: ifnull          221
        //   203: astore          it$iv
        //   205: iconst_0       
        //   206: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv
        //   208: aload           destination$iv
        //   210: aload           it$iv
        //   212: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   217: pop            
        //   218: goto            222
        //   221: pop            
        //   222: nop            
        //   223: goto            150
        //   226: nop            
        //   227: aload           destination$iv
        //   229: checkcast       Ljava/util/Set;
        //   232: astore          applicability
        //   234: new             Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   237: dup            
        //   238: aload_3         /* typeQualifier */
        //   239: aload_0         /* this */
        //   240: aload           applicability
        //   242: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.allIfTypeUse:(Ljava/util/Set;)Ljava/util/Set;
        //   245: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   248: areturn        
        //    Signature:
        //  (TTAnnotation;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair<TTAnnotation;Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;>;>;
        //    StackMapTable: 00 0C 0F 4E 07 00 05 FF 00 13 00 08 07 00 02 00 07 00 05 00 00 00 00 07 00 4C 00 00 FC 00 26 07 00 05 40 01 FF 00 07 00 03 07 00 02 00 07 00 05 00 00 40 07 00 05 46 07 00 05 FF 00 2B 00 0B 07 00 02 00 00 07 00 05 00 00 07 00 66 00 00 00 07 00 4C 00 00 F7 00 46 07 00 F1 00 FF 00 03 00 07 07 00 02 00 00 07 00 05 00 00 07 00 66 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean isTypeUseAnnotation(@NotNull final TAnnotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        final Object annotation2 = this.findAnnotation(annotation, StandardNames.FqNames.target);
        if (annotation2 == null) {
            return false;
        }
        final Object target = annotation2;
        final Iterable $this$any$iv = this.enumArguments(target, false);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final String it = (String)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(it, "TYPE")) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final ReportLevel resolveJsr305AnnotationState(final TAnnotation annotation) {
        final ReportLevel resolveJsr305CustomState = this.resolveJsr305CustomState(annotation);
        if (resolveJsr305CustomState != null) {
            final ReportLevel it = resolveJsr305CustomState;
            final int n = 0;
            return it;
        }
        return this.javaTypeEnhancementState.getJsr305().getGlobalLevel();
    }
    
    private final ReportLevel resolveJsr305CustomState(final TAnnotation annotation) {
        final ReportLevel reportLevel = this.javaTypeEnhancementState.getJsr305().getUserDefinedLevelForSpecificAnnotation().get(this.getFqName(annotation));
        if (reportLevel != null) {
            final ReportLevel it = reportLevel;
            final int n = 0;
            return it;
        }
        final TAnnotation annotation2 = this.findAnnotation(annotation, AnnotationQualifiersFqNamesKt.getMIGRATION_ANNOTATION_FQNAME());
        if (annotation2 != null) {
            final Iterable<String> enumArguments = this.enumArguments(annotation2, false);
            if (enumArguments != null) {
                final String s = CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends String>)enumArguments);
                if (s != null) {
                    final String enumValue = s;
                    ReportLevel reportLevel2;
                    if ((reportLevel2 = this.javaTypeEnhancementState.getJsr305().getMigrationLevel()) == null) {
                        final String s2 = enumValue;
                        switch (s2) {
                            case "STRICT": {
                                reportLevel2 = ReportLevel.STRICT;
                                return reportLevel2;
                            }
                            case "IGNORE": {
                                reportLevel2 = ReportLevel.IGNORE;
                                return reportLevel2;
                            }
                            case "WARN": {
                                reportLevel2 = ReportLevel.WARN;
                                return reportLevel2;
                            }
                            default:
                                break;
                        }
                        reportLevel2 = null;
                    }
                    return reportLevel2;
                }
            }
        }
        return null;
    }
    
    private final NullabilityQualifierWithMigrationStatus extractNullability(final TAnnotation annotation, final Function1<? super TAnnotation, Boolean> forceWarning) {
        final NullabilityQualifierWithMigrationStatus knownNullability = this.knownNullability(annotation, forceWarning.invoke(annotation));
        if (knownNullability != null) {
            final NullabilityQualifierWithMigrationStatus it = knownNullability;
            final int n = 0;
            return it;
        }
        final Object resolveTypeQualifierAnnotation = this.resolveTypeQualifierAnnotation(annotation);
        if (resolveTypeQualifierAnnotation == null) {
            return null;
        }
        final Object typeQualifierAnnotation = resolveTypeQualifierAnnotation;
        final ReportLevel jsr305State = this.resolveJsr305AnnotationState(annotation);
        if (jsr305State.isIgnore()) {
            return null;
        }
        final NullabilityQualifierWithMigrationStatus knownNullability2 = this.knownNullability(typeQualifierAnnotation, forceWarning.invoke((TAnnotation)typeQualifierAnnotation));
        return (knownNullability2 != null) ? NullabilityQualifierWithMigrationStatus.copy$default(knownNullability2, null, jsr305State.isWarning(), 1, null) : null;
    }
    
    @Nullable
    public final NullabilityQualifierWithMigrationStatus extractNullability(@NotNull final Iterable<? extends TAnnotation> annotations, @NotNull final Function1<? super TAnnotation, Boolean> forceWarning) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "annotations"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* forceWarning */
        //     8: ldc_w           "forceWarning"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_1         /* annotations */
        //    15: astore_3       
        //    16: aconst_null    
        //    17: astore          initial$iv
        //    19: iconst_0       
        //    20: istore          $i$f$fold
        //    22: aload           initial$iv
        //    24: astore          accumulator$iv
        //    26: aload_3         /* $this$fold$iv */
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          7
        //    34: aload           7
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            154
        //    44: aload           7
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          element$iv
        //    53: aload           accumulator$iv
        //    55: aload           element$iv
        //    57: astore          9
        //    59: astore          found
        //    61: iconst_0       
        //    62: istore          $i$a$-fold-AbstractAnnotationTypeQualifierResolver$extractNullability$3
        //    64: aload_0         /* this */
        //    65: aload           annotation
        //    67: aload_2         /* forceWarning */
        //    68: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.extractNullability:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //    71: astore          extracted
        //    73: nop            
        //    74: aload           found
        //    76: ifnonnull       84
        //    79: aload           extracted
        //    81: goto            148
        //    84: aload           extracted
        //    86: ifnull          99
        //    89: aload           extracted
        //    91: aload           found
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    96: ifeq            104
        //    99: aload           found
        //   101: goto            148
        //   104: aload           extracted
        //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.isForWarningOnly:()Z
        //   109: ifeq            125
        //   112: aload           found
        //   114: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.isForWarningOnly:()Z
        //   117: ifne            125
        //   120: aload           found
        //   122: goto            148
        //   125: aload           extracted
        //   127: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.isForWarningOnly:()Z
        //   130: ifne            146
        //   133: aload           found
        //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus.isForWarningOnly:()Z
        //   138: ifeq            146
        //   141: aload           extracted
        //   143: goto            148
        //   146: aconst_null    
        //   147: areturn        
        //   148: nop            
        //   149: astore          accumulator$iv
        //   151: goto            34
        //   154: aload           accumulator$iv
        //   156: areturn        
        //    Signature:
        //  (Ljava/lang/Iterable<+TTAnnotation;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TTAnnotation;Ljava/lang/Boolean;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/NullabilityQualifierWithMigrationStatus;
        //    StackMapTable: 00 08 FF 00 22 00 08 07 00 02 00 07 00 E5 00 00 00 07 00 CB 07 00 4C 00 00 FF 00 31 00 0D 07 00 02 00 07 00 E5 00 00 00 00 07 00 4C 00 00 07 00 CB 00 07 00 CB 00 00 F9 00 0E FD 00 04 00 07 00 CB 14 FF 00 14 00 00 00 00 FF 00 01 00 08 07 00 02 00 07 00 E5 00 00 00 00 07 00 4C 00 01 07 00 CB FF 00 05 00 07 00 00 00 00 00 00 07 00 CB 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final MutabilityQualifier extractMutability(@NotNull final Iterable<? extends TAnnotation> annotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "annotations"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* annotations */
        //     8: astore_2       
        //     9: aconst_null    
        //    10: astore_3        /* initial$iv */
        //    11: iconst_0       
        //    12: istore          $i$f$fold
        //    14: aload_3         /* initial$iv */
        //    15: astore          accumulator$iv
        //    17: aload_2         /* $this$fold$iv */
        //    18: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    23: astore          6
        //    25: aload           6
        //    27: invokeinterface java/util/Iterator.hasNext:()Z
        //    32: ifeq            137
        //    35: aload           6
        //    37: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    42: astore          element$iv
        //    44: aload           accumulator$iv
        //    46: aload           element$iv
        //    48: astore          8
        //    50: astore          found
        //    52: iconst_0       
        //    53: istore          $i$a$-fold-AbstractAnnotationTypeQualifierResolver$extractMutability$1
        //    55: aload_0         /* this */
        //    56: aload           annotation
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.getFqName:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    61: astore          11
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNamesKt.getREAD_ONLY_ANNOTATIONS:()Ljava/util/Set;
        //    66: aload           11
        //    68: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    73: ifeq            82
        //    76: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.READ_ONLY:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //    79: goto            106
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNamesKt.getMUTABLE_ANNOTATIONS:()Ljava/util/Set;
        //    85: aload           11
        //    87: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    92: ifeq            101
        //    95: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier.MUTABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //    98: goto            106
        //   101: aload           found
        //   103: goto            132
        //   106: astore          11
        //   108: aload           11
        //   110: astore          it
        //   112: iconst_0       
        //   113: istore          $i$a$-also-AbstractAnnotationTypeQualifierResolver$extractMutability$1$1
        //   115: aload           found
        //   117: ifnull          129
        //   120: aload           found
        //   122: aload           it
        //   124: if_acmpeq       129
        //   127: aconst_null    
        //   128: areturn        
        //   129: aload           11
        //   131: nop            
        //   132: astore          accumulator$iv
        //   134: goto            25
        //   137: aload           accumulator$iv
        //   139: areturn        
        //    Signature:
        //  (Ljava/lang/Iterable<+TTAnnotation;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/MutabilityQualifier;
        //    StackMapTable: 00 07 FF 00 19 00 07 07 00 02 00 00 00 00 07 01 99 07 00 4C 00 00 FF 00 38 00 0C 07 00 02 00 00 00 00 00 07 00 4C 00 00 07 01 99 00 07 00 4A 00 00 F9 00 12 44 07 01 99 FF 00 16 00 0C 07 00 02 00 00 00 00 00 07 00 4C 00 00 00 00 07 01 99 00 00 FF 00 02 00 07 07 00 02 00 00 00 00 00 07 00 4C 00 01 07 01 99 FF 00 04 00 06 00 00 00 00 00 07 01 99 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final JavaDefaultQualifiers extractDefaultQualifiers(final TAnnotation annotation) {
        final JavaDefaultQualifiers resolveQualifierBuiltInDefaultAnnotation = this.resolveQualifierBuiltInDefaultAnnotation(annotation);
        if (resolveQualifierBuiltInDefaultAnnotation != null) {
            final JavaDefaultQualifiers it = resolveQualifierBuiltInDefaultAnnotation;
            final int n = 0;
            return it;
        }
        final Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> resolveTypeQualifierDefaultAnnotation = this.resolveTypeQualifierDefaultAnnotation(annotation);
        if (resolveTypeQualifierDefaultAnnotation == null) {
            return null;
        }
        final Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> pair = resolveTypeQualifierDefaultAnnotation;
        final Object typeQualifier = pair.component1();
        final Set applicability = pair.component2();
        ReportLevel reportLevel;
        if ((reportLevel = this.resolveJsr305CustomState(annotation)) == null) {
            reportLevel = this.resolveJsr305AnnotationState(typeQualifier);
        }
        final ReportLevel jsr305State = reportLevel;
        if (jsr305State.isIgnore()) {
            return null;
        }
        final NullabilityQualifierWithMigrationStatus nullability = this.extractNullability(typeQualifier, AbstractAnnotationTypeQualifierResolver$$Lambda$1.INSTANCE);
        if (nullability == null) {
            return null;
        }
        final NullabilityQualifierWithMigrationStatus nullabilityQualifier = nullability;
        return new JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifier, null, jsr305State.isWarning(), 1, null), applicability, false, 4, null);
    }
    
    @Nullable
    public final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(@Nullable final JavaTypeQualifiersByElementType oldQualifiers, @NotNull final Iterable<? extends TAnnotation> annotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "annotations"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.javaTypeEnhancementState:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeEnhancementState.getDisabledDefaultAnnotations:()Z
        //    14: ifeq            19
        //    17: aload_1         /* oldQualifiers */
        //    18: areturn        
        //    19: aload_2         /* annotations */
        //    20: astore          $this$mapNotNull$iv
        //    22: iconst_0       
        //    23: istore          $i$f$mapNotNull
        //    25: aload           $this$mapNotNull$iv
        //    27: astore          6
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: invokespecial   java/util/ArrayList.<init>:()V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapNotNullTo
        //    44: aload           $this$mapNotNullTo$iv$iv
        //    46: astore          $this$forEach$iv$iv$iv
        //    48: iconst_0       
        //    49: istore          $i$f$forEach
        //    51: aload           $this$forEach$iv$iv$iv
        //    53: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    58: astore          11
        //    60: aload           11
        //    62: invokeinterface java/util/Iterator.hasNext:()Z
        //    67: ifeq            126
        //    70: aload           11
        //    72: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    77: astore          element$iv$iv$iv
        //    79: aload           element$iv$iv$iv
        //    81: astore          element$iv$iv
        //    83: iconst_0       
        //    84: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    86: aload           element$iv$iv
        //    88: astore          it
        //    90: iconst_0       
        //    91: istore          $i$a$-mapNotNull-AbstractAnnotationTypeQualifierResolver$extractAndMergeDefaultQualifiers$defaultQualifiers$1
        //    93: aload_0         /* this */
        //    94: aload           it
        //    96: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.extractDefaultQualifiers:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDefaultQualifiers;
        //    99: dup            
        //   100: ifnull          121
        //   103: astore          it$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   108: aload           destination$iv$iv
        //   110: aload           it$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            122
        //   121: pop            
        //   122: nop            
        //   123: goto            60
        //   126: nop            
        //   127: aload           destination$iv$iv
        //   129: checkcast       Ljava/util/List;
        //   132: nop            
        //   133: astore_3        /* defaultQualifiers */
        //   134: aload_3         /* defaultQualifiers */
        //   135: invokeinterface java/util/List.isEmpty:()Z
        //   140: ifeq            145
        //   143: aload_1         /* oldQualifiers */
        //   144: areturn        
        //   145: aload_1         /* oldQualifiers */
        //   146: dup            
        //   147: ifnull          175
        //   150: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType.getDefaultQualifiers:()Ljava/util/EnumMap;
        //   153: dup            
        //   154: ifnull          175
        //   157: astore          p0
        //   159: iconst_0       
        //   160: istore          $i$a$-let-AbstractAnnotationTypeQualifierResolver$extractAndMergeDefaultQualifiers$defaultQualifiersByType$1
        //   162: new             Ljava/util/EnumMap;
        //   165: dup            
        //   166: aload           p0
        //   168: invokespecial   java/util/EnumMap.<init>:(Ljava/util/EnumMap;)V
        //   171: nop            
        //   172: goto            185
        //   175: pop            
        //   176: new             Ljava/util/EnumMap;
        //   179: dup            
        //   180: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;.class
        //   182: invokespecial   java/util/EnumMap.<init>:(Ljava/lang/Class;)V
        //   185: astore          defaultQualifiersByType
        //   187: iconst_0       
        //   188: istore          wasUpdate
        //   190: aload_3         /* defaultQualifiers */
        //   191: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   196: astore          6
        //   198: aload           6
        //   200: invokeinterface java/util/Iterator.hasNext:()Z
        //   205: ifeq            275
        //   208: aload           6
        //   210: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   215: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDefaultQualifiers;
        //   218: astore          qualifier
        //   220: aload           qualifier
        //   222: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDefaultQualifiers.getQualifierApplicabilityTypes:()Ljava/util/Collection;
        //   225: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   230: astore          8
        //   232: aload           8
        //   234: invokeinterface java/util/Iterator.hasNext:()Z
        //   239: ifeq            198
        //   242: aload           8
        //   244: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   249: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //   252: astore          applicabilityType
        //   254: aload           defaultQualifiersByType
        //   256: checkcast       Ljava/util/Map;
        //   259: aload           applicabilityType
        //   261: aload           qualifier
        //   263: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   268: pop            
        //   269: iconst_1       
        //   270: istore          wasUpdate
        //   272: goto            232
        //   275: iload           wasUpdate
        //   277: ifne            284
        //   280: aload_1         /* oldQualifiers */
        //   281: goto            293
        //   284: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;
        //   287: dup            
        //   288: aload           defaultQualifiersByType
        //   290: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType.<init>:(Ljava/util/EnumMap;)V
        //   293: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;Ljava/lang/Iterable<+TTAnnotation;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;
        //    StackMapTable: 00 0D 13 FF 00 28 00 0C 07 00 02 07 01 C8 00 00 00 00 00 07 00 66 00 00 00 07 00 4C 00 00 7C 07 00 B8 00 FF 00 03 00 08 00 07 01 C8 00 00 00 00 00 07 00 66 00 00 FF 00 12 00 04 00 07 01 C8 00 07 01 CC 00 00 5D 07 00 05 49 07 01 D3 FF 00 0C 00 07 00 07 01 C8 00 00 07 01 D3 01 07 00 4C 00 00 FD 00 21 07 00 B8 07 00 4C F8 00 2A FF 00 08 00 05 00 00 00 00 07 01 D3 00 00 FF 00 08 00 00 00 01 07 01 C8
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final NullabilityQualifierWithMigrationStatus knownNullability(final TAnnotation annotation, final boolean forceWarning) {
        final FqName fqName2 = this.getFqName(annotation);
        if (fqName2 == null) {
            return null;
        }
        final FqName fqName = fqName2;
        final ReportLevel reportLevel = this.javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(fqName);
        if (reportLevel.isIgnore()) {
            return null;
        }
        final FqName fqName3 = fqName;
        NullabilityQualifier nullabilityQualifier = null;
        Label_0375: {
            if (JvmAnnotationNamesKt.getNULLABLE_ANNOTATIONS().contains(fqName3)) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            }
            else if (JvmAnnotationNamesKt.getNOT_NULL_ANNOTATIONS().contains(fqName3)) {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getJSPECIFY_OLD_NULLABLE()) || Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getJSPECIFY_NULLABLE())) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getJSPECIFY_NON_NULL())) {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getJSPECIFY_OLD_NULLNESS_UNKNOWN()) || Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getJSPECIFY_NULLNESS_UNKNOWN())) {
                nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION())) {
                final String s = CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends String>)this.enumArguments(annotation, false));
                Label_0285: {
                    if (s != null) {
                        switch (s.hashCode()) {
                            case 73135176: {
                                if (!s.equals("MAYBE")) {
                                    return null;
                                }
                                break;
                            }
                            case 74175084: {
                                if (!s.equals("NEVER")) {
                                    return null;
                                }
                                break;
                            }
                            case 433141802: {
                                if (!s.equals("UNKNOWN")) {
                                    return null;
                                }
                                nullabilityQualifier = NullabilityQualifier.FORCE_FLEXIBILITY;
                                break Label_0375;
                            }
                            case 1933739535: {
                                if (s.equals("ALWAYS")) {
                                    break Label_0285;
                                }
                                return null;
                            }
                        }
                        nullabilityQualifier = NullabilityQualifier.NULLABLE;
                        break Label_0375;
                    }
                }
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getCOMPATQUAL_NULLABLE_ANNOTATION())) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getCOMPATQUAL_NONNULL_ANNOTATION())) {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
            else if (Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION())) {
                nullabilityQualifier = NullabilityQualifier.NOT_NULL;
            }
            else {
                if (!Intrinsics.areEqual(fqName3, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION())) {
                    return null;
                }
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            }
        }
        final NullabilityQualifier nullability = nullabilityQualifier;
        return new NullabilityQualifierWithMigrationStatus(nullability, reportLevel.isWarning() || forceWarning);
    }
    
    private static final boolean extractDefaultQualifiers$lambda$16(final Object $this$extractNullability) {
        Intrinsics.checkNotNullParameter($this$extractNullability, "$this$extractNullability");
        return false;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver$Companion;
        //    11: new             Ljava/util/LinkedHashMap;
        //    14: dup            
        //    15: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    18: checkcast       Ljava/util/Map;
        //    21: astore_0       
        //    22: aload_0        
        //    23: astore_1        /* $this$JAVA_APPLICABILITY_TYPES_u24lambda_u2420 */
        //    24: iconst_0       
        //    25: istore_2        /* $i$a$-apply-AbstractAnnotationTypeQualifierResolver$Companion$JAVA_APPLICABILITY_TYPES$1 */
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType;
        //    29: astore_3       
        //    30: iconst_0       
        //    31: istore          4
        //    33: aload_3        
        //    34: arraylength    
        //    35: istore          5
        //    37: iload           4
        //    39: iload           5
        //    41: if_icmpge       110
        //    44: aload_3        
        //    45: iload           4
        //    47: aaload         
        //    48: astore          type
        //    50: aload_1         /* $this$JAVA_APPLICABILITY_TYPES_u24lambda_u2420 */
        //    51: astore          7
        //    53: aload           type
        //    55: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AnnotationQualifierApplicabilityType.getJavaTarget:()Ljava/lang/String;
        //    58: astore          key$iv
        //    60: iconst_0       
        //    61: istore          $i$f$getOrPut
        //    63: aload           $this$getOrPut$iv
        //    65: aload           key$iv
        //    67: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    72: astore          value$iv
        //    74: aload           value$iv
        //    76: ifnonnull       102
        //    79: iconst_0       
        //    80: istore          $i$a$-getOrPut-AbstractAnnotationTypeQualifierResolver$Companion$JAVA_APPLICABILITY_TYPES$1$1
        //    82: aload           type
        //    84: astore          answer$iv
        //    86: aload           $this$getOrPut$iv
        //    88: aload           key$iv
        //    90: aload           answer$iv
        //    92: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    97: pop            
        //    98: nop            
        //    99: goto            103
        //   102: nop            
        //   103: nop            
        //   104: iinc            4, 1
        //   107: goto            37
        //   110: nop            
        //   111: aload_0        
        //   112: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/AbstractAnnotationTypeQualifierResolver.JAVA_APPLICABILITY_TYPES:Ljava/util/Map;
        //   115: return         
        //    StackMapTable: 00 04 FF 00 25 00 06 07 00 B5 07 00 B5 00 07 02 46 01 01 00 00 FB 00 40 00 FF 00 06 00 01 07 00 B5 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final class Companion
    {
    }
}
