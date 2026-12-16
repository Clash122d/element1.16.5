// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'W', complexType = "Post WindowClick", experimental = false, description = "Post WindowClick packets.")
public class BadPacketsW extends AbstractCheck
{
    private long Vulcan_f;
    private boolean Vulcan_k;
    
    public BadPacketsW(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_f = 0L;
        this.Vulcan_k = false;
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore          4
        //    19: pop            
        //    20: lload_2        
        //    21: dup2           
        //    22: ldc2_w          38415638806639
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          53265413033219
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          39406033756708
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           5
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    82: aload           15
        //    84: ifnonnull       449
        //    87: ifeq            422
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: invokestatic    java/lang/System.currentTimeMillis:()J
        //   100: aload_0        
        //   101: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_f:J
        //   104: lsub           
        //   105: lstore          16
        //   107: aload_0        
        //   108: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   111: iconst_0       
        //   112: anewarray       Ljava/lang/Object;
        //   115: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   118: iconst_0       
        //   119: anewarray       Ljava/lang/Object;
        //   122: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   125: dstore          18
        //   127: aload_0        
        //   128: iconst_1       
        //   129: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   132: dup            
        //   133: iconst_0       
        //   134: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   137: aastore        
        //   138: lload           9
        //   140: iconst_2       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x2         
        //   145: dup_x2         
        //   146: pop            
        //   147: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   150: iconst_1       
        //   151: swap           
        //   152: aastore        
        //   153: dup_x1         
        //   154: swap           
        //   155: iconst_0       
        //   156: swap           
        //   157: aastore        
        //   158: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_H:([Ljava/lang/Object;)Z
        //   161: istore          20
        //   163: aload_0        
        //   164: lload_2        
        //   165: lconst_0       
        //   166: lcmp           
        //   167: iflt            411
        //   170: aload           15
        //   172: ifnonnull       411
        //   175: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_k:Z
        //   178: ifeq            410
        //   181: goto            188
        //   184: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: lload           16
        //   190: ldc2_w          40
        //   193: lcmp           
        //   194: aload           15
        //   196: lload_2        
        //   197: lconst_0       
        //   198: lcmp           
        //   199: iflt            237
        //   202: ifnonnull       235
        //   205: goto            212
        //   208: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: ifle            390
        //   215: goto            222
        //   218: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   221: athrow         
        //   222: lload           16
        //   224: ldc2_w          100
        //   227: lcmp           
        //   228: goto            235
        //   231: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   234: athrow         
        //   235: aload           15
        //   237: lload_2        
        //   238: lconst_0       
        //   239: lcmp           
        //   240: ifle            271
        //   243: ifnonnull       269
        //   246: ifge            390
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: dload           18
        //   258: ldc2_w          0.1
        //   261: dcmpl          
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: aload           15
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: ifle            300
        //   277: ifnonnull       292
        //   280: ifle            390
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: iload           20
        //   292: lload_2        
        //   293: lconst_0       
        //   294: lcmp           
        //   295: ifle            356
        //   298: aload           15
        //   300: ifnonnull       356
        //   303: ifne            390
        //   306: goto            313
        //   309: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: aload_0        
        //   314: aload           15
        //   316: ifnonnull       406
        //   319: goto            326
        //   322: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   325: athrow         
        //   326: lload           11
        //   328: iconst_1       
        //   329: anewarray       Ljava/lang/Object;
        //   332: dup_x2         
        //   333: dup_x2         
        //   334: pop            
        //   335: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   338: iconst_0       
        //   339: swap           
        //   340: aastore        
        //   341: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_p:([Ljava/lang/Object;)D
        //   344: aload_0        
        //   345: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_A:D
        //   348: dcmpl          
        //   349: goto            356
        //   352: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   355: athrow         
        //   356: ifle            405
        //   359: aload_0        
        //   360: lload           7
        //   362: iconst_1       
        //   363: anewarray       Ljava/lang/Object;
        //   366: dup_x2         
        //   367: dup_x2         
        //   368: pop            
        //   369: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   372: iconst_0       
        //   373: swap           
        //   374: aastore        
        //   375: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_x:([Ljava/lang/Object;)V
        //   378: aload           15
        //   380: ifnull          405
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: aload_0        
        //   391: iconst_0       
        //   392: anewarray       Ljava/lang/Object;
        //   395: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_f:([Ljava/lang/Object;)V
        //   398: goto            405
        //   401: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   404: athrow         
        //   405: aload_0        
        //   406: iconst_0       
        //   407: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_k:Z
        //   410: aload_0        
        //   411: invokestatic    java/lang/System.currentTimeMillis:()J
        //   414: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_f:J
        //   417: aload           15
        //   419: ifnull          489
        //   422: aload           4
        //   424: lload           13
        //   426: iconst_1       
        //   427: anewarray       Ljava/lang/Object;
        //   430: dup_x2         
        //   431: dup_x2         
        //   432: pop            
        //   433: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   436: iconst_0       
        //   437: swap           
        //   438: aastore        
        //   439: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_S:([Ljava/lang/Object;)Z
        //   442: goto            449
        //   445: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   448: athrow         
        //   449: ifeq            489
        //   452: invokestatic    java/lang/System.currentTimeMillis:()J
        //   455: aload_0        
        //   456: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_f:J
        //   459: lsub           
        //   460: lstore          16
        //   462: lload_2        
        //   463: lconst_0       
        //   464: lcmp           
        //   465: iflt            482
        //   468: lload           16
        //   470: ldc2_w          5
        //   473: lcmp           
        //   474: ifge            489
        //   477: aload_0        
        //   478: iconst_1       
        //   479: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.Vulcan_k:Z
        //   482: goto            489
        //   485: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsW.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   488: athrow         
        //   489: return         
        //    StackMapTable: 00 27 FF 00 5D 00 0A 07 00 02 07 00 44 04 07 00 28 04 04 04 04 04 07 00 46 00 01 07 00 20 03 FF 00 56 00 0D 07 00 02 07 00 44 04 07 00 28 04 04 04 04 04 07 00 46 04 03 01 00 01 07 00 20 03 53 07 00 20 43 01 45 07 00 20 03 48 07 00 20 43 01 FF 00 01 00 0D 07 00 02 07 00 44 04 07 00 28 04 04 04 04 04 07 00 46 04 03 01 00 02 01 07 00 46 4E 07 00 20 03 48 07 00 20 43 01 FF 00 01 00 0D 07 00 02 07 00 44 04 07 00 28 04 04 04 04 04 07 00 46 04 03 01 00 02 01 07 00 46 4E 07 00 20 03 41 01 FF 00 07 00 0D 07 00 02 07 00 44 04 07 00 28 04 04 04 04 04 07 00 46 04 03 01 00 02 01 07 00 46 48 07 00 20 03 48 07 00 20 43 07 00 02 59 07 00 20 43 01 5D 07 00 20 03 4A 07 00 20 03 40 07 00 02 03 40 07 00 02 F8 00 0A 56 07 00 20 43 01 FC 00 20 04 42 07 00 20 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  163    181    184    188    Ljava/lang/RuntimeException;
        //  175    205    208    212    Ljava/lang/RuntimeException;
        //  188    215    218    222    Ljava/lang/RuntimeException;
        //  212    228    231    235    Ljava/lang/RuntimeException;
        //  235    249    252    256    Ljava/lang/RuntimeException;
        //  246    262    265    269    Ljava/lang/RuntimeException;
        //  269    283    286    290    Ljava/lang/RuntimeException;
        //  292    306    309    313    Ljava/lang/RuntimeException;
        //  303    319    322    326    Ljava/lang/RuntimeException;
        //  313    349    352    356    Ljava/lang/RuntimeException;
        //  356    383    386    390    Ljava/lang/RuntimeException;
        //  359    398    401    405    Ljava/lang/RuntimeException;
        //  411    442    445    449    Ljava/lang/RuntimeException;
        //  462    482    485    489    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0188:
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
