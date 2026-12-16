// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nCapturedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,153:1\n1557#2:154\n1628#2,3:155\n37#3,2:158\n*S KotlinDebug\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n*L\n125#1:154\n125#1:155,3\n127#1:158,2\n*E\n" })
public final class CapturedTypeConstructorKt
{
    @NotNull
    public static final KotlinType createCapturedType(@NotNull final TypeProjection typeProjection) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        return new CapturedType(typeProjection, null, false, null, 14, null);
    }
    
    public static final boolean isCaptured(@NotNull final KotlinType $this$isCaptured) {
        Intrinsics.checkNotNullParameter($this$isCaptured, "<this>");
        return $this$isCaptured.getConstructor() instanceof CapturedTypeConstructor;
    }
    
    @NotNull
    public static final TypeSubstitution wrapWithCapturingSubstitution(@NotNull final TypeSubstitution $this$wrapWithCapturingSubstitution, final boolean needApproximation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$wrapWithCapturingSubstitution */
        //     7: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    10: ifeq            201
        //    13: aload_0         /* $this$wrapWithCapturingSubstitution */
        //    14: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.getParameters:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    20: aload_0         /* $this$wrapWithCapturingSubstitution */
        //    21: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.getArguments:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    27: aload_0         /* $this$wrapWithCapturingSubstitution */
        //    28: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.getParameters:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.zip:([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;
        //    37: checkcast       Ljava/lang/Iterable;
        //    40: astore_2       
        //    41: astore          11
        //    43: iconst_0       
        //    44: istore_3        /* $i$f$map */
        //    45: aload_2         /* $this$map$iv */
        //    46: astore          4
        //    48: new             Ljava/util/ArrayList;
        //    51: dup            
        //    52: aload_2         /* $this$map$iv */
        //    53: bipush          10
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    58: invokespecial   java/util/ArrayList.<init>:(I)V
        //    61: checkcast       Ljava/util/Collection;
        //    64: astore          destination$iv$iv
        //    66: iconst_0       
        //    67: istore          $i$f$mapTo
        //    69: aload           $this$mapTo$iv$iv
        //    71: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    76: astore          7
        //    78: aload           7
        //    80: invokeinterface java/util/Iterator.hasNext:()Z
        //    85: ifeq            142
        //    88: aload           7
        //    90: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    95: astore          item$iv$iv
        //    97: aload           destination$iv$iv
        //    99: aload           item$iv$iv
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   104: astore          9
        //   106: astore          12
        //   108: iconst_0       
        //   109: istore          $i$a$-map-CapturedTypeConstructorKt$wrapWithCapturingSubstitution$1
        //   111: aload           it
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   116: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   119: aload           it
        //   121: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   124: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt.createCapturedIfNeeded:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   130: aload           12
        //   132: swap           
        //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   138: pop            
        //   139: goto            78
        //   142: aload           destination$iv$iv
        //   144: checkcast       Ljava/util/List;
        //   147: nop            
        //   148: aload           11
        //   150: swap           
        //   151: checkcast       Ljava/util/Collection;
        //   154: astore_2       
        //   155: nop            
        //   156: iconst_0       
        //   157: istore_3        /* $i$f$toTypedArray */
        //   158: aload_2         /* $this$toTypedArray$iv */
        //   159: astore          thisCollection$iv
        //   161: aload           thisCollection$iv
        //   163: iconst_0       
        //   164: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   167: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   172: checkcast       [Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   175: iload_1         /* needApproximation */
        //   176: istore          13
        //   178: astore          14
        //   180: astore          15
        //   182: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
        //   185: dup            
        //   186: aload           15
        //   188: aload           14
        //   190: iload           13
        //   192: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.<init>:([Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;Z)V
        //   195: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   198: goto            213
        //   201: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2;
        //   204: dup            
        //   205: aload_0         /* $this$wrapWithCapturingSubstitution */
        //   206: iload_1         /* needApproximation */
        //   207: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/calls/inference/CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;Z)V
        //   210: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   213: areturn        
        //    StackMapTable: 00 04 FF 00 4E 00 0C 00 01 00 00 00 07 00 4B 00 07 00 51 00 00 00 07 00 53 00 00 FF 00 3F 00 0C 00 01 00 00 00 07 00 4B 00 00 00 00 00 07 00 53 00 00 FF 00 3A 00 02 07 00 7C 01 00 00 FF 00 0B 00 00 00 01 07 00 7C
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final TypeProjection createCapturedIfNeeded(final TypeProjection $this$createCapturedIfNeeded, final TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || $this$createCapturedIfNeeded.getProjectionKind() == Variance.INVARIANT) {
            return $this$createCapturedIfNeeded;
        }
        if (typeParameterDescriptor.getVariance() == $this$createCapturedIfNeeded.getProjectionKind()) {
            TypeProjection typeProjection;
            if ($this$createCapturedIfNeeded.isStarProjection()) {
                final StorageManager no_LOCKS = LockBasedStorageManager.NO_LOCKS;
                Intrinsics.checkNotNullExpressionValue(no_LOCKS, "NO_LOCKS");
                typeProjection = new TypeProjectionImpl(new LazyWrappedType(no_LOCKS, new CapturedTypeConstructorKt$$Lambda$0($this$createCapturedIfNeeded)));
            }
            else {
                typeProjection = new TypeProjectionImpl($this$createCapturedIfNeeded.getType());
            }
            return typeProjection;
        }
        return new TypeProjectionImpl(createCapturedType($this$createCapturedIfNeeded));
    }
    
    private static final KotlinType createCapturedIfNeeded$lambda$1(final TypeProjection $this_createCapturedIfNeeded) {
        Intrinsics.checkNotNullParameter($this_createCapturedIfNeeded, "$this_createCapturedIfNeeded");
        final KotlinType type = $this_createCapturedIfNeeded.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
}
