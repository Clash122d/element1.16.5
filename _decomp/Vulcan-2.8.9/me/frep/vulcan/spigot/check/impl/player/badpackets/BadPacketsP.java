// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'P', complexType = "Post Entity Action", description = "Post EntityAction packets.")
public class BadPacketsP extends AbstractCheck
{
    private long Vulcan_s;
    private boolean Vulcan_Q;
    
    public BadPacketsP(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_s = 0L;
        this.Vulcan_Q = false;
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
        //    35: ldc2_w          69226156387839
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           5
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       436
        //    85: ifeq            410
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: invokestatic    java/lang/System.currentTimeMillis:()J
        //    98: aload_0        
        //    99: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_s:J
        //   102: lsub           
        //   103: lstore          16
        //   105: iconst_0       
        //   106: anewarray       Ljava/lang/Object;
        //   109: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   112: aload           15
        //   114: lload_3        
        //   115: lconst_0       
        //   116: lcmp           
        //   117: ifle            188
        //   120: ifnonnull       180
        //   123: ifne            201
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: aload_0        
        //   134: iconst_2       
        //   135: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   138: dup            
        //   139: iconst_0       
        //   140: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   143: aastore        
        //   144: dup            
        //   145: iconst_1       
        //   146: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   149: aastore        
        //   150: lload           11
        //   152: iconst_2       
        //   153: anewarray       Ljava/lang/Object;
        //   156: dup_x2         
        //   157: dup_x2         
        //   158: pop            
        //   159: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   162: iconst_1       
        //   163: swap           
        //   164: aastore        
        //   165: dup_x1         
        //   166: swap           
        //   167: iconst_0       
        //   168: swap           
        //   169: aastore        
        //   170: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_H:([Ljava/lang/Object;)Z
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: lload_3        
        //   181: lconst_0       
        //   182: lcmp           
        //   183: iflt            224
        //   186: aload           15
        //   188: ifnonnull       224
        //   191: ifeq            202
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: return         
        //   202: aload_0        
        //   203: lload_3        
        //   204: lconst_0       
        //   205: lcmp           
        //   206: ifle            399
        //   209: aload           15
        //   211: ifnonnull       399
        //   214: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_Q:Z
        //   217: goto            224
        //   220: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   223: athrow         
        //   224: lload_3        
        //   225: lconst_0       
        //   226: lcmp           
        //   227: iflt            239
        //   230: ifeq            398
        //   233: lload           16
        //   235: ldc2_w          40
        //   238: lcmp           
        //   239: aload           15
        //   241: lload_3        
        //   242: lconst_0       
        //   243: lcmp           
        //   244: iflt            288
        //   247: ifnonnull       280
        //   250: goto            257
        //   253: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   256: athrow         
        //   257: ifle            378
        //   260: goto            267
        //   263: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   266: athrow         
        //   267: lload           16
        //   269: ldc2_w          100
        //   272: lcmp           
        //   273: goto            280
        //   276: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: lload_3        
        //   281: lconst_0       
        //   282: lcmp           
        //   283: iflt            344
        //   286: aload           15
        //   288: ifnonnull       344
        //   291: ifge            378
        //   294: goto            301
        //   297: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: aload_0        
        //   302: aload           15
        //   304: ifnonnull       394
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   313: athrow         
        //   314: lload           13
        //   316: iconst_1       
        //   317: anewarray       Ljava/lang/Object;
        //   320: dup_x2         
        //   321: dup_x2         
        //   322: pop            
        //   323: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   326: iconst_0       
        //   327: swap           
        //   328: aastore        
        //   329: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_p:([Ljava/lang/Object;)D
        //   332: aload_0        
        //   333: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_A:D
        //   336: dcmpl          
        //   337: goto            344
        //   340: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: ifle            393
        //   347: aload_0        
        //   348: lload           7
        //   350: iconst_1       
        //   351: anewarray       Ljava/lang/Object;
        //   354: dup_x2         
        //   355: dup_x2         
        //   356: pop            
        //   357: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   360: iconst_0       
        //   361: swap           
        //   362: aastore        
        //   363: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_x:([Ljava/lang/Object;)V
        //   366: aload           15
        //   368: ifnull          393
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   377: athrow         
        //   378: aload_0        
        //   379: iconst_0       
        //   380: anewarray       Ljava/lang/Object;
        //   383: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_f:([Ljava/lang/Object;)V
        //   386: goto            393
        //   389: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: aload_0        
        //   394: iconst_0       
        //   395: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_Q:Z
        //   398: aload_0        
        //   399: invokestatic    java/lang/System.currentTimeMillis:()J
        //   402: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_s:J
        //   405: aload           15
        //   407: ifnull          476
        //   410: aload_2        
        //   411: lload           9
        //   413: iconst_1       
        //   414: anewarray       Ljava/lang/Object;
        //   417: dup_x2         
        //   418: dup_x2         
        //   419: pop            
        //   420: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   423: iconst_0       
        //   424: swap           
        //   425: aastore        
        //   426: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_y:([Ljava/lang/Object;)Z
        //   429: goto            436
        //   432: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   435: athrow         
        //   436: ifeq            476
        //   439: invokestatic    java/lang/System.currentTimeMillis:()J
        //   442: aload_0        
        //   443: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_s:J
        //   446: lsub           
        //   447: lstore          16
        //   449: lload_3        
        //   450: lconst_0       
        //   451: lcmp           
        //   452: ifle            469
        //   455: lload           16
        //   457: ldc2_w          5
        //   460: lcmp           
        //   461: ifge            476
        //   464: aload_0        
        //   465: iconst_1       
        //   466: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.Vulcan_Q:Z
        //   469: goto            476
        //   472: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: return         
        //    StackMapTable: 00 27 FF 00 5B 00 0A 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 07 00 44 00 01 07 00 1E 03 FF 00 21 00 0B 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 07 00 44 04 00 01 07 00 1E 03 6A 07 00 1E 43 01 FF 00 07 00 0B 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 07 00 44 04 00 02 01 07 00 44 48 07 00 1E 03 00 51 07 00 1E 43 01 4E 01 4D 07 00 1E 43 01 45 07 00 1E 03 48 07 00 1E 43 01 FF 00 07 00 0B 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 07 00 44 04 00 02 01 07 00 44 48 07 00 1E 03 48 07 00 1E 43 07 00 02 59 07 00 1E 43 01 5D 07 00 1E 03 4A 07 00 1E 03 40 07 00 02 03 40 07 00 02 FA 00 0A 55 07 00 1E 43 01 FC 00 20 04 42 07 00 1E FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  105    126    129    133    Ljava/lang/RuntimeException;
        //  123    173    176    180    Ljava/lang/RuntimeException;
        //  180    194    197    201    Ljava/lang/RuntimeException;
        //  202    217    220    224    Ljava/lang/RuntimeException;
        //  224    250    253    257    Ljava/lang/RuntimeException;
        //  233    260    263    267    Ljava/lang/RuntimeException;
        //  257    273    276    280    Ljava/lang/RuntimeException;
        //  280    294    297    301    Ljava/lang/RuntimeException;
        //  291    307    310    314    Ljava/lang/RuntimeException;
        //  301    337    340    344    Ljava/lang/RuntimeException;
        //  344    371    374    378    Ljava/lang/RuntimeException;
        //  347    386    389    393    Ljava/lang/RuntimeException;
        //  399    429    432    436    Ljava/lang/RuntimeException;
        //  449    469    472    476    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0239:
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
