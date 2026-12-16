// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nFunctionTypeKindExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionTypeKindExtractor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionTypeKindExtractor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,70:1\n1485#2:71\n1510#2,3:72\n1513#2,3:82\n1755#2,3:85\n381#3,7:75\n*S KotlinDebug\n*F\n+ 1 FunctionTypeKindExtractor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionTypeKindExtractor\n*L\n32#1:71\n32#1:72,3\n32#1:82,3\n54#1:85,3\n32#1:75,7\n*E\n" })
public final class FunctionTypeKindExtractor
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final List<FunctionTypeKind> kinds;
    @NotNull
    private final Map<FqName, List<FunctionTypeKind>> knownKindsByPackageFqName;
    @NotNull
    private static final FunctionTypeKindExtractor Default;
    
    public FunctionTypeKindExtractor(@NotNull final List<? extends FunctionTypeKind> kinds) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kinds"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* kinds */
        //    12: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.kinds:Ljava/util/List;
        //    15: aload_0         /* this */
        //    16: aload_0         /* this */
        //    17: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.kinds:Ljava/util/List;
        //    20: checkcast       Ljava/lang/Iterable;
        //    23: astore_2       
        //    24: astore          16
        //    26: iconst_0       
        //    27: istore_3        /* $i$f$groupBy */
        //    28: aload_2         /* $this$groupBy$iv */
        //    29: astore          4
        //    31: new             Ljava/util/LinkedHashMap;
        //    34: dup            
        //    35: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    38: checkcast       Ljava/util/Map;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$groupByTo
        //    46: aload           $this$groupByTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          7
        //    55: aload           7
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            167
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-groupBy-FunctionTypeKindExtractor$knownKindsByPackageFqName$1
        //    84: aload           it
        //    86: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    89: astore          key$iv$iv
        //    91: aload           destination$iv$iv
        //    93: astore          $this$getOrPut$iv$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$getOrPut
        //    98: aload           $this$getOrPut$iv$iv$iv
        //   100: aload           key$iv$iv
        //   102: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   107: astore          value$iv$iv$iv
        //   109: aload           value$iv$iv$iv
        //   111: ifnonnull       146
        //   114: iconst_0       
        //   115: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   117: new             Ljava/util/ArrayList;
        //   120: dup            
        //   121: invokespecial   java/util/ArrayList.<init>:()V
        //   124: checkcast       Ljava/util/List;
        //   127: astore          answer$iv$iv$iv
        //   129: aload           $this$getOrPut$iv$iv$iv
        //   131: aload           key$iv$iv
        //   133: aload           answer$iv$iv$iv
        //   135: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   140: pop            
        //   141: aload           answer$iv$iv$iv
        //   143: goto            148
        //   146: aload           value$iv$iv$iv
        //   148: nop            
        //   149: checkcast       Ljava/util/List;
        //   152: astore          list$iv$iv
        //   154: aload           list$iv$iv
        //   156: aload           element$iv$iv
        //   158: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   163: pop            
        //   164: goto            55
        //   167: aload           destination$iv$iv
        //   169: nop            
        //   170: aload           16
        //   172: swap           
        //   173: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKindExtractor.knownKindsByPackageFqName:Ljava/util/Map;
        //   176: return         
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind;>;)V
        //    StackMapTable: 00 04 FF 00 37 00 11 00 00 00 00 00 07 00 3C 00 07 00 42 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 5A 00 11 00 00 00 00 00 07 00 3C 00 07 00 42 07 00 04 00 00 00 00 00 07 00 04 00 07 00 02 00 00 FF 00 01 00 11 00 00 00 00 00 07 00 3C 00 07 00 42 07 00 04 00 00 00 00 00 00 00 07 00 02 00 01 07 00 04 FF 00 12 00 11 00 00 00 00 00 07 00 3C 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final FunctionTypeKind getFunctionalClassKind(@NotNull final FqName packageFqName, @NotNull final String className) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        final KindWithArity functionalClassKindWithArity = this.getFunctionalClassKindWithArity(packageFqName, className);
        return (functionalClassKindWithArity != null) ? functionalClassKindWithArity.getKind() : null;
    }
    
    @Nullable
    public final KindWithArity getFunctionalClassKindWithArity(@NotNull final FqName packageFqName, @NotNull final String className) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        final List list = this.knownKindsByPackageFqName.get(packageFqName);
        if (list == null) {
            return null;
        }
        final List kinds = list;
        for (final FunctionTypeKind kind : kinds) {
            if (StringsKt__StringsJVMKt.startsWith$default(className, kind.getClassNamePrefix(), false, 2, null)) {
                final String substring = className.substring(kind.getClassNamePrefix().length());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                final Integer int1 = this.toInt(substring);
                if (int1 != null) {
                    final int arity = int1;
                    return new KindWithArity(kind, arity);
                }
                continue;
            }
        }
        return null;
    }
    
    private final Integer toInt(final String s) {
        if (s.length() == 0) {
            return null;
        }
        int result = 0;
        for (int i = 0; i < s.length(); ++i) {
            final char c = s.charAt(i);
            final int d = c - '0';
            if (0 > d || d >= 10) {
                return null;
            }
            result = result * 10 + d;
        }
        return result;
    }
    
    public static final /* synthetic */ FunctionTypeKindExtractor access$getDefault$cp() {
        return FunctionTypeKindExtractor.Default;
    }
    
    static {
        Companion = new Companion(null);
        Default = new FunctionTypeKindExtractor(CollectionsKt__CollectionsKt.listOf(new FunctionTypeKind[] { FunctionTypeKind.Function.INSTANCE, FunctionTypeKind.SuspendFunction.INSTANCE, FunctionTypeKind.KFunction.INSTANCE, FunctionTypeKind.KSuspendFunction.INSTANCE }));
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final FunctionTypeKindExtractor getDefault() {
            return FunctionTypeKindExtractor.access$getDefault$cp();
        }
    }
    
    public static final class KindWithArity
    {
        @NotNull
        private final FunctionTypeKind kind;
        private final int arity;
        
        public KindWithArity(@NotNull final FunctionTypeKind kind, final int arity) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.arity = arity;
        }
        
        @NotNull
        public final FunctionTypeKind getKind() {
            return this.kind;
        }
        
        @NotNull
        public final FunctionTypeKind component1() {
            return this.kind;
        }
        
        public final int component2() {
            return this.arity;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "KindWithArity(kind=" + this.kind + ", arity=" + this.arity + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.kind.hashCode();
            result = result * 31 + Integer.hashCode(this.arity);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KindWithArity)) {
                return false;
            }
            final KindWithArity kindWithArity = (KindWithArity)other;
            return Intrinsics.areEqual(this.kind, kindWithArity.kind) && this.arity == kindWithArity.arity;
        }
    }
}
