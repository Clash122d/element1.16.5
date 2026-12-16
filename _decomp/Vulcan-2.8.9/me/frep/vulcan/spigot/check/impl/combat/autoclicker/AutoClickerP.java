// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'P', complexType = "Identical", description = "Identical statistical values.")
public class AutoClickerP extends AbstractCheck
{
    private final Deque Vulcan_S;
    private double Vulcan_s;
    private double Vulcan_K;
    private double Vulcan_i;
    
    public AutoClickerP(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_S = Lists.newLinkedList();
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
        //    22: ldc2_w          53265413033219
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          84912472943740
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          105653342544474
        //    39: lxor           
        //    40: dup2           
        //    41: bipush          32
        //    43: lushr          
        //    44: l2i            
        //    45: istore          9
        //    47: dup2           
        //    48: bipush          32
        //    50: lshl           
        //    51: bipush          48
        //    53: lushr          
        //    54: l2i            
        //    55: istore          10
        //    57: dup2           
        //    58: bipush          48
        //    60: lshl           
        //    61: bipush          48
        //    63: lushr          
        //    64: l2i            
        //    65: istore          11
        //    67: pop2           
        //    68: dup2           
        //    69: ldc2_w          7422634115151
        //    72: lxor           
        //    73: lstore          12
        //    75: dup2           
        //    76: ldc2_w          101805075176407
        //    79: lxor           
        //    80: lstore          14
        //    82: dup2           
        //    83: ldc2_w          127598532482992
        //    86: lxor           
        //    87: lstore          16
        //    89: dup2           
        //    90: ldc2_w          134208631568770
        //    93: lxor           
        //    94: lstore          18
        //    96: pop2           
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
        //   100: istore          20
        //   102: aload           4
        //   104: lload           7
        //   106: iconst_1       
        //   107: anewarray       Ljava/lang/Object;
        //   110: dup_x2         
        //   111: dup_x2         
        //   112: pop            
        //   113: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   116: iconst_0       
        //   117: swap           
        //   118: aastore        
        //   119: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //   122: iload           20
        //   124: ifne            190
        //   127: ifeq            649
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: aload_0        
        //   138: iload           20
        //   140: ifne            194
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: iconst_1       
        //   151: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   154: dup            
        //   155: iconst_0       
        //   156: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   159: aastore        
        //   160: lload           14
        //   162: iconst_2       
        //   163: anewarray       Ljava/lang/Object;
        //   166: dup_x2         
        //   167: dup_x2         
        //   168: pop            
        //   169: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   172: iconst_1       
        //   173: swap           
        //   174: aastore        
        //   175: dup_x1         
        //   176: swap           
        //   177: iconst_0       
        //   178: swap           
        //   179: aastore        
        //   180: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_H:([Ljava/lang/Object;)Z
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: ifne            649
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/Object;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   204: iconst_0       
        //   205: anewarray       Ljava/lang/Object;
        //   208: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   211: lstore          21
        //   213: lload           21
        //   215: ldc2_w          5000
        //   218: lcmp           
        //   219: iload           20
        //   221: lload_2        
        //   222: lconst_0       
        //   223: lcmp           
        //   224: iflt            298
        //   227: ifne            296
        //   230: ifle            254
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: aload_0        
        //   241: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   244: invokeinterface java/util/Deque.clear:()V
        //   249: return         
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: aload_0        
        //   255: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   258: lload           21
        //   260: lload_2        
        //   261: lconst_0       
        //   262: lcmp           
        //   263: iflt            314
        //   266: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   269: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   274: pop            
        //   275: aload_0        
        //   276: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   279: iload           20
        //   281: ifne            312
        //   284: invokeinterface java/util/Deque.size:()I
        //   289: goto            296
        //   292: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   295: athrow         
        //   296: bipush          15
        //   298: if_icmpne       649
        //   301: aload_0        
        //   302: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   305: goto            312
        //   308: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   311: athrow         
        //   312: lload           18
        //   314: iconst_2       
        //   315: anewarray       Ljava/lang/Object;
        //   318: dup_x2         
        //   319: dup_x2         
        //   320: pop            
        //   321: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   324: iconst_1       
        //   325: swap           
        //   326: aastore        
        //   327: dup_x1         
        //   328: swap           
        //   329: iconst_0       
        //   330: swap           
        //   331: aastore        
        //   332: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_T:([Ljava/lang/Object;)D
        //   335: dstore          23
        //   337: aload_0        
        //   338: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   341: iload           9
        //   343: swap           
        //   344: iload           10
        //   346: i2c            
        //   347: swap           
        //   348: iload           11
        //   350: swap           
        //   351: iconst_4       
        //   352: anewarray       Ljava/lang/Object;
        //   355: dup_x1         
        //   356: swap           
        //   357: iconst_3       
        //   358: swap           
        //   359: aastore        
        //   360: dup_x1         
        //   361: swap           
        //   362: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   365: iconst_2       
        //   366: swap           
        //   367: aastore        
        //   368: dup_x1         
        //   369: swap           
        //   370: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   373: iconst_1       
        //   374: swap           
        //   375: aastore        
        //   376: dup_x1         
        //   377: swap           
        //   378: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   381: iconst_0       
        //   382: swap           
        //   383: aastore        
        //   384: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_R:([Ljava/lang/Object;)D
        //   387: dstore          25
        //   389: aload_0        
        //   390: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   393: lload           12
        //   395: dup2_x1        
        //   396: pop2           
        //   397: iconst_2       
        //   398: anewarray       Ljava/lang/Object;
        //   401: dup_x1         
        //   402: swap           
        //   403: iconst_1       
        //   404: swap           
        //   405: aastore        
        //   406: dup_x2         
        //   407: dup_x2         
        //   408: pop            
        //   409: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   412: iconst_0       
        //   413: swap           
        //   414: aastore        
        //   415: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_N:([Ljava/lang/Object;)D
        //   418: dstore          27
        //   420: dload           23
        //   422: aload_0        
        //   423: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_s:D
        //   426: dcmpl          
        //   427: iload           20
        //   429: lload_2        
        //   430: lconst_0       
        //   431: lcmp           
        //   432: iflt            464
        //   435: ifne            462
        //   438: ifne            607
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: dload           25
        //   450: aload_0        
        //   451: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_K:D
        //   454: dcmpl          
        //   455: goto            462
        //   458: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   461: athrow         
        //   462: iload           20
        //   464: lload_2        
        //   465: lconst_0       
        //   466: lcmp           
        //   467: ifle            505
        //   470: ifne            497
        //   473: ifne            607
        //   476: goto            483
        //   479: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: dload           27
        //   485: aload_0        
        //   486: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_i:D
        //   489: dcmpl          
        //   490: goto            497
        //   493: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: lload_2        
        //   498: lconst_0       
        //   499: lcmp           
        //   500: ifle            561
        //   503: iload           20
        //   505: ifne            561
        //   508: ifne            607
        //   511: goto            518
        //   514: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   517: athrow         
        //   518: aload_0        
        //   519: iload           20
        //   521: ifne            641
        //   524: goto            531
        //   527: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: lload           16
        //   533: iconst_1       
        //   534: anewarray       Ljava/lang/Object;
        //   537: dup_x2         
        //   538: dup_x2         
        //   539: pop            
        //   540: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   543: iconst_0       
        //   544: swap           
        //   545: aastore        
        //   546: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_p:([Ljava/lang/Object;)D
        //   549: aload_0        
        //   550: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_A:D
        //   553: dcmpl          
        //   554: goto            561
        //   557: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   560: athrow         
        //   561: lload_2        
        //   562: lconst_0       
        //   563: lcmp           
        //   564: iflt            597
        //   567: ifle            622
        //   570: aload_0        
        //   571: lload           5
        //   573: iconst_1       
        //   574: anewarray       Ljava/lang/Object;
        //   577: dup_x2         
        //   578: dup_x2         
        //   579: pop            
        //   580: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   583: iconst_0       
        //   584: swap           
        //   585: aastore        
        //   586: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_x:([Ljava/lang/Object;)V
        //   589: lload_2        
        //   590: lconst_0       
        //   591: lcmp           
        //   592: ifle            640
        //   595: iload           20
        //   597: ifeq            622
        //   600: goto            607
        //   603: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   606: athrow         
        //   607: aload_0        
        //   608: iconst_0       
        //   609: anewarray       Ljava/lang/Object;
        //   612: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_u:([Ljava/lang/Object;)V
        //   615: goto            622
        //   618: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   621: athrow         
        //   622: aload_0        
        //   623: dload           23
        //   625: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_s:D
        //   628: aload_0        
        //   629: dload           25
        //   631: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_K:D
        //   634: aload_0        
        //   635: dload           27
        //   637: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_i:D
        //   640: aload_0        
        //   641: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerP.Vulcan_S:Ljava/util/Deque;
        //   644: invokeinterface java/util/Deque.clear:()V
        //   649: return         
        //    StackMapTable: 00 29 FF 00 85 00 0E 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 00 01 07 00 24 03 48 07 00 24 43 07 00 02 63 07 00 24 43 01 43 07 00 02 FF 00 29 00 0F 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 04 00 01 07 00 24 03 49 07 00 24 03 65 07 00 24 43 01 FF 00 01 00 0F 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 04 00 02 01 01 49 07 00 24 43 07 00 6C FF 00 01 00 0F 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 04 00 02 07 00 6C 04 FF 00 81 00 12 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 04 03 03 03 00 01 07 00 24 03 49 07 00 24 43 01 FF 00 01 00 12 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 04 03 03 03 00 02 01 01 4E 07 00 24 03 49 07 00 24 43 01 FF 00 07 00 12 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 04 03 03 03 00 02 01 01 48 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 63 01 45 07 00 24 03 4A 07 00 24 03 11 40 07 00 02 FF 00 07 00 0E 07 00 02 07 00 4C 04 07 00 2C 04 04 01 01 01 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  102    130    133    137    Ljava/lang/RuntimeException;
        //  127    143    146    150    Ljava/lang/RuntimeException;
        //  137    183    186    190    Ljava/lang/RuntimeException;
        //  213    233    236    240    Ljava/lang/RuntimeException;
        //  230    250    250    254    Ljava/lang/RuntimeException;
        //  254    289    292    296    Ljava/lang/RuntimeException;
        //  296    305    308    312    Ljava/lang/RuntimeException;
        //  420    441    444    448    Ljava/lang/RuntimeException;
        //  438    455    458    462    Ljava/lang/RuntimeException;
        //  462    476    479    483    Ljava/lang/RuntimeException;
        //  473    490    493    497    Ljava/lang/RuntimeException;
        //  497    511    514    518    Ljava/lang/RuntimeException;
        //  508    524    527    531    Ljava/lang/RuntimeException;
        //  518    554    557    561    Ljava/lang/RuntimeException;
        //  561    600    603    607    Ljava/lang/RuntimeException;
        //  570    615    618    622    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0137:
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
