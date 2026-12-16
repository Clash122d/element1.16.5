// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.speed;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Speed", type = 'A', complexType = "Friction", description = "Invalid friction.")
public class SpeedA extends AbstractCheck
{
    private static final String[] b;
    
    public SpeedA(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          73208193498323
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
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedE.Vulcan_Y:()[Ljava/lang/String;
        //    53: astore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    75: aload           13
        //    77: ifnonnull       105
        //    80: ifeq            1257
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            149
        //   113: ifnonnull       141
        //   116: ifne            1257
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: aload_0        
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_n:([Ljava/lang/Object;)Z
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: lload_2        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: iflt            205
        //   147: aload           13
        //   149: ifnonnull       205
        //   152: ifne            1257
        //   155: goto            162
        //   158: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: aload_0        
        //   163: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   166: aload           13
        //   168: lload_2        
        //   169: lconst_0       
        //   170: lcmp           
        //   171: iflt            222
        //   174: ifnonnull       218
        //   177: goto            184
        //   180: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: iconst_0       
        //   185: anewarray       Ljava/lang/Object;
        //   188: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   191: iconst_0       
        //   192: anewarray       Ljava/lang/Object;
        //   195: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_r:([Ljava/lang/Object;)I
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iconst_3       
        //   206: if_icmpge       214
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   218: iconst_0       
        //   219: anewarray       Ljava/lang/Object;
        //   222: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   225: iconst_0       
        //   226: anewarray       Ljava/lang/Object;
        //   229: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   232: dstore          14
        //   234: aload_0        
        //   235: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   238: iconst_0       
        //   239: anewarray       Ljava/lang/Object;
        //   242: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   245: iconst_0       
        //   246: anewarray       Ljava/lang/Object;
        //   249: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   252: dstore          16
        //   254: iconst_1       
        //   255: istore          18
        //   257: dload           16
        //   259: ldc2_w          0.9100000262260437
        //   262: dmul           
        //   263: ldc2_w          0.026
        //   266: dadd           
        //   267: dstore          19
        //   269: dload           14
        //   271: dload           19
        //   273: dsub           
        //   274: dstore          21
        //   276: aload_0        
        //   277: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   280: iconst_0       
        //   281: anewarray       Ljava/lang/Object;
        //   284: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   287: iconst_0       
        //   288: anewarray       Ljava/lang/Object;
        //   291: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   294: istore          23
        //   296: aload_0        
        //   297: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   300: iconst_0       
        //   301: anewarray       Ljava/lang/Object;
        //   304: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   307: iconst_0       
        //   308: anewarray       Ljava/lang/Object;
        //   311: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_r:([Ljava/lang/Object;)I
        //   314: aload           13
        //   316: ifnonnull       339
        //   319: bipush          15
        //   321: if_icmpge       342
        //   324: goto            331
        //   327: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   330: athrow         
        //   331: iconst_1       
        //   332: goto            339
        //   335: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   338: athrow         
        //   339: goto            343
        //   342: iconst_0       
        //   343: istore          24
        //   345: aload_0        
        //   346: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   349: iconst_0       
        //   350: anewarray       Ljava/lang/Object;
        //   353: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   356: iconst_0       
        //   357: anewarray       Ljava/lang/Object;
        //   360: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_T:([Ljava/lang/Object;)I
        //   363: aload           13
        //   365: ifnonnull       387
        //   368: iconst_3       
        //   369: if_icmpge       390
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: iconst_1       
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: goto            391
        //   390: iconst_0       
        //   391: istore          25
        //   393: aload_0        
        //   394: bipush          22
        //   396: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   399: dup            
        //   400: iconst_0       
        //   401: getstatic       me/frep/vulcan/spigot/Vulcan_D.ILLEGAL_BLOCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   404: aastore        
        //   405: dup            
        //   406: iconst_1       
        //   407: getstatic       me/frep/vulcan/spigot/Vulcan_D.FULLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   410: aastore        
        //   411: dup            
        //   412: iconst_2       
        //   413: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   416: aastore        
        //   417: dup            
        //   418: iconst_3       
        //   419: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   422: aastore        
        //   423: dup            
        //   424: iconst_4       
        //   425: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   428: aastore        
        //   429: dup            
        //   430: iconst_5       
        //   431: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   434: aastore        
        //   435: dup            
        //   436: bipush          6
        //   438: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   441: aastore        
        //   442: dup            
        //   443: bipush          7
        //   445: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   448: aastore        
        //   449: dup            
        //   450: bipush          8
        //   452: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   455: aastore        
        //   456: dup            
        //   457: bipush          9
        //   459: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   462: aastore        
        //   463: dup            
        //   464: bipush          10
        //   466: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   469: aastore        
        //   470: dup            
        //   471: bipush          11
        //   473: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   476: aastore        
        //   477: dup            
        //   478: bipush          12
        //   480: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_COLLISION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   483: aastore        
        //   484: dup            
        //   485: bipush          13
        //   487: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   490: aastore        
        //   491: dup            
        //   492: bipush          14
        //   494: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   497: aastore        
        //   498: dup            
        //   499: bipush          15
        //   501: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   504: aastore        
        //   505: dup            
        //   506: bipush          16
        //   508: getstatic       me/frep/vulcan/spigot/Vulcan_D.PARTIALLY_STUCK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   511: aastore        
        //   512: dup            
        //   513: bipush          17
        //   515: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE_GATE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   518: aastore        
        //   519: dup            
        //   520: bipush          18
        //   522: getstatic       me/frep/vulcan/spigot/Vulcan_D.FROZEN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   525: aastore        
        //   526: dup            
        //   527: bipush          19
        //   529: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   532: aastore        
        //   533: dup            
        //   534: bipush          20
        //   536: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_BREAK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   539: aastore        
        //   540: dup            
        //   541: bipush          21
        //   543: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_MOVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   546: aastore        
        //   547: lload           9
        //   549: iconst_2       
        //   550: anewarray       Ljava/lang/Object;
        //   553: dup_x2         
        //   554: dup_x2         
        //   555: pop            
        //   556: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   559: iconst_1       
        //   560: swap           
        //   561: aastore        
        //   562: dup_x1         
        //   563: swap           
        //   564: iconst_0       
        //   565: swap           
        //   566: aastore        
        //   567: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_H:([Ljava/lang/Object;)Z
        //   570: aload           13
        //   572: ifnonnull       866
        //   575: ifne            865
        //   578: goto            585
        //   581: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   584: athrow         
        //   585: aload_0        
        //   586: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   589: iconst_0       
        //   590: anewarray       Ljava/lang/Object;
        //   593: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   596: iconst_0       
        //   597: anewarray       Ljava/lang/Object;
        //   600: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   603: aload           13
        //   605: ifnonnull       866
        //   608: goto            615
        //   611: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   614: athrow         
        //   615: ifne            865
        //   618: goto            625
        //   621: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   624: athrow         
        //   625: aload_0        
        //   626: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   629: iconst_0       
        //   630: anewarray       Ljava/lang/Object;
        //   633: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   636: iconst_0       
        //   637: anewarray       Ljava/lang/Object;
        //   640: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yv:([Ljava/lang/Object;)Z
        //   643: aload           13
        //   645: ifnonnull       866
        //   648: goto            655
        //   651: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   654: athrow         
        //   655: ifne            865
        //   658: goto            665
        //   661: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   664: athrow         
        //   665: aload_0        
        //   666: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   669: iconst_0       
        //   670: anewarray       Ljava/lang/Object;
        //   673: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   676: iconst_0       
        //   677: anewarray       Ljava/lang/Object;
        //   680: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   683: aload           13
        //   685: ifnonnull       866
        //   688: goto            695
        //   691: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   694: athrow         
        //   695: ifne            865
        //   698: goto            705
        //   701: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   704: athrow         
        //   705: aload_0        
        //   706: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   709: iconst_0       
        //   710: anewarray       Ljava/lang/Object;
        //   713: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   716: iconst_0       
        //   717: anewarray       Ljava/lang/Object;
        //   720: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ps:([Ljava/lang/Object;)Z
        //   723: aload           13
        //   725: ifnonnull       866
        //   728: goto            735
        //   731: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   734: athrow         
        //   735: ifne            865
        //   738: goto            745
        //   741: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   744: athrow         
        //   745: aload_0        
        //   746: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   749: iconst_0       
        //   750: anewarray       Ljava/lang/Object;
        //   753: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   756: iconst_0       
        //   757: anewarray       Ljava/lang/Object;
        //   760: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //   763: aload           13
        //   765: ifnonnull       866
        //   768: goto            775
        //   771: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   774: athrow         
        //   775: ifne            865
        //   778: goto            785
        //   781: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   784: athrow         
        //   785: aload_0        
        //   786: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   789: iconst_0       
        //   790: anewarray       Ljava/lang/Object;
        //   793: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   796: iconst_0       
        //   797: anewarray       Ljava/lang/Object;
        //   800: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yd:([Ljava/lang/Object;)Z
        //   803: aload           13
        //   805: ifnonnull       866
        //   808: goto            815
        //   811: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   814: athrow         
        //   815: ifne            865
        //   818: goto            825
        //   821: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   824: athrow         
        //   825: aload_0        
        //   826: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   829: iconst_0       
        //   830: anewarray       Ljava/lang/Object;
        //   833: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   836: iconst_0       
        //   837: anewarray       Ljava/lang/Object;
        //   840: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //   843: aload           13
        //   845: ifnonnull       866
        //   848: goto            855
        //   851: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   854: athrow         
        //   855: ifeq            869
        //   858: goto            865
        //   861: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   864: athrow         
        //   865: iconst_1       
        //   866: goto            870
        //   869: iconst_0       
        //   870: istore          26
        //   872: aload_0        
        //   873: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   876: iconst_0       
        //   877: anewarray       Ljava/lang/Object;
        //   880: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   883: iconst_0       
        //   884: anewarray       Ljava/lang/Object;
        //   887: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_u:([Ljava/lang/Object;)I
        //   890: aload           13
        //   892: ifnonnull       915
        //   895: bipush          10
        //   897: if_icmpge       918
        //   900: goto            907
        //   903: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   906: athrow         
        //   907: iconst_1       
        //   908: goto            915
        //   911: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   914: athrow         
        //   915: goto            919
        //   918: iconst_0       
        //   919: istore          27
        //   921: iload           23
        //   923: aload           13
        //   925: lload_2        
        //   926: lconst_0       
        //   927: lcmp           
        //   928: iflt            956
        //   931: ifnonnull       954
        //   934: iconst_2       
        //   935: if_icmple       1257
        //   938: goto            945
        //   941: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   944: athrow         
        //   945: iload           25
        //   947: goto            954
        //   950: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   953: athrow         
        //   954: aload           13
        //   956: lload_2        
        //   957: lconst_0       
        //   958: lcmp           
        //   959: ifle            979
        //   962: ifnonnull       977
        //   965: ifne            1257
        //   968: goto            975
        //   971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: iload           26
        //   977: aload           13
        //   979: lload_2        
        //   980: lconst_0       
        //   981: lcmp           
        //   982: ifle            1002
        //   985: ifnonnull       1000
        //   988: ifne            1257
        //   991: goto            998
        //   994: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   997: athrow         
        //   998: iload           24
        //  1000: aload           13
        //  1002: lload_2        
        //  1003: lconst_0       
        //  1004: lcmp           
        //  1005: ifle            1036
        //  1008: ifnonnull       1034
        //  1011: ifne            1257
        //  1014: goto            1021
        //  1017: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1020: athrow         
        //  1021: dload           14
        //  1023: ldc2_w          0.25
        //  1026: dcmpl          
        //  1027: goto            1034
        //  1030: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1033: athrow         
        //  1034: aload           13
        //  1036: lload_2        
        //  1037: lconst_0       
        //  1038: lcmp           
        //  1039: iflt            1059
        //  1042: ifnonnull       1057
        //  1045: ifle            1257
        //  1048: goto            1055
        //  1051: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1054: athrow         
        //  1055: iload           27
        //  1057: aload           13
        //  1059: lload_2        
        //  1060: lconst_0       
        //  1061: lcmp           
        //  1062: ifle            1093
        //  1065: ifnonnull       1091
        //  1068: ifne            1257
        //  1071: goto            1078
        //  1074: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1077: athrow         
        //  1078: dload           21
        //  1080: ldc2_w          1.0E-5
        //  1083: dcmpl          
        //  1084: goto            1091
        //  1087: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1090: athrow         
        //  1091: aload           13
        //  1093: ifnonnull       1155
        //  1096: ifle            1242
        //  1099: goto            1106
        //  1102: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1105: athrow         
        //  1106: aload_0        
        //  1107: aload           13
        //  1109: lload_2        
        //  1110: lconst_0       
        //  1111: lcmp           
        //  1112: ifle            1228
        //  1115: ifnonnull       1159
        //  1118: goto            1125
        //  1121: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1124: athrow         
        //  1125: lload           11
        //  1127: iconst_1       
        //  1128: anewarray       Ljava/lang/Object;
        //  1131: dup_x2         
        //  1132: dup_x2         
        //  1133: pop            
        //  1134: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1137: iconst_0       
        //  1138: swap           
        //  1139: aastore        
        //  1140: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_p:([Ljava/lang/Object;)D
        //  1143: aload_0        
        //  1144: getfield        me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_A:D
        //  1147: dcmpl          
        //  1148: goto            1155
        //  1151: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1154: athrow         
        //  1155: ifle            1257
        //  1158: aload_0        
        //  1159: new             Ljava/lang/StringBuilder;
        //  1162: dup            
        //  1163: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1166: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.b:[Ljava/lang/String;
        //  1169: iconst_0       
        //  1170: aaload         
        //  1171: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1174: dload           21
        //  1176: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1179: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.b:[Ljava/lang/String;
        //  1182: iconst_2       
        //  1183: aaload         
        //  1184: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1187: iload           23
        //  1189: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1192: getstatic       me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.b:[Ljava/lang/String;
        //  1195: iconst_1       
        //  1196: aaload         
        //  1197: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1200: dload           14
        //  1202: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1205: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1208: lload           5
        //  1210: iconst_2       
        //  1211: anewarray       Ljava/lang/Object;
        //  1214: dup_x2         
        //  1215: dup_x2         
        //  1216: pop            
        //  1217: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1220: iconst_1       
        //  1221: swap           
        //  1222: aastore        
        //  1223: dup_x1         
        //  1224: swap           
        //  1225: iconst_0       
        //  1226: swap           
        //  1227: aastore        
        //  1228: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_s:([Ljava/lang/Object;)V
        //  1231: lload_2        
        //  1232: lconst_0       
        //  1233: lcmp           
        //  1234: iflt            1250
        //  1237: aload           13
        //  1239: ifnull          1257
        //  1242: aload_0        
        //  1243: iconst_0       
        //  1244: anewarray       Ljava/lang/Object;
        //  1247: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.Vulcan_f:([Ljava/lang/Object;)V
        //  1250: goto            1257
        //  1253: invokestatic    me/frep/vulcan/spigot/check/impl/movement/speed/SpeedA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1256: athrow         
        //  1257: return         
        //    StackMapTable: 00 6D FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 4A 07 00 18 43 01 FF 00 07 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 00 02 01 07 00 3B 48 07 00 18 03 51 07 00 18 43 07 00 4B 50 07 00 18 43 01 44 07 00 18 03 43 07 00 4B FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 00 02 07 00 4B 07 00 3A FF 00 68 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 1F 00 10 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 BD 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 00 01 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 59 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 20 00 12 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 15 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 01 07 00 18 03 44 07 00 18 43 01 FF 00 01 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3B 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3B 4E 07 00 18 03 41 01 FF 00 01 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3B 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 01 07 00 3B 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 44 00 13 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 03 03 01 03 03 01 01 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    119    122    126    Ljava/lang/RuntimeException;
        //  116    134    137    141    Ljava/lang/RuntimeException;
        //  141    155    158    162    Ljava/lang/RuntimeException;
        //  152    177    180    184    Ljava/lang/RuntimeException;
        //  162    198    201    205    Ljava/lang/RuntimeException;
        //  205    210    210    214    Ljava/lang/RuntimeException;
        //  296    324    327    331    Ljava/lang/RuntimeException;
        //  319    332    335    339    Ljava/lang/RuntimeException;
        //  345    372    375    379    Ljava/lang/RuntimeException;
        //  368    380    383    387    Ljava/lang/RuntimeException;
        //  393    578    581    585    Ljava/lang/RuntimeException;
        //  575    608    611    615    Ljava/lang/RuntimeException;
        //  585    618    621    625    Ljava/lang/RuntimeException;
        //  615    648    651    655    Ljava/lang/RuntimeException;
        //  625    658    661    665    Ljava/lang/RuntimeException;
        //  655    688    691    695    Ljava/lang/RuntimeException;
        //  665    698    701    705    Ljava/lang/RuntimeException;
        //  695    728    731    735    Ljava/lang/RuntimeException;
        //  705    738    741    745    Ljava/lang/RuntimeException;
        //  735    768    771    775    Ljava/lang/RuntimeException;
        //  745    778    781    785    Ljava/lang/RuntimeException;
        //  775    808    811    815    Ljava/lang/RuntimeException;
        //  785    818    821    825    Ljava/lang/RuntimeException;
        //  815    848    851    855    Ljava/lang/RuntimeException;
        //  825    858    861    865    Ljava/lang/RuntimeException;
        //  872    900    903    907    Ljava/lang/RuntimeException;
        //  895    908    911    915    Ljava/lang/RuntimeException;
        //  921    938    941    945    Ljava/lang/RuntimeException;
        //  934    947    950    954    Ljava/lang/RuntimeException;
        //  954    968    971    975    Ljava/lang/RuntimeException;
        //  977    991    994    998    Ljava/lang/RuntimeException;
        //  1000   1014   1017   1021   Ljava/lang/RuntimeException;
        //  1011   1027   1030   1034   Ljava/lang/RuntimeException;
        //  1034   1048   1051   1055   Ljava/lang/RuntimeException;
        //  1057   1071   1074   1078   Ljava/lang/RuntimeException;
        //  1068   1084   1087   1091   Ljava/lang/RuntimeException;
        //  1091   1099   1102   1106   Ljava/lang/RuntimeException;
        //  1096   1118   1121   1125   Ljava/lang/RuntimeException;
        //  1106   1148   1151   1155   Ljava/lang/RuntimeException;
        //  1159   1250   1253   1257   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0162:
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
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "\u000b&c5\u001b^I\u0001,`n\tO+`?\nMt5r\u0007O;l0\u0015_\u0011").length();
        int char1 = 11;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 74);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0191: {
                        if (length2 > 1) {
                            break Label_0191;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 37;
                                case 1 -> 5;
                                case 2 -> 79;
                                case 3 -> 25;
                                case 4 -> 52;
                                case 5 -> 102;
                                default -> 102;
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
