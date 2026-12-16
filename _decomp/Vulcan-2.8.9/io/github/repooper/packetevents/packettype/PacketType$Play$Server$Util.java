// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;

public class PacketType$Play$Server$Util
{
    private static final long a;
    
    public static boolean Vulcan_w(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_1       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:J
        //    25: lload_2        
        //    26: lxor           
        //    27: lstore_2       
        //    28: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses.Vulcan_p:()Z
        //    31: istore          4
        //    33: iload_1        
        //    34: iload           4
        //    36: ifne            146
        //    39: bipush          -23
        //    41: if_icmpeq       138
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    50: athrow         
        //    51: iload_1        
        //    52: iload           4
        //    54: ifne            146
        //    57: goto            64
        //    60: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    63: athrow         
        //    64: lload_2        
        //    65: lconst_0       
        //    66: lcmp           
        //    67: ifle            139
        //    70: bipush          -26
        //    72: if_icmpeq       138
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: iload_1        
        //    83: iload           4
        //    85: ifne            146
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: lload_2        
        //    96: lconst_0       
        //    97: lcmp           
        //    98: ifle            139
        //   101: bipush          -25
        //   103: if_icmpeq       138
        //   106: goto            113
        //   109: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: iload_1        
        //   114: iload           4
        //   116: ifne            146
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: bipush          -24
        //   128: if_icmpne       149
        //   131: goto            138
        //   134: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: iconst_1       
        //   139: goto            146
        //   142: invokestatic    io/github/repooper/packetevents/packettype/PacketType$Play$Server$Util.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   145: athrow         
        //   146: goto            150
        //   149: iconst_0       
        //   150: ireturn        
        //    StackMapTable: 00 13 FF 00 2F 00 04 07 00 25 01 04 01 00 01 07 00 0F 03 48 07 00 0F 43 01 4D 07 00 0F 03 48 07 00 0F 43 01 4D 07 00 0F 03 48 07 00 0F 43 01 47 07 00 0F 03 40 01 42 07 00 0F 43 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     44     47     51     Ljava/lang/RuntimeException;
        //  39     57     60     64     Ljava/lang/RuntimeException;
        //  51     75     78     82     Ljava/lang/RuntimeException;
        //  64     88     91     95     Ljava/lang/RuntimeException;
        //  82     106    109    113    Ljava/lang/RuntimeException;
        //  95     119    122    126    Ljava/lang/RuntimeException;
        //  113    131    134    138    Ljava/lang/RuntimeException;
        //  126    139    142    146    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0051:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    static {
        a = Vulcan_a.a(-6988320153405568127L, 8126515191071023462L, MethodHandles.lookup().lookupClass()).a(19607362825665L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
