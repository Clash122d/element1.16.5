// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.full.KClassifiers;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClassifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\b0\u0002\"\b\b\u0000\u0010\b*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0000\u001a \u0010\u000b\u001a\u00020\f\"\b\b\u0000\u0010\b*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0000\u001a\b\u0010\r\u001a\u00020\u000eH\u0000\u001a6\u0010\u001a\u001a\u00020\u0010\"\b\b\u0000\u0010\b*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001c\u001a\u00020\u0016H\u0000\u001a6\u0010\u001d\u001a\u00020\u0010\"\b\b\u0000\u0010\b*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001c\u001a\u00020\u0016H\u0002\"$\u0010\u0000\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"6\u0010\u0017\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013j\u0002`\u0019\u0012\u0004\u0012\u00020\u00100\u00180\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*0\b\u0002\u0010\u0012\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u00132\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0004\u0012\u00020\u00160\u0013¨\u0006\u001e" }, d2 = { "K_CLASS_CACHE", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CacheByClass;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;", "", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "K_PACKAGE_CACHE", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KPackageImpl;", "getOrCreateKotlinClass", "T", "jClass", "Ljava/lang/Class;", "getOrCreateKotlinPackage", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KDeclarationContainer;", "clearCaches", "", "CACHE_FOR_BASE_CLASSIFIERS", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Key", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;", "", "CACHE_FOR_GENERIC_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/Key;", "getOrCreateKType", "arguments", "isMarkedNullable", "getOrCreateKTypeWithTypeArguments", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\ncaches.kt\nKotlin\n*S Kotlin\n*F\n+ 1 caches.kt\nkotlin/reflect/jvm/internal/CachesKt\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n72#2,2:75\n1#3:77\n*S KotlinDebug\n*F\n+ 1 caches.kt\nkotlin/reflect/jvm/internal/CachesKt\n*L\n68#1:75,2\n68#1:77\n*E\n" })
public final class CachesKt
{
    @NotNull
    private static final CacheByClass<KClassImpl<?>> K_CLASS_CACHE;
    @NotNull
    private static final CacheByClass<KPackageImpl> K_PACKAGE_CACHE;
    @NotNull
    private static final CacheByClass<KType> CACHE_FOR_BASE_CLASSIFIERS;
    @NotNull
    private static final CacheByClass<KType> CACHE_FOR_NULLABLE_BASE_CLASSIFIERS;
    @NotNull
    private static final CacheByClass<ConcurrentHashMap<Pair<List<KTypeProjection>, Boolean>, KType>> CACHE_FOR_GENERIC_CLASSIFIERS;
    
    @NotNull
    public static final <T> KClassImpl<T> getOrCreateKotlinClass(@NotNull final Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        final KClassImpl<?> value = CachesKt.K_CLASS_CACHE.get(jClass);
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl<T>)value;
    }
    
    @NotNull
    public static final <T> KDeclarationContainer getOrCreateKotlinPackage(@NotNull final Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return CachesKt.K_PACKAGE_CACHE.get(jClass);
    }
    
    public static final void clearCaches() {
        CachesKt.K_CLASS_CACHE.clear();
        CachesKt.K_PACKAGE_CACHE.clear();
        CachesKt.CACHE_FOR_BASE_CLASSIFIERS.clear();
        CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.clear();
        CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.clear();
    }
    
    @NotNull
    public static final <T> KType getOrCreateKType(@NotNull final Class<T> jClass, @NotNull final List<KTypeProjection> arguments, final boolean isMarkedNullable) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return arguments.isEmpty() ? (isMarkedNullable ? CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.get(jClass) : CachesKt.CACHE_FOR_BASE_CLASSIFIERS.get(jClass)) : getOrCreateKTypeWithTypeArguments((Class<Object>)jClass, arguments, isMarkedNullable);
    }
    
    private static final <T> KType getOrCreateKTypeWithTypeArguments(final Class<T> jClass, final List<KTypeProjection> arguments, final boolean isMarkedNullable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* jClass */
        //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CacheByClass.get:(Ljava/lang/Class;)Ljava/lang/Object;
        //     7: checkcast       Ljava/util/concurrent/ConcurrentHashMap;
        //    10: astore_3        /* cache */
        //    11: aload_3         /* cache */
        //    12: checkcast       Ljava/util/concurrent/ConcurrentMap;
        //    15: astore          4
        //    17: aload_1         /* arguments */
        //    18: iload_2         /* isMarkedNullable */
        //    19: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    25: astore          key$iv
        //    27: iconst_0       
        //    28: istore          $i$f$getOrPut
        //    30: aload           $this$getOrPut$iv
        //    32: aload           key$iv
        //    34: invokeinterface java/util/concurrent/ConcurrentMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    39: dup            
        //    40: ifnonnull       86
        //    43: pop            
        //    44: iconst_0       
        //    45: istore          $i$a$-getOrPut-CachesKt$getOrCreateKTypeWithTypeArguments$1
        //    47: aload_0         /* jClass */
        //    48: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CachesKt.getOrCreateKotlinClass:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/KClassImpl;
        //    51: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClassifier;
        //    54: aload_1         /* arguments */
        //    55: iload_2         /* isMarkedNullable */
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    59: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/full/KClassifiers.createType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //    62: astore          default$iv
        //    64: iconst_0       
        //    65: istore          $i$a$-let-MapsKt__MapsJVMKt$getOrPut$1$iv
        //    67: aload           $this$getOrPut$iv
        //    69: aload           key$iv
        //    71: aload           default$iv
        //    73: invokeinterface java/util/concurrent/ConcurrentMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    78: dup            
        //    79: ifnonnull       85
        //    82: pop            
        //    83: aload           default$iv
        //    85: nop            
        //    86: nop            
        //    87: dup            
        //    88: ldc             "getOrPut(...)"
        //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //    96: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Ljava/lang/Class<TT;>;Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeProjection;>;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;
        //    StackMapTable: 00 02 FF 00 55 00 00 00 01 07 00 04 40 07 00 04
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final KClassImpl K_CLASS_CACHE$lambda$0(final Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new KClassImpl(it);
    }
    
    private static final KPackageImpl K_PACKAGE_CACHE$lambda$1(final Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new KPackageImpl(it);
    }
    
    private static final KType CACHE_FOR_BASE_CLASSIFIERS$lambda$2(final Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return KClassifiers.createType(getOrCreateKotlinClass((Class<Object>)it), CollectionsKt__CollectionsKt.emptyList(), false, CollectionsKt__CollectionsKt.emptyList());
    }
    
    private static final KType CACHE_FOR_NULLABLE_BASE_CLASSIFIERS$lambda$3(final Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return KClassifiers.createType(getOrCreateKotlinClass((Class<Object>)it), CollectionsKt__CollectionsKt.emptyList(), true, CollectionsKt__CollectionsKt.emptyList());
    }
    
    private static final ConcurrentHashMap CACHE_FOR_GENERIC_CLASSIFIERS$lambda$4(final Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }
    
    static {
        K_CLASS_CACHE = CacheByClassKt.createCache((Function1<? super Class<?>, ? extends KClassImpl<?>>)CachesKt$$Lambda$0.INSTANCE);
        K_PACKAGE_CACHE = CacheByClassKt.createCache((Function1<? super Class<?>, ? extends KPackageImpl>)CachesKt$$Lambda$1.INSTANCE);
        CACHE_FOR_BASE_CLASSIFIERS = CacheByClassKt.createCache((Function1<? super Class<?>, ? extends KType>)CachesKt$$Lambda$2.INSTANCE);
        CACHE_FOR_NULLABLE_BASE_CLASSIFIERS = CacheByClassKt.createCache((Function1<? super Class<?>, ? extends KType>)CachesKt$$Lambda$3.INSTANCE);
        CACHE_FOR_GENERIC_CLASSIFIERS = CacheByClassKt.createCache((Function1<? super Class<?>, ? extends ConcurrentHashMap<Pair<List<KTypeProjection>, Boolean>, KType>>)CachesKt$$Lambda$4.INSTANCE);
    }
}
