// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.flags;

import java.util.Set;
import com.sk89q.worldguard.protection.flags.FlagContext;
import kotlin.jvm.internal.Intrinsics;
import com.sk89q.worldguard.protection.flags.Flag;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import com.sk89q.worldguard.protection.flags.SetFlag;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010#
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010	\u001a\b\u0012\u0004\u0012\u00028\u00000
                                                   2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/wgaddons/flags/CustomSetFlag;", "T", "Lcom/sk89q/worldguard/protection/flags/SetFlag;", "name", "", "subFlag", "Lcom/sk89q/worldguard/protection/flags/Flag;", "<init>", "(Ljava/lang/String;Lcom/sk89q/worldguard/protection/flags/Flag;)V", "parseInput", "", "context", "Lcom/sk89q/worldguard/protection/flags/FlagContext;", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        CustomSetFlag.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CustomSetFlag.kt
                        ru/elementcraft/wgaddons/flags/CustomSetFlag
                        + 2 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        *L
                        1#1,31:1
                        37#2:32
                        36#2,3:33
                        *S KotlinDebug
                        *F
                        + 1 CustomSetFlag.kt
                        ru/elementcraft/wgaddons/flags/CustomSetFlag
                        *L
                        17#1:32
                        17#1:33,3
                        *E
                        """ })
public final class CustomSetFlag<T> extends SetFlag<T>
{
    public CustomSetFlag(@NotNull final String name, @NotNull final Flag<T> subFlag) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)subFlag, "subFlag");
        super(name, (Flag)subFlag);
    }
    
    @NotNull
    public Set<T> parseInput(@NotNull final FlagContext context) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "context"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* context */
        //     7: invokevirtual   com/sk89q/worldguard/protection/flags/FlagContext.getUserInput:()Ljava/lang/String;
        //    10: astore_2        /* input */
        //    11: aload_2         /* input */
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    15: aload_2         /* input */
        //    16: checkcast       Ljava/lang/CharSequence;
        //    19: invokeinterface java/lang/CharSequence.length:()I
        //    24: ifne            31
        //    27: iconst_1       
        //    28: goto            32
        //    31: iconst_0       
        //    32: ifeq            46
        //    35: new             Ljava/util/LinkedHashSet;
        //    38: dup            
        //    39: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    42: checkcast       Ljava/util/Set;
        //    45: areturn        
        //    46: new             Ljava/util/LinkedHashSet;
        //    49: dup            
        //    50: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    53: checkcast       Ljava/util/Set;
        //    56: astore_3        /* items */
        //    57: aload_2         /* input */
        //    58: checkcast       Ljava/lang/CharSequence;
        //    61: astore          5
        //    63: new             Lkotlin/text/Regex;
        //    66: dup            
        //    67: ldc             ",(?=([^\"]*\"[^\"]*\")*[^\"]*$)"
        //    69: invokespecial   kotlin/text/Regex.<init>:(Ljava/lang/String;)V
        //    72: astore          6
        //    74: iconst_0       
        //    75: istore          7
        //    77: aload           6
        //    79: aload           5
        //    81: iload           7
        //    83: invokevirtual   kotlin/text/Regex.split:(Ljava/lang/CharSequence;I)Ljava/util/List;
        //    86: checkcast       Ljava/util/Collection;
        //    89: astore          5
        //    91: nop            
        //    92: iconst_0       
        //    93: istore          $i$f$toTypedArray
        //    95: aload           $this$toTypedArray$iv
        //    97: astore          thisCollection$iv
        //    99: aload           thisCollection$iv
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/String;
        //   105: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   110: checkcast       [Ljava/lang/String;
        //   113: astore          4
        //   115: iconst_0       
        //   116: istore          5
        //   118: aload           4
        //   120: arraylength    
        //   121: istore          6
        //   123: iload           5
        //   125: iload           6
        //   127: if_icmpge       220
        //   130: aload           4
        //   132: iload           5
        //   134: aaload         
        //   135: astore          str
        //   137: aload           str
        //   139: astore          string
        //   141: aload           string
        //   143: ldc             "\""
        //   145: iconst_0       
        //   146: iconst_2       
        //   147: aconst_null    
        //   148: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   151: ifeq            188
        //   154: aload           string
        //   156: ldc             "\""
        //   158: iconst_0       
        //   159: iconst_2       
        //   160: aconst_null    
        //   161: invokestatic    kotlin/text/StringsKt.endsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   164: ifeq            188
        //   167: aload           string
        //   169: iconst_1       
        //   170: aload           string
        //   172: invokevirtual   java/lang/String.length:()I
        //   175: iconst_1       
        //   176: isub           
        //   177: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   180: dup            
        //   181: ldc             "substring(...)"
        //   183: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   186: astore          string
        //   188: aload_1         /* context */
        //   189: aconst_null    
        //   190: aload           string
        //   192: aconst_null    
        //   193: invokevirtual   com/sk89q/worldguard/protection/flags/FlagContext.copyWith:(Lcom/sk89q/worldedit/extension/platform/Actor;Ljava/lang/String;Ljava/util/Map;)Lcom/sk89q/worldguard/protection/flags/FlagContext;
        //   196: astore          copy
        //   198: aload_3         /* items */
        //   199: aload_0         /* this */
        //   200: invokevirtual   ru/elementcraft/wgaddons/flags/CustomSetFlag.getType:()Lcom/sk89q/worldguard/protection/flags/Flag;
        //   203: aload           copy
        //   205: invokevirtual   com/sk89q/worldguard/protection/flags/Flag.parseInput:(Lcom/sk89q/worldguard/protection/flags/FlagContext;)Ljava/lang/Object;
        //   208: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   213: pop            
        //   214: iinc            5, 1
        //   217: goto            123
        //   220: aload_3         /* items */
        //   221: areturn        
        //    Signature:
        //  (Lcom/sk89q/worldguard/protection/flags/FlagContext;)Ljava/util/Set<TT;>;
        //    MethodParameters:
        //  Name     Flags  
        //  -------  -----
        //  context  
        //    StackMapTable: 00 06 FC 00 1F 07 00 44 40 01 0D FF 00 4C 00 08 07 00 02 07 00 34 07 00 44 07 00 4B 07 00 5E 01 01 07 00 60 00 00 FF 00 40 00 09 07 00 02 07 00 34 07 00 44 07 00 4B 07 00 5E 01 01 07 00 44 07 00 44 00 00 FF 00 1F 00 08 07 00 02 07 00 34 07 00 44 07 00 4B 07 00 5E 01 01 07 00 60 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
}
