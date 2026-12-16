// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Set;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1187#2,2:159\n1261#2,4:161\n1557#2:166\n1628#2,3:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser\n*L\n77#1:159,2\n77#1:161,4\n100#1:166\n100#1:167,3\n*E\n" })
public final class TypeParameterUpperBoundEraser
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final ErasureProjectionComputer projectionComputer;
    @NotNull
    private final TypeParameterErasureOptions options;
    @NotNull
    private final LockBasedStorageManager storage;
    @NotNull
    private final Lazy erroneousErasedBound$delegate;
    @NotNull
    private final MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> getErasedUpperBound;
    
    public TypeParameterUpperBoundEraser(@NotNull final ErasureProjectionComputer projectionComputer, @NotNull final TypeParameterErasureOptions options) {
        Intrinsics.checkNotNullParameter(projectionComputer, "projectionComputer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.projectionComputer = projectionComputer;
        this.options = options;
        this.storage = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.erroneousErasedBound$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new TypeParameterUpperBoundEraser$$Lambda$0(this));
        final MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> memoizedFunction = this.storage.createMemoizedFunction((Function1<? super DataToEraseUpperBound, ? extends KotlinType>)new TypeParameterUpperBoundEraser$$Lambda$1(this));
        Intrinsics.checkNotNullExpressionValue(memoizedFunction, "createMemoizedFunction(...)");
        this.getErasedUpperBound = memoizedFunction;
    }
    
    private final ErrorType getErroneousErasedBound() {
        return this.erroneousErasedBound$delegate.getValue();
    }
    
    @NotNull
    public final KotlinType getErasedUpperBound(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final ErasureTypeAttributes typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        final KotlinType invoke = this.getErasedUpperBound.invoke(new DataToEraseUpperBound(typeParameter, typeAttr));
        Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
        return invoke;
    }
    
    private final KotlinType getDefaultType(final ErasureTypeAttributes typeAttr) {
        final SimpleType defaultType = typeAttr.getDefaultType();
        KotlinType replaceArgumentsWithStarProjections;
        if (defaultType == null || (replaceArgumentsWithStarProjections = TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType)) == null) {
            replaceArgumentsWithStarProjections = this.getErroneousErasedBound();
        }
        return replaceArgumentsWithStarProjections;
    }
    
    private final KotlinType getErasedUpperBoundInternal(final TypeParameterDescriptor typeParameter, final ErasureTypeAttributes typeAttr) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes.getVisitedTypeParameters:()Ljava/util/Set;
        //     4: astore_3        /* visitedTypeParameters */
        //     5: aload_3         /* visitedTypeParameters */
        //     6: ifnull          30
        //     9: aload_3         /* visitedTypeParameters */
        //    10: aload_1         /* typeParameter */
        //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getOriginal:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    16: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    21: ifeq            30
        //    24: aload_0         /* this */
        //    25: aload_2         /* typeAttr */
        //    26: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser.getDefaultType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    29: areturn        
        //    30: aload_1         /* typeParameter */
        //    31: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    36: dup            
        //    37: ldc             "getDefaultType(...)"
        //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    45: aload_3         /* visitedTypeParameters */
        //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.extractTypeParametersFromUpperBounds:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/Set;)Ljava/util/Set;
        //    49: checkcast       Ljava/lang/Iterable;
        //    52: astore          $this$associate$iv
        //    54: iconst_0       
        //    55: istore          $i$f$associate
        //    57: aload           $this$associate$iv
        //    59: bipush          10
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //    67: bipush          16
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    72: istore          capacity$iv
        //    74: aload           $this$associate$iv
        //    76: astore          8
        //    78: new             Ljava/util/LinkedHashMap;
        //    81: dup            
        //    82: iload           capacity$iv
        //    84: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    87: checkcast       Ljava/util/Map;
        //    90: astore          destination$iv$iv
        //    92: iconst_0       
        //    93: istore          $i$f$associateTo
        //    95: aload           $this$associateTo$iv$iv
        //    97: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   102: astore          11
        //   104: aload           11
        //   106: invokeinterface java/util/Iterator.hasNext:()Z
        //   111: ifeq            226
        //   114: aload           11
        //   116: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   121: astore          element$iv$iv
        //   123: aload           destination$iv$iv
        //   125: astore          13
        //   127: aload           element$iv$iv
        //   129: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   132: astore          it
        //   134: iconst_0       
        //   135: istore          $i$a$-associate-TypeParameterUpperBoundEraser$getErasedUpperBoundInternal$erasedTypeParameters$1
        //   137: aload_3         /* visitedTypeParameters */
        //   138: ifnull          152
        //   141: aload_3         /* visitedTypeParameters */
        //   142: aload           it
        //   144: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   149: ifne            177
        //   152: aload_0         /* this */
        //   153: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser.projectionComputer:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureProjectionComputer;
        //   156: aload           it
        //   158: aload_2         /* typeAttr */
        //   159: aload_0         /* this */
        //   160: aload_0         /* this */
        //   161: aload           it
        //   163: aload_2         /* typeAttr */
        //   164: aload_1         /* typeParameter */
        //   165: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes.withNewVisitedTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;
        //   168: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser.getErasedUpperBound:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   171: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureProjectionComputer.computeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   174: goto            189
        //   177: aload           it
        //   179: aload_2         /* typeAttr */
        //   180: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeStarProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   183: dup            
        //   184: ldc             "makeStarProjection(...)"
        //   186: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   189: astore          boundProjection
        //   191: aload           it
        //   193: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   198: aload           boundProjection
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   203: astore          17
        //   205: aload           13
        //   207: aload           17
        //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   212: aload           17
        //   214: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   217: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   222: pop            
        //   223: goto            104
        //   226: aload           destination$iv$iv
        //   228: nop            
        //   229: astore          erasedTypeParameters
        //   231: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;
        //   234: aload           erasedTypeParameters
        //   236: iconst_0       
        //   237: iconst_2       
        //   238: aconst_null    
        //   239: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.createByConstructorsMap$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;Ljava/util/Map;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //   242: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.create:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   248: dup            
        //   249: ldc_w           "create(...)"
        //   252: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   255: astore          erasedTypeParametersSubstitutor
        //   257: aload_0         /* this */
        //   258: aload           erasedTypeParametersSubstitutor
        //   260: aload_1         /* typeParameter */
        //   261: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getUpperBounds:()Ljava/util/List;
        //   266: dup            
        //   267: ldc_w           "getUpperBounds(...)"
        //   270: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   273: aload_2         /* typeAttr */
        //   274: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser.substituteErasedUpperBounds:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;)Ljava/util/Set;
        //   277: astore          erasedUpperBounds
        //   279: aload           erasedUpperBounds
        //   281: checkcast       Ljava/util/Collection;
        //   284: invokeinterface java/util/Collection.isEmpty:()Z
        //   289: ifne            296
        //   292: iconst_1       
        //   293: goto            297
        //   296: iconst_0       
        //   297: ifeq            476
        //   300: aload_0         /* this */
        //   301: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser.options:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterErasureOptions;
        //   304: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterErasureOptions.getIntersectUpperBounds:()Z
        //   307: ifne            362
        //   310: aload           erasedUpperBounds
        //   312: invokeinterface java/util/Set.size:()I
        //   317: iconst_1       
        //   318: if_icmpne       325
        //   321: iconst_1       
        //   322: goto            326
        //   325: iconst_0       
        //   326: ifne            350
        //   329: iconst_0       
        //   330: istore          $i$a$-require-TypeParameterUpperBoundEraser$getErasedUpperBoundInternal$1
        //   332: ldc_w           "Should only be one computed upper bound if no need to intersect all bounds"
        //   335: astore          null
        //   337: new             Ljava/lang/IllegalArgumentException;
        //   340: dup            
        //   341: aload           8
        //   343: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   346: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   349: athrow         
        //   350: aload           erasedUpperBounds
        //   352: checkcast       Ljava/lang/Iterable;
        //   355: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   358: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   361: areturn        
        //   362: aload           erasedUpperBounds
        //   364: checkcast       Ljava/lang/Iterable;
        //   367: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   370: checkcast       Ljava/lang/Iterable;
        //   373: astore          $this$map$iv
        //   375: iconst_0       
        //   376: istore          $i$f$map
        //   378: aload           $this$map$iv
        //   380: astore          9
        //   382: new             Ljava/util/ArrayList;
        //   385: dup            
        //   386: aload           $this$map$iv
        //   388: bipush          10
        //   390: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   393: invokespecial   java/util/ArrayList.<init>:(I)V
        //   396: checkcast       Ljava/util/Collection;
        //   399: astore          destination$iv$iv
        //   401: iconst_0       
        //   402: istore          $i$f$mapTo
        //   404: aload           $this$mapTo$iv$iv
        //   406: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   411: astore          12
        //   413: aload           12
        //   415: invokeinterface java/util/Iterator.hasNext:()Z
        //   420: ifeq            463
        //   423: aload           12
        //   425: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   430: astore          item$iv$iv
        //   432: aload           destination$iv$iv
        //   434: aload           item$iv$iv
        //   436: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   439: astore          14
        //   441: astore          18
        //   443: iconst_0       
        //   444: istore          $i$a$-map-TypeParameterUpperBoundEraser$getErasedUpperBoundInternal$2
        //   446: aload           it
        //   448: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   451: aload           18
        //   453: swap           
        //   454: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   459: pop            
        //   460: goto            413
        //   463: aload           destination$iv$iv
        //   465: checkcast       Ljava/util/List;
        //   468: nop            
        //   469: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/IntersectionTypeKt.intersectTypes:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   472: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   475: areturn        
        //   476: aload_0         /* this */
        //   477: aload_2         /* typeAttr */
        //   478: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser.getDefaultType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   481: areturn        
        //    StackMapTable: 00 0F FC 00 1E 07 00 98 FF 00 49 00 0C 07 00 02 07 00 92 07 00 80 07 00 98 00 00 00 00 00 07 00 C0 00 07 00 C6 00 00 FE 00 2F 00 07 00 C0 07 00 92 18 4B 07 00 E3 FF 00 24 00 0A 07 00 02 07 00 92 07 00 80 00 00 00 00 00 00 07 00 C0 00 00 FF 00 45 00 07 07 00 02 00 07 00 80 00 00 00 07 00 98 00 00 40 01 FF 00 1B 00 07 00 00 00 00 00 00 07 00 98 00 00 40 01 17 0B FF 00 32 00 0D 00 00 00 00 00 00 00 00 00 00 07 01 16 00 07 00 C6 00 00 F9 00 31 FF 00 0C 00 03 07 00 02 00 07 00 80 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Set<KotlinType> substituteErasedUpperBounds(final TypeSubstitutor $this$substituteErasedUpperBounds, final List<? extends KotlinType> upperBounds, final ErasureTypeAttributes typeAttr) {
        final Set $this$substituteErasedUpperBounds_u24lambda_u246;
        final Set builder = $this$substituteErasedUpperBounds_u24lambda_u246 = SetsKt__SetsJVMKt.createSetBuilder();
        final int n = 0;
        for (final KotlinType upperBound : upperBounds) {
            final ClassifierDescriptor declaration = upperBound.getConstructor().getDeclarationDescriptor();
            if (declaration instanceof ClassDescriptor) {
                $this$substituteErasedUpperBounds_u24lambda_u246.add(TypeParameterUpperBoundEraser.Companion.replaceArgumentsOfUpperBound(upperBound, $this$substituteErasedUpperBounds, typeAttr.getVisitedTypeParameters(), this.options.getLeaveNonTypeParameterTypes()));
            }
            else if (declaration instanceof TypeParameterDescriptor) {
                final Set<TypeParameterDescriptor> visitedTypeParameters = typeAttr.getVisitedTypeParameters();
                if (visitedTypeParameters != null && visitedTypeParameters.contains(declaration)) {
                    $this$substituteErasedUpperBounds_u24lambda_u246.add(this.getDefaultType(typeAttr));
                }
                else {
                    final Set set = $this$substituteErasedUpperBounds_u24lambda_u246;
                    final List<KotlinType> upperBounds2 = ((TypeParameterDescriptor)declaration).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
                    set.addAll(this.substituteErasedUpperBounds($this$substituteErasedUpperBounds, upperBounds2, typeAttr));
                }
            }
            if (!this.options.getIntersectUpperBounds()) {
                break;
            }
        }
        return SetsKt__SetsJVMKt.build((Set<KotlinType>)builder);
    }
    
    private static final ErrorType erroneousErasedBound_delegate$lambda$0(final TypeParameterUpperBoundEraser this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return ErrorUtils.createErrorType(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, this$0.toString());
    }
    
    private static final KotlinType getErasedUpperBound$lambda$2(final TypeParameterUpperBoundEraser this$0, final DataToEraseUpperBound it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final DataToEraseUpperBound $this$getErasedUpperBound_u24lambda_u242_u24lambda_u241 = it;
        final int n = 0;
        return this$0.getErasedUpperBoundInternal($this$getErasedUpperBound_u24lambda_u242_u24lambda_u241.getTypeParameter(), $this$getErasedUpperBound_u24lambda_u242_u24lambda_u241.getTypeAttr());
    }
    
    static {
        Companion = new Companion(null);
    }
    
    private static final class DataToEraseUpperBound
    {
        @NotNull
        private final TypeParameterDescriptor typeParameter;
        @NotNull
        private final ErasureTypeAttributes typeAttr;
        
        public DataToEraseUpperBound(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final ErasureTypeAttributes typeAttr) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            this.typeParameter = typeParameter;
            this.typeAttr = typeAttr;
        }
        
        @NotNull
        public final TypeParameterDescriptor getTypeParameter() {
            return this.typeParameter;
        }
        
        @NotNull
        public final ErasureTypeAttributes getTypeAttr() {
            return this.typeAttr;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof DataToEraseUpperBound && Intrinsics.areEqual(((DataToEraseUpperBound)other).typeParameter, this.typeParameter) && Intrinsics.areEqual(((DataToEraseUpperBound)other).typeAttr, this.typeAttr);
        }
        
        @Override
        public int hashCode() {
            int result = this.typeParameter.hashCode();
            result += 31 * result + this.typeAttr.hashCode();
            return result;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.typeParameter + ", typeAttr=" + this.typeAttr + ')';
        }
    }
    
    @SourceDebugExtension({ "SMAP\nTypeParameterUpperBoundEraser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser$Companion\n+ 2 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n261#2,14:159\n276#2:177\n1557#3:173\n1628#3,3:174\n*S KotlinDebug\n*F\n+ 1 TypeParameterUpperBoundEraser.kt\norg/jetbrains/kotlin/types/TypeParameterUpperBoundEraser$Companion\n*L\n140#1:159,14\n140#1:177\n140#1:173\n140#1:174,3\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KotlinType replaceArgumentsOfUpperBound(@NotNull final KotlinType $this$replaceArgumentsOfUpperBound, @NotNull final TypeSubstitutor substitutor, @Nullable final Set<? extends TypeParameterDescriptor> visitedTypeParameters, final boolean leaveNonTypeParameterTypes) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "<this>"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* substitutor */
            //     7: ldc             "substitutor"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_1         /* $this$replaceArgumentsOfUpperBound */
            //    13: astore          $this$replaceArgumentsByParametersWith$iv
            //    15: iconst_0       
            //    16: istore          $i$f$replaceArgumentsByParametersWith
            //    18: aload           $this$replaceArgumentsByParametersWith$iv
            //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //    23: astore          unwrapped$iv
            //    25: aload           unwrapped$iv
            //    27: astore          9
            //    29: aload           9
            //    31: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
            //    34: ifeq            662
            //    37: aload           unwrapped$iv
            //    39: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
            //    42: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //    45: astore          $this$replaceArgumentsByParametersWith$iv$iv
            //    47: iconst_0       
            //    48: istore          $i$f$replaceArgumentsByParametersWith
            //    50: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //    52: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    55: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    60: invokeinterface java/util/List.isEmpty:()Z
            //    65: ifne            81
            //    68: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    73: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //    78: ifnonnull       86
            //    81: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //    83: goto            344
            //    86: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //    91: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    96: dup            
            //    97: ldc             "getParameters(...)"
            //    99: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   102: checkcast       Ljava/lang/Iterable;
            //   105: astore          $this$map$iv$iv$iv
            //   107: iconst_0       
            //   108: istore          $i$f$map
            //   110: aload           $this$map$iv$iv$iv
            //   112: astore          14
            //   114: new             Ljava/util/ArrayList;
            //   117: dup            
            //   118: aload           $this$map$iv$iv$iv
            //   120: bipush          10
            //   122: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   125: invokespecial   java/util/ArrayList.<init>:(I)V
            //   128: checkcast       Ljava/util/Collection;
            //   131: astore          destination$iv$iv$iv$iv
            //   133: iconst_0       
            //   134: istore          $i$f$mapTo
            //   136: aload           $this$mapTo$iv$iv$iv$iv
            //   138: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   143: astore          17
            //   145: aload           17
            //   147: invokeinterface java/util/Iterator.hasNext:()Z
            //   152: ifeq            326
            //   155: aload           17
            //   157: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   162: astore          item$iv$iv$iv$iv
            //   164: aload           destination$iv$iv$iv$iv
            //   166: aload           item$iv$iv$iv$iv
            //   168: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   171: astore          19
            //   173: astore          25
            //   175: iconst_0       
            //   176: istore          $i$a$-replaceArgumentsByParametersWith-TypeParameterUpperBoundEraser$Companion$replaceArgumentsOfUpperBound$replacedArguments$1
            //   178: aload_1         /* $this$replaceArgumentsOfUpperBound */
            //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
            //   182: aload           typeParameterDescriptor
            //   184: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getIndex:()I
            //   189: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
            //   192: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   195: astore          argument
            //   197: iload           leaveNonTypeParameterTypes
            //   199: ifeq            241
            //   202: aload           argument
            //   204: dup            
            //   205: ifnull          231
            //   208: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   213: dup            
            //   214: ifnull          231
            //   217: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.containsTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   220: ifne            227
            //   223: iconst_1       
            //   224: goto            233
            //   227: iconst_0       
            //   228: goto            233
            //   231: pop            
            //   232: iconst_0       
            //   233: ifeq            241
            //   236: aload           argument
            //   238: goto            314
            //   241: aload_3         /* visitedTypeParameters */
            //   242: ifnull          260
            //   245: aload_3         /* visitedTypeParameters */
            //   246: aload           typeParameterDescriptor
            //   248: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
            //   253: ifeq            260
            //   256: iconst_1       
            //   257: goto            261
            //   260: iconst_0       
            //   261: istore          isTypeParameterVisited
            //   263: aload           argument
            //   265: ifnull          296
            //   268: iload           isTypeParameterVisited
            //   270: ifne            296
            //   273: aload_2         /* substitutor */
            //   274: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.getSubstitution:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   277: aload           argument
            //   279: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   284: dup            
            //   285: ldc             "getType(...)"
            //   287: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   290: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   293: ifnonnull       311
            //   296: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
            //   299: dup            
            //   300: aload           typeParameterDescriptor
            //   302: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
            //   305: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   308: goto            313
            //   311: aload           argument
            //   313: nop            
            //   314: aload           25
            //   316: swap           
            //   317: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   322: pop            
            //   323: goto            145
            //   326: aload           destination$iv$iv$iv$iv
            //   328: checkcast       Ljava/util/List;
            //   331: nop            
            //   332: astore          newArguments$iv$iv
            //   334: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   336: aload           newArguments$iv$iv
            //   338: aconst_null    
            //   339: iconst_2       
            //   340: aconst_null    
            //   341: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   344: aload           unwrapped$iv
            //   346: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
            //   349: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType.getUpperBound:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   352: astore          10
            //   354: astore          24
            //   356: iconst_0       
            //   357: istore          $i$f$replaceArgumentsByParametersWith
            //   359: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   361: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   364: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   369: invokeinterface java/util/List.isEmpty:()Z
            //   374: ifne            390
            //   377: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   379: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   382: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   387: ifnonnull       395
            //   390: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   392: goto            653
            //   395: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   397: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   400: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   405: dup            
            //   406: ldc             "getParameters(...)"
            //   408: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   411: checkcast       Ljava/lang/Iterable;
            //   414: astore          $this$map$iv$iv$iv
            //   416: iconst_0       
            //   417: istore          $i$f$map
            //   419: aload           $this$map$iv$iv$iv
            //   421: astore          14
            //   423: new             Ljava/util/ArrayList;
            //   426: dup            
            //   427: aload           $this$map$iv$iv$iv
            //   429: bipush          10
            //   431: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   434: invokespecial   java/util/ArrayList.<init>:(I)V
            //   437: checkcast       Ljava/util/Collection;
            //   440: astore          destination$iv$iv$iv$iv
            //   442: iconst_0       
            //   443: istore          $i$f$mapTo
            //   445: aload           $this$mapTo$iv$iv$iv$iv
            //   447: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   452: astore          17
            //   454: aload           17
            //   456: invokeinterface java/util/Iterator.hasNext:()Z
            //   461: ifeq            635
            //   464: aload           17
            //   466: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   471: astore          item$iv$iv$iv$iv
            //   473: aload           destination$iv$iv$iv$iv
            //   475: aload           item$iv$iv$iv$iv
            //   477: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   480: astore          19
            //   482: astore          25
            //   484: iconst_0       
            //   485: istore          $i$a$-replaceArgumentsByParametersWith-TypeParameterUpperBoundEraser$Companion$replaceArgumentsOfUpperBound$replacedArguments$1
            //   487: aload_1         /* $this$replaceArgumentsOfUpperBound */
            //   488: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
            //   491: aload           typeParameterDescriptor
            //   493: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getIndex:()I
            //   498: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
            //   501: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   504: astore          argument
            //   506: iload           leaveNonTypeParameterTypes
            //   508: ifeq            550
            //   511: aload           argument
            //   513: dup            
            //   514: ifnull          540
            //   517: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   522: dup            
            //   523: ifnull          540
            //   526: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.containsTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   529: ifne            536
            //   532: iconst_1       
            //   533: goto            542
            //   536: iconst_0       
            //   537: goto            542
            //   540: pop            
            //   541: iconst_0       
            //   542: ifeq            550
            //   545: aload           argument
            //   547: goto            623
            //   550: aload_3         /* visitedTypeParameters */
            //   551: ifnull          569
            //   554: aload_3         /* visitedTypeParameters */
            //   555: aload           typeParameterDescriptor
            //   557: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
            //   562: ifeq            569
            //   565: iconst_1       
            //   566: goto            570
            //   569: iconst_0       
            //   570: istore          isTypeParameterVisited
            //   572: aload           argument
            //   574: ifnull          605
            //   577: iload           isTypeParameterVisited
            //   579: ifne            605
            //   582: aload_2         /* substitutor */
            //   583: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.getSubstitution:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   586: aload           argument
            //   588: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   593: dup            
            //   594: ldc             "getType(...)"
            //   596: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   599: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   602: ifnonnull       620
            //   605: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
            //   608: dup            
            //   609: aload           typeParameterDescriptor
            //   611: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
            //   614: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   617: goto            622
            //   620: aload           argument
            //   622: nop            
            //   623: aload           25
            //   625: swap           
            //   626: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   631: pop            
            //   632: goto            454
            //   635: aload           destination$iv$iv$iv$iv
            //   637: checkcast       Ljava/util/List;
            //   640: nop            
            //   641: astore          newArguments$iv$iv
            //   643: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   645: aload           newArguments$iv$iv
            //   647: aconst_null    
            //   648: iconst_2       
            //   649: aconst_null    
            //   650: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   653: aload           24
            //   655: swap           
            //   656: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //   659: goto            988
            //   662: aload           9
            //   664: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   667: ifeq            980
            //   670: aload           unwrapped$iv
            //   672: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   675: astore          $this$replaceArgumentsByParametersWith$iv$iv
            //   677: iconst_0       
            //   678: istore          $i$f$replaceArgumentsByParametersWith
            //   680: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   682: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   685: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   690: invokeinterface java/util/List.isEmpty:()Z
            //   695: ifne            711
            //   698: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   700: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   703: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
            //   708: ifnonnull       716
            //   711: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   713: goto            974
            //   716: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   718: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   721: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   726: dup            
            //   727: ldc             "getParameters(...)"
            //   729: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   732: checkcast       Ljava/lang/Iterable;
            //   735: astore          $this$map$iv$iv$iv
            //   737: iconst_0       
            //   738: istore          $i$f$map
            //   740: aload           $this$map$iv$iv$iv
            //   742: astore          14
            //   744: new             Ljava/util/ArrayList;
            //   747: dup            
            //   748: aload           $this$map$iv$iv$iv
            //   750: bipush          10
            //   752: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   755: invokespecial   java/util/ArrayList.<init>:(I)V
            //   758: checkcast       Ljava/util/Collection;
            //   761: astore          destination$iv$iv$iv$iv
            //   763: iconst_0       
            //   764: istore          $i$f$mapTo
            //   766: aload           $this$mapTo$iv$iv$iv$iv
            //   768: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   773: astore          17
            //   775: aload           17
            //   777: invokeinterface java/util/Iterator.hasNext:()Z
            //   782: ifeq            956
            //   785: aload           17
            //   787: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   792: astore          item$iv$iv$iv$iv
            //   794: aload           destination$iv$iv$iv$iv
            //   796: aload           item$iv$iv$iv$iv
            //   798: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   801: astore          19
            //   803: astore          25
            //   805: iconst_0       
            //   806: istore          $i$a$-replaceArgumentsByParametersWith-TypeParameterUpperBoundEraser$Companion$replaceArgumentsOfUpperBound$replacedArguments$1
            //   808: aload_1         /* $this$replaceArgumentsOfUpperBound */
            //   809: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
            //   812: aload           typeParameterDescriptor
            //   814: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getIndex:()I
            //   819: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.getOrNull:(Ljava/util/List;I)Ljava/lang/Object;
            //   822: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   825: astore          argument
            //   827: iload           leaveNonTypeParameterTypes
            //   829: ifeq            871
            //   832: aload           argument
            //   834: dup            
            //   835: ifnull          861
            //   838: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   843: dup            
            //   844: ifnull          861
            //   847: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.containsTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
            //   850: ifne            857
            //   853: iconst_1       
            //   854: goto            863
            //   857: iconst_0       
            //   858: goto            863
            //   861: pop            
            //   862: iconst_0       
            //   863: ifeq            871
            //   866: aload           argument
            //   868: goto            944
            //   871: aload_3         /* visitedTypeParameters */
            //   872: ifnull          890
            //   875: aload_3         /* visitedTypeParameters */
            //   876: aload           typeParameterDescriptor
            //   878: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
            //   883: ifeq            890
            //   886: iconst_1       
            //   887: goto            891
            //   890: iconst_0       
            //   891: istore          isTypeParameterVisited
            //   893: aload           argument
            //   895: ifnull          926
            //   898: iload           isTypeParameterVisited
            //   900: ifne            926
            //   903: aload_2         /* substitutor */
            //   904: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.getSubstitution:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   907: aload           argument
            //   909: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   914: dup            
            //   915: ldc             "getType(...)"
            //   917: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   920: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   923: ifnonnull       941
            //   926: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
            //   929: dup            
            //   930: aload           typeParameterDescriptor
            //   932: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
            //   935: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
            //   938: goto            943
            //   941: aload           argument
            //   943: nop            
            //   944: aload           25
            //   946: swap           
            //   947: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   952: pop            
            //   953: goto            775
            //   956: aload           destination$iv$iv$iv$iv
            //   958: checkcast       Ljava/util/List;
            //   961: nop            
            //   962: astore          newArguments$iv$iv
            //   964: aload           $this$replaceArgumentsByParametersWith$iv$iv
            //   966: aload           newArguments$iv$iv
            //   968: aconst_null    
            //   969: iconst_2       
            //   970: aconst_null    
            //   971: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   974: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //   977: goto            988
            //   980: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
            //   983: dup            
            //   984: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
            //   987: athrow         
            //   988: aload           unwrapped$iv
            //   990: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   993: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.inheritEnhancement:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
            //   996: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   999: nop            
            //  1000: astore          replacedArguments
            //  1002: aload_2         /* substitutor */
            //  1003: aload           replacedArguments
            //  1005: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
            //  1008: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.safeSubstitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //  1011: dup            
            //  1012: ldc             "safeSubstitute(...)"
            //  1014: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //  1017: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;Ljava/util/Set<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
            //    StackMapTable: 00 30 FF 00 51 00 0B 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 04 FF 00 3A 00 12 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 FF 00 51 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 07 00 6B 00 07 00 78 00 00 00 07 00 5C 00 00 43 07 00 04 41 01 07 12 40 01 FF 00 22 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 07 00 6B 00 00 00 00 00 07 00 5C 00 00 FF 00 0E 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 07 00 78 00 00 00 07 00 5C 00 00 FF 00 01 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 00 00 00 00 07 00 5C 00 01 07 00 78 40 07 00 78 FF 00 0B 00 10 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 00 FF 00 11 00 09 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 01 07 00 2E FF 00 2D 00 19 00 00 07 00 44 00 00 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 2E 00 00 FF 00 04 00 19 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 2E 00 00 FF 00 3A 00 19 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 00 00 00 07 00 2E 00 00 FF 00 51 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 07 00 6B 00 07 00 78 00 00 07 00 2E 07 00 5C 00 00 43 07 00 04 41 01 07 12 40 01 FF 00 22 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 07 00 6B 00 00 00 00 07 00 2E 07 00 5C 00 00 FF 00 0E 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 07 00 78 00 00 07 00 2E 07 00 5C 00 00 FF 00 01 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 00 00 00 07 00 2E 07 00 5C 00 01 07 00 78 40 07 00 78 FF 00 0B 00 19 00 00 07 00 44 00 00 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 00 00 00 00 00 00 00 07 00 2E 00 00 FF 00 11 00 19 00 00 07 00 44 00 00 00 00 00 07 00 48 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 2E 00 01 07 00 2E FF 00 08 00 0A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 07 00 48 00 00 FF 00 30 00 0B 00 00 07 00 44 00 00 00 00 00 07 00 48 00 07 00 2E 00 00 FF 00 04 00 0B 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 FF 00 3A 00 12 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 FF 00 51 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 07 00 6B 00 07 00 78 00 00 00 07 00 5C 00 00 43 07 00 04 41 01 07 12 40 01 FF 00 22 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 07 00 6B 00 00 00 00 00 07 00 5C 00 00 FF 00 0E 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 07 00 78 00 00 00 07 00 5C 00 00 FF 00 01 00 1A 00 07 00 22 07 00 44 07 00 46 01 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 07 00 62 00 00 00 00 00 00 00 07 00 5C 00 01 07 00 78 40 07 00 78 FF 00 0B 00 10 00 00 07 00 44 00 00 00 00 00 07 00 48 00 07 00 2E 00 00 00 00 07 00 5C 00 00 FF 00 11 00 09 00 00 07 00 44 00 00 00 00 00 07 00 48 00 01 07 00 2E FF 00 05 00 00 00 00 FF 00 07 00 09 00 00 07 00 44 00 00 00 00 00 07 00 48 00 01 07 00 48
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
