// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'N', complexType = "Post BlockDig", description = "Post BlockDig packets.")
public class BadPacketsN extends AbstractCheck
{
    private long Vulcan_S;
    private boolean Vulcan_i;
    
    public BadPacketsN(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_S = 0L;
        this.Vulcan_i = false;
    }
    
    @Override
    public void Vulcan_Z(final Object[] p0) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          38415638806639
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          53265413033219
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          127598532482992
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          94435839078785
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    52: astore          13
        //    54: aload_2        
        //    55: lload           5
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    73: aload           13
        //    75: ifnonnull       326
        //    78: ifeq            300
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: invokestatic    java/lang/System.currentTimeMillis:()J
        //    91: aload_0        
        //    92: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_S:J
        //    95: lsub           
        //    96: lstore          14
        //    98: aload_0        
        //    99: lload_3        
        //   100: lconst_0       
        //   101: lcmp           
        //   102: iflt            289
        //   105: aload           13
        //   107: ifnonnull       289
        //   110: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_i:Z
        //   113: ifeq            288
        //   116: goto            123
        //   119: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: lload           14
        //   125: ldc2_w          40
        //   128: lcmp           
        //   129: aload           13
        //   131: lload_3        
        //   132: lconst_0       
        //   133: lcmp           
        //   134: iflt            178
        //   137: ifnonnull       170
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifle            268
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: lload           14
        //   159: ldc2_w          100
        //   162: lcmp           
        //   163: goto            170
        //   166: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: lload_3        
        //   171: lconst_0       
        //   172: lcmp           
        //   173: iflt            234
        //   176: aload           13
        //   178: ifnonnull       234
        //   181: ifge            268
        //   184: goto            191
        //   187: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   190: athrow         
        //   191: aload_0        
        //   192: aload           13
        //   194: ifnonnull       284
        //   197: goto            204
        //   200: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   203: athrow         
        //   204: lload           9
        //   206: iconst_1       
        //   207: anewarray       Ljava/lang/Object;
        //   210: dup_x2         
        //   211: dup_x2         
        //   212: pop            
        //   213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   216: iconst_0       
        //   217: swap           
        //   218: aastore        
        //   219: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_p:([Ljava/lang/Object;)D
        //   222: aload_0        
        //   223: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_A:D
        //   226: dcmpl          
        //   227: goto            234
        //   230: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: ifle            283
        //   237: aload_0        
        //   238: lload           7
        //   240: iconst_1       
        //   241: anewarray       Ljava/lang/Object;
        //   244: dup_x2         
        //   245: dup_x2         
        //   246: pop            
        //   247: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_x:([Ljava/lang/Object;)V
        //   256: aload           13
        //   258: ifnull          283
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: aload_0        
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_f:([Ljava/lang/Object;)V
        //   276: goto            283
        //   279: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   282: athrow         
        //   283: aload_0        
        //   284: iconst_0       
        //   285: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_i:Z
        //   288: aload_0        
        //   289: invokestatic    java/lang/System.currentTimeMillis:()J
        //   292: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_S:J
        //   295: aload           13
        //   297: ifnull          366
        //   300: aload_2        
        //   301: lload           11
        //   303: iconst_1       
        //   304: anewarray       Ljava/lang/Object;
        //   307: dup_x2         
        //   308: dup_x2         
        //   309: pop            
        //   310: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   313: iconst_0       
        //   314: swap           
        //   315: aastore        
        //   316: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_L:([Ljava/lang/Object;)Z
        //   319: goto            326
        //   322: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   325: athrow         
        //   326: ifeq            366
        //   329: invokestatic    java/lang/System.currentTimeMillis:()J
        //   332: aload_0        
        //   333: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_S:J
        //   336: lsub           
        //   337: lstore          14
        //   339: lload_3        
        //   340: lconst_0       
        //   341: lcmp           
        //   342: ifle            359
        //   345: lload           14
        //   347: ldc2_w          5
        //   350: lcmp           
        //   351: ifge            366
        //   354: aload_0        
        //   355: iconst_1       
        //   356: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.Vulcan_i:Z
        //   359: goto            366
        //   362: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: return         
        //    StackMapTable: 00 1E FF 00 54 00 09 07 00 02 07 00 40 07 00 26 04 04 04 04 04 07 00 42 00 01 07 00 1E 03 FF 00 1E 00 0A 07 00 02 07 00 40 07 00 26 04 04 04 04 04 07 00 42 04 00 01 07 00 1E 03 53 07 00 1E 43 01 45 07 00 1E 03 48 07 00 1E 43 01 FF 00 07 00 0A 07 00 02 07 00 40 07 00 26 04 04 04 04 04 07 00 42 04 00 02 01 07 00 42 48 07 00 1E 03 48 07 00 1E 43 07 00 02 59 07 00 1E 43 01 5D 07 00 1E 03 4A 07 00 1E 03 40 07 00 02 03 40 07 00 02 FA 00 0A 55 07 00 1E 43 01 FC 00 20 04 42 07 00 1E FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  98     116    119    123    Ljava/lang/RuntimeException;
        //  110    140    143    147    Ljava/lang/RuntimeException;
        //  123    150    153    157    Ljava/lang/RuntimeException;
        //  147    163    166    170    Ljava/lang/RuntimeException;
        //  170    184    187    191    Ljava/lang/RuntimeException;
        //  181    197    200    204    Ljava/lang/RuntimeException;
        //  191    227    230    234    Ljava/lang/RuntimeException;
        //  234    261    264    268    Ljava/lang/RuntimeException;
        //  237    276    279    283    Ljava/lang/RuntimeException;
        //  289    319    322    326    Ljava/lang/RuntimeException;
        //  339    359    362    366    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0123:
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
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
