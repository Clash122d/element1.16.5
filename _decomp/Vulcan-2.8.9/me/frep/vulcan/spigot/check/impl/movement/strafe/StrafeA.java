// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.strafe;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Strafe", type = 'A', complexType = "Air", description = "Moving incorrectly in the air.")
public class StrafeA extends AbstractCheck
{
    private boolean Vulcan_y;
    private static String Vulcan_C;
    private static final String[] b;
    
    public StrafeA(final Vulcan_eR vulcan_eR) {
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
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Lme/frep/vulcan/spigot/Vulcan_QF;
        //    17: astore_2       
        //    18: pop            
        //    19: lload_3        
        //    20: dup2           
        //    21: ldc2_w          99927444616179
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          73208193498323
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          101805075176407
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          127598532482992
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_U:()Ljava/lang/String;
        //    52: astore          13
        //    54: aload_2        
        //    55: lload           7
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    73: aload           13
        //    75: ifnonnull       103
        //    78: ifeq            1260
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_i:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            141
        //   111: ifnonnull       139
        //   114: ifne            1260
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: aload_0        
        //   125: iconst_0       
        //   126: anewarray       Ljava/lang/Object;
        //   129: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_n:([Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload           13
        //   141: ifnonnull       179
        //   144: ifne            1260
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: aload_0        
        //   155: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_G:([Ljava/lang/Object;)Z
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: istore          14
        //   181: aload_0        
        //   182: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   185: iconst_0       
        //   186: anewarray       Ljava/lang/Object;
        //   189: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   192: iconst_0       
        //   193: anewarray       Ljava/lang/Object;
        //   196: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)I
        //   199: istore          15
        //   201: aload_0        
        //   202: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   205: iconst_0       
        //   206: anewarray       Ljava/lang/Object;
        //   209: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   212: iconst_0       
        //   213: anewarray       Ljava/lang/Object;
        //   216: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   219: istore          16
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   232: iconst_0       
        //   233: anewarray       Ljava/lang/Object;
        //   236: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_J:([Ljava/lang/Object;)D
        //   239: dstore          17
        //   241: aload_0        
        //   242: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   252: iconst_0       
        //   253: anewarray       Ljava/lang/Object;
        //   256: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_m:([Ljava/lang/Object;)D
        //   259: dstore          19
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   272: iconst_0       
        //   273: anewarray       Ljava/lang/Object;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Q:([Ljava/lang/Object;)D
        //   279: dstore          21
        //   281: aload_0        
        //   282: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   285: iconst_0       
        //   286: anewarray       Ljava/lang/Object;
        //   289: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   292: iconst_0       
        //   293: anewarray       Ljava/lang/Object;
        //   296: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_A:([Ljava/lang/Object;)D
        //   299: dstore          23
        //   301: aload_0        
        //   302: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   305: iconst_0       
        //   306: anewarray       Ljava/lang/Object;
        //   309: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   312: iconst_0       
        //   313: anewarray       Ljava/lang/Object;
        //   316: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   319: dstore          25
        //   321: dload           17
        //   323: ldc2_w          0.9100000262260437
        //   326: dmul           
        //   327: dstore          27
        //   329: dload           19
        //   331: ldc2_w          0.9100000262260437
        //   334: dmul           
        //   335: dstore          29
        //   337: dload           21
        //   339: dload           27
        //   341: dsub           
        //   342: dstore          31
        //   344: dload           23
        //   346: dload           29
        //   348: dsub           
        //   349: dstore          33
        //   351: dload           31
        //   353: dload           33
        //   355: iconst_2       
        //   356: anewarray       Ljava/lang/Object;
        //   359: dup_x2         
        //   360: dup_x2         
        //   361: pop            
        //   362: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   365: iconst_1       
        //   366: swap           
        //   367: aastore        
        //   368: dup_x2         
        //   369: dup_x2         
        //   370: pop            
        //   371: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   374: iconst_0       
        //   375: swap           
        //   376: aastore        
        //   377: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_C:([Ljava/lang/Object;)D
        //   380: dstore          35
        //   382: dload           35
        //   384: aload_0        
        //   385: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_y:Z
        //   388: ifeq            401
        //   391: ldc2_w          1.3
        //   394: goto            402
        //   397: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   400: athrow         
        //   401: dconst_1       
        //   402: ddiv           
        //   403: dstore          35
        //   405: dload           35
        //   407: iload           14
        //   409: lload_3        
        //   410: lconst_0       
        //   411: lcmp           
        //   412: ifle            432
        //   415: aload           13
        //   417: ifnonnull       432
        //   420: ifne            436
        //   423: goto            430
        //   426: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   429: athrow         
        //   430: iload           15
        //   432: iconst_2       
        //   433: if_icmpge       446
        //   436: ldc2_w          0.026
        //   439: goto            449
        //   442: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: ldc2_w          0.02
        //   449: dsub           
        //   450: dstore          35
        //   452: aload_0        
        //   453: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   456: iconst_0       
        //   457: anewarray       Ljava/lang/Object;
        //   460: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   463: iconst_0       
        //   464: anewarray       Ljava/lang/Object;
        //   467: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   470: aload           13
        //   472: ifnonnull       494
        //   475: iconst_3       
        //   476: if_icmpge       497
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: iconst_1       
        //   487: goto            494
        //   490: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   493: athrow         
        //   494: goto            498
        //   497: iconst_0       
        //   498: istore          37
        //   500: aload_0        
        //   501: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   504: iconst_0       
        //   505: anewarray       Ljava/lang/Object;
        //   508: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   511: iconst_0       
        //   512: anewarray       Ljava/lang/Object;
        //   515: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_d:([Ljava/lang/Object;)I
        //   518: aload           13
        //   520: ifnonnull       543
        //   523: bipush          30
        //   525: if_icmpge       546
        //   528: goto            535
        //   531: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   534: athrow         
        //   535: iconst_1       
        //   536: goto            543
        //   539: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   542: athrow         
        //   543: goto            547
        //   546: iconst_0       
        //   547: istore          38
        //   549: aload_0        
        //   550: bipush          27
        //   552: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   555: dup            
        //   556: iconst_0       
        //   557: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   560: aastore        
        //   561: dup            
        //   562: iconst_1       
        //   563: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   566: aastore        
        //   567: dup            
        //   568: iconst_2       
        //   569: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   572: aastore        
        //   573: dup            
        //   574: iconst_3       
        //   575: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   578: aastore        
        //   579: dup            
        //   580: iconst_4       
        //   581: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   584: aastore        
        //   585: dup            
        //   586: iconst_5       
        //   587: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   590: aastore        
        //   591: dup            
        //   592: bipush          6
        //   594: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   597: aastore        
        //   598: dup            
        //   599: bipush          7
        //   601: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   604: aastore        
        //   605: dup            
        //   606: bipush          8
        //   608: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   611: aastore        
        //   612: dup            
        //   613: bipush          9
        //   615: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   618: aastore        
        //   619: dup            
        //   620: bipush          10
        //   622: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   625: aastore        
        //   626: dup            
        //   627: bipush          11
        //   629: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   632: aastore        
        //   633: dup            
        //   634: bipush          12
        //   636: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SAND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   639: aastore        
        //   640: dup            
        //   641: bipush          13
        //   643: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   646: aastore        
        //   647: dup            
        //   648: bipush          14
        //   650: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_COLLISION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   653: aastore        
        //   654: dup            
        //   655: bipush          15
        //   657: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   660: aastore        
        //   661: dup            
        //   662: bipush          16
        //   664: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   667: aastore        
        //   668: dup            
        //   669: bipush          17
        //   671: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   674: aastore        
        //   675: dup            
        //   676: bipush          18
        //   678: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   681: aastore        
        //   682: dup            
        //   683: bipush          19
        //   685: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   688: aastore        
        //   689: dup            
        //   690: bipush          20
        //   692: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   695: aastore        
        //   696: dup            
        //   697: bipush          21
        //   699: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   702: aastore        
        //   703: dup            
        //   704: bipush          22
        //   706: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   709: aastore        
        //   710: dup            
        //   711: bipush          23
        //   713: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREBALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   716: aastore        
        //   717: dup            
        //   718: bipush          24
        //   720: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   723: aastore        
        //   724: dup            
        //   725: bipush          25
        //   727: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   730: aastore        
        //   731: dup            
        //   732: bipush          26
        //   734: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   737: aastore        
        //   738: lload           9
        //   740: iconst_2       
        //   741: anewarray       Ljava/lang/Object;
        //   744: dup_x2         
        //   745: dup_x2         
        //   746: pop            
        //   747: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   750: iconst_1       
        //   751: swap           
        //   752: aastore        
        //   753: dup_x1         
        //   754: swap           
        //   755: iconst_0       
        //   756: swap           
        //   757: aastore        
        //   758: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_H:([Ljava/lang/Object;)Z
        //   761: istore          39
        //   763: aload_0        
        //   764: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   767: iconst_0       
        //   768: anewarray       Ljava/lang/Object;
        //   771: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   774: iconst_0       
        //   775: anewarray       Ljava/lang/Object;
        //   778: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_v:([Ljava/lang/Object;)I
        //   781: bipush          100
        //   783: aload           13
        //   785: ifnonnull       831
        //   788: if_icmpge       799
        //   791: goto            798
        //   794: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   797: athrow         
        //   798: return         
        //   799: aload_0        
        //   800: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   803: iconst_0       
        //   804: anewarray       Ljava/lang/Object;
        //   807: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   810: iconst_0       
        //   811: anewarray       Ljava/lang/Object;
        //   814: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   817: aload           13
        //   819: ifnonnull       835
        //   822: bipush          10
        //   824: goto            831
        //   827: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   830: athrow         
        //   831: if_icmpge       838
        //   834: iconst_1       
        //   835: goto            839
        //   838: iconst_0       
        //   839: istore          40
        //   841: aload_0        
        //   842: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   845: iconst_0       
        //   846: anewarray       Ljava/lang/Object;
        //   849: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   852: iconst_0       
        //   853: anewarray       Ljava/lang/Object;
        //   856: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_z:([Ljava/lang/Object;)I
        //   859: aload           13
        //   861: ifnonnull       884
        //   864: bipush          30
        //   866: if_icmpge       887
        //   869: goto            876
        //   872: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   875: athrow         
        //   876: iconst_1       
        //   877: goto            884
        //   880: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   883: athrow         
        //   884: goto            888
        //   887: iconst_0       
        //   888: istore          41
        //   890: dload           35
        //   892: ldc2_w          0.0075
        //   895: dcmpl          
        //   896: aload           13
        //   898: lload_3        
        //   899: lconst_0       
        //   900: lcmp           
        //   901: ifle            932
        //   904: ifnonnull       930
        //   907: ifle            980
        //   910: goto            917
        //   913: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   916: athrow         
        //   917: dload           25
        //   919: ldc2_w          0.25
        //   922: dcmpl          
        //   923: goto            930
        //   926: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   929: athrow         
        //   930: aload           13
        //   932: lload_3        
        //   933: lconst_0       
        //   934: lcmp           
        //   935: iflt            955
        //   938: ifnonnull       953
        //   941: ifle            980
        //   944: goto            951
        //   947: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   950: athrow         
        //   951: iload           16
        //   953: aload           13
        //   955: ifnonnull       977
        //   958: iconst_3       
        //   959: if_icmple       980
        //   962: goto            969
        //   965: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   968: athrow         
        //   969: iconst_1       
        //   970: goto            977
        //   973: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   976: athrow         
        //   977: goto            981
        //   980: iconst_0       
        //   981: istore          42
        //   983: iload           42
        //   985: aload           13
        //   987: lload_3        
        //   988: lconst_0       
        //   989: lcmp           
        //   990: iflt            1010
        //   993: ifnonnull       1008
        //   996: ifeq            1239
        //   999: goto            1006
        //  1002: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1005: athrow         
        //  1006: iload           39
        //  1008: aload           13
        //  1010: lload_3        
        //  1011: lconst_0       
        //  1012: lcmp           
        //  1013: ifle            1033
        //  1016: ifnonnull       1031
        //  1019: ifne            1239
        //  1022: goto            1029
        //  1025: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1028: athrow         
        //  1029: iload           38
        //  1031: aload           13
        //  1033: lload_3        
        //  1034: lconst_0       
        //  1035: lcmp           
        //  1036: iflt            1056
        //  1039: ifnonnull       1054
        //  1042: ifne            1239
        //  1045: goto            1052
        //  1048: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1051: athrow         
        //  1052: iload           37
        //  1054: aload           13
        //  1056: lload_3        
        //  1057: lconst_0       
        //  1058: lcmp           
        //  1059: ifle            1079
        //  1062: ifnonnull       1077
        //  1065: ifne            1239
        //  1068: goto            1075
        //  1071: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1074: athrow         
        //  1075: iload           40
        //  1077: aload           13
        //  1079: lload_3        
        //  1080: lconst_0       
        //  1081: lcmp           
        //  1082: iflt            1108
        //  1085: ifnonnull       1100
        //  1088: ifne            1239
        //  1091: goto            1098
        //  1094: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1097: athrow         
        //  1098: iload           41
        //  1100: lload_3        
        //  1101: lconst_0       
        //  1102: lcmp           
        //  1103: ifle            1164
        //  1106: aload           13
        //  1108: ifnonnull       1164
        //  1111: ifne            1239
        //  1114: goto            1121
        //  1117: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1120: athrow         
        //  1121: aload_0        
        //  1122: aload           13
        //  1124: ifnonnull       1255
        //  1127: goto            1134
        //  1130: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1133: athrow         
        //  1134: lload           11
        //  1136: iconst_1       
        //  1137: anewarray       Ljava/lang/Object;
        //  1140: dup_x2         
        //  1141: dup_x2         
        //  1142: pop            
        //  1143: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1146: iconst_0       
        //  1147: swap           
        //  1148: aastore        
        //  1149: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_p:([Ljava/lang/Object;)D
        //  1152: aload_0        
        //  1153: getfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_A:D
        //  1156: dcmpl          
        //  1157: goto            1164
        //  1160: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1163: athrow         
        //  1164: ifle            1254
        //  1167: aload_0        
        //  1168: new             Ljava/lang/StringBuilder;
        //  1171: dup            
        //  1172: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1175: getstatic       me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.b:[Ljava/lang/String;
        //  1178: iconst_1       
        //  1179: aaload         
        //  1180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1183: dload           35
        //  1185: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1188: getstatic       me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.b:[Ljava/lang/String;
        //  1191: iconst_0       
        //  1192: aaload         
        //  1193: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1196: dload           25
        //  1198: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1201: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1204: lload           5
        //  1206: iconst_2       
        //  1207: anewarray       Ljava/lang/Object;
        //  1210: dup_x2         
        //  1211: dup_x2         
        //  1212: pop            
        //  1213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1216: iconst_1       
        //  1217: swap           
        //  1218: aastore        
        //  1219: dup_x1         
        //  1220: swap           
        //  1221: iconst_0       
        //  1222: swap           
        //  1223: aastore        
        //  1224: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_s:([Ljava/lang/Object;)V
        //  1227: aload           13
        //  1229: ifnull          1254
        //  1232: goto            1239
        //  1235: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1238: athrow         
        //  1239: aload_0        
        //  1240: iconst_0       
        //  1241: anewarray       Ljava/lang/Object;
        //  1244: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_f:([Ljava/lang/Object;)V
        //  1247: goto            1254
        //  1250: invokestatic    me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1253: athrow         
        //  1254: aload_0        
        //  1255: iload           14
        //  1257: putfield        me/frep/vulcan/spigot/check/impl/movement/strafe/StrafeA.Vulcan_y:Z
        //  1260: return         
        //    StackMapTable: 00 60 FF 00 54 00 09 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 00 01 07 00 1C 03 4A 07 00 1C 43 01 50 07 00 1C 03 4A 07 00 1C 43 01 FF 00 01 00 09 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 00 02 01 07 00 3E 48 07 00 1C 03 54 07 00 1C 43 01 FF 00 D9 00 16 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 00 01 07 00 1C 43 03 FF 00 00 00 16 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 00 02 03 03 57 07 00 1C 43 03 FF 00 01 00 16 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 00 02 03 01 43 03 45 07 00 1C 43 03 FF 00 02 00 16 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 00 02 03 03 60 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 00 20 00 17 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 00 01 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 00 F6 00 19 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 00 01 07 00 1C 03 00 5B 07 00 1C FF 00 03 00 19 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 00 02 01 01 43 01 02 40 01 FF 00 20 00 1A 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 00 01 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 00 18 00 1B 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 00 01 07 00 1C 03 48 07 00 1C 43 01 FF 00 01 00 1B 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 1C 03 41 01 FF 00 01 00 1B 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 00 02 01 07 00 3E 49 07 00 1C 03 43 07 00 1C 43 01 02 40 01 FF 00 14 00 1C 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 01 00 01 07 00 1C 03 41 01 FF 00 01 00 1C 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 1C 03 41 01 FF 00 01 00 1C 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 1C 03 41 01 FF 00 01 00 1C 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 1C 03 41 01 FF 00 01 00 1C 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 01 00 02 01 07 00 3E 4E 07 00 1C 03 41 01 FF 00 07 00 1C 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 01 01 01 03 03 03 03 03 03 03 03 03 03 01 01 01 01 01 01 00 02 01 07 00 3E 48 07 00 1C 03 48 07 00 1C 43 07 00 02 59 07 00 1C 43 01 F7 00 46 07 00 1C 03 4A 07 00 1C 03 40 07 00 02 FF 00 04 00 09 07 00 02 07 00 3C 07 00 24 04 04 04 04 04 07 00 3E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    117    120    124    Ljava/lang/RuntimeException;
        //  114    132    135    139    Ljava/lang/RuntimeException;
        //  139    147    150    154    Ljava/lang/RuntimeException;
        //  144    172    175    179    Ljava/lang/RuntimeException;
        //  382    397    397    401    Ljava/lang/RuntimeException;
        //  405    423    426    430    Ljava/lang/RuntimeException;
        //  432    442    442    446    Ljava/lang/RuntimeException;
        //  452    479    482    486    Ljava/lang/RuntimeException;
        //  475    487    490    494    Ljava/lang/RuntimeException;
        //  500    528    531    535    Ljava/lang/RuntimeException;
        //  523    536    539    543    Ljava/lang/RuntimeException;
        //  763    791    794    798    Ljava/lang/RuntimeException;
        //  799    824    827    831    Ljava/lang/RuntimeException;
        //  841    869    872    876    Ljava/lang/RuntimeException;
        //  864    877    880    884    Ljava/lang/RuntimeException;
        //  890    910    913    917    Ljava/lang/RuntimeException;
        //  907    923    926    930    Ljava/lang/RuntimeException;
        //  930    944    947    951    Ljava/lang/RuntimeException;
        //  953    962    965    969    Ljava/lang/RuntimeException;
        //  958    970    973    977    Ljava/lang/RuntimeException;
        //  983    999    1002   1006   Ljava/lang/RuntimeException;
        //  1008   1022   1025   1029   Ljava/lang/RuntimeException;
        //  1031   1045   1048   1052   Ljava/lang/RuntimeException;
        //  1054   1068   1071   1075   Ljava/lang/RuntimeException;
        //  1077   1091   1094   1098   Ljava/lang/RuntimeException;
        //  1100   1114   1117   1121   Ljava/lang/RuntimeException;
        //  1111   1127   1130   1134   Ljava/lang/RuntimeException;
        //  1121   1157   1160   1164   Ljava/lang/RuntimeException;
        //  1164   1232   1235   1239   Ljava/lang/RuntimeException;
        //  1167   1247   1250   1254   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_1121:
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
    
    public static void Vulcan_f(final String vulcan_C) {
        StrafeA.Vulcan_C = vulcan_C;
    }
    
    public static String Vulcan_U() {
        return StrafeA.Vulcan_C;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        final String s = null;
        int n = 0;
        final String s2;
        final int length = (s2 = "O\u000b8S\u0000(\u001c5R\u000b\u000b\u0006;Y\u0011;!\u0001\f8\u0002").length();
        int char1 = 9;
        Vulcan_f(s);
        int index = -1;
        Label_0027: {
            break Label_0027;
            do {
                char1 = s2.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 10);
                ++index;
                final String s3 = s2;
                final int beginIndex = index;
                final char[] charArray = s3.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 101;
                                case 1 -> 101;
                                case 2 -> 87;
                                case 3 -> 53;
                                case 4 -> 126;
                                case 5 -> 67;
                                default -> 78;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                b2[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
