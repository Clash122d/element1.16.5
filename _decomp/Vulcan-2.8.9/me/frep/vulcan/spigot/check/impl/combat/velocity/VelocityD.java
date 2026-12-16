// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.velocity;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.Vulcan_se;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Velocity", type = 'D', complexType = "Horizontal", description = "Horizontal velocity modifications.", experimental = true)
public class VelocityD extends AbstractCheck
{
    private final float Vulcan_C;
    private final double Vulcan_N;
    private static final float Vulcan_q = 0.02f;
    private static final float Vulcan_h = 0.6f;
    private boolean Vulcan_Q;
    private boolean Vulcan_H;
    private int Vulcan_p;
    private static int Vulcan_c;
    private static final long b;
    private static final String[] d;
    
    public VelocityD(final Vulcan_eR vulcan_eR) {
        final long n = VelocityD.b ^ 0x5FEAF1DA0B99L;
        final int vulcan_x = Vulcan_x();
        super(vulcan_eR);
        final int n2 = vulcan_x;
        double vulcan_N = 0.0;
        Label_0075: {
            Label_0044: {
                try {
                    if (this.Vulcan_B.Vulcan_u(new Object[0])) {
                        final float vulcan_C = 0.21600002f;
                        break Label_0044;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                final float vulcan_C = 0.16277136f;
                try {
                    this.Vulcan_C = vulcan_C;
                    if (this.Vulcan_B.Vulcan_S(new Object[0])) {
                        vulcan_N = 0.003;
                        break Label_0075;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_N = 0.005;
        }
        this.Vulcan_N = vulcan_N;
        this.Vulcan_Q = false;
        this.Vulcan_H = false;
        this.Vulcan_p = 0;
        if (n2 != 0) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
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
        //    21: ldc2_w          87751047727932
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          38415638806639
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          99927444616179
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          65625808254410
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          46507136319829
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          42419460139314
        //    59: lxor           
        //    60: lstore          15
        //    62: dup2           
        //    63: ldc2_w          101805075176407
        //    66: lxor           
        //    67: lstore          17
        //    69: dup2           
        //    70: ldc2_w          127598532482992
        //    73: lxor           
        //    74: lstore          19
        //    76: pop2           
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_x:()I
        //    80: istore          21
        //    82: aload_2        
        //    83: lload           7
        //    85: iconst_1       
        //    86: anewarray       Ljava/lang/Object;
        //    89: dup_x2         
        //    90: dup_x2         
        //    91: pop            
        //    92: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    95: iconst_0       
        //    96: swap           
        //    97: aastore        
        //    98: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   101: iload           21
        //   103: ifne            2862
        //   106: ifeq            2836
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_0        
        //   117: iconst_0       
        //   118: anewarray       Ljava/lang/Object;
        //   121: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_i:([Ljava/lang/Object;)Z
        //   124: iload           21
        //   126: ifne            2862
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: lload_3        
        //   137: lconst_0       
        //   138: lcmp           
        //   139: iflt            2855
        //   142: ifne            2836
        //   145: goto            152
        //   148: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   151: athrow         
        //   152: aload_0        
        //   153: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   156: iconst_0       
        //   157: anewarray       Ljava/lang/Object;
        //   160: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   163: iconst_0       
        //   164: anewarray       Ljava/lang/Object;
        //   167: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_Y:([Ljava/lang/Object;)I
        //   170: iload           21
        //   172: ifne            202
        //   175: goto            182
        //   178: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: bipush          20
        //   184: if_icmpge       205
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: iconst_1       
        //   195: goto            202
        //   198: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: goto            206
        //   205: iconst_0       
        //   206: istore          22
        //   208: iload           22
        //   210: iload           21
        //   212: ifne            268
        //   215: ifne            271
        //   218: goto            225
        //   221: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   224: athrow         
        //   225: aload_0        
        //   226: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   229: iload           21
        //   231: lload_3        
        //   232: lconst_0       
        //   233: lcmp           
        //   234: ifle            277
        //   237: ifne            276
        //   240: goto            247
        //   243: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: iconst_0       
        //   248: anewarray       Ljava/lang/Object;
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   254: iconst_0       
        //   255: anewarray       Ljava/lang/Object;
        //   258: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yC:([Ljava/lang/Object;)Z
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: ifeq            272
        //   271: return         
        //   272: aload_0        
        //   273: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   276: iconst_0       
        //   277: anewarray       Ljava/lang/Object;
        //   280: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying;
        //   283: astore          23
        //   285: aload_0        
        //   286: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   289: iconst_0       
        //   290: anewarray       Ljava/lang/Object;
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   296: astore          24
        //   298: aload           24
        //   300: iconst_0       
        //   301: anewarray       Ljava/lang/Object;
        //   304: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   307: istore          25
        //   309: iload           25
        //   311: iload           21
        //   313: lload_3        
        //   314: lconst_0       
        //   315: lcmp           
        //   316: iflt            323
        //   319: ifne            341
        //   322: iconst_1       
        //   323: if_icmpne       344
        //   326: goto            333
        //   329: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: iconst_1       
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: goto            345
        //   344: iconst_0       
        //   345: istore          26
        //   347: aload_0        
        //   348: bipush          42
        //   350: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   353: dup            
        //   354: iconst_0       
        //   355: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   358: aastore        
        //   359: dup            
        //   360: iconst_1       
        //   361: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   364: aastore        
        //   365: dup            
        //   366: iconst_2       
        //   367: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   370: aastore        
        //   371: dup            
        //   372: iconst_3       
        //   373: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_HORIZONTALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   376: aastore        
        //   377: dup            
        //   378: iconst_4       
        //   379: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   382: aastore        
        //   383: dup            
        //   384: iconst_5       
        //   385: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   388: aastore        
        //   389: dup            
        //   390: bipush          6
        //   392: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   395: aastore        
        //   396: dup            
        //   397: bipush          7
        //   399: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_COLLISION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   402: aastore        
        //   403: dup            
        //   404: bipush          8
        //   406: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWEET_BERRIES:Lme/frep/vulcan/spigot/Vulcan_D;
        //   409: aastore        
        //   410: dup            
        //   411: bipush          9
        //   413: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   416: aastore        
        //   417: dup            
        //   418: bipush          10
        //   420: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   423: aastore        
        //   424: dup            
        //   425: bipush          11
        //   427: getstatic       me/frep/vulcan/spigot/Vulcan_D.FALL_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   430: aastore        
        //   431: dup            
        //   432: bipush          12
        //   434: getstatic       me/frep/vulcan/spigot/Vulcan_D.ICE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   437: aastore        
        //   438: dup            
        //   439: bipush          13
        //   441: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   444: aastore        
        //   445: dup            
        //   446: bipush          14
        //   448: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   451: aastore        
        //   452: dup            
        //   453: bipush          15
        //   455: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   458: aastore        
        //   459: dup            
        //   460: bipush          16
        //   462: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAKE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   465: aastore        
        //   466: dup            
        //   467: bipush          17
        //   469: getstatic       me/frep/vulcan/spigot/Vulcan_D.NETHERITE_ARMOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   472: aastore        
        //   473: dup            
        //   474: bipush          18
        //   476: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   479: aastore        
        //   480: dup            
        //   481: bipush          19
        //   483: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   486: aastore        
        //   487: dup            
        //   488: bipush          20
        //   490: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   493: aastore        
        //   494: dup            
        //   495: bipush          21
        //   497: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   500: aastore        
        //   501: dup            
        //   502: bipush          22
        //   504: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   507: aastore        
        //   508: dup            
        //   509: bipush          23
        //   511: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   514: aastore        
        //   515: dup            
        //   516: bipush          24
        //   518: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   521: aastore        
        //   522: dup            
        //   523: bipush          25
        //   525: getstatic       me/frep/vulcan/spigot/Vulcan_D.MYTHIC_MOB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   528: aastore        
        //   529: dup            
        //   530: bipush          26
        //   532: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   535: aastore        
        //   536: dup            
        //   537: bipush          27
        //   539: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   542: aastore        
        //   543: dup            
        //   544: bipush          28
        //   546: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   549: aastore        
        //   550: dup            
        //   551: bipush          29
        //   553: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   556: aastore        
        //   557: dup            
        //   558: bipush          30
        //   560: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAULDRON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   563: aastore        
        //   564: dup            
        //   565: bipush          31
        //   567: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   570: aastore        
        //   571: dup            
        //   572: bipush          32
        //   574: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   577: aastore        
        //   578: dup            
        //   579: bipush          33
        //   581: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   584: aastore        
        //   585: dup            
        //   586: bipush          34
        //   588: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   591: aastore        
        //   592: dup            
        //   593: bipush          35
        //   595: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   598: aastore        
        //   599: dup            
        //   600: bipush          36
        //   602: getstatic       me/frep/vulcan/spigot/Vulcan_D.RESPAWN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   605: aastore        
        //   606: dup            
        //   607: bipush          37
        //   609: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   612: aastore        
        //   613: dup            
        //   614: bipush          38
        //   616: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   619: aastore        
        //   620: dup            
        //   621: bipush          39
        //   623: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   626: aastore        
        //   627: dup            
        //   628: bipush          40
        //   630: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   633: aastore        
        //   634: dup            
        //   635: bipush          41
        //   637: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   640: aastore        
        //   641: lload           17
        //   643: iconst_2       
        //   644: anewarray       Ljava/lang/Object;
        //   647: dup_x2         
        //   648: dup_x2         
        //   649: pop            
        //   650: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   653: iconst_1       
        //   654: swap           
        //   655: aastore        
        //   656: dup_x1         
        //   657: swap           
        //   658: iconst_0       
        //   659: swap           
        //   660: aastore        
        //   661: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_H:([Ljava/lang/Object;)Z
        //   664: istore          27
        //   666: iload           21
        //   668: lload_3        
        //   669: lconst_0       
        //   670: lcmp           
        //   671: iflt            2827
        //   674: ifne            2825
        //   677: iload           25
        //   679: bipush          6
        //   681: if_icmpgt       2799
        //   684: goto            691
        //   687: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   690: athrow         
        //   691: iload           27
        //   693: iload           21
        //   695: lload_3        
        //   696: lconst_0       
        //   697: lcmp           
        //   698: iflt            765
        //   701: ifne            764
        //   704: goto            711
        //   707: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   710: athrow         
        //   711: ifne            2799
        //   714: goto            721
        //   717: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   720: athrow         
        //   721: aload_0        
        //   722: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   725: iload           21
        //   727: lload_3        
        //   728: lconst_0       
        //   729: lcmp           
        //   730: ifle            780
        //   733: ifne            779
        //   736: goto            743
        //   739: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   742: athrow         
        //   743: iconst_0       
        //   744: anewarray       Ljava/lang/Object;
        //   747: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   750: iconst_0       
        //   751: anewarray       Ljava/lang/Object;
        //   754: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H2:([Ljava/lang/Object;)I
        //   757: goto            764
        //   760: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   763: athrow         
        //   764: iconst_3       
        //   765: if_icmpge       775
        //   768: goto            2799
        //   771: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   774: athrow         
        //   775: aload_0        
        //   776: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   779: iconst_0       
        //   780: anewarray       Ljava/lang/Object;
        //   783: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   786: iconst_0       
        //   787: anewarray       Ljava/lang/Object;
        //   790: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sy;
        //   793: astore          28
        //   795: aload           28
        //   797: iload           21
        //   799: lload_3        
        //   800: lconst_0       
        //   801: lcmp           
        //   802: iflt            822
        //   805: ifne            821
        //   808: ifnonnull       819
        //   811: goto            818
        //   814: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   817: athrow         
        //   818: return         
        //   819: aload           28
        //   821: iconst_0       
        //   822: anewarray       Ljava/lang/Object;
        //   825: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   828: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   831: ldc2_w          0.01
        //   834: dcmpg          
        //   835: iload           21
        //   837: lload_3        
        //   838: lconst_0       
        //   839: lcmp           
        //   840: iflt            881
        //   843: ifne            879
        //   846: ifge            923
        //   849: goto            856
        //   852: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   855: athrow         
        //   856: aload           28
        //   858: iconst_0       
        //   859: anewarray       Ljava/lang/Object;
        //   862: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   865: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   868: ldc2_w          0.01
        //   871: dcmpg          
        //   872: goto            879
        //   875: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   878: athrow         
        //   879: iload           21
        //   881: ifne            917
        //   884: ifge            923
        //   887: goto            894
        //   890: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   893: athrow         
        //   894: aload           28
        //   896: iconst_0       
        //   897: anewarray       Ljava/lang/Object;
        //   900: invokevirtual   me/frep/vulcan/spigot/Vulcan_sy.Vulcan_U:([Ljava/lang/Object;)Lorg/bukkit/util/Vector;
        //   903: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   906: ldc2_w          0.01
        //   909: dcmpg          
        //   910: goto            917
        //   913: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   916: athrow         
        //   917: ifge            923
        //   920: goto            2799
        //   923: ldc_w           0.91
        //   926: fstore          29
        //   928: ldc_w           0.91
        //   931: fstore          30
        //   933: aload_0        
        //   934: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   937: iconst_0       
        //   938: anewarray       Ljava/lang/Object;
        //   941: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   944: iconst_0       
        //   945: anewarray       Ljava/lang/Object;
        //   948: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y9:([Ljava/lang/Object;)Z
        //   951: istore          31
        //   953: aload_0        
        //   954: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   957: iconst_0       
        //   958: anewarray       Ljava/lang/Object;
        //   961: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   964: iconst_0       
        //   965: anewarray       Ljava/lang/Object;
        //   968: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yu:([Ljava/lang/Object;)Z
        //   971: istore          32
        //   973: iload           32
        //   975: iload           21
        //   977: ifne            997
        //   980: ifeq            995
        //   983: goto            990
        //   986: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   989: athrow         
        //   990: ldc_w           0.54600006
        //   993: fstore          29
        //   995: iload           31
        //   997: ifeq            1005
        //  1000: ldc_w           0.54600006
        //  1003: fstore          30
        //  1005: ldc2_w          1.7976931348623157E308
        //  1008: dstore          33
        //  1010: iconst_0       
        //  1011: istore          36
        //  1013: iload           36
        //  1015: bipush          9
        //  1017: if_icmpge       2477
        //  1020: iconst_0       
        //  1021: iload           21
        //  1023: ifne            2507
        //  1026: istore          37
        //  1028: iload           37
        //  1030: iconst_2       
        //  1031: if_icmpge       2463
        //  1034: iconst_0       
        //  1035: iload           21
        //  1037: ifne            1015
        //  1040: istore          38
        //  1042: iload           38
        //  1044: iconst_2       
        //  1045: if_icmpge       2449
        //  1048: iconst_0       
        //  1049: iload           21
        //  1051: ifne            1030
        //  1054: istore          39
        //  1056: iload           39
        //  1058: iconst_2       
        //  1059: if_icmpge       2435
        //  1062: iconst_0       
        //  1063: iload           21
        //  1065: ifne            1044
        //  1068: istore          40
        //  1070: iload           40
        //  1072: iconst_2       
        //  1073: if_icmpge       2421
        //  1076: iload           37
        //  1078: iload           21
        //  1080: ifne            1058
        //  1083: iload           21
        //  1085: lload_3        
        //  1086: lconst_0       
        //  1087: lcmp           
        //  1088: ifle            1065
        //  1091: ifne            1105
        //  1094: ifne            1108
        //  1097: goto            1104
        //  1100: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1103: athrow         
        //  1104: iconst_1       
        //  1105: goto            1109
        //  1108: iconst_0       
        //  1109: istore          41
        //  1111: iload           38
        //  1113: iload           21
        //  1115: ifne            1129
        //  1118: ifne            1132
        //  1121: goto            1128
        //  1124: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1127: athrow         
        //  1128: iconst_1       
        //  1129: goto            1133
        //  1132: iconst_0       
        //  1133: istore          42
        //  1135: iload           39
        //  1137: iload           21
        //  1139: ifne            1153
        //  1142: ifne            1156
        //  1145: goto            1152
        //  1148: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1151: athrow         
        //  1152: iconst_1       
        //  1153: goto            1157
        //  1156: iconst_0       
        //  1157: istore          43
        //  1159: iload           40
        //  1161: iload           21
        //  1163: ifne            1177
        //  1166: ifne            1180
        //  1169: goto            1176
        //  1172: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1175: athrow         
        //  1176: iconst_1       
        //  1177: goto            1181
        //  1180: iconst_0       
        //  1181: istore          44
        //  1183: aload_0        
        //  1184: lload           11
        //  1186: iload           36
        //  1188: iconst_2       
        //  1189: anewarray       Ljava/lang/Object;
        //  1192: dup_x1         
        //  1193: swap           
        //  1194: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1197: iconst_1       
        //  1198: swap           
        //  1199: aastore        
        //  1200: dup_x2         
        //  1201: dup_x2         
        //  1202: pop            
        //  1203: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1206: iconst_0       
        //  1207: swap           
        //  1208: aastore        
        //  1209: invokespecial   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_E:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_se;
        //  1212: astore          45
        //  1214: aload           45
        //  1216: iconst_0       
        //  1217: anewarray       Ljava/lang/Object;
        //  1220: invokevirtual   me/frep/vulcan/spigot/Vulcan_se.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/Object;
        //  1223: checkcast       Ljava/lang/Float;
        //  1226: invokevirtual   java/lang/Float.floatValue:()F
        //  1229: fstore          46
        //  1231: aload           45
        //  1233: iconst_0       
        //  1234: anewarray       Ljava/lang/Object;
        //  1237: invokevirtual   me/frep/vulcan/spigot/Vulcan_se.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //  1240: checkcast       Ljava/lang/Float;
        //  1243: invokevirtual   java/lang/Float.floatValue:()F
        //  1246: fstore          47
        //  1248: iload           42
        //  1250: iload           21
        //  1252: lload_3        
        //  1253: lconst_0       
        //  1254: lcmp           
        //  1255: ifle            1317
        //  1258: ifne            1309
        //  1261: ifeq            1291
        //  1264: goto            1271
        //  1267: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1270: athrow         
        //  1271: fload           46
        //  1273: f2d            
        //  1274: ldc2_w          0.2
        //  1277: dmul           
        //  1278: d2f            
        //  1279: fstore          46
        //  1281: fload           47
        //  1283: f2d            
        //  1284: ldc2_w          0.2
        //  1287: dmul           
        //  1288: d2f            
        //  1289: fstore          47
        //  1291: aload_0        
        //  1292: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1295: iconst_0       
        //  1296: anewarray       Ljava/lang/Object;
        //  1299: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1302: iconst_0       
        //  1303: anewarray       Ljava/lang/Object;
        //  1306: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_I:([Ljava/lang/Object;)Z
        //  1309: lload_3        
        //  1310: lconst_0       
        //  1311: lcmp           
        //  1312: ifle            1364
        //  1315: iload           21
        //  1317: ifne            1364
        //  1320: ifeq            1346
        //  1323: goto            1330
        //  1326: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1329: athrow         
        //  1330: fload           46
        //  1332: ldc_w           0.3
        //  1335: fmul           
        //  1336: fstore          46
        //  1338: fload           47
        //  1340: ldc_w           0.3
        //  1343: fmul           
        //  1344: fstore          47
        //  1346: fload           46
        //  1348: ldc_w           0.98
        //  1351: fmul           
        //  1352: fstore          46
        //  1354: fload           47
        //  1356: ldc_w           0.98
        //  1359: fmul           
        //  1360: fstore          47
        //  1362: iload           26
        //  1364: ifeq            1383
        //  1367: aload           24
        //  1369: iconst_0       
        //  1370: anewarray       Ljava/lang/Object;
        //  1373: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_X:([Ljava/lang/Object;)D
        //  1376: goto            1401
        //  1379: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1382: athrow         
        //  1383: aload_0        
        //  1384: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1387: iconst_0       
        //  1388: anewarray       Ljava/lang/Object;
        //  1391: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1394: iconst_0       
        //  1395: anewarray       Ljava/lang/Object;
        //  1398: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)D
        //  1401: dstore          48
        //  1403: iload           26
        //  1405: ifeq            1424
        //  1408: aload           24
        //  1410: iconst_0       
        //  1411: anewarray       Ljava/lang/Object;
        //  1414: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_R:([Ljava/lang/Object;)D
        //  1417: goto            1442
        //  1420: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1423: athrow         
        //  1424: aload_0        
        //  1425: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1428: iconst_0       
        //  1429: anewarray       Ljava/lang/Object;
        //  1432: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1435: iconst_0       
        //  1436: anewarray       Ljava/lang/Object;
        //  1439: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)D
        //  1442: dstore          50
        //  1444: iload           26
        //  1446: ifeq            1465
        //  1449: aload           24
        //  1451: iconst_0       
        //  1452: anewarray       Ljava/lang/Object;
        //  1455: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_E:([Ljava/lang/Object;)D
        //  1458: goto            1483
        //  1461: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1464: athrow         
        //  1465: aload_0        
        //  1466: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1469: iconst_0       
        //  1470: anewarray       Ljava/lang/Object;
        //  1473: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  1476: iconst_0       
        //  1477: anewarray       Ljava/lang/Object;
        //  1480: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)D
        //  1483: dstore          52
        //  1485: aload_0        
        //  1486: aload_0        
        //  1487: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1490: lload           15
        //  1492: dup2_x1        
        //  1493: pop2           
        //  1494: iconst_2       
        //  1495: anewarray       Ljava/lang/Object;
        //  1498: dup_x1         
        //  1499: swap           
        //  1500: iconst_1       
        //  1501: swap           
        //  1502: aastore        
        //  1503: dup_x2         
        //  1504: dup_x2         
        //  1505: pop            
        //  1506: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1509: iconst_0       
        //  1510: swap           
        //  1511: aastore        
        //  1512: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_l:([Ljava/lang/Object;)F
        //  1515: f2d            
        //  1516: dstore          54
        //  1518: iload           41
        //  1520: ifeq            1534
        //  1523: dload           54
        //  1525: dload           54
        //  1527: ldc2_w          0.30000001192092896
        //  1530: dmul           
        //  1531: dadd           
        //  1532: dstore          54
        //  1534: aload_0        
        //  1535: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_C:F
        //  1538: fload           29
        //  1540: fload           29
        //  1542: fmul           
        //  1543: fload           29
        //  1545: fmul           
        //  1546: fdiv           
        //  1547: fstore          56
        //  1549: iload           32
        //  1551: lload_3        
        //  1552: lconst_0       
        //  1553: lcmp           
        //  1554: iflt            1600
        //  1557: iload           21
        //  1559: ifne            1600
        //  1562: ifeq            1591
        //  1565: goto            1572
        //  1568: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1571: athrow         
        //  1572: dload           54
        //  1574: d2f            
        //  1575: fload           56
        //  1577: fmul           
        //  1578: fstore          57
        //  1580: iload           21
        //  1582: lload_3        
        //  1583: lconst_0       
        //  1584: lcmp           
        //  1585: ifle            1630
        //  1588: ifeq            1619
        //  1591: iload           41
        //  1593: goto            1600
        //  1596: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1599: athrow         
        //  1600: ifeq            1613
        //  1603: ldc2_w          0.025999999418854714
        //  1606: goto            1616
        //  1609: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1612: athrow         
        //  1613: ldc2_w          0.019999999552965164
        //  1616: d2f            
        //  1617: fstore          57
        //  1619: aload_0        
        //  1620: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1623: iconst_0       
        //  1624: anewarray       Ljava/lang/Object;
        //  1627: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_S:([Ljava/lang/Object;)Z
        //  1630: iload           21
        //  1632: ifne            1719
        //  1635: ifne            1717
        //  1638: goto            1645
        //  1641: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1644: athrow         
        //  1645: aload_0        
        //  1646: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_p:I
        //  1649: iload           21
        //  1651: ifne            1719
        //  1654: goto            1661
        //  1657: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1660: athrow         
        //  1661: ifle            1717
        //  1664: goto            1671
        //  1667: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1670: athrow         
        //  1671: iload           43
        //  1673: iload           21
        //  1675: lload_3        
        //  1676: lconst_0       
        //  1677: lcmp           
        //  1678: ifle            1721
        //  1681: ifne            1719
        //  1684: goto            1691
        //  1687: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1690: athrow         
        //  1691: ifeq            1717
        //  1694: goto            1701
        //  1697: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1700: athrow         
        //  1701: dload           48
        //  1703: ldc2_w          0.6
        //  1706: dmul           
        //  1707: dstore          48
        //  1709: dload           52
        //  1711: ldc2_w          0.6
        //  1714: dmul           
        //  1715: dstore          52
        //  1717: iload           26
        //  1719: iload           21
        //  1721: lload_3        
        //  1722: lconst_0       
        //  1723: lcmp           
        //  1724: iflt            1784
        //  1727: ifne            1782
        //  1730: ifne            1772
        //  1733: goto            1740
        //  1736: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1739: athrow         
        //  1740: dload           50
        //  1742: ldc2_w          0.08
        //  1745: dsub           
        //  1746: dstore          50
        //  1748: dload           48
        //  1750: fload           30
        //  1752: f2d            
        //  1753: dmul           
        //  1754: dstore          48
        //  1756: dload           50
        //  1758: ldc2_w          0.9800000190734863
        //  1761: dmul           
        //  1762: dstore          50
        //  1764: dload           52
        //  1766: fload           30
        //  1768: f2d            
        //  1769: dmul           
        //  1770: dstore          52
        //  1772: dload           48
        //  1774: invokestatic    java/lang/Math.abs:(D)D
        //  1777: aload_0        
        //  1778: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_N:D
        //  1781: dcmpg          
        //  1782: iload           21
        //  1784: lload_3        
        //  1785: lconst_0       
        //  1786: lcmp           
        //  1787: iflt            1818
        //  1790: ifne            1816
        //  1793: ifge            1806
        //  1796: goto            1803
        //  1799: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1802: athrow         
        //  1803: dconst_0       
        //  1804: dstore          48
        //  1806: dload           50
        //  1808: invokestatic    java/lang/Math.abs:(D)D
        //  1811: aload_0        
        //  1812: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_N:D
        //  1815: dcmpg          
        //  1816: iload           21
        //  1818: lload_3        
        //  1819: lconst_0       
        //  1820: lcmp           
        //  1821: ifle            1852
        //  1824: ifne            1850
        //  1827: ifge            1840
        //  1830: goto            1837
        //  1833: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1836: athrow         
        //  1837: dconst_0       
        //  1838: dstore          50
        //  1840: dload           52
        //  1842: invokestatic    java/lang/Math.abs:(D)D
        //  1845: aload_0        
        //  1846: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_N:D
        //  1849: dcmpg          
        //  1850: iload           21
        //  1852: lload_3        
        //  1853: lconst_0       
        //  1854: lcmp           
        //  1855: iflt            1878
        //  1858: ifne            1876
        //  1861: ifge            1874
        //  1864: goto            1871
        //  1867: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1870: athrow         
        //  1871: dconst_0       
        //  1872: dstore          52
        //  1874: iload           44
        //  1876: iload           21
        //  1878: lload_3        
        //  1879: lconst_0       
        //  1880: lcmp           
        //  1881: iflt            1901
        //  1884: ifne            1899
        //  1887: ifeq            2070
        //  1890: goto            1897
        //  1893: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1896: athrow         
        //  1897: iload           32
        //  1899: iload           21
        //  1901: lload_3        
        //  1902: lconst_0       
        //  1903: lcmp           
        //  1904: ifle            1945
        //  1907: ifne            1943
        //  1910: ifeq            2070
        //  1913: goto            1920
        //  1916: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1919: athrow         
        //  1920: ldc2_w          0.41999998688697815
        //  1923: dstore          50
        //  1925: aload_0        
        //  1926: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1929: iconst_0       
        //  1930: anewarray       Ljava/lang/Object;
        //  1933: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1936: iconst_0       
        //  1937: anewarray       Ljava/lang/Object;
        //  1940: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_y:([Ljava/lang/Object;)Z
        //  1943: iload           21
        //  1945: ifne            1989
        //  1948: ifeq            1987
        //  1951: goto            1958
        //  1954: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1957: athrow         
        //  1958: dload           50
        //  1960: aload_0        
        //  1961: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1964: iconst_0       
        //  1965: anewarray       Ljava/lang/Object;
        //  1968: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1971: iconst_0       
        //  1972: anewarray       Ljava/lang/Object;
        //  1975: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_O:([Ljava/lang/Object;)I
        //  1978: i2f            
        //  1979: ldc_w           0.1
        //  1982: fmul           
        //  1983: f2d            
        //  1984: dadd           
        //  1985: dstore          50
        //  1987: iload           41
        //  1989: ifeq            2070
        //  1992: aload_0        
        //  1993: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1996: iconst_0       
        //  1997: anewarray       Ljava/lang/Object;
        //  2000: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //  2003: iconst_0       
        //  2004: anewarray       Ljava/lang/Object;
        //  2007: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //  2010: ldc_w           0.017453292
        //  2013: fmul           
        //  2014: fstore          58
        //  2016: dload           48
        //  2018: fload           58
        //  2020: iconst_1       
        //  2021: anewarray       Ljava/lang/Object;
        //  2024: dup_x1         
        //  2025: swap           
        //  2026: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  2029: iconst_0       
        //  2030: swap           
        //  2031: aastore        
        //  2032: invokestatic    me/frep/vulcan/spigot/Vulcan_ej.Vulcan_F:([Ljava/lang/Object;)F
        //  2035: ldc_w           0.2
        //  2038: fmul           
        //  2039: f2d            
        //  2040: dsub           
        //  2041: dstore          48
        //  2043: dload           52
        //  2045: fload           58
        //  2047: iconst_1       
        //  2048: anewarray       Ljava/lang/Object;
        //  2051: dup_x1         
        //  2052: swap           
        //  2053: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  2056: iconst_0       
        //  2057: swap           
        //  2058: aastore        
        //  2059: invokestatic    me/frep/vulcan/spigot/Vulcan_ej.Vulcan_s:([Ljava/lang/Object;)F
        //  2062: ldc_w           0.2
        //  2065: fmul           
        //  2066: f2d            
        //  2067: dadd           
        //  2068: dstore          52
        //  2070: fload           47
        //  2072: fload           47
        //  2074: fmul           
        //  2075: fload           46
        //  2077: fload           46
        //  2079: fmul           
        //  2080: fadd           
        //  2081: fstore          58
        //  2083: dconst_0       
        //  2084: dstore          59
        //  2086: dconst_0       
        //  2087: dstore          61
        //  2089: iload           21
        //  2091: lload_3        
        //  2092: lconst_0       
        //  2093: lcmp           
        //  2094: iflt            2106
        //  2097: ifne            2308
        //  2100: fload           58
        //  2102: ldc_w           1.0E-4
        //  2105: fcmpl          
        //  2106: ifle            2294
        //  2109: goto            2116
        //  2112: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2115: athrow         
        //  2116: fload           58
        //  2118: iconst_1       
        //  2119: anewarray       Ljava/lang/Object;
        //  2122: dup_x1         
        //  2123: swap           
        //  2124: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  2127: iconst_0       
        //  2128: swap           
        //  2129: aastore        
        //  2130: invokestatic    me/frep/vulcan/spigot/Vulcan_ej.Vulcan_l:([Ljava/lang/Object;)F
        //  2133: fstore          58
        //  2135: fload           58
        //  2137: lload_3        
        //  2138: lconst_0       
        //  2139: lcmp           
        //  2140: iflt            2175
        //  2143: fconst_1       
        //  2144: iload           21
        //  2146: ifne            2174
        //  2149: fcmpg          
        //  2150: ifge            2163
        //  2153: goto            2160
        //  2156: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2159: athrow         
        //  2160: fconst_1       
        //  2161: fstore          58
        //  2163: fload           57
        //  2165: fload           58
        //  2167: fdiv           
        //  2168: fstore          58
        //  2170: fload           47
        //  2172: fload           58
        //  2174: fmul           
        //  2175: fstore          63
        //  2177: fload           46
        //  2179: fload           58
        //  2181: fmul           
        //  2182: fstore          64
        //  2184: aload_0        
        //  2185: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2188: iconst_0       
        //  2189: anewarray       Ljava/lang/Object;
        //  2192: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //  2195: iconst_0       
        //  2196: anewarray       Ljava/lang/Object;
        //  2199: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_E:([Ljava/lang/Object;)F
        //  2202: fstore          65
        //  2204: fload           65
        //  2206: ldc_w           3.1415927
        //  2209: fmul           
        //  2210: ldc_w           180.0
        //  2213: fdiv           
        //  2214: iconst_1       
        //  2215: anewarray       Ljava/lang/Object;
        //  2218: dup_x1         
        //  2219: swap           
        //  2220: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  2223: iconst_0       
        //  2224: swap           
        //  2225: aastore        
        //  2226: invokestatic    me/frep/vulcan/spigot/Vulcan_ej.Vulcan_F:([Ljava/lang/Object;)F
        //  2229: fstore          66
        //  2231: fload           65
        //  2233: ldc_w           3.1415927
        //  2236: fmul           
        //  2237: ldc_w           180.0
        //  2240: fdiv           
        //  2241: iconst_1       
        //  2242: anewarray       Ljava/lang/Object;
        //  2245: dup_x1         
        //  2246: swap           
        //  2247: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //  2250: iconst_0       
        //  2251: swap           
        //  2252: aastore        
        //  2253: invokestatic    me/frep/vulcan/spigot/Vulcan_ej.Vulcan_s:([Ljava/lang/Object;)F
        //  2256: fstore          67
        //  2258: fload           63
        //  2260: fload           67
        //  2262: fmul           
        //  2263: fload           64
        //  2265: fload           66
        //  2267: fmul           
        //  2268: fsub           
        //  2269: f2d            
        //  2270: dstore          68
        //  2272: fload           64
        //  2274: fload           67
        //  2276: fmul           
        //  2277: fload           63
        //  2279: fload           66
        //  2281: fmul           
        //  2282: fadd           
        //  2283: f2d            
        //  2284: dstore          70
        //  2286: dload           68
        //  2288: dstore          59
        //  2290: dload           70
        //  2292: dstore          61
        //  2294: dload           48
        //  2296: dload           59
        //  2298: dadd           
        //  2299: dstore          48
        //  2301: dload           52
        //  2303: dload           61
        //  2305: dadd           
        //  2306: dstore          52
        //  2308: aload_0        
        //  2309: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2312: iconst_0       
        //  2313: anewarray       Ljava/lang/Object;
        //  2316: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2319: iconst_0       
        //  2320: anewarray       Ljava/lang/Object;
        //  2323: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_t:([Ljava/lang/Object;)Lorg/bukkit/Location;
        //  2326: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  2329: dload           48
        //  2331: dconst_0       
        //  2332: dload           52
        //  2334: invokevirtual   org/bukkit/Location.add:(DDD)Lorg/bukkit/Location;
        //  2337: astore          35
        //  2339: aload           35
        //  2341: dconst_0       
        //  2342: invokevirtual   org/bukkit/Location.setY:(D)V
        //  2345: aload_0        
        //  2346: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2349: iconst_0       
        //  2350: anewarray       Ljava/lang/Object;
        //  2353: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //  2356: iconst_0       
        //  2357: anewarray       Ljava/lang/Object;
        //  2360: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_H:([Ljava/lang/Object;)Lorg/bukkit/Location;
        //  2363: invokevirtual   org/bukkit/Location.clone:()Lorg/bukkit/Location;
        //  2366: astore          63
        //  2368: aload           63
        //  2370: dconst_0       
        //  2371: invokevirtual   org/bukkit/Location.setY:(D)V
        //  2374: aload           63
        //  2376: aload           35
        //  2378: invokevirtual   org/bukkit/Location.distanceSquared:(Lorg/bukkit/Location;)D
        //  2381: dstore          64
        //  2383: iload           21
        //  2385: lload_3        
        //  2386: lconst_0       
        //  2387: lcmp           
        //  2388: ifle            2418
        //  2391: ifne            2416
        //  2394: dload           64
        //  2396: dload           33
        //  2398: dcmpg          
        //  2399: ifge            2413
        //  2402: goto            2409
        //  2405: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2408: athrow         
        //  2409: dload           64
        //  2411: dstore          33
        //  2413: iinc            40, 1
        //  2416: iload           21
        //  2418: ifeq            1070
        //  2421: iinc            39, 1
        //  2424: iload           21
        //  2426: lload_3        
        //  2427: lconst_0       
        //  2428: lcmp           
        //  2429: iflt            1078
        //  2432: ifeq            1056
        //  2435: iinc            38, 1
        //  2438: iload           21
        //  2440: lload_3        
        //  2441: lconst_0       
        //  2442: lcmp           
        //  2443: ifle            1063
        //  2446: ifeq            1042
        //  2449: iinc            37, 1
        //  2452: iload           21
        //  2454: lload_3        
        //  2455: lconst_0       
        //  2456: lcmp           
        //  2457: ifle            1049
        //  2460: ifeq            1028
        //  2463: iinc            36, 1
        //  2466: iload           21
        //  2468: lload_3        
        //  2469: lconst_0       
        //  2470: lcmp           
        //  2471: ifle            1035
        //  2474: ifeq            1013
        //  2477: dload           33
        //  2479: iload           21
        //  2481: lload_3        
        //  2482: lconst_0       
        //  2483: lcmp           
        //  2484: ifle            2520
        //  2487: lload_3        
        //  2488: lconst_0       
        //  2489: lcmp           
        //  2490: ifle            2520
        //  2493: ifne            2516
        //  2496: ldc2_w          10.0
        //  2499: dcmpl          
        //  2500: goto            2507
        //  2503: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2506: athrow         
        //  2507: ifle            2513
        //  2510: goto            2799
        //  2513: ldc2_w          5.0E-6
        //  2516: aload_0        
        //  2517: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_Q:Z
        //  2520: lload_3        
        //  2521: lconst_0       
        //  2522: lcmp           
        //  2523: iflt            2552
        //  2526: iload           21
        //  2528: ifne            2552
        //  2531: ifeq            2563
        //  2534: goto            2541
        //  2537: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2540: athrow         
        //  2541: aload_0        
        //  2542: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_H:Z
        //  2545: goto            2552
        //  2548: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2551: athrow         
        //  2552: ifeq            2563
        //  2555: dconst_0       
        //  2556: goto            2566
        //  2559: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2562: athrow         
        //  2563: ldc2_w          0.001
        //  2566: dadd           
        //  2567: dstore          36
        //  2569: aload_0        
        //  2570: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2573: iconst_0       
        //  2574: anewarray       Ljava/lang/Object;
        //  2577: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_S:([Ljava/lang/Object;)Z
        //  2580: iload           21
        //  2582: lload_3        
        //  2583: lconst_0       
        //  2584: lcmp           
        //  2585: ifle            2622
        //  2588: ifne            2614
        //  2591: ifeq            2609
        //  2594: goto            2601
        //  2597: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2600: athrow         
        //  2601: dload           36
        //  2603: ldc2_w          0.001
        //  2606: dadd           
        //  2607: dstore          36
        //  2609: dload           33
        //  2611: dload           36
        //  2613: dcmpl          
        //  2614: lload_3        
        //  2615: lconst_0       
        //  2616: lcmp           
        //  2617: iflt            2684
        //  2620: iload           21
        //  2622: ifne            2684
        //  2625: ifle            2784
        //  2628: goto            2635
        //  2631: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2634: athrow         
        //  2635: aload_0        
        //  2636: iload           21
        //  2638: lload_3        
        //  2639: lconst_0       
        //  2640: lcmp           
        //  2641: iflt            2822
        //  2644: ifne            2821
        //  2647: goto            2654
        //  2650: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2653: athrow         
        //  2654: lload           19
        //  2656: iconst_1       
        //  2657: anewarray       Ljava/lang/Object;
        //  2660: dup_x2         
        //  2661: dup_x2         
        //  2662: pop            
        //  2663: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2666: iconst_0       
        //  2667: swap           
        //  2668: aastore        
        //  2669: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_p:([Ljava/lang/Object;)D
        //  2672: aload_0        
        //  2673: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_A:D
        //  2676: dcmpl          
        //  2677: goto            2684
        //  2680: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2683: athrow         
        //  2684: lload_3        
        //  2685: lconst_0       
        //  2686: lcmp           
        //  2687: ifle            2774
        //  2690: ifle            2799
        //  2693: aload_0        
        //  2694: new             Ljava/lang/StringBuilder;
        //  2697: dup            
        //  2698: invokespecial   java/lang/StringBuilder.<init>:()V
        //  2701: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.d:[Ljava/lang/String;
        //  2704: iconst_2       
        //  2705: aaload         
        //  2706: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2709: dload           33
        //  2711: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2714: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.d:[Ljava/lang/String;
        //  2717: iconst_1       
        //  2718: aaload         
        //  2719: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2722: dload           36
        //  2724: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  2727: getstatic       me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.d:[Ljava/lang/String;
        //  2730: iconst_0       
        //  2731: aaload         
        //  2732: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  2735: iload           25
        //  2737: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  2740: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  2743: lload           9
        //  2745: iconst_2       
        //  2746: anewarray       Ljava/lang/Object;
        //  2749: dup_x2         
        //  2750: dup_x2         
        //  2751: pop            
        //  2752: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2755: iconst_1       
        //  2756: swap           
        //  2757: aastore        
        //  2758: dup_x1         
        //  2759: swap           
        //  2760: iconst_0       
        //  2761: swap           
        //  2762: aastore        
        //  2763: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_s:([Ljava/lang/Object;)V
        //  2766: lload_3        
        //  2767: lconst_0       
        //  2768: lcmp           
        //  2769: iflt            2820
        //  2772: iload           21
        //  2774: ifeq            2799
        //  2777: goto            2784
        //  2780: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2783: athrow         
        //  2784: aload_0        
        //  2785: iconst_0       
        //  2786: anewarray       Ljava/lang/Object;
        //  2789: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_f:([Ljava/lang/Object;)V
        //  2792: goto            2799
        //  2795: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2798: athrow         
        //  2799: aload_0        
        //  2800: aload_0        
        //  2801: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_Q:Z
        //  2804: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_H:Z
        //  2807: aload_0        
        //  2808: aload           23
        //  2810: iconst_0       
        //  2811: anewarray       Ljava/lang/Object;
        //  2814: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/flying/WrappedPacketInFlying.Vulcan_m:([Ljava/lang/Object;)Z
        //  2817: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_Q:Z
        //  2820: aload_0        
        //  2821: iconst_0       
        //  2822: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_p:I
        //  2825: iload           21
        //  2827: lload_3        
        //  2828: lconst_0       
        //  2829: lcmp           
        //  2830: ifle            2855
        //  2833: ifeq            2927
        //  2836: aload_2        
        //  2837: lload           13
        //  2839: iconst_1       
        //  2840: anewarray       Ljava/lang/Object;
        //  2843: dup_x2         
        //  2844: dup_x2         
        //  2845: pop            
        //  2846: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2849: iconst_0       
        //  2850: swap           
        //  2851: aastore        
        //  2852: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //  2855: goto            2862
        //  2858: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2861: athrow         
        //  2862: ifeq            2927
        //  2865: aload_0        
        //  2866: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  2869: iconst_0       
        //  2870: anewarray       Ljava/lang/Object;
        //  2873: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //  2876: astore          22
        //  2878: lload_3        
        //  2879: lconst_0       
        //  2880: lcmp           
        //  2881: iflt            2920
        //  2884: aload           22
        //  2886: lload           5
        //  2888: iconst_1       
        //  2889: anewarray       Ljava/lang/Object;
        //  2892: dup_x2         
        //  2893: dup_x2         
        //  2894: pop            
        //  2895: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  2898: iconst_0       
        //  2899: swap           
        //  2900: aastore        
        //  2901: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //  2904: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //  2907: if_acmpne       2927
        //  2910: aload_0        
        //  2911: dup            
        //  2912: getfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_p:I
        //  2915: iconst_1       
        //  2916: iadd           
        //  2917: putfield        me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.Vulcan_p:I
        //  2920: goto            2927
        //  2923: invokestatic    me/frep/vulcan/spigot/check/impl/combat/velocity/VelocityD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  2926: athrow         
        //  2927: return         
        //    StackMapTable: 00 EB FF 00 70 00 0D 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 00 01 07 00 26 03 4F 07 00 26 43 01 4B 07 00 26 03 59 07 00 26 43 01 47 07 00 26 03 43 07 00 26 43 01 02 40 01 FF 00 0E 00 0E 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 00 01 07 00 26 03 51 07 00 26 43 07 00 38 50 07 00 26 43 01 02 00 43 07 00 38 FF 00 00 00 0E 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 00 02 07 00 38 01 FF 00 2D 00 11 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 00 02 01 01 45 07 00 26 03 43 07 00 26 43 01 02 40 01 FF 01 55 00 13 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 00 01 07 00 26 03 4F 07 00 26 43 01 45 07 00 26 03 51 07 00 26 43 07 00 38 50 07 00 26 43 01 FF 00 00 00 13 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 00 02 01 01 45 07 00 26 03 43 07 00 38 FF 00 00 00 13 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 00 02 07 00 38 01 FF 00 21 00 14 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 00 01 07 00 26 03 00 41 07 01 2C FF 00 00 00 14 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 00 02 07 01 2C 01 5D 07 00 26 03 52 07 00 26 43 01 FF 00 01 00 14 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 00 02 01 01 48 07 00 26 03 52 07 00 26 43 01 05 FF 00 3E 00 18 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 00 01 07 00 26 03 04 41 01 07 FE 00 07 03 00 01 41 01 FC 00 0C 01 41 01 44 01 FC 00 06 01 41 01 44 01 FC 00 06 01 41 01 44 01 FF 00 01 00 1E 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 00 02 01 01 FC 00 04 01 47 01 55 07 00 26 03 40 01 02 40 01 FF 00 0E 00 20 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 00 01 07 00 26 03 40 01 02 40 01 FF 00 0E 00 21 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 00 01 07 00 26 03 40 01 02 40 01 FF 00 0E 00 22 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 00 01 07 00 26 03 40 01 02 40 01 FF 00 55 00 26 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 00 01 07 00 26 03 13 51 01 FF 00 07 00 26 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 00 02 01 01 48 07 00 26 03 0F 51 01 4E 07 00 26 03 51 03 FF 00 12 00 27 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 00 01 07 00 26 03 51 03 FF 00 12 00 28 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 00 01 07 00 26 03 51 03 FD 00 32 03 03 FF 00 21 00 2B 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 00 01 07 00 26 03 12 44 07 00 26 43 01 48 07 00 26 03 42 03 FC 00 02 02 4A 01 4A 07 00 26 03 4B 07 00 26 43 01 45 07 00 26 03 4F 07 00 26 43 01 45 07 00 26 03 0F 41 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 4E 07 00 26 03 1F 49 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 4E 07 00 26 03 02 49 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 4E 07 00 26 03 02 49 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 4E 07 00 26 03 02 41 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 4E 07 00 26 03 41 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 4E 07 00 26 03 56 01 FF 00 01 00 2C 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 00 02 01 01 48 07 00 26 03 1C 41 01 FB 00 50 FF 00 23 00 2F 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 02 03 03 00 01 01 45 07 00 26 03 67 07 00 26 03 02 FF 00 0A 00 2F 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 02 03 03 00 02 02 02 40 02 FB 00 76 0D FF 00 60 00 31 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 07 01 B3 01 01 01 01 01 01 01 01 01 07 01 52 02 02 03 03 03 03 02 02 02 03 03 07 01 B3 03 00 01 07 00 26 03 03 02 41 01 FF 00 02 00 1F 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 01 01 01 01 00 00 FA 00 0D FA 00 0D FA 00 0D FA 00 0D 59 07 00 26 43 01 05 42 03 FF 00 03 00 1B 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 00 02 03 01 50 07 00 26 43 03 46 07 00 26 FF 00 03 00 1B 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 00 02 03 01 46 07 00 26 43 03 FF 00 02 00 1B 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 01 00 02 03 03 FF 00 1E 00 1B 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 03 00 01 07 00 26 03 07 44 01 FF 00 07 00 1B 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 07 01 2C 02 02 01 01 03 00 03 00 02 01 01 48 07 00 26 03 4E 07 00 26 43 07 00 02 59 07 00 26 43 01 F7 00 59 01 45 07 00 26 03 4A 07 00 26 FF 00 03 00 13 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 00 00 14 40 07 00 02 FF 00 00 00 13 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 01 07 00 A1 07 00 9C 01 01 01 00 02 07 00 02 01 02 41 01 FF 00 08 00 0D 07 00 02 07 00 7D 07 00 64 04 04 04 04 04 04 04 04 04 01 00 00 52 01 42 07 00 26 43 01 FC 00 39 07 01 F3 42 07 00 26 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  82     109    112    116    Ljava/lang/RuntimeException;
        //  106    129    132    136    Ljava/lang/RuntimeException;
        //  116    145    148    152    Ljava/lang/RuntimeException;
        //  136    175    178    182    Ljava/lang/RuntimeException;
        //  152    187    190    194    Ljava/lang/RuntimeException;
        //  182    195    198    202    Ljava/lang/RuntimeException;
        //  208    218    221    225    Ljava/lang/RuntimeException;
        //  215    240    243    247    Ljava/lang/RuntimeException;
        //  225    261    264    268    Ljava/lang/RuntimeException;
        //  309    326    329    333    Ljava/lang/RuntimeException;
        //  322    334    337    341    Ljava/lang/RuntimeException;
        //  666    684    687    691    Ljava/lang/RuntimeException;
        //  677    704    707    711    Ljava/lang/RuntimeException;
        //  691    714    717    721    Ljava/lang/RuntimeException;
        //  711    736    739    743    Ljava/lang/RuntimeException;
        //  721    757    760    764    Ljava/lang/RuntimeException;
        //  764    771    771    775    Ljava/lang/RuntimeException;
        //  795    811    814    818    Ljava/lang/RuntimeException;
        //  821    849    852    856    Ljava/lang/RuntimeException;
        //  846    872    875    879    Ljava/lang/RuntimeException;
        //  879    887    890    894    Ljava/lang/RuntimeException;
        //  884    910    913    917    Ljava/lang/RuntimeException;
        //  973    983    986    990    Ljava/lang/RuntimeException;
        //  1083   1097   1100   1104   Ljava/lang/RuntimeException;
        //  1111   1121   1124   1128   Ljava/lang/RuntimeException;
        //  1135   1145   1148   1152   Ljava/lang/RuntimeException;
        //  1159   1169   1172   1176   Ljava/lang/RuntimeException;
        //  1248   1264   1267   1271   Ljava/lang/RuntimeException;
        //  1309   1323   1326   1330   Ljava/lang/RuntimeException;
        //  1364   1379   1379   1383   Ljava/lang/RuntimeException;
        //  1403   1420   1420   1424   Ljava/lang/RuntimeException;
        //  1444   1461   1461   1465   Ljava/lang/RuntimeException;
        //  1549   1565   1568   1572   Ljava/lang/RuntimeException;
        //  1580   1593   1596   1600   Ljava/lang/RuntimeException;
        //  1600   1609   1609   1613   Ljava/lang/RuntimeException;
        //  1619   1638   1641   1645   Ljava/lang/RuntimeException;
        //  1635   1654   1657   1661   Ljava/lang/RuntimeException;
        //  1645   1664   1667   1671   Ljava/lang/RuntimeException;
        //  1661   1684   1687   1691   Ljava/lang/RuntimeException;
        //  1671   1694   1697   1701   Ljava/lang/RuntimeException;
        //  1719   1733   1736   1740   Ljava/lang/RuntimeException;
        //  1782   1796   1799   1803   Ljava/lang/RuntimeException;
        //  1816   1830   1833   1837   Ljava/lang/RuntimeException;
        //  1850   1864   1867   1871   Ljava/lang/RuntimeException;
        //  1876   1890   1893   1897   Ljava/lang/RuntimeException;
        //  1899   1913   1916   1920   Ljava/lang/RuntimeException;
        //  1943   1951   1954   1958   Ljava/lang/RuntimeException;
        //  2089   2109   2112   2116   Ljava/lang/RuntimeException;
        //  2135   2153   2156   2160   Ljava/lang/RuntimeException;
        //  2383   2402   2405   2409   Ljava/lang/RuntimeException;
        //  2477   2500   2503   2507   Ljava/lang/RuntimeException;
        //  2516   2534   2537   2541   Ljava/lang/RuntimeException;
        //  2531   2545   2548   2552   Ljava/lang/RuntimeException;
        //  2552   2559   2559   2563   Ljava/lang/RuntimeException;
        //  2569   2594   2597   2601   Ljava/lang/RuntimeException;
        //  2614   2628   2631   2635   Ljava/lang/RuntimeException;
        //  2625   2647   2650   2654   Ljava/lang/RuntimeException;
        //  2635   2677   2680   2684   Ljava/lang/RuntimeException;
        //  2684   2777   2780   2784   Ljava/lang/RuntimeException;
        //  2693   2792   2795   2799   Ljava/lang/RuntimeException;
        //  2825   2855   2858   2862   Ljava/lang/RuntimeException;
        //  2878   2920   2923   2927   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0116:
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
    
    private Vulcan_se Vulcan_E(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = VelocityD.b ^ longValue;
        final int vulcan_k = Vulcan_k();
        float n2 = 0.0f;
        float n3 = 0.0f;
        final int n4 = vulcan_k;
        Label_0239: {
            Label_0236: {
                int n11 = 0;
                Label_0233: {
                    Label_0219: {
                        int n10 = 0;
                        Label_0210: {
                            Label_0205: {
                                int n9 = 0;
                                Label_0196: {
                                    Label_0186: {
                                        int n8 = 0;
                                        Label_0177: {
                                            Label_0170: {
                                                int n7 = 0;
                                                Label_0161: {
                                                    Label_0149: {
                                                        int n6 = 0;
                                                        Label_0140: {
                                                            Label_0133: {
                                                                final int n5;
                                                                Label_0124: {
                                                                    Label_0114: {
                                                                        Label_0103: {
                                                                            try {
                                                                                if (n4 == 0) {
                                                                                    break Label_0103;
                                                                                }
                                                                                switch (intValue) {
                                                                                    case 0: {
                                                                                        break;
                                                                                    }
                                                                                    case 1: {
                                                                                        break Label_0114;
                                                                                    }
                                                                                    case 2: {
                                                                                        break Label_0133;
                                                                                    }
                                                                                    case 3: {
                                                                                        break Label_0149;
                                                                                    }
                                                                                    case 4: {
                                                                                        break Label_0170;
                                                                                    }
                                                                                    case 5: {
                                                                                        break Label_0186;
                                                                                    }
                                                                                    case 6: {
                                                                                        break Label_0205;
                                                                                    }
                                                                                    case 7: {
                                                                                        break Label_0219;
                                                                                    }
                                                                                    case 8: {
                                                                                        break Label_0236;
                                                                                    }
                                                                                    default: {
                                                                                        return new Vulcan_se(n2, n3);
                                                                                    }
                                                                                }
                                                                            }
                                                                            catch (final RuntimeException ex) {
                                                                                throw a(ex);
                                                                            }
                                                                            n2 = 1.0f;
                                                                        }
                                                                        n5 = (n6 = (n7 = (n8 = (n9 = (n10 = (n11 = n4))))));
                                                                        if (n < 0L) {
                                                                            break Label_0124;
                                                                        }
                                                                        if (n5 != 0) {
                                                                            return new Vulcan_se(n2, n3);
                                                                        }
                                                                    }
                                                                    n2 = 1.0f;
                                                                    n3 = -1.0f;
                                                                    final int n12;
                                                                    n6 = (n12 = (n7 = (n8 = (n9 = (n10 = (n11 = n4))))));
                                                                }
                                                                if (n < 0L) {
                                                                    break Label_0140;
                                                                }
                                                                if (n5 != 0) {
                                                                    return new Vulcan_se(n2, n3);
                                                                }
                                                            }
                                                            n3 = -1.0f;
                                                            n7 = (n6 = (n8 = (n9 = (n10 = (n11 = n4)))));
                                                        }
                                                        if (n <= 0L) {
                                                            break Label_0161;
                                                        }
                                                        if (n6 != 0) {
                                                            return new Vulcan_se(n2, n3);
                                                        }
                                                    }
                                                    n2 = -1.0f;
                                                    n3 = -1.0f;
                                                    n8 = (n7 = (n9 = (n10 = (n11 = n4))));
                                                }
                                                if (n < 0L) {
                                                    break Label_0177;
                                                }
                                                if (n7 != 0) {
                                                    return new Vulcan_se(n2, n3);
                                                }
                                            }
                                            n2 = -1.0f;
                                            n9 = (n8 = (n10 = (n11 = n4)));
                                        }
                                        if (n < 0L) {
                                            break Label_0196;
                                        }
                                        if (n8 != 0) {
                                            return new Vulcan_se(n2, n3);
                                        }
                                    }
                                    n2 = -1.0f;
                                    n3 = 1.0f;
                                    n10 = (n9 = (n11 = n4));
                                }
                                if (n < 0L) {
                                    break Label_0210;
                                }
                                if (n9 != 0) {
                                    return new Vulcan_se(n2, n3);
                                }
                            }
                            n3 = 1.0f;
                            n11 = (n10 = n4);
                        }
                        if (n < 0L) {
                            break Label_0233;
                        }
                        if (n10 != 0) {
                            return new Vulcan_se(n2, n3);
                        }
                    }
                    n2 = 1.0f;
                    n3 = 1.0f;
                    if (n <= 0L) {
                        break Label_0239;
                    }
                    n11 = n4;
                }
                if (n11 != 0) {
                    return new Vulcan_se(n2, n3);
                }
            }
            n2 = 0.0f;
        }
        n3 = 0.0f;
        return new Vulcan_se(n2, n3);
    }
    
    public float Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_eR vulcan_eR = (Vulcan_eR)array[1];
        final long n = VelocityD.b ^ longValue;
        final int vulcan_x = Vulcan_x();
        final double vulcan_B = vulcan_eR.Vulcan_F(new Object[0]).Vulcan_B(new Object[0]);
        final double n2 = vulcan_B + vulcan_eR.Vulcan_F(new Object[0]).Vulcan_C(new Object[0]) * 0.2 * vulcan_B;
        int n3 = vulcan_x;
        float n4;
        try {
            n4 = (float)n2;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_P(++n3);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return n4;
    }
    
    public static void Vulcan_P(final int vulcan_c) {
        VelocityD.Vulcan_c = vulcan_c;
    }
    
    public static int Vulcan_k() {
        return VelocityD.Vulcan_c;
    }
    
    public static int Vulcan_x() {
        final int vulcan_k = Vulcan_k();
        try {
            if (vulcan_k == 0) {
                return 121;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(7871369537336234491L, -7380415341599913311L, MethodHandles.lookup().lookupClass()).a(225440349284043L);
        final int n = 69;
        final long n2 = VelocityD.b ^ 0x3CC1BD01FC13L;
        Vulcan_P(n);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n2 >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n2 << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[3];
        int n3 = 0;
        final String s;
        final int length = (s = "\u0005¡\u0005\u009f£R»\u00c3\u0010\u001c\u00f7\u00d4\f_\u0018\u00c6³`\u0016\u00d8w\u0082³!\u00e7\bq\u001b[?=\u00dd\u0015\u00e8").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n3++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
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
