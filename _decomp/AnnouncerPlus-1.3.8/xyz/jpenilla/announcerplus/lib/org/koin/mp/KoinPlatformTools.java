// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.mp;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.org.koin.core.context.GlobalContext;
import xyz.jpenilla.announcerplus.lib.org.koin.core.context.KoinContext;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.PrintLogger;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Logger;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Level;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import java.util.UUID;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\r\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fJ\u0012\u0010\u0010\u001a\u00020\f2\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013J\u001e\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u00170\u0015\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\u0017J+\u0010\u0018\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\n\u0010\u001a\u001a\u00060\u0001j\u0002`\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001d¢\u0006\u0002\u0010\u001e¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/KoinPlatformTools;", "", "()V", "defaultContext", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/context/KoinContext;", "defaultLazyMode", "Lxyz/jpenilla/announcerplus/lib/kotlin/LazyThreadSafetyMode;", "defaultLogger", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "level", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Level;", "generateId", "", "getClassName", "kClass", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "getStackTrace", "e", "Ljava/lang/Exception;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Exception;", "safeHashMap", "", "K", "V", "synchronized", "R", "lock", "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/Lockable;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "koin-core" })
@SourceDebugExtension({ "SMAP\nKoinPlatformTools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KoinPlatformTools.kt\norg/koin/mp/KoinPlatformTools\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,42:1\n5261#2,7:43\n*S KotlinDebug\n*F\n+ 1 KoinPlatformTools.kt\norg/koin/mp/KoinPlatformTools\n*L\n30#1:43,7\n*E\n" })
public final class KoinPlatformTools
{
    @NotNull
    public static final KoinPlatformTools INSTANCE;
    
    private KoinPlatformTools() {
    }
    
    @NotNull
    public final String getStackTrace(@NotNull final Exception e) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "e"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/lang/StringBuilder;
        //     9: dup            
        //    10: invokespecial   java/lang/StringBuilder.<init>:()V
        //    13: aload_1         /* e */
        //    14: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    17: ldc             "\n\t"
        //    19: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    22: aload_1         /* e */
        //    23: invokevirtual   java/lang/Exception.getStackTrace:()[Ljava/lang/StackTraceElement;
        //    26: dup            
        //    27: ldc             "getStackTrace(...)"
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: checkcast       [Ljava/lang/Object;
        //    35: astore_2       
        //    36: astore          10
        //    38: iconst_0       
        //    39: istore_3        /* $i$f$takeWhile */
        //    40: new             Ljava/util/ArrayList;
        //    43: dup            
        //    44: invokespecial   java/util/ArrayList.<init>:()V
        //    47: astore          list$iv
        //    49: iconst_0       
        //    50: istore          5
        //    52: aload_2         /* $this$takeWhile$iv */
        //    53: arraylength    
        //    54: istore          6
        //    56: iload           5
        //    58: iload           6
        //    60: if_icmpge       132
        //    63: aload_2         /* $this$takeWhile$iv */
        //    64: iload           5
        //    66: aaload         
        //    67: astore          item$iv
        //    69: aload           item$iv
        //    71: checkcast       Ljava/lang/StackTraceElement;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-takeWhile-KoinPlatformTools$getStackTrace$1
        //    79: aload           it
        //    81: invokevirtual   java/lang/StackTraceElement.getClassName:()Ljava/lang/String;
        //    84: dup            
        //    85: ldc             "getClassName(...)"
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    90: checkcast       Ljava/lang/CharSequence;
        //    93: ldc             "sun.reflect"
        //    95: checkcast       Ljava/lang/CharSequence;
        //    98: iconst_0       
        //    99: iconst_2       
        //   100: aconst_null    
        //   101: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
        //   104: ifne            111
        //   107: iconst_1       
        //   108: goto            112
        //   111: iconst_0       
        //   112: ifne            118
        //   115: goto            132
        //   118: aload           list$iv
        //   120: aload           item$iv
        //   122: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   125: pop            
        //   126: iinc            5, 1
        //   129: goto            56
        //   132: aload           list$iv
        //   134: checkcast       Ljava/util/List;
        //   137: aload           10
        //   139: swap           
        //   140: checkcast       Ljava/lang/Iterable;
        //   143: ldc             "\n\t"
        //   145: checkcast       Ljava/lang/CharSequence;
        //   148: aconst_null    
        //   149: aconst_null    
        //   150: iconst_0       
        //   151: aconst_null    
        //   152: aconst_null    
        //   153: bipush          62
        //   155: aconst_null    
        //   156: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   159: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   162: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   165: areturn        
        //    StackMapTable: 00 05 FF 00 38 00 0B 07 00 02 07 00 4D 07 00 57 01 07 00 59 01 01 00 00 00 07 00 41 00 00 FF 00 36 00 0B 07 00 02 07 00 4D 07 00 57 01 07 00 59 01 01 07 00 04 07 00 5C 01 07 00 41 00 00 40 01 05 FF 00 0D 00 0B 07 00 02 07 00 4D 07 00 57 01 07 00 59 01 01 00 00 00 07 00 41 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final String getClassName(@NotNull final KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        final String name = JvmClassMappingKt.getJavaClass((KClass<Object>)kClass).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
    
    @NotNull
    public final String generateId() {
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final LazyThreadSafetyMode defaultLazyMode() {
        return LazyThreadSafetyMode.SYNCHRONIZED;
    }
    
    @NotNull
    public final Logger defaultLogger(@NotNull final Level level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new PrintLogger(level);
    }
    
    @NotNull
    public final KoinContext defaultContext() {
        return GlobalContext.INSTANCE;
    }
    
    public final <R> R synchronized(@NotNull final Object lock, @NotNull final Function0<? extends R> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "lock"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* block */
        //     7: ldc             "block"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* lock */
        //    13: astore_3       
        //    14: aload_3        
        //    15: monitorenter   
        //    16: nop            
        //    17: aload_2         /* block */
        //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    23: astore          4
        //    25: aload_3        
        //    26: monitorexit    
        //    27: aload           4
        //    29: goto            39
        //    32: astore          4
        //    34: aload_3        
        //    35: monitorexit    
        //    36: aload           4
        //    38: athrow         
        //    39: areturn        
        //    Signature:
        //  <R:Ljava/lang/Object;>(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0<+TR;>;)TR;
        //    StackMapTable: 00 02 FF 00 20 00 04 07 00 02 07 00 04 07 00 C5 07 00 04 00 01 07 00 CB FF 00 06 00 05 07 00 02 07 00 04 07 00 C5 07 00 04 07 00 04 00 01 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  16     25     32     39     Any
        //  32     34     32     39     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final <K, V> Map<K, V> safeHashMap() {
        return new ConcurrentHashMap<K, V>();
    }
    
    static {
        INSTANCE = new KoinPlatformTools();
    }
}
