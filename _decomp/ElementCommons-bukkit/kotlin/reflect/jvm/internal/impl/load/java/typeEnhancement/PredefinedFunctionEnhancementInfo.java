// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\npredefinedEnhancementInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,347:1\n1557#2:348\n1628#2,3:349\n*S KotlinDebug\n*F\n+ 1 predefinedEnhancementInfo.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo\n*L\n41#1:348\n41#1:349,3\n*E\n" })
public final class PredefinedFunctionEnhancementInfo
{
    @Nullable
    private final TypeEnhancementInfo returnTypeInfo;
    @NotNull
    private final List<TypeEnhancementInfo> parametersInfo;
    @Nullable
    private final String errorsSinceLanguageVersion;
    @Nullable
    private final PredefinedFunctionEnhancementInfo warningModeClone;
    
    public PredefinedFunctionEnhancementInfo(@Nullable final TypeEnhancementInfo returnTypeInfo, @NotNull final List<TypeEnhancementInfo> parametersInfo, @Nullable final String errorsSinceLanguageVersion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "parametersInfo"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_1         /* returnTypeInfo */
        //    12: putfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.returnTypeInfo:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //    15: aload_0         /* this */
        //    16: aload_2         /* parametersInfo */
        //    17: putfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.parametersInfo:Ljava/util/List;
        //    20: aload_0         /* this */
        //    21: aload_3         /* errorsSinceLanguageVersion */
        //    22: putfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.errorsSinceLanguageVersion:Ljava/lang/String;
        //    25: aload_0         /* this */
        //    26: aload_0         /* this */
        //    27: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.errorsSinceLanguageVersion:Ljava/lang/String;
        //    30: ifnull          196
        //    33: aload_0         /* this */
        //    34: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.returnTypeInfo:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //    37: dup            
        //    38: ifnull          47
        //    41: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.copyForWarnings:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //    44: goto            49
        //    47: pop            
        //    48: aconst_null    
        //    49: aload_0         /* this */
        //    50: getfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.parametersInfo:Ljava/util/List;
        //    53: checkcast       Ljava/lang/Iterable;
        //    56: astore          4
        //    58: astore          14
        //    60: astore          13
        //    62: iconst_0       
        //    63: istore          $i$f$map
        //    65: aload           $this$map$iv
        //    67: astore          6
        //    69: new             Ljava/util/ArrayList;
        //    72: dup            
        //    73: aload           $this$map$iv
        //    75: bipush          10
        //    77: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    80: invokespecial   java/util/ArrayList.<init>:(I)V
        //    83: checkcast       Ljava/util/Collection;
        //    86: astore          destination$iv$iv
        //    88: iconst_0       
        //    89: istore          $i$f$mapTo
        //    91: aload           $this$mapTo$iv$iv
        //    93: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    98: astore          9
        //   100: aload           9
        //   102: invokeinterface java/util/Iterator.hasNext:()Z
        //   107: ifeq            159
        //   110: aload           9
        //   112: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   117: astore          item$iv$iv
        //   119: aload           destination$iv$iv
        //   121: aload           item$iv$iv
        //   123: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   126: astore          11
        //   128: astore          15
        //   130: iconst_0       
        //   131: istore          $i$a$-map-PredefinedFunctionEnhancementInfo$warningModeClone$1
        //   133: aload           it
        //   135: dup            
        //   136: ifnull          145
        //   139: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo.copyForWarnings:()Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;
        //   142: goto            147
        //   145: pop            
        //   146: aconst_null    
        //   147: aload           15
        //   149: swap           
        //   150: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   155: pop            
        //   156: goto            100
        //   159: aload           destination$iv$iv
        //   161: checkcast       Ljava/util/List;
        //   164: nop            
        //   165: astore          15
        //   167: aload           13
        //   169: aload           14
        //   171: aload           15
        //   173: aconst_null    
        //   174: astore          16
        //   176: astore          17
        //   178: astore          18
        //   180: new             Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
        //   183: dup            
        //   184: aload           18
        //   186: aload           17
        //   188: aload           16
        //   190: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Ljava/util/List;Ljava/lang/String;)V
        //   193: goto            197
        //   196: aconst_null    
        //   197: putfield        kotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo.warningModeClone:Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/PredefinedFunctionEnhancementInfo;
        //   200: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/TypeEnhancementInfo;>;Ljava/lang/String;)V
        //    StackMapTable: 00 08 FF 00 2F 00 01 07 00 02 00 02 07 00 02 07 00 28 FF 00 01 00 01 07 00 02 00 02 07 00 02 07 00 28 FF 00 32 00 0F 00 00 00 00 00 00 00 07 00 3B 00 07 00 41 00 00 00 07 00 02 07 00 28 00 00 FF 00 2C 00 10 00 00 00 00 00 00 00 07 00 3B 00 07 00 41 00 00 00 07 00 02 07 00 28 07 00 3B 00 01 07 00 28 41 07 00 28 FF 00 0B 00 0F 00 00 00 00 00 00 00 07 00 3B 00 00 00 00 00 07 00 02 07 00 28 00 00 FF 00 24 00 00 00 01 07 00 02 FF 00 00 00 00 00 02 07 00 02 07 00 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final TypeEnhancementInfo getReturnTypeInfo() {
        return this.returnTypeInfo;
    }
    
    @NotNull
    public final List<TypeEnhancementInfo> getParametersInfo() {
        return this.parametersInfo;
    }
    
    @Nullable
    public final String getErrorsSinceLanguageVersion() {
        return this.errorsSinceLanguageVersion;
    }
    
    @Nullable
    public final PredefinedFunctionEnhancementInfo getWarningModeClone() {
        return this.warningModeClone;
    }
    
    public PredefinedFunctionEnhancementInfo() {
        this(null, null, null, 7, null);
    }
}
