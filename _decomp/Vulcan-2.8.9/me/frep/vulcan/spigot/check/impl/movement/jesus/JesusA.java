// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.jesus;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Jesus", type = 'A', complexType = "Ground", description = "Walking on water.")
public class JesusA extends AbstractCheck
{
    public JesusA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          53265413033219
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusE.Vulcan_T:()[Ljava/lang/String;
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
        //    75: ifnonnull       113
        //    78: ifeq            1140
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yF:([Ljava/lang/Object;)Z
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: istore          14
        //   115: aload_0        
        //   116: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   119: iconst_0       
        //   120: anewarray       Ljava/lang/Object;
        //   123: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   133: dstore          15
        //   135: aload_0        
        //   136: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   153: ldc2_w          250.0
        //   156: dcmpl          
        //   157: aload           13
        //   159: ifnonnull       191
        //   162: ifle            173
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: return         
        //   173: aload_0        
        //   174: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   177: iconst_0       
        //   178: anewarray       Ljava/lang/Object;
        //   181: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   184: iconst_0       
        //   185: anewarray       Ljava/lang/Object;
        //   188: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   191: istore          17
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/Object;
        //   201: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   204: iconst_0       
        //   205: anewarray       Ljava/lang/Object;
        //   208: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   211: istore          18
        //   213: aload_0        
        //   214: bipush          23
        //   216: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   219: dup            
        //   220: iconst_0       
        //   221: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   224: aastore        
        //   225: dup            
        //   226: iconst_1       
        //   227: getstatic       me/frep/vulcan/spigot/Vulcan_D.STAIRS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   230: aastore        
        //   231: dup            
        //   232: iconst_2       
        //   233: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   236: aastore        
        //   237: dup            
        //   238: iconst_3       
        //   239: getstatic       me/frep/vulcan/spigot/Vulcan_D.CAMPFIRE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   242: aastore        
        //   243: dup            
        //   244: iconst_4       
        //   245: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   248: aastore        
        //   249: dup            
        //   250: iconst_5       
        //   251: getstatic       me/frep/vulcan/spigot/Vulcan_D.END_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   254: aastore        
        //   255: dup            
        //   256: bipush          6
        //   258: getstatic       me/frep/vulcan/spigot/Vulcan_D.FENCE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   261: aastore        
        //   262: dup            
        //   263: bipush          7
        //   265: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   268: aastore        
        //   269: dup            
        //   270: bipush          8
        //   272: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   275: aastore        
        //   276: dup            
        //   277: bipush          9
        //   279: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHAIN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   282: aastore        
        //   283: dup            
        //   284: bipush          10
        //   286: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   289: aastore        
        //   290: dup            
        //   291: bipush          11
        //   293: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING_JESUS:Lme/frep/vulcan/spigot/Vulcan_D;
        //   296: aastore        
        //   297: dup            
        //   298: bipush          12
        //   300: getstatic       me/frep/vulcan/spigot/Vulcan_D.BED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   303: aastore        
        //   304: dup            
        //   305: bipush          13
        //   307: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   310: aastore        
        //   311: dup            
        //   312: bipush          14
        //   314: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   317: aastore        
        //   318: dup            
        //   319: bipush          15
        //   321: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   324: aastore        
        //   325: dup            
        //   326: bipush          16
        //   328: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLOWER_POT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   331: aastore        
        //   332: dup            
        //   333: bipush          17
        //   335: getstatic       me/frep/vulcan/spigot/Vulcan_D.SPECTATOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   338: aastore        
        //   339: dup            
        //   340: bipush          18
        //   342: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   345: aastore        
        //   346: dup            
        //   347: bipush          19
        //   349: getstatic       me/frep/vulcan/spigot/Vulcan_D.SKULL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   352: aastore        
        //   353: dup            
        //   354: bipush          20
        //   356: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_SOLID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   359: aastore        
        //   360: dup            
        //   361: bipush          21
        //   363: getstatic       me/frep/vulcan/spigot/Vulcan_D.NOT_MOVING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   366: aastore        
        //   367: dup            
        //   368: bipush          22
        //   370: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   373: aastore        
        //   374: lload           9
        //   376: iconst_2       
        //   377: anewarray       Ljava/lang/Object;
        //   380: dup_x2         
        //   381: dup_x2         
        //   382: pop            
        //   383: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   386: iconst_1       
        //   387: swap           
        //   388: aastore        
        //   389: dup_x1         
        //   390: swap           
        //   391: iconst_0       
        //   392: swap           
        //   393: aastore        
        //   394: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_H:([Ljava/lang/Object;)Z
        //   397: aload           13
        //   399: ifnonnull       876
        //   402: ifne            868
        //   405: goto            412
        //   408: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   411: athrow         
        //   412: aload_0        
        //   413: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   416: iconst_0       
        //   417: anewarray       Ljava/lang/Object;
        //   420: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   423: iconst_0       
        //   424: anewarray       Ljava/lang/Object;
        //   427: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_C:([Ljava/lang/Object;)Z
        //   430: aload           13
        //   432: ifnonnull       876
        //   435: goto            442
        //   438: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   441: athrow         
        //   442: lload_3        
        //   443: lconst_0       
        //   444: lcmp           
        //   445: ifle            869
        //   448: ifne            868
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: aload_0        
        //   459: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   462: iconst_0       
        //   463: anewarray       Ljava/lang/Object;
        //   466: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   469: iconst_0       
        //   470: anewarray       Ljava/lang/Object;
        //   473: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pU:([Ljava/lang/Object;)Z
        //   476: aload           13
        //   478: ifnonnull       876
        //   481: goto            488
        //   484: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   487: athrow         
        //   488: lload_3        
        //   489: lconst_0       
        //   490: lcmp           
        //   491: ifle            869
        //   494: ifne            868
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: aload_0        
        //   505: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   508: iconst_0       
        //   509: anewarray       Ljava/lang/Object;
        //   512: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   515: iconst_0       
        //   516: anewarray       Ljava/lang/Object;
        //   519: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yb:([Ljava/lang/Object;)Z
        //   522: aload           13
        //   524: ifnonnull       876
        //   527: goto            534
        //   530: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   533: athrow         
        //   534: lload_3        
        //   535: lconst_0       
        //   536: lcmp           
        //   537: iflt            869
        //   540: ifne            868
        //   543: goto            550
        //   546: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   549: athrow         
        //   550: aload_0        
        //   551: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   554: iconst_0       
        //   555: anewarray       Ljava/lang/Object;
        //   558: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   561: iconst_0       
        //   562: anewarray       Ljava/lang/Object;
        //   565: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_P:([Ljava/lang/Object;)Z
        //   568: aload           13
        //   570: ifnonnull       876
        //   573: goto            580
        //   576: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   579: athrow         
        //   580: lload_3        
        //   581: lconst_0       
        //   582: lcmp           
        //   583: iflt            869
        //   586: ifne            868
        //   589: goto            596
        //   592: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   595: athrow         
        //   596: aload_0        
        //   597: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   600: iconst_0       
        //   601: anewarray       Ljava/lang/Object;
        //   604: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   607: iconst_0       
        //   608: anewarray       Ljava/lang/Object;
        //   611: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yz:([Ljava/lang/Object;)Z
        //   614: aload           13
        //   616: ifnonnull       876
        //   619: goto            626
        //   622: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   625: athrow         
        //   626: lload_3        
        //   627: lconst_0       
        //   628: lcmp           
        //   629: iflt            869
        //   632: ifne            868
        //   635: goto            642
        //   638: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   641: athrow         
        //   642: aload_0        
        //   643: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   646: iconst_0       
        //   647: anewarray       Ljava/lang/Object;
        //   650: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   653: iconst_0       
        //   654: anewarray       Ljava/lang/Object;
        //   657: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_y6:([Ljava/lang/Object;)Z
        //   660: aload           13
        //   662: ifnonnull       876
        //   665: goto            672
        //   668: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   671: athrow         
        //   672: lload_3        
        //   673: lconst_0       
        //   674: lcmp           
        //   675: iflt            869
        //   678: ifne            868
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: aload_0        
        //   689: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   692: iconst_0       
        //   693: anewarray       Ljava/lang/Object;
        //   696: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   699: iconst_0       
        //   700: anewarray       Ljava/lang/Object;
        //   703: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_ye:([Ljava/lang/Object;)Z
        //   706: aload           13
        //   708: ifnonnull       876
        //   711: goto            718
        //   714: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   717: athrow         
        //   718: lload_3        
        //   719: lconst_0       
        //   720: lcmp           
        //   721: iflt            869
        //   724: ifne            868
        //   727: goto            734
        //   730: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   733: athrow         
        //   734: aload_0        
        //   735: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   738: iconst_0       
        //   739: anewarray       Ljava/lang/Object;
        //   742: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   745: iconst_0       
        //   746: anewarray       Ljava/lang/Object;
        //   749: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_k:([Ljava/lang/Object;)Z
        //   752: aload           13
        //   754: ifnonnull       876
        //   757: goto            764
        //   760: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   763: athrow         
        //   764: lload_3        
        //   765: lconst_0       
        //   766: lcmp           
        //   767: iflt            869
        //   770: ifne            868
        //   773: goto            780
        //   776: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   779: athrow         
        //   780: aload_0        
        //   781: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   784: iconst_0       
        //   785: anewarray       Ljava/lang/Object;
        //   788: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   791: iconst_0       
        //   792: anewarray       Ljava/lang/Object;
        //   795: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yN:([Ljava/lang/Object;)Z
        //   798: aload           13
        //   800: ifnonnull       876
        //   803: goto            810
        //   806: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   809: athrow         
        //   810: lload_3        
        //   811: lconst_0       
        //   812: lcmp           
        //   813: ifle            869
        //   816: ifne            868
        //   819: goto            826
        //   822: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: aload_0        
        //   827: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   830: iconst_0       
        //   831: anewarray       Ljava/lang/Object;
        //   834: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   837: iconst_0       
        //   838: anewarray       Ljava/lang/Object;
        //   841: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)I
        //   844: aload           13
        //   846: ifnonnull       876
        //   849: goto            856
        //   852: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   855: athrow         
        //   856: bipush          20
        //   858: if_icmpge       879
        //   861: goto            868
        //   864: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   867: athrow         
        //   868: iconst_1       
        //   869: goto            876
        //   872: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   875: athrow         
        //   876: goto            880
        //   879: iconst_0       
        //   880: istore          19
        //   882: iload           14
        //   884: aload           13
        //   886: lload_3        
        //   887: lconst_0       
        //   888: lcmp           
        //   889: ifle            909
        //   892: ifnonnull       907
        //   895: ifeq            1125
        //   898: goto            905
        //   901: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   904: athrow         
        //   905: iload           17
        //   907: aload           13
        //   909: ifnonnull       954
        //   912: ifne            952
        //   915: goto            922
        //   918: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: iload           18
        //   924: aload           13
        //   926: lload_3        
        //   927: lconst_0       
        //   928: lcmp           
        //   929: iflt            956
        //   932: ifnonnull       954
        //   935: goto            942
        //   938: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   941: athrow         
        //   942: ifeq            1125
        //   945: goto            952
        //   948: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   951: athrow         
        //   952: iload           19
        //   954: aload           13
        //   956: lload_3        
        //   957: lconst_0       
        //   958: lcmp           
        //   959: iflt            996
        //   962: ifnonnull       988
        //   965: ifne            1125
        //   968: goto            975
        //   971: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   974: athrow         
        //   975: dload           15
        //   977: ldc2_w          0.1
        //   980: dcmpl          
        //   981: goto            988
        //   984: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   987: athrow         
        //   988: lload_3        
        //   989: lconst_0       
        //   990: lcmp           
        //   991: ifle            1058
        //   994: aload           13
        //   996: ifnonnull       1058
        //   999: ifle            1125
        //  1002: goto            1009
        //  1005: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1008: athrow         
        //  1009: aload_0        
        //  1010: lload_3        
        //  1011: lconst_0       
        //  1012: lcmp           
        //  1013: ifle            1088
        //  1016: aload           13
        //  1018: ifnonnull       1088
        //  1021: goto            1028
        //  1024: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1027: athrow         
        //  1028: lload           11
        //  1030: iconst_1       
        //  1031: anewarray       Ljava/lang/Object;
        //  1034: dup_x2         
        //  1035: dup_x2         
        //  1036: pop            
        //  1037: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1040: iconst_0       
        //  1041: swap           
        //  1042: aastore        
        //  1043: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_p:([Ljava/lang/Object;)D
        //  1046: aload_0        
        //  1047: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_A:D
        //  1050: dcmpl          
        //  1051: goto            1058
        //  1054: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1057: athrow         
        //  1058: ifle            1140
        //  1061: aload_0        
        //  1062: lload           5
        //  1064: iconst_1       
        //  1065: anewarray       Ljava/lang/Object;
        //  1068: dup_x2         
        //  1069: dup_x2         
        //  1070: pop            
        //  1071: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1074: iconst_0       
        //  1075: swap           
        //  1076: aastore        
        //  1077: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_x:([Ljava/lang/Object;)V
        //  1080: aload_0        
        //  1081: goto            1088
        //  1084: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1087: athrow         
        //  1088: getfield        me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //  1091: iconst_0       
        //  1092: anewarray       Ljava/lang/Object;
        //  1095: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //  1098: iconst_1       
        //  1099: iconst_1       
        //  1100: anewarray       Ljava/lang/Object;
        //  1103: dup_x1         
        //  1104: swap           
        //  1105: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //  1108: iconst_0       
        //  1109: swap           
        //  1110: aastore        
        //  1111: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_t:([Ljava/lang/Object;)V
        //  1114: lload_3        
        //  1115: lconst_0       
        //  1116: lcmp           
        //  1117: ifle            1133
        //  1120: aload           13
        //  1122: ifnull          1140
        //  1125: aload_0        
        //  1126: iconst_0       
        //  1127: anewarray       Ljava/lang/Object;
        //  1130: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.Vulcan_f:([Ljava/lang/Object;)V
        //  1133: goto            1140
        //  1136: invokestatic    me/frep/vulcan/spigot/check/impl/movement/jesus/JesusA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1139: athrow         
        //  1140: return         
        //    StackMapTable: 00 54 FF 00 54 00 09 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 00 01 07 00 16 03 54 07 00 16 43 01 FF 00 36 00 0B 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 01 03 00 01 07 00 16 03 00 51 01 FF 00 D8 00 0D 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 01 03 01 01 00 01 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 4B 07 00 16 03 59 07 00 16 43 01 47 07 00 16 03 40 01 42 07 00 16 43 01 02 40 01 FF 00 14 00 0E 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 01 03 01 01 01 00 01 07 00 16 03 41 01 FF 00 01 00 0E 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 01 03 01 01 01 00 02 01 07 00 3A 48 07 00 16 03 4F 07 00 16 43 01 45 07 00 16 03 41 01 FF 00 01 00 0E 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 01 03 01 01 01 00 02 01 07 00 3A 4E 07 00 16 03 48 07 00 16 43 01 FF 00 07 00 0E 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 01 03 01 01 01 00 02 01 07 00 3A 48 07 00 16 03 4E 07 00 16 43 07 00 02 59 07 00 16 43 01 59 07 00 16 43 07 00 02 24 07 42 07 00 16 FF 00 03 00 09 07 00 02 07 00 38 07 00 1E 04 04 04 04 04 07 00 3A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     106    109    113    Ljava/lang/RuntimeException;
        //  135    165    168    172    Ljava/lang/RuntimeException;
        //  213    405    408    412    Ljava/lang/RuntimeException;
        //  402    435    438    442    Ljava/lang/RuntimeException;
        //  412    451    454    458    Ljava/lang/RuntimeException;
        //  442    481    484    488    Ljava/lang/RuntimeException;
        //  458    497    500    504    Ljava/lang/RuntimeException;
        //  488    527    530    534    Ljava/lang/RuntimeException;
        //  504    543    546    550    Ljava/lang/RuntimeException;
        //  534    573    576    580    Ljava/lang/RuntimeException;
        //  550    589    592    596    Ljava/lang/RuntimeException;
        //  580    619    622    626    Ljava/lang/RuntimeException;
        //  596    635    638    642    Ljava/lang/RuntimeException;
        //  626    665    668    672    Ljava/lang/RuntimeException;
        //  642    681    684    688    Ljava/lang/RuntimeException;
        //  672    711    714    718    Ljava/lang/RuntimeException;
        //  688    727    730    734    Ljava/lang/RuntimeException;
        //  718    757    760    764    Ljava/lang/RuntimeException;
        //  734    773    776    780    Ljava/lang/RuntimeException;
        //  764    803    806    810    Ljava/lang/RuntimeException;
        //  780    819    822    826    Ljava/lang/RuntimeException;
        //  810    849    852    856    Ljava/lang/RuntimeException;
        //  826    861    864    868    Ljava/lang/RuntimeException;
        //  856    869    872    876    Ljava/lang/RuntimeException;
        //  882    898    901    905    Ljava/lang/RuntimeException;
        //  907    915    918    922    Ljava/lang/RuntimeException;
        //  912    935    938    942    Ljava/lang/RuntimeException;
        //  922    945    948    952    Ljava/lang/RuntimeException;
        //  954    968    971    975    Ljava/lang/RuntimeException;
        //  965    981    984    988    Ljava/lang/RuntimeException;
        //  988    1002   1005   1009   Ljava/lang/RuntimeException;
        //  999    1021   1024   1028   Ljava/lang/RuntimeException;
        //  1009   1051   1054   1058   Ljava/lang/RuntimeException;
        //  1058   1081   1084   1088   Ljava/lang/RuntimeException;
        //  1088   1133   1136   1140   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0412:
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
