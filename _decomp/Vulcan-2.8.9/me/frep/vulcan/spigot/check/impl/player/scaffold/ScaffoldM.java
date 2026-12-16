// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.block.BlockFace;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'M', complexType = "Expand", description = "Invalid block face.")
public class ScaffoldM extends AbstractCheck
{
    private static final long b;
    private static final String[] d;
    
    public ScaffoldM(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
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
        //    22: ldc2_w          99927444616179
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          127598532482992
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          81541055647596
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          132320837545482
        //    46: lxor           
        //    47: lstore          11
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    53: istore          13
        //    55: aload           4
        //    57: iload           13
        //    59: ifne            113
        //    62: lload           9
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //    80: ifeq            678
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload           4
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   116: astore          14
        //   118: aload           14
        //   120: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   123: iload           13
        //   125: lload_2        
        //   126: lconst_0       
        //   127: lcmp           
        //   128: ifle            175
        //   131: ifne            173
        //   134: ifne            194
        //   137: goto            144
        //   140: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   143: athrow         
        //   144: aload           14
        //   146: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   149: invokeinterface org/bukkit/block/Block.getType:()Lorg/bukkit/Material;
        //   154: iconst_1       
        //   155: anewarray       Ljava/lang/Object;
        //   158: dup_x1         
        //   159: swap           
        //   160: iconst_0       
        //   161: swap           
        //   162: aastore        
        //   163: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jM:([Ljava/lang/Object;)Z
        //   166: goto            173
        //   169: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   172: athrow         
        //   173: iload           13
        //   175: lload_2        
        //   176: lconst_0       
        //   177: lcmp           
        //   178: iflt            227
        //   181: ifne            225
        //   184: ifeq            195
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: return         
        //   195: aload           14
        //   197: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced:()Lorg/bukkit/block/Block;
        //   200: invokeinterface org/bukkit/block/Block.getY:()I
        //   205: i2d            
        //   206: aload_0        
        //   207: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   210: iconst_0       
        //   211: anewarray       Ljava/lang/Object;
        //   214: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   217: iconst_0       
        //   218: anewarray       Ljava/lang/Object;
        //   221: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   224: dcmpg          
        //   225: iload           13
        //   227: ifne            241
        //   230: ifge            244
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: iconst_1       
        //   241: goto            245
        //   244: iconst_0       
        //   245: istore          15
        //   247: aload_0        
        //   248: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   251: iconst_0       
        //   252: anewarray       Ljava/lang/Object;
        //   255: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   258: iconst_0       
        //   259: anewarray       Ljava/lang/Object;
        //   262: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_u:([Ljava/lang/Object;)D
        //   265: aload           14
        //   267: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced:()Lorg/bukkit/block/Block;
        //   270: invokeinterface org/bukkit/block/Block.getX:()I
        //   275: i2d            
        //   276: dsub           
        //   277: invokestatic    java/lang/Math.abs:(D)D
        //   280: dstore          16
        //   282: aload_0        
        //   283: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   286: iconst_0       
        //   287: anewarray       Ljava/lang/Object;
        //   290: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   293: iconst_0       
        //   294: anewarray       Ljava/lang/Object;
        //   297: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_K:([Ljava/lang/Object;)D
        //   300: aload           14
        //   302: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockPlaced:()Lorg/bukkit/block/Block;
        //   305: invokeinterface org/bukkit/block/Block.getZ:()I
        //   310: i2d            
        //   311: dsub           
        //   312: invokestatic    java/lang/Math.abs:(D)D
        //   315: dstore          18
        //   317: dload           16
        //   319: dload           18
        //   321: iconst_2       
        //   322: anewarray       Ljava/lang/Object;
        //   325: dup_x2         
        //   326: dup_x2         
        //   327: pop            
        //   328: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   331: iconst_1       
        //   332: swap           
        //   333: aastore        
        //   334: dup_x2         
        //   335: dup_x2         
        //   336: pop            
        //   337: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   340: iconst_0       
        //   341: swap           
        //   342: aastore        
        //   343: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   346: dstore          20
        //   348: aload           14
        //   350: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlockAgainst:()Lorg/bukkit/block/Block;
        //   353: aload           14
        //   355: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.getBlock:()Lorg/bukkit/block/Block;
        //   358: invokeinterface org/bukkit/block/Block.getFace:(Lorg/bukkit/block/Block;)Lorg/bukkit/block/BlockFace;
        //   363: astore          22
        //   365: aload_0        
        //   366: aload_0        
        //   367: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   370: iconst_0       
        //   371: anewarray       Ljava/lang/Object;
        //   374: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   377: iconst_0       
        //   378: anewarray       Ljava/lang/Object;
        //   381: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //   384: lload           11
        //   386: dup2_x1        
        //   387: pop2           
        //   388: iconst_2       
        //   389: anewarray       Ljava/lang/Object;
        //   392: dup_x1         
        //   393: swap           
        //   394: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   397: iconst_1       
        //   398: swap           
        //   399: aastore        
        //   400: dup_x2         
        //   401: dup_x2         
        //   402: pop            
        //   403: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   406: iconst_0       
        //   407: swap           
        //   408: aastore        
        //   409: invokespecial   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/block/BlockFace;
        //   412: astore          23
        //   414: iload           15
        //   416: iload           13
        //   418: lload_2        
        //   419: lconst_0       
        //   420: lcmp           
        //   421: iflt            456
        //   424: ifne            448
        //   427: ifeq            507
        //   430: goto            437
        //   433: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   436: athrow         
        //   437: dload           20
        //   439: dconst_1       
        //   440: dcmpl          
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: lload_2        
        //   449: lconst_0       
        //   450: lcmp           
        //   451: iflt            482
        //   454: iload           13
        //   456: ifne            482
        //   459: ifle            507
        //   462: goto            469
        //   465: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   468: athrow         
        //   469: dload           20
        //   471: ldc2_w          6.0
        //   474: dcmpg          
        //   475: goto            482
        //   478: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   481: athrow         
        //   482: ifge            507
        //   485: aload           22
        //   487: aload           23
        //   489: if_acmpne       507
        //   492: goto            499
        //   495: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   498: athrow         
        //   499: iconst_1       
        //   500: goto            508
        //   503: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   506: athrow         
        //   507: iconst_0       
        //   508: istore          24
        //   510: iload           24
        //   512: iload           13
        //   514: ifne            576
        //   517: ifeq            663
        //   520: goto            527
        //   523: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   526: athrow         
        //   527: aload_0        
        //   528: lload_2        
        //   529: lconst_0       
        //   530: lcmp           
        //   531: ifle            580
        //   534: iload           13
        //   536: ifne            580
        //   539: goto            546
        //   542: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   545: athrow         
        //   546: lload           7
        //   548: iconst_1       
        //   549: anewarray       Ljava/lang/Object;
        //   552: dup_x2         
        //   553: dup_x2         
        //   554: pop            
        //   555: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   558: iconst_0       
        //   559: swap           
        //   560: aastore        
        //   561: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_p:([Ljava/lang/Object;)D
        //   564: aload_0        
        //   565: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_A:D
        //   568: dcmpl          
        //   569: goto            576
        //   572: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   575: athrow         
        //   576: ifle            678
        //   579: aload_0        
        //   580: new             Ljava/lang/StringBuilder;
        //   583: dup            
        //   584: invokespecial   java/lang/StringBuilder.<init>:()V
        //   587: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.d:[Ljava/lang/String;
        //   590: iconst_2       
        //   591: aaload         
        //   592: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   595: aload           22
        //   597: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   600: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.d:[Ljava/lang/String;
        //   603: iconst_0       
        //   604: aaload         
        //   605: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   608: aload           23
        //   610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   613: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.d:[Ljava/lang/String;
        //   616: iconst_1       
        //   617: aaload         
        //   618: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   621: dload           20
        //   623: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   626: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   629: lload           5
        //   631: iconst_2       
        //   632: anewarray       Ljava/lang/Object;
        //   635: dup_x2         
        //   636: dup_x2         
        //   637: pop            
        //   638: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   641: iconst_1       
        //   642: swap           
        //   643: aastore        
        //   644: dup_x1         
        //   645: swap           
        //   646: iconst_0       
        //   647: swap           
        //   648: aastore        
        //   649: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_s:([Ljava/lang/Object;)V
        //   652: lload_2        
        //   653: lconst_0       
        //   654: lcmp           
        //   655: ifle            671
        //   658: iload           13
        //   660: ifeq            678
        //   663: aload_0        
        //   664: iconst_0       
        //   665: anewarray       Ljava/lang/Object;
        //   668: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.Vulcan_f:([Ljava/lang/Object;)V
        //   671: goto            678
        //   674: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   677: athrow         
        //   678: return         
        //    StackMapTable: 00 2C FF 00 56 00 09 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 00 01 07 00 1A 03 52 07 00 1A 43 07 00 32 FF 00 1A 00 0A 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 07 00 4C 00 01 07 00 1A 03 58 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 07 00 4C 00 02 01 01 4E 07 00 1A 03 00 5D 01 FF 00 01 00 0A 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 07 00 4C 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 BB 00 10 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 07 00 4C 01 03 03 03 07 00 AD 07 00 AD 00 01 07 00 1A 03 46 07 00 1A 43 01 FF 00 07 00 10 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 07 00 4C 01 03 03 03 07 00 AD 07 00 AD 00 02 01 01 48 07 00 1A 03 48 07 00 1A 43 01 4C 07 00 1A 03 43 07 00 1A 03 40 01 FF 00 0E 00 11 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 07 00 4C 01 03 03 03 07 00 AD 07 00 AD 01 00 01 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 52 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3C 04 07 00 22 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  62     106    109    113    Ljava/lang/RuntimeException;
        //  118    137    140    144    Ljava/lang/RuntimeException;
        //  134    166    169    173    Ljava/lang/RuntimeException;
        //  173    187    190    194    Ljava/lang/RuntimeException;
        //  225    233    236    240    Ljava/lang/RuntimeException;
        //  414    430    433    437    Ljava/lang/RuntimeException;
        //  427    441    444    448    Ljava/lang/RuntimeException;
        //  448    462    465    469    Ljava/lang/RuntimeException;
        //  459    475    478    482    Ljava/lang/RuntimeException;
        //  482    492    495    499    Ljava/lang/RuntimeException;
        //  485    503    503    507    Ljava/lang/RuntimeException;
        //  510    520    523    527    Ljava/lang/RuntimeException;
        //  517    539    542    546    Ljava/lang/RuntimeException;
        //  527    569    572    576    Ljava/lang/RuntimeException;
        //  580    671    674    678    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0527:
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
    
    private BlockFace Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final float floatValue = (float)array[1];
        final long l = ScaffoldM.b ^ longValue ^ 0x4A29253A2BB7L;
        final boolean vulcan_W = ScaffoldO.Vulcan_W();
        float f = (floatValue - 90.0f) % 360.0f;
        final boolean b = vulcan_W;
        float n2 = 0.0f;
        Label_0070: {
            float n;
            try {
                n = (n2 = f);
                if (b) {
                    break Label_0070;
                }
                final float n3 = 0.0f;
                final float n4 = fcmpg(n, n3);
                if (n4 < 0) {
                    break Label_0070;
                }
                return this.Vulcan_J(new Object[] { f, l });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final float n3 = 0.0f;
                final float n4 = fcmpg(n, n3);
                if (n4 >= 0) {
                    return this.Vulcan_J(new Object[] { f, l });
                }
                n2 = (float)(f + 360.0);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        f = n2;
        return this.Vulcan_J(new Object[] { f, l });
    }
    
    private BlockFace Vulcan_J(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    32: istore          5
        //    34: fconst_0       
        //    35: fload           4
        //    37: fcmpg          
        //    38: iload           5
        //    40: ifne            99
        //    43: ifgt            94
        //    46: goto            53
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: fload           4
        //    55: ldc             45.0
        //    57: fcmpg          
        //    58: iload           5
        //    60: lload_2        
        //    61: lconst_0       
        //    62: lcmp           
        //    63: ifle            101
        //    66: ifne            99
        //    69: goto            76
        //    72: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    75: athrow         
        //    76: ifge            94
        //    79: goto            86
        //    82: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //    89: areturn        
        //    90: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: ldc             45.0
        //    96: fload           4
        //    98: fcmpg          
        //    99: iload           5
        //   101: ifne            160
        //   104: ifgt            155
        //   107: goto            114
        //   110: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   113: athrow         
        //   114: fload           4
        //   116: ldc             135.0
        //   118: fcmpg          
        //   119: iload           5
        //   121: lload_2        
        //   122: lconst_0       
        //   123: lcmp           
        //   124: iflt            162
        //   127: ifne            160
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: ifge            155
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: getstatic       org/bukkit/block/BlockFace.NORTH:Lorg/bukkit/block/BlockFace;
        //   150: areturn        
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: ldc             135.0
        //   157: fload           4
        //   159: fcmpg          
        //   160: iload           5
        //   162: ifne            221
        //   165: ifgt            216
        //   168: goto            175
        //   171: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   174: athrow         
        //   175: fload           4
        //   177: ldc             225.0
        //   179: fcmpg          
        //   180: iload           5
        //   182: lload_2        
        //   183: lconst_0       
        //   184: lcmp           
        //   185: ifle            223
        //   188: ifne            221
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: ifge            216
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: getstatic       org/bukkit/block/BlockFace.EAST:Lorg/bukkit/block/BlockFace;
        //   211: areturn        
        //   212: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   215: athrow         
        //   216: ldc             225.0
        //   218: fload           4
        //   220: fcmpg          
        //   221: iload           5
        //   223: ifne            282
        //   226: ifgt            277
        //   229: goto            236
        //   232: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: fload           4
        //   238: ldc             315.0
        //   240: fcmpg          
        //   241: iload           5
        //   243: lload_2        
        //   244: lconst_0       
        //   245: lcmp           
        //   246: iflt            290
        //   249: ifne            282
        //   252: goto            259
        //   255: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   258: athrow         
        //   259: ifge            277
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: getstatic       org/bukkit/block/BlockFace.SOUTH:Lorg/bukkit/block/BlockFace;
        //   272: areturn        
        //   273: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   276: athrow         
        //   277: ldc             315.0
        //   279: fload           4
        //   281: fcmpg          
        //   282: lload_2        
        //   283: lconst_0       
        //   284: lcmp           
        //   285: ifle            317
        //   288: iload           5
        //   290: ifne            317
        //   293: ifgt            328
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: fload           4
        //   305: f2d            
        //   306: ldc2_w          360.0
        //   309: dcmpg          
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: ifge            328
        //   320: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //   323: areturn        
        //   324: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   327: athrow         
        //   328: getstatic       org/bukkit/block/BlockFace.SELF:Lorg/bukkit/block/BlockFace;
        //   331: areturn        
        //    StackMapTable: 00 2E FF 00 31 00 05 07 00 02 07 00 3C 04 02 01 00 01 07 00 1A 03 52 07 00 1A 43 01 45 07 00 1A 03 43 07 00 1A 03 44 01 FF 00 01 00 05 07 00 02 07 00 3C 04 02 01 00 02 01 01 48 07 00 1A 03 52 07 00 1A 43 01 45 07 00 1A 03 43 07 00 1A 03 44 01 FF 00 01 00 05 07 00 02 07 00 3C 04 02 01 00 02 01 01 48 07 00 1A 03 52 07 00 1A 43 01 45 07 00 1A 03 43 07 00 1A 03 44 01 FF 00 01 00 05 07 00 02 07 00 3C 04 02 01 00 02 01 01 48 07 00 1A 03 52 07 00 1A 43 01 45 07 00 1A 03 43 07 00 1A 03 44 01 FF 00 07 00 05 07 00 02 07 00 3C 04 02 01 00 02 01 01 48 07 00 1A 03 49 07 00 1A 43 01 46 07 00 1A 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  43     69     72     76     Ljava/lang/RuntimeException;
        //  53     79     82     86     Ljava/lang/RuntimeException;
        //  76     90     90     94     Ljava/lang/RuntimeException;
        //  99     107    110    114    Ljava/lang/RuntimeException;
        //  104    130    133    137    Ljava/lang/RuntimeException;
        //  114    140    143    147    Ljava/lang/RuntimeException;
        //  137    151    151    155    Ljava/lang/RuntimeException;
        //  160    168    171    175    Ljava/lang/RuntimeException;
        //  165    191    194    198    Ljava/lang/RuntimeException;
        //  175    201    204    208    Ljava/lang/RuntimeException;
        //  198    212    212    216    Ljava/lang/RuntimeException;
        //  221    229    232    236    Ljava/lang/RuntimeException;
        //  226    252    255    259    Ljava/lang/RuntimeException;
        //  236    262    265    269    Ljava/lang/RuntimeException;
        //  259    273    273    277    Ljava/lang/RuntimeException;
        //  282    296    299    303    Ljava/lang/RuntimeException;
        //  293    310    313    317    Ljava/lang/RuntimeException;
        //  317    324    324    328    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
        b = Vulcan_a.a(7547347606859007791L, 5730103752237176950L, MethodHandles.lookup().lookupClass()).a(47291256482391L);
        final long n = ScaffoldM.b ^ 0x7CAF2B56EC08L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[3];
        int n2 = 0;
        final String s;
        final int length = (s = "µk\r /\u00d9{)\u00def\u00ef\u0007y\u00d1~v\u0010i\u0003\u0011\u0097z\u001bLj+1\u00f0\u000bA\u0012\u009a\u0092\u0010\u00db\u0087',4¥\u00d3A\u00ad¤d\u00f1/µ³\f").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
