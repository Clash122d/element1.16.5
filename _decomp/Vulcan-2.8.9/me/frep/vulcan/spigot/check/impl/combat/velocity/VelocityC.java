// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.velocity;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Velocity", type = 'C', complexType = "Ignored Vertical", description = "Vertical velocity modifications.")
public class VelocityC extends AbstractCheck
{
    private boolean Vulcan_g;
    private double Vulcan__;
    private double Vulcan_C;
    private double Vulcan_I;
    private double Vulcan_R;
    private static final String[] b;
    
    public VelocityC(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          38415638806639
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: pop2           
        //    43: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_k:()I
        //    46: istore          11
        //    48: aload           4
        //    50: lload           5
        //    52: iconst_1       
        //    53: anewarray       Ljava/lang/Object;
        //    56: dup_x2         
        //    57: dup_x2         
        //    58: pop            
        //    59: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    62: iconst_0       
        //    63: swap           
        //    64: aastore        
        //    65: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    68: iload           11
        //    70: ifeq            108
        //    73: ifeq            2077
        //    76: goto            83
        //    79: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    82: athrow         
        //    83: aload_0        
        //    84: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    87: iconst_0       
        //    88: anewarray       Ljava/lang/Object;
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //    94: iconst_0       
        //    95: anewarray       Ljava/lang/Object;
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Y:([Ljava/lang/Object;)I
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iload           11
        //   110: lload_2        
        //   111: lconst_0       
        //   112: lcmp           
        //   113: iflt            121
        //   116: ifeq            139
        //   119: bipush          20
        //   121: if_icmpge       142
        //   124: goto            131
        //   127: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   130: athrow         
        //   131: iconst_1       
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: goto            143
        //   142: iconst_0       
        //   143: istore          12
        //   145: iload           12
        //   147: iload           11
        //   149: lload_2        
        //   150: lconst_0       
        //   151: lcmp           
        //   152: ifle            195
        //   155: ifeq            193
        //   158: ifne            208
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yC:([Ljava/lang/Object;)Z
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: iload           11
        //   195: ifeq            227
        //   198: ifeq            209
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: return         
        //   209: aload_0        
        //   210: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   213: iconst_0       
        //   214: anewarray       Ljava/lang/Object;
        //   217: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_j:([Ljava/lang/Object;)Z
        //   227: istore          13
        //   229: aload_0        
        //   230: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   233: iconst_0       
        //   234: anewarray       Ljava/lang/Object;
        //   237: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   240: iconst_0       
        //   241: anewarray       Ljava/lang/Object;
        //   244: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yn:([Ljava/lang/Object;)Z
        //   247: istore          14
        //   249: iload           13
        //   251: iload           11
        //   253: ifeq            268
        //   256: ifne            2077
        //   259: goto            266
        //   262: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   265: athrow         
        //   266: iload           14
        //   268: ifeq            274
        //   271: goto            2077
        //   274: aload_0        
        //   275: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   278: iconst_0       
        //   279: anewarray       Ljava/lang/Object;
        //   282: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   285: iconst_0       
        //   286: anewarray       Ljava/lang/Object;
        //   289: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //   292: astore          15
        //   294: aload           15
        //   296: ifnonnull       304
        //   299: return         
        //   300: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: aload_0        
        //   305: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   308: iconst_0       
        //   309: anewarray       Ljava/lang/Object;
        //   312: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   315: iconst_0       
        //   316: anewarray       Ljava/lang/Object;
        //   319: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   322: dstore          16
        //   324: aload_0        
        //   325: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   328: iconst_0       
        //   329: anewarray       Ljava/lang/Object;
        //   332: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   335: iconst_0       
        //   336: anewarray       Ljava/lang/Object;
        //   339: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   342: dstore          18
        //   344: aload           15
        //   346: iconst_0       
        //   347: anewarray       Ljava/lang/Object;
        //   350: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   353: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   356: aload           15
        //   358: iconst_0       
        //   359: anewarray       Ljava/lang/Object;
        //   362: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   365: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   368: iconst_2       
        //   369: anewarray       Ljava/lang/Object;
        //   372: dup_x2         
        //   373: dup_x2         
        //   374: pop            
        //   375: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   378: iconst_1       
        //   379: swap           
        //   380: aastore        
        //   381: dup_x2         
        //   382: dup_x2         
        //   383: pop            
        //   384: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   387: iconst_0       
        //   388: swap           
        //   389: aastore        
        //   390: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   393: dstore          20
        //   395: aload_0        
        //   396: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   399: iconst_0       
        //   400: anewarray       Ljava/lang/Object;
        //   403: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   406: iconst_0       
        //   407: anewarray       Ljava/lang/Object;
        //   410: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   413: dstore          22
        //   415: dload           22
        //   417: ldc2_w          0.41999998688697815
        //   420: dcmpl          
        //   421: iload           11
        //   423: ifeq            455
        //   426: ifne            437
        //   429: goto            436
        //   432: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   435: athrow         
        //   436: return         
        //   437: aload_0        
        //   438: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   441: iconst_0       
        //   442: anewarray       Ljava/lang/Object;
        //   445: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   448: iconst_0       
        //   449: anewarray       Ljava/lang/Object;
        //   452: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   455: istore          24
        //   457: iload           24
        //   459: iload           11
        //   461: lload_2        
        //   462: lconst_0       
        //   463: lcmp           
        //   464: iflt            472
        //   467: ifeq            505
        //   470: bipush          50
        //   472: if_icmple       487
        //   475: goto            482
        //   478: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   481: athrow         
        //   482: return         
        //   483: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: aload_0        
        //   488: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   491: iconst_0       
        //   492: anewarray       Ljava/lang/Object;
        //   495: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   498: iconst_0       
        //   499: anewarray       Ljava/lang/Object;
        //   502: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:([Ljava/lang/Object;)Z
        //   505: istore          25
        //   507: iload           25
        //   509: lload_2        
        //   510: lconst_0       
        //   511: lcmp           
        //   512: ifle            541
        //   515: iload           11
        //   517: ifeq            541
        //   520: ifne            544
        //   523: goto            530
        //   526: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   529: athrow         
        //   530: aload_0        
        //   531: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //   534: goto            541
        //   537: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: ifeq            554
        //   544: ldc2_w          0.275
        //   547: goto            557
        //   550: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   553: athrow         
        //   554: ldc2_w          0.7
        //   557: dstore          26
        //   559: aload_0        
        //   560: bipush          27
        //   562: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   565: dup            
        //   566: iconst_0       
        //   567: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   570: aastore        
        //   571: dup            
        //   572: iconst_1       
        //   573: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   576: aastore        
        //   577: dup            
        //   578: iconst_2       
        //   579: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   582: aastore        
        //   583: dup            
        //   584: iconst_3       
        //   585: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   588: aastore        
        //   589: dup            
        //   590: iconst_4       
        //   591: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   594: aastore        
        //   595: dup            
        //   596: iconst_5       
        //   597: getstatic       me/frep/vulcan/spigot/Vulcan_D.FALL_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   600: aastore        
        //   601: dup            
        //   602: bipush          6
        //   604: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   607: aastore        
        //   608: dup            
        //   609: bipush          7
        //   611: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   614: aastore        
        //   615: dup            
        //   616: bipush          8
        //   618: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   621: aastore        
        //   622: dup            
        //   623: bipush          9
        //   625: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   628: aastore        
        //   629: dup            
        //   630: bipush          10
        //   632: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   635: aastore        
        //   636: dup            
        //   637: bipush          11
        //   639: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   642: aastore        
        //   643: dup            
        //   644: bipush          12
        //   646: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   649: aastore        
        //   650: dup            
        //   651: bipush          13
        //   653: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   656: aastore        
        //   657: dup            
        //   658: bipush          14
        //   660: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   663: aastore        
        //   664: dup            
        //   665: bipush          15
        //   667: getstatic       me/frep/vulcan/spigot/Vulcan_D.COMBO_MODE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   670: aastore        
        //   671: dup            
        //   672: bipush          16
        //   674: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   677: aastore        
        //   678: dup            
        //   679: bipush          17
        //   681: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   684: aastore        
        //   685: dup            
        //   686: bipush          18
        //   688: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   691: aastore        
        //   692: dup            
        //   693: bipush          19
        //   695: getstatic       me/frep/vulcan/spigot/Vulcan_D.NETHERITE_ARMOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   698: aastore        
        //   699: dup            
        //   700: bipush          20
        //   702: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   705: aastore        
        //   706: dup            
        //   707: bipush          21
        //   709: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   712: aastore        
        //   713: dup            
        //   714: bipush          22
        //   716: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   719: aastore        
        //   720: dup            
        //   721: bipush          23
        //   723: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   726: aastore        
        //   727: dup            
        //   728: bipush          24
        //   730: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   733: aastore        
        //   734: dup            
        //   735: bipush          25
        //   737: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   740: aastore        
        //   741: dup            
        //   742: bipush          26
        //   744: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //   747: aastore        
        //   748: lload           9
        //   750: iconst_2       
        //   751: anewarray       Ljava/lang/Object;
        //   754: dup_x2         
        //   755: dup_x2         
        //   756: pop            
        //   757: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   760: iconst_1       
        //   761: swap           
        //   762: aastore        
        //   763: dup_x1         
        //   764: swap           
        //   765: iconst_0       
        //   766: swap           
        //   767: aastore        
        //   768: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_H:([Ljava/lang/Object;)Z
        //   771: istore          28
        //   773: dload           20
        //   775: ldc2_w          0.01
        //   778: dcmpg          
        //   779: iload           11
        //   781: lload_2        
        //   782: lconst_0       
        //   783: lcmp           
        //   784: ifle            804
        //   787: ifeq            802
        //   790: iflt            817
        //   793: goto            800
        //   796: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   799: athrow         
        //   800: iload           28
        //   802: iload           11
        //   804: ifeq            820
        //   807: ifeq            818
        //   810: goto            817
        //   813: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   816: athrow         
        //   817: return         
        //   818: iload           24
        //   820: tableswitch {
        //                2: 852
        //                3: 1115
        //                4: 1438
        //                5: 1757
        //          default: 2071
        //        }
        //   852: dload           16
        //   854: dload           20
        //   856: ddiv           
        //   857: dstore          29
        //   859: dload           29
        //   861: dload           26
        //   863: dcmpg          
        //   864: lload_2        
        //   865: lconst_0       
        //   866: lcmp           
        //   867: ifle            1081
        //   870: iload           11
        //   872: ifeq            1081
        //   875: ifge            1056
        //   878: goto            885
        //   881: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   884: athrow         
        //   885: aload_0        
        //   886: iload           11
        //   888: ifeq            2072
        //   891: goto            898
        //   894: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   897: athrow         
        //   898: dup            
        //   899: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan__:D
        //   902: dconst_1       
        //   903: dadd           
        //   904: dup2_x1        
        //   905: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan__:D
        //   908: aload_0        
        //   909: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_A:D
        //   912: dcmpl          
        //   913: ifle            2071
        //   916: goto            923
        //   919: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   922: athrow         
        //   923: aload_0        
        //   924: new             Ljava/lang/StringBuilder;
        //   927: dup            
        //   928: invokespecial   java/lang/StringBuilder.<init>:()V
        //   931: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //   934: iconst_2       
        //   935: aaload         
        //   936: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   939: dload           29
        //   941: ldc2_w          100.0
        //   944: dmul           
        //   945: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   948: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //   951: bipush          10
        //   953: aaload         
        //   954: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   957: iload           25
        //   959: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   962: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //   965: bipush          11
        //   967: aaload         
        //   968: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   971: aload_0        
        //   972: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //   975: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   978: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //   981: iconst_0       
        //   982: aaload         
        //   983: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   986: dload           16
        //   988: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   991: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //   994: bipush          7
        //   996: aaload         
        //   997: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1000: dload           20
        //  1002: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1005: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1008: iconst_3       
        //  1009: aaload         
        //  1010: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1013: dload           22
        //  1015: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1018: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1021: lload           7
        //  1023: iconst_2       
        //  1024: anewarray       Ljava/lang/Object;
        //  1027: dup_x2         
        //  1028: dup_x2         
        //  1029: pop            
        //  1030: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1033: iconst_1       
        //  1034: swap           
        //  1035: aastore        
        //  1036: dup_x1         
        //  1037: swap           
        //  1038: iconst_0       
        //  1039: swap           
        //  1040: aastore        
        //  1041: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_s:([Ljava/lang/Object;)V
        //  1044: iload           11
        //  1046: ifne            2071
        //  1049: goto            1056
        //  1052: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1055: athrow         
        //  1056: aload_0        
        //  1057: iload           11
        //  1059: ifeq            2072
        //  1062: goto            1069
        //  1065: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1068: athrow         
        //  1069: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan__:D
        //  1072: dconst_0       
        //  1073: dcmpl          
        //  1074: goto            1081
        //  1077: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1080: athrow         
        //  1081: lload_2        
        //  1082: lconst_0       
        //  1083: lcmp           
        //  1084: ifle            1105
        //  1087: ifle            2071
        //  1090: aload_0        
        //  1091: dup            
        //  1092: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan__:D
        //  1095: aload_0        
        //  1096: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_b:D
        //  1099: dsub           
        //  1100: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan__:D
        //  1103: iload           11
        //  1105: ifne            2071
        //  1108: goto            1115
        //  1111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1114: athrow         
        //  1115: dload           16
        //  1117: dload           18
        //  1119: ldc2_w          0.9100000262260437
        //  1122: dmul           
        //  1123: ldc2_w          0.6000000238418579
        //  1126: dmul           
        //  1127: ddiv           
        //  1128: dstore          31
        //  1130: iload           25
        //  1132: lload_2        
        //  1133: lconst_0       
        //  1134: lcmp           
        //  1135: iflt            1164
        //  1138: iload           11
        //  1140: ifeq            1164
        //  1143: ifne            1167
        //  1146: goto            1153
        //  1149: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1152: athrow         
        //  1153: aload_0        
        //  1154: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  1157: goto            1164
        //  1160: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1163: athrow         
        //  1164: ifeq            1177
        //  1167: ldc2_w          0.1
        //  1170: goto            1180
        //  1173: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1176: athrow         
        //  1177: ldc2_w          0.32
        //  1180: dstore          33
        //  1182: dload           31
        //  1184: dload           33
        //  1186: dcmpg          
        //  1187: lload_2        
        //  1188: lconst_0       
        //  1189: lcmp           
        //  1190: ifle            1404
        //  1193: iload           11
        //  1195: ifeq            1404
        //  1198: ifge            1379
        //  1201: goto            1208
        //  1204: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1207: athrow         
        //  1208: aload_0        
        //  1209: iload           11
        //  1211: ifeq            2072
        //  1214: goto            1221
        //  1217: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1220: athrow         
        //  1221: dup            
        //  1222: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_C:D
        //  1225: dconst_1       
        //  1226: dadd           
        //  1227: dup2_x1        
        //  1228: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_C:D
        //  1231: aload_0        
        //  1232: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_A:D
        //  1235: dcmpl          
        //  1236: ifle            2071
        //  1239: goto            1246
        //  1242: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1245: athrow         
        //  1246: aload_0        
        //  1247: new             Ljava/lang/StringBuilder;
        //  1250: dup            
        //  1251: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1254: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1257: bipush          8
        //  1259: aaload         
        //  1260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1263: dload           31
        //  1265: ldc2_w          100.0
        //  1268: dmul           
        //  1269: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1272: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1275: iconst_4       
        //  1276: aaload         
        //  1277: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1280: iload           25
        //  1282: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1285: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1288: iconst_1       
        //  1289: aaload         
        //  1290: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1293: aload_0        
        //  1294: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  1297: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1300: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1303: bipush          13
        //  1305: aaload         
        //  1306: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1309: dload           16
        //  1311: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1314: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1317: iconst_5       
        //  1318: aaload         
        //  1319: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1322: dload           20
        //  1324: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1327: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1330: bipush          9
        //  1332: aaload         
        //  1333: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1336: dload           22
        //  1338: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1341: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1344: lload           7
        //  1346: iconst_2       
        //  1347: anewarray       Ljava/lang/Object;
        //  1350: dup_x2         
        //  1351: dup_x2         
        //  1352: pop            
        //  1353: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1356: iconst_1       
        //  1357: swap           
        //  1358: aastore        
        //  1359: dup_x1         
        //  1360: swap           
        //  1361: iconst_0       
        //  1362: swap           
        //  1363: aastore        
        //  1364: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_s:([Ljava/lang/Object;)V
        //  1367: iload           11
        //  1369: ifne            2071
        //  1372: goto            1379
        //  1375: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1378: athrow         
        //  1379: aload_0        
        //  1380: iload           11
        //  1382: ifeq            2072
        //  1385: goto            1392
        //  1388: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1391: athrow         
        //  1392: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_C:D
        //  1395: dconst_0       
        //  1396: dcmpl          
        //  1397: goto            1404
        //  1400: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1403: athrow         
        //  1404: lload_2        
        //  1405: lconst_0       
        //  1406: lcmp           
        //  1407: ifle            1428
        //  1410: ifle            2071
        //  1413: aload_0        
        //  1414: dup            
        //  1415: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_C:D
        //  1418: aload_0        
        //  1419: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_b:D
        //  1422: dsub           
        //  1423: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_C:D
        //  1426: iload           11
        //  1428: ifne            2071
        //  1431: goto            1438
        //  1434: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1437: athrow         
        //  1438: dload           16
        //  1440: dload           18
        //  1442: ldc2_w          0.9100000262260437
        //  1445: dmul           
        //  1446: ddiv           
        //  1447: dstore          35
        //  1449: iload           25
        //  1451: lload_2        
        //  1452: lconst_0       
        //  1453: lcmp           
        //  1454: ifle            1483
        //  1457: iload           11
        //  1459: ifeq            1483
        //  1462: ifne            1486
        //  1465: goto            1472
        //  1468: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1471: athrow         
        //  1472: aload_0        
        //  1473: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  1476: goto            1483
        //  1479: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1482: athrow         
        //  1483: ifeq            1496
        //  1486: ldc2_w          0.1
        //  1489: goto            1499
        //  1492: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1495: athrow         
        //  1496: ldc2_w          0.25
        //  1499: dstore          37
        //  1501: dload           35
        //  1503: dload           37
        //  1505: dcmpg          
        //  1506: lload_2        
        //  1507: lconst_0       
        //  1508: lcmp           
        //  1509: ifle            1723
        //  1512: iload           11
        //  1514: ifeq            1723
        //  1517: ifge            1698
        //  1520: goto            1527
        //  1523: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1526: athrow         
        //  1527: aload_0        
        //  1528: iload           11
        //  1530: ifeq            2072
        //  1533: goto            1540
        //  1536: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1539: athrow         
        //  1540: dup            
        //  1541: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_I:D
        //  1544: dconst_1       
        //  1545: dadd           
        //  1546: dup2_x1        
        //  1547: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_I:D
        //  1550: aload_0        
        //  1551: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_A:D
        //  1554: dcmpl          
        //  1555: ifle            2071
        //  1558: goto            1565
        //  1561: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1564: athrow         
        //  1565: aload_0        
        //  1566: new             Ljava/lang/StringBuilder;
        //  1569: dup            
        //  1570: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1573: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1576: bipush          12
        //  1578: aaload         
        //  1579: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1582: dload           35
        //  1584: ldc2_w          100.0
        //  1587: dmul           
        //  1588: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1591: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1594: iconst_4       
        //  1595: aaload         
        //  1596: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1599: iload           25
        //  1601: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1604: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1607: iconst_1       
        //  1608: aaload         
        //  1609: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1612: aload_0        
        //  1613: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  1616: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1619: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1622: bipush          13
        //  1624: aaload         
        //  1625: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1628: dload           16
        //  1630: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1633: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1636: iconst_5       
        //  1637: aaload         
        //  1638: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1641: dload           20
        //  1643: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1646: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1649: bipush          9
        //  1651: aaload         
        //  1652: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1655: dload           22
        //  1657: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1660: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1663: lload           7
        //  1665: iconst_2       
        //  1666: anewarray       Ljava/lang/Object;
        //  1669: dup_x2         
        //  1670: dup_x2         
        //  1671: pop            
        //  1672: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1675: iconst_1       
        //  1676: swap           
        //  1677: aastore        
        //  1678: dup_x1         
        //  1679: swap           
        //  1680: iconst_0       
        //  1681: swap           
        //  1682: aastore        
        //  1683: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_s:([Ljava/lang/Object;)V
        //  1686: iload           11
        //  1688: ifne            2071
        //  1691: goto            1698
        //  1694: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1697: athrow         
        //  1698: aload_0        
        //  1699: iload           11
        //  1701: ifeq            2072
        //  1704: goto            1711
        //  1707: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1710: athrow         
        //  1711: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_I:D
        //  1714: dconst_0       
        //  1715: dcmpl          
        //  1716: goto            1723
        //  1719: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1722: athrow         
        //  1723: lload_2        
        //  1724: lconst_0       
        //  1725: lcmp           
        //  1726: iflt            1747
        //  1729: ifle            2071
        //  1732: aload_0        
        //  1733: dup            
        //  1734: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_I:D
        //  1737: aload_0        
        //  1738: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_b:D
        //  1741: dsub           
        //  1742: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_I:D
        //  1745: iload           11
        //  1747: ifne            2071
        //  1750: goto            1757
        //  1753: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1756: athrow         
        //  1757: dload           16
        //  1759: dload           18
        //  1761: ldc2_w          0.9100000262260437
        //  1764: dmul           
        //  1765: ddiv           
        //  1766: dstore          39
        //  1768: iload           25
        //  1770: lload_2        
        //  1771: lconst_0       
        //  1772: lcmp           
        //  1773: iflt            1802
        //  1776: iload           11
        //  1778: ifeq            1802
        //  1781: ifne            1805
        //  1784: goto            1791
        //  1787: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1790: athrow         
        //  1791: aload_0        
        //  1792: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  1795: goto            1802
        //  1798: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1801: athrow         
        //  1802: ifeq            1815
        //  1805: ldc2_w          0.1
        //  1808: goto            1818
        //  1811: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1814: athrow         
        //  1815: ldc2_w          0.25
        //  1818: dstore          41
        //  1820: dload           39
        //  1822: dload           41
        //  1824: dcmpg          
        //  1825: lload_2        
        //  1826: lconst_0       
        //  1827: lcmp           
        //  1828: ifle            2048
        //  1831: iload           11
        //  1833: ifeq            2048
        //  1836: ifge            2017
        //  1839: goto            1846
        //  1842: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1845: athrow         
        //  1846: aload_0        
        //  1847: iload           11
        //  1849: ifeq            2072
        //  1852: goto            1859
        //  1855: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1858: athrow         
        //  1859: dup            
        //  1860: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_R:D
        //  1863: dconst_1       
        //  1864: dadd           
        //  1865: dup2_x1        
        //  1866: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_R:D
        //  1869: aload_0        
        //  1870: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_A:D
        //  1873: dcmpl          
        //  1874: ifle            2071
        //  1877: goto            1884
        //  1880: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1883: athrow         
        //  1884: aload_0        
        //  1885: new             Ljava/lang/StringBuilder;
        //  1888: dup            
        //  1889: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1892: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1895: bipush          6
        //  1897: aaload         
        //  1898: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1901: dload           39
        //  1903: ldc2_w          100.0
        //  1906: dmul           
        //  1907: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1910: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1913: iconst_4       
        //  1914: aaload         
        //  1915: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1918: iload           25
        //  1920: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1923: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1926: iconst_1       
        //  1927: aaload         
        //  1928: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1931: aload_0        
        //  1932: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  1935: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //  1938: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1941: bipush          13
        //  1943: aaload         
        //  1944: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1947: dload           16
        //  1949: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1952: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1955: iconst_5       
        //  1956: aaload         
        //  1957: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1960: dload           20
        //  1962: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1965: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.b:[Ljava/lang/String;
        //  1968: bipush          9
        //  1970: aaload         
        //  1971: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1974: dload           22
        //  1976: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1979: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1982: lload           7
        //  1984: iconst_2       
        //  1985: anewarray       Ljava/lang/Object;
        //  1988: dup_x2         
        //  1989: dup_x2         
        //  1990: pop            
        //  1991: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1994: iconst_1       
        //  1995: swap           
        //  1996: aastore        
        //  1997: dup_x1         
        //  1998: swap           
        //  1999: iconst_0       
        //  2000: swap           
        //  2001: aastore        
        //  2002: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_s:([Ljava/lang/Object;)V
        //  2005: iload           11
        //  2007: ifne            2071
        //  2010: goto            2017
        //  2013: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2016: athrow         
        //  2017: aload_0        
        //  2018: iload           11
        //  2020: lload_2        
        //  2021: lconst_0       
        //  2022: lcmp           
        //  2023: ifle            2074
        //  2026: ifeq            2072
        //  2029: goto            2036
        //  2032: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2035: athrow         
        //  2036: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_R:D
        //  2039: dconst_0       
        //  2040: dcmpl          
        //  2041: goto            2048
        //  2044: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2047: athrow         
        //  2048: ifle            2071
        //  2051: aload_0        
        //  2052: dup            
        //  2053: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_R:D
        //  2056: aload_0        
        //  2057: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_b:D
        //  2060: dsub           
        //  2061: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_R:D
        //  2064: goto            2071
        //  2067: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2070: athrow         
        //  2071: aload_0        
        //  2072: iload           25
        //  2074: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityC.Vulcan_g:Z
        //  2077: return         
        //    StackMapTable: 00 8B FF 00 4F 00 08 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 00 01 07 00 1F 03 54 07 00 1F 43 01 FF 00 0C 00 08 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 00 02 01 01 45 07 00 1F 03 43 07 00 1F 43 01 02 40 01 FF 00 14 00 09 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 00 01 07 00 1F 03 54 07 00 1F 43 01 FF 00 01 00 09 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 00 02 01 01 48 07 00 1F 03 00 51 01 FF 00 22 00 0B 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 00 01 07 00 1F 03 41 01 05 FF 00 19 00 0C 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 00 01 07 00 1F 03 FF 00 7F 00 10 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 00 01 07 00 1F 03 00 51 01 FF 00 10 00 11 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 00 02 01 01 45 07 00 1F 03 40 07 00 1F 03 51 01 FF 00 14 00 12 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 00 01 07 00 1F 03 46 07 00 1F 43 01 02 45 07 00 1F 03 42 03 FF 00 EE 00 14 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 01 07 00 1F 03 41 01 FF 00 01 00 14 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 02 01 01 48 07 00 1F 03 00 41 01 1F FF 00 1C 00 15 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 03 00 01 07 00 1F 03 48 07 00 1F 43 07 00 02 54 07 00 1F 03 F7 00 80 07 00 1F 03 48 07 00 1F 43 07 00 02 47 07 00 1F 43 01 57 01 45 07 00 1F FA 00 03 FF 00 21 00 17 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 03 00 01 07 00 1F 03 46 07 00 1F 43 01 02 45 07 00 1F 03 42 03 FF 00 17 00 18 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 03 03 00 01 07 00 1F 03 48 07 00 1F 43 07 00 02 54 07 00 1F 03 F7 00 80 07 00 1F 03 48 07 00 1F 43 07 00 02 47 07 00 1F 43 01 57 01 45 07 00 1F FF 00 03 00 14 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 FF 00 1D 00 1B 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 00 00 00 00 03 00 01 07 00 1F 03 46 07 00 1F 43 01 02 45 07 00 1F 03 42 03 FF 00 17 00 1C 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 00 00 00 00 03 03 00 01 07 00 1F 03 48 07 00 1F 43 07 00 02 54 07 00 1F 03 F7 00 80 07 00 1F 03 48 07 00 1F 43 07 00 02 47 07 00 1F 43 01 57 01 45 07 00 1F FF 00 03 00 14 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 FF 00 1D 00 1F 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 00 00 00 00 00 00 00 00 03 00 01 07 00 1F 03 46 07 00 1F 43 01 02 45 07 00 1F 03 42 03 FF 00 17 00 20 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 00 00 00 00 00 00 00 00 03 03 00 01 07 00 1F 03 48 07 00 1F 43 07 00 02 54 07 00 1F 03 F7 00 80 07 00 1F 03 4E 07 00 1F 43 07 00 02 47 07 00 1F 43 01 52 07 00 1F FF 00 03 00 14 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 00 40 07 00 02 FF 00 01 00 14 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 01 01 01 07 00 6D 03 03 03 03 01 01 03 01 00 02 07 00 02 01 FF 00 02 00 08 07 00 02 07 00 3F 04 07 00 27 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  48     76     79     83     Ljava/lang/RuntimeException;
        //  73     101    104    108    Ljava/lang/RuntimeException;
        //  108    124    127    131    Ljava/lang/RuntimeException;
        //  119    132    135    139    Ljava/lang/RuntimeException;
        //  145    161    164    168    Ljava/lang/RuntimeException;
        //  158    186    189    193    Ljava/lang/RuntimeException;
        //  193    201    204    208    Ljava/lang/RuntimeException;
        //  249    259    262    266    Ljava/lang/RuntimeException;
        //  294    300    300    304    Ljava/lang/RuntimeException;
        //  415    429    432    436    Ljava/lang/RuntimeException;
        //  457    475    478    482    Ljava/lang/RuntimeException;
        //  470    483    483    487    Ljava/lang/RuntimeException;
        //  507    523    526    530    Ljava/lang/RuntimeException;
        //  520    534    537    541    Ljava/lang/RuntimeException;
        //  541    550    550    554    Ljava/lang/RuntimeException;
        //  773    793    796    800    Ljava/lang/RuntimeException;
        //  802    810    813    817    Ljava/lang/RuntimeException;
        //  859    878    881    885    Ljava/lang/RuntimeException;
        //  875    891    894    898    Ljava/lang/RuntimeException;
        //  885    916    919    923    Ljava/lang/RuntimeException;
        //  898    1049   1052   1056   Ljava/lang/RuntimeException;
        //  923    1062   1065   1069   Ljava/lang/RuntimeException;
        //  1056   1074   1077   1081   Ljava/lang/RuntimeException;
        //  1081   1108   1111   1115   Ljava/lang/RuntimeException;
        //  1130   1146   1149   1153   Ljava/lang/RuntimeException;
        //  1143   1157   1160   1164   Ljava/lang/RuntimeException;
        //  1164   1173   1173   1177   Ljava/lang/RuntimeException;
        //  1182   1201   1204   1208   Ljava/lang/RuntimeException;
        //  1198   1214   1217   1221   Ljava/lang/RuntimeException;
        //  1208   1239   1242   1246   Ljava/lang/RuntimeException;
        //  1221   1372   1375   1379   Ljava/lang/RuntimeException;
        //  1246   1385   1388   1392   Ljava/lang/RuntimeException;
        //  1379   1397   1400   1404   Ljava/lang/RuntimeException;
        //  1404   1431   1434   1438   Ljava/lang/RuntimeException;
        //  1449   1465   1468   1472   Ljava/lang/RuntimeException;
        //  1462   1476   1479   1483   Ljava/lang/RuntimeException;
        //  1483   1492   1492   1496   Ljava/lang/RuntimeException;
        //  1501   1520   1523   1527   Ljava/lang/RuntimeException;
        //  1517   1533   1536   1540   Ljava/lang/RuntimeException;
        //  1527   1558   1561   1565   Ljava/lang/RuntimeException;
        //  1540   1691   1694   1698   Ljava/lang/RuntimeException;
        //  1565   1704   1707   1711   Ljava/lang/RuntimeException;
        //  1698   1716   1719   1723   Ljava/lang/RuntimeException;
        //  1723   1750   1753   1757   Ljava/lang/RuntimeException;
        //  1768   1784   1787   1791   Ljava/lang/RuntimeException;
        //  1781   1795   1798   1802   Ljava/lang/RuntimeException;
        //  1802   1811   1811   1815   Ljava/lang/RuntimeException;
        //  1820   1839   1842   1846   Ljava/lang/RuntimeException;
        //  1836   1852   1855   1859   Ljava/lang/RuntimeException;
        //  1846   1877   1880   1884   Ljava/lang/RuntimeException;
        //  1859   2010   2013   2017   Ljava/lang/RuntimeException;
        //  1884   2029   2032   2036   Ljava/lang/RuntimeException;
        //  2017   2041   2044   2048   Ljava/lang/RuntimeException;
        //  2048   2064   2067   2071   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0121:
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
    
    static {
        final String[] b2 = new String[14];
        int n = 0;
        String s;
        int n2 = (s = "&\u0015#V\u0017U;\\L\u0004&\u001d5\u0007\u000fr\u0018%Q^\u0005Cv\u00144Y\u0006Z\u0017;\u0004&\u0015\u001f\u0007\u0004#Q5\u0007\f&\u0007#V\fW\nr\b\u001e`^\u000fr\u0018%Q^\u0000Cv\u00144Y\u0006Z\u0017;\f&\u0007#V\fW\nr\b\u001e`^\u000fr\u0018%Q^\u0006Cv\u00144Y\u0006Z\u0017;\u0004&\u0015\u001f\u0007\u0004#Q5\u0007\u0004&\u001d5\u0007").length();
        int n3 = 9;
        int n4 = -1;
    Label_0024:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 114));
                ++n4;
                final String s2 = s;
                final int beginIndex = n4;
                String s3 = s2.substring(beginIndex, beginIndex + n3);
                int n9 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n10 = 0;
                    while (true) {
                        Label_0255: {
                            if (length > 1) {
                                break Label_0255;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 116;
                                    case 1 -> 3;
                                    case 2 -> 52;
                                    case 3 -> 72;
                                    case 4 -> 17;
                                    case 5 -> 70;
                                    default -> 17;
                                }));
                                ++n10;
                            } while (n8 == 0);
                        }
                        if (length > n10) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n9) {
                        default: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0024;
                            }
                            n2 = (s = " Jw\u0003\fU\u0011$Ff\u000bT\bEi\ttGq\u0004E\u0007i\u000e\u001e").length();
                            n3 = 15;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            b2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0024;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 32)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        b = b2;
    }
}
