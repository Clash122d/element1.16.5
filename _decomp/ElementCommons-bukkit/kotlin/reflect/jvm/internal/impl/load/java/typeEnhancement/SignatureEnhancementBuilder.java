// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.TuplesKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

final class SignatureEnhancementBuilder
{
    @NotNull
    private final Map<String, PredefinedFunctionEnhancementInfo> signatures;
    
    public SignatureEnhancementBuilder() {
        this.signatures = new LinkedHashMap<String, PredefinedFunctionEnhancementInfo>();
    }
    
    @NotNull
    public final Map<String, PredefinedFunctionEnhancementInfo> build() {
        return this.signatures;
    }
    
    public static final /* synthetic */ Map access$getSignatures$p(final SignatureEnhancementBuilder $this) {
        return $this.signatures;
    }
    
    public final class ClassEnhancementBuilder
    {
        @NotNull
        private final String className;
        
        public ClassEnhancementBuilder(final String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.className = className;
        }
        
        @NotNull
        public final String getClassName() {
            return this.className;
        }
        
        public final void function(@NotNull final String name, @Nullable final String errorsSinceLanguageVersion, @NotNull final Function1<? super FunctionEnhancementBuilder, Unit> block) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(block, "block");
            final Map access$getSignatures$p = SignatureEnhancementBuilder.access$getSignatures$p(SignatureEnhancementBuilder.this);
            final FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(name, errorsSinceLanguageVersion);
            block.invoke(functionEnhancementBuilder);
            final Pair<String, PredefinedFunctionEnhancementInfo> build = functionEnhancementBuilder.build();
            access$getSignatures$p.put(build.getFirst(), build.getSecond());
        }
        
        @SourceDebugExtension({ "SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1216#2,2:348\n1246#2,4:350\n1216#2,2:354\n1246#2,4:356\n1557#2:360\n1628#2,3:361\n1557#2:364\n1628#2,3:365\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder\n*L\n319#1:348,2\n319#1:350,4\n330#1:354,2\n330#1:356,4\n338#1:360\n338#1:361,3\n339#1:364\n339#1:365,3\n*E\n" })
        public final class FunctionEnhancementBuilder
        {
            @NotNull
            private final String functionName;
            @Nullable
            private final String errorsSinceLanguageVersion;
            @NotNull
            private final List<Pair<String, TypeEnhancementInfo>> parameters;
            @NotNull
            private Pair<String, TypeEnhancementInfo> returnType;
            
            public FunctionEnhancementBuilder(@Nullable final String functionName, final String errorsSinceLanguageVersion) {
                Intrinsics.checkNotNullParameter(functionName, "functionName");
                this.functionName = functionName;
                this.errorsSinceLanguageVersion = errorsSinceLanguageVersion;
                this.parameters = new ArrayList<Pair<String, TypeEnhancementInfo>>();
                this.returnType = TuplesKt.to("V", (TypeEnhancementInfo)null);
            }
            
            public final void parameter(@NotNull final String type, @NotNull final JavaTypeQualifiers... qualifiers) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "type"
                //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_2         /* qualifiers */
                //     7: ldc             "qualifiers"
                //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
                //    12: aload_0         /* this */
                //    13: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.parameters:Ljava/util/List;
                //    16: checkcast       Ljava/util/Collection;
                //    19: astore_3       
                //    20: aload_1         /* type */
                //    21: aload_2         /* qualifiers */
                //    22: arraylength    
                //    23: ifne            30
                //    26: iconst_1       
                //    27: goto            31
                //    30: iconst_0       
                //    31: ifeq            38
                //    34: aconst_null    
                //    35: goto            196
                //    38: aload_2         /* qualifiers */
                //    39: invokestatic    kotlin/collections/ArraysKt.withIndex:([Ljava/lang/Object;)Ljava/lang/Iterable;
                //    42: astore          4
                //    44: astore          14
                //    46: iconst_0       
                //    47: istore          $i$f$associateBy
                //    49: aload           $this$associateBy$iv
                //    51: bipush          10
                //    53: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    56: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
                //    59: bipush          16
                //    61: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
                //    64: istore          capacity$iv
                //    66: aload           $this$associateBy$iv
                //    68: astore          7
                //    70: new             Ljava/util/LinkedHashMap;
                //    73: dup            
                //    74: iload           capacity$iv
                //    76: invokespecial   java/util/LinkedHashMap.<init>:(I)V
                //    79: checkcast       Ljava/util/Map;
                //    82: astore          destination$iv$iv
                //    84: iconst_0       
                //    85: istore          $i$f$associateByTo
                //    87: aload           $this$associateByTo$iv$iv
                //    89: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    94: astore          10
                //    96: aload           10
                //    98: invokeinterface java/util/Iterator.hasNext:()Z
                //   103: ifeq            179
                //   106: aload           10
                //   108: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   113: astore          element$iv$iv
                //   115: aload           destination$iv$iv
                //   117: aload           element$iv$iv
                //   119: checkcast       Lkotlin/collections/IndexedValue;
                //   122: astore          12
                //   124: astore          15
                //   126: iconst_0       
                //   127: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$parameter$1
                //   129: aload           it
                //   131: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
                //   134: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
                //   137: aload           15
                //   139: swap           
                //   140: aload           element$iv$iv
                //   142: checkcast       Lkotlin/collections/IndexedValue;
                //   145: astore          12
                //   147: astore          16
                //   149: astore          15
                //   151: iconst_0       
                //   152: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$parameter$2
                //   154: aload           it
                //   156: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
                //   159: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
                //   162: astore          17
                //   164: aload           15
                //   166: aload           16
                //   168: aload           17
                //   170: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                //   175: pop            
                //   176: goto            96
                //   179: aload           destination$iv$iv
                //   181: nop            
                //   182: aload           14
                //   184: swap           
                //   185: astore          18
                //   187: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   190: dup            
                //   191: aload           18
                //   193: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.<init>:(Ljava/util/Map;)V
                //   196: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
                //   199: aload_3        
                //   200: swap           
                //   201: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   206: pop            
                //   207: return         
                //    StackMapTable: 00 06 FF 00 1E 00 04 00 00 07 00 4B 07 00 49 00 01 07 00 4D FF 00 00 00 04 00 00 07 00 4B 07 00 49 00 02 07 00 4D 01 46 07 00 4D FF 00 39 00 0F 00 00 00 07 00 49 00 00 00 00 07 00 6C 00 07 00 74 00 00 00 07 00 4D 00 00 FF 00 52 00 0F 00 00 00 07 00 49 00 00 00 00 07 00 6C 00 00 00 00 00 07 00 4D 00 00 FF 00 10 00 04 00 00 00 07 00 49 00 02 07 00 4D 07 00 93
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
            
            public final void returns(@NotNull final String type, @NotNull final JavaTypeQualifiers... qualifiers) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: ldc             "type"
                //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
                //     6: aload_2         /* qualifiers */
                //     7: ldc             "qualifiers"
                //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
                //    12: aload_0         /* this */
                //    13: aload_1         /* type */
                //    14: aload_2         /* qualifiers */
                //    15: invokestatic    kotlin/collections/ArraysKt.withIndex:([Ljava/lang/Object;)Ljava/lang/Iterable;
                //    18: astore_3       
                //    19: astore          14
                //    21: astore          13
                //    23: iconst_0       
                //    24: istore          $i$f$associateBy
                //    26: aload_3         /* $this$associateBy$iv */
                //    27: bipush          10
                //    29: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    32: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
                //    35: bipush          16
                //    37: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
                //    40: istore          capacity$iv
                //    42: aload_3         /* $this$associateBy$iv */
                //    43: astore          6
                //    45: new             Ljava/util/LinkedHashMap;
                //    48: dup            
                //    49: iload           capacity$iv
                //    51: invokespecial   java/util/LinkedHashMap.<init>:(I)V
                //    54: checkcast       Ljava/util/Map;
                //    57: astore          destination$iv$iv
                //    59: iconst_0       
                //    60: istore          $i$f$associateByTo
                //    62: aload           $this$associateByTo$iv$iv
                //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    69: astore          9
                //    71: aload           9
                //    73: invokeinterface java/util/Iterator.hasNext:()Z
                //    78: ifeq            154
                //    81: aload           9
                //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //    88: astore          element$iv$iv
                //    90: aload           destination$iv$iv
                //    92: aload           element$iv$iv
                //    94: checkcast       Lkotlin/collections/IndexedValue;
                //    97: astore          11
                //    99: astore          15
                //   101: iconst_0       
                //   102: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$returns$1
                //   104: aload           it
                //   106: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
                //   109: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
                //   112: aload           15
                //   114: swap           
                //   115: aload           element$iv$iv
                //   117: checkcast       Lkotlin/collections/IndexedValue;
                //   120: astore          11
                //   122: astore          16
                //   124: astore          15
                //   126: iconst_0       
                //   127: istore          $i$a$-associateBy-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$returns$2
                //   129: aload           it
                //   131: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
                //   134: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/JavaTypeQualifiers;
                //   137: astore          17
                //   139: aload           15
                //   141: aload           16
                //   143: aload           17
                //   145: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                //   150: pop            
                //   151: goto            71
                //   154: aload           destination$iv$iv
                //   156: nop            
                //   157: astore          15
                //   159: aload           13
                //   161: aload           14
                //   163: aload           15
                //   165: astore          18
                //   167: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   170: dup            
                //   171: aload           18
                //   173: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.<init>:(Ljava/util/Map;)V
                //   176: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
                //   179: putfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.returnType:Lkotlin/Pair;
                //   182: return         
                //    StackMapTable: 00 02 FF 00 47 00 0F 00 00 00 00 00 00 00 07 00 6C 00 07 00 74 00 00 00 07 00 02 07 00 4D 00 00 FF 00 52 00 0F 00 00 00 00 00 00 00 07 00 6C 00 00 00 00 00 07 00 02 07 00 4D 00 00
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
            
            public final void returns(@NotNull final JvmPrimitiveType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                final String desc = type.getDesc();
                Intrinsics.checkNotNullExpressionValue(desc, "getDesc(...)");
                this.returnType = TuplesKt.to(desc, (TypeEnhancementInfo)null);
            }
            
            @NotNull
            public final Pair<String, PredefinedFunctionEnhancementInfo> build() {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     3: astore_1       
                //     4: aload_0         /* this */
                //     5: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.this$0:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder;
                //     8: astore_2       
                //     9: aload_1        
                //    10: astore_3        /* $this$build_u24lambda_u246 */
                //    11: iconst_0       
                //    12: istore          $i$a$-with-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$build$1
                //    14: aload_3         /* $this$build_u24lambda_u246 */
                //    15: aload_2        
                //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder.getClassName:()Ljava/lang/String;
                //    19: aload_3         /* $this$build_u24lambda_u246 */
                //    20: aload_0         /* this */
                //    21: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.functionName:Ljava/lang/String;
                //    24: aload_0         /* this */
                //    25: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.parameters:Ljava/util/List;
                //    28: checkcast       Ljava/lang/Iterable;
                //    31: astore          5
                //    33: astore          6
                //    35: astore          7
                //    37: astore          8
                //    39: astore          9
                //    41: iconst_0       
                //    42: istore          $i$f$map
                //    44: aload           $this$map$iv
                //    46: astore          11
                //    48: new             Ljava/util/ArrayList;
                //    51: dup            
                //    52: aload           $this$map$iv
                //    54: bipush          10
                //    56: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //    59: invokespecial   java/util/ArrayList.<init>:(I)V
                //    62: checkcast       Ljava/util/Collection;
                //    65: astore          destination$iv$iv
                //    67: iconst_0       
                //    68: istore          $i$f$mapTo
                //    70: aload           $this$mapTo$iv$iv
                //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    77: astore          14
                //    79: aload           14
                //    81: invokeinterface java/util/Iterator.hasNext:()Z
                //    86: ifeq            132
                //    89: aload           14
                //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //    96: astore          item$iv$iv
                //    98: aload           destination$iv$iv
                //   100: aload           item$iv$iv
                //   102: checkcast       Lkotlin/Pair;
                //   105: astore          16
                //   107: astore          17
                //   109: iconst_0       
                //   110: istore          $i$a$-map-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$build$1$1
                //   112: aload           it
                //   114: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
                //   117: checkcast       Ljava/lang/String;
                //   120: aload           17
                //   122: swap           
                //   123: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   128: pop            
                //   129: goto            79
                //   132: aload           destination$iv$iv
                //   134: checkcast       Ljava/util/List;
                //   137: nop            
                //   138: astore          17
                //   140: aload           9
                //   142: aload           8
                //   144: aload           7
                //   146: aload           6
                //   148: aload           17
                //   150: aload_0         /* this */
                //   151: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.returnType:Lkotlin/Pair;
                //   154: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
                //   157: checkcast       Ljava/lang/String;
                //   160: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.jvmDescriptor:(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;
                //   163: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.signature:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
                //   166: aload_0         /* this */
                //   167: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.returnType:Lkotlin/Pair;
                //   170: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
                //   173: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   176: aload_0         /* this */
                //   177: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.parameters:Ljava/util/List;
                //   180: checkcast       Ljava/lang/Iterable;
                //   183: astore          5
                //   185: astore          6
                //   187: astore          9
                //   189: iconst_0       
                //   190: istore          $i$f$map
                //   192: aload           $this$map$iv
                //   194: astore          11
                //   196: new             Ljava/util/ArrayList;
                //   199: dup            
                //   200: aload           $this$map$iv
                //   202: bipush          10
                //   204: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //   207: invokespecial   java/util/ArrayList.<init>:(I)V
                //   210: checkcast       Ljava/util/Collection;
                //   213: astore          destination$iv$iv
                //   215: iconst_0       
                //   216: istore          $i$f$mapTo
                //   218: aload           $this$mapTo$iv$iv
                //   220: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //   225: astore          14
                //   227: aload           14
                //   229: invokeinterface java/util/Iterator.hasNext:()Z
                //   234: ifeq            280
                //   237: aload           14
                //   239: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   244: astore          item$iv$iv
                //   246: aload           destination$iv$iv
                //   248: aload           item$iv$iv
                //   250: checkcast       Lkotlin/Pair;
                //   253: astore          16
                //   255: astore          17
                //   257: iconst_0       
                //   258: istore          $i$a$-map-SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder$build$1$2
                //   260: aload           it
                //   262: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
                //   265: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
                //   268: aload           17
                //   270: swap           
                //   271: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   276: pop            
                //   277: goto            227
                //   280: aload           destination$iv$iv
                //   282: checkcast       Ljava/util/List;
                //   285: nop            
                //   286: astore          17
                //   288: aload           9
                //   290: aload           6
                //   292: aload           17
                //   294: aload_0         /* this */
                //   295: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/SignatureEnhancementBuilder$ClassEnhancementBuilder$FunctionEnhancementBuilder.errorsSinceLanguageVersion:Ljava/lang/String;
                //   298: astore          19
                //   300: astore          20
                //   302: astore          21
                //   304: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
                //   307: dup            
                //   308: aload           21
                //   310: aload           20
                //   312: aload           19
                //   314: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Ljava/util/List;Ljava/lang/String;)V
                //   317: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
                //   320: nop            
                //   321: nop            
                //   322: areturn        
                //    Signature:
                //  ()Lkotlin/Pair<Ljava/lang/String;Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;>;
                //    StackMapTable: 00 04 FF 00 4F 00 0F 07 00 02 00 00 00 00 00 07 00 4D 07 00 BE 07 00 4D 07 00 BE 00 00 07 00 49 00 07 00 74 00 00 F9 00 34 FF 00 5E 00 0F 07 00 02 00 00 00 00 00 07 00 93 00 00 07 00 4D 00 00 07 00 49 00 07 00 74 00 00 F9 00 34
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        }
    }
}
