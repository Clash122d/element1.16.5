// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.fastclimb;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Fast Climb", type = 'A', complexType = "Limit", description = "Climbing too quickly")
public class FastClimbA extends AbstractCheck
{
    private static AbstractCheck[] Vulcan_p;
    private static final String[] b;
    
    public FastClimbA(final Vulcan_eR vulcan_eR) {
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
        //    35: ldc2_w          59538757272734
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           7
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       120
        //    85: ifeq            1219
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   106: iconst_0       
        //   107: anewarray       Ljava/lang/Object;
        //   110: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Hs:([Ljava/lang/Object;)I
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: istore          16
        //   122: aload_0        
        //   123: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   140: dstore          17
        //   142: aload_0        
        //   143: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   153: iconst_0       
        //   154: anewarray       Ljava/lang/Object;
        //   157: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yl:([Ljava/lang/Object;)Z
        //   160: istore          19
        //   162: aload_0        
        //   163: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   166: iconst_0       
        //   167: anewarray       Ljava/lang/Object;
        //   170: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   173: iconst_0       
        //   174: anewarray       Ljava/lang/Object;
        //   177: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)D
        //   180: ldc2_w          1.25
        //   183: dcmpg          
        //   184: aload           15
        //   186: ifnonnull       243
        //   189: ifge            242
        //   192: goto            199
        //   195: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   198: athrow         
        //   199: aload_0        
        //   200: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   203: iconst_0       
        //   204: anewarray       Ljava/lang/Object;
        //   207: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   210: iconst_0       
        //   211: anewarray       Ljava/lang/Object;
        //   214: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_d:([Ljava/lang/Object;)D
        //   217: dconst_0       
        //   218: dcmpl          
        //   219: aload           15
        //   221: ifnonnull       243
        //   224: goto            231
        //   227: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: ifle            242
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: return         
        //   242: iconst_0       
        //   243: istore          20
        //   245: lload_3        
        //   246: lconst_0       
        //   247: lcmp           
        //   248: ifle            501
        //   251: iconst_0       
        //   252: anewarray       Ljava/lang/Object;
        //   255: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_W:([Ljava/lang/Object;)Z
        //   258: ifeq            501
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   265: iconst_0       
        //   266: anewarray       Ljava/lang/Object;
        //   269: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   272: iconst_0       
        //   273: anewarray       Ljava/lang/Object;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   279: aload           15
        //   281: lload_3        
        //   282: lconst_0       
        //   283: lcmp           
        //   284: ifle            334
        //   287: ifnonnull       332
        //   290: goto            297
        //   293: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   296: athrow         
        //   297: ifnull          730
        //   300: goto            307
        //   303: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: aload_0        
        //   308: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   311: iconst_0       
        //   312: anewarray       Ljava/lang/Object;
        //   315: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   318: iconst_0       
        //   319: anewarray       Ljava/lang/Object;
        //   322: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: aload           15
        //   334: ifnonnull       372
        //   337: ifnull          730
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: aload_0        
        //   348: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   351: iconst_0       
        //   352: anewarray       Ljava/lang/Object;
        //   355: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   358: iconst_0       
        //   359: anewarray       Ljava/lang/Object;
        //   362: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_o:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: astore          21
        //   374: aload_0        
        //   375: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   378: iconst_0       
        //   379: anewarray       Ljava/lang/Object;
        //   382: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   385: iconst_0       
        //   386: anewarray       Ljava/lang/Object;
        //   389: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   392: astore          22
        //   394: lload           9
        //   396: aload           21
        //   398: iconst_2       
        //   399: anewarray       Ljava/lang/Object;
        //   402: dup_x1         
        //   403: swap           
        //   404: iconst_1       
        //   405: swap           
        //   406: aastore        
        //   407: dup_x2         
        //   408: dup_x2         
        //   409: pop            
        //   410: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   413: iconst_0       
        //   414: swap           
        //   415: aastore        
        //   416: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jA:([Ljava/lang/Object;)Z
        //   419: aload           15
        //   421: lload_3        
        //   422: lconst_0       
        //   423: lcmp           
        //   424: iflt            474
        //   427: ifnonnull       472
        //   430: ifeq            490
        //   433: goto            440
        //   436: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   439: athrow         
        //   440: lload           9
        //   442: aload           22
        //   444: iconst_2       
        //   445: anewarray       Ljava/lang/Object;
        //   448: dup_x1         
        //   449: swap           
        //   450: iconst_1       
        //   451: swap           
        //   452: aastore        
        //   453: dup_x2         
        //   454: dup_x2         
        //   455: pop            
        //   456: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   459: iconst_0       
        //   460: swap           
        //   461: aastore        
        //   462: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jA:([Ljava/lang/Object;)Z
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: aload           15
        //   474: ifnonnull       488
        //   477: ifeq            490
        //   480: goto            487
        //   483: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: iconst_1       
        //   488: istore          20
        //   490: lload_3        
        //   491: lconst_0       
        //   492: lcmp           
        //   493: ifle            501
        //   496: aload           15
        //   498: ifnull          730
        //   501: aload_0        
        //   502: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   505: iconst_0       
        //   506: anewarray       Ljava/lang/Object;
        //   509: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   512: iconst_0       
        //   513: anewarray       Ljava/lang/Object;
        //   516: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   519: aload           15
        //   521: lload_3        
        //   522: lconst_0       
        //   523: lcmp           
        //   524: ifle            574
        //   527: ifnonnull       572
        //   530: goto            537
        //   533: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   536: athrow         
        //   537: ifnull          730
        //   540: goto            547
        //   543: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   546: athrow         
        //   547: aload_0        
        //   548: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   551: iconst_0       
        //   552: anewarray       Ljava/lang/Object;
        //   555: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   558: iconst_0       
        //   559: anewarray       Ljava/lang/Object;
        //   562: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   565: goto            572
        //   568: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   571: athrow         
        //   572: aload           15
        //   574: ifnonnull       612
        //   577: ifnull          730
        //   580: goto            587
        //   583: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   586: athrow         
        //   587: aload_0        
        //   588: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   591: iconst_0       
        //   592: anewarray       Ljava/lang/Object;
        //   595: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   598: iconst_0       
        //   599: anewarray       Ljava/lang/Object;
        //   602: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_G:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   605: goto            612
        //   608: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   611: athrow         
        //   612: astore          21
        //   614: aload_0        
        //   615: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   618: iconst_0       
        //   619: anewarray       Ljava/lang/Object;
        //   622: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   625: iconst_0       
        //   626: anewarray       Ljava/lang/Object;
        //   629: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)Lorg/bukkit/Material;
        //   632: astore          22
        //   634: lload           9
        //   636: aload           21
        //   638: iconst_2       
        //   639: anewarray       Ljava/lang/Object;
        //   642: dup_x1         
        //   643: swap           
        //   644: iconst_1       
        //   645: swap           
        //   646: aastore        
        //   647: dup_x2         
        //   648: dup_x2         
        //   649: pop            
        //   650: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   653: iconst_0       
        //   654: swap           
        //   655: aastore        
        //   656: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jA:([Ljava/lang/Object;)Z
        //   659: aload           15
        //   661: ifnonnull       732
        //   664: ifeq            730
        //   667: goto            674
        //   670: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   673: athrow         
        //   674: lload           9
        //   676: aload           22
        //   678: iconst_2       
        //   679: anewarray       Ljava/lang/Object;
        //   682: dup_x1         
        //   683: swap           
        //   684: iconst_1       
        //   685: swap           
        //   686: aastore        
        //   687: dup_x2         
        //   688: dup_x2         
        //   689: pop            
        //   690: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   693: iconst_0       
        //   694: swap           
        //   695: aastore        
        //   696: invokestatic    me/frep/vulcan/spigot/Vulcan_b.Vulcan_jA:([Ljava/lang/Object;)Z
        //   699: aload           15
        //   701: lload_3        
        //   702: lconst_0       
        //   703: lcmp           
        //   704: iflt            734
        //   707: ifnonnull       732
        //   710: goto            717
        //   713: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   716: athrow         
        //   717: ifeq            730
        //   720: goto            727
        //   723: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   726: athrow         
        //   727: iconst_1       
        //   728: istore          20
        //   730: iload           20
        //   732: aload           15
        //   734: lload_3        
        //   735: lconst_0       
        //   736: lcmp           
        //   737: iflt            762
        //   740: ifnonnull       760
        //   743: ifne            754
        //   746: goto            753
        //   749: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   752: athrow         
        //   753: return         
        //   754: dload           17
        //   756: ldc2_w          0.118
        //   759: dcmpl          
        //   760: aload           15
        //   762: lload_3        
        //   763: lconst_0       
        //   764: lcmp           
        //   765: iflt            785
        //   768: ifnonnull       783
        //   771: ifle            833
        //   774: goto            781
        //   777: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   780: athrow         
        //   781: iload           16
        //   783: aload           15
        //   785: lload_3        
        //   786: lconst_0       
        //   787: lcmp           
        //   788: iflt            816
        //   791: ifnonnull       814
        //   794: iconst_3       
        //   795: if_icmple       833
        //   798: goto            805
        //   801: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   804: athrow         
        //   805: iload           19
        //   807: goto            814
        //   810: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   813: athrow         
        //   814: aload           15
        //   816: ifnonnull       830
        //   819: ifeq            833
        //   822: goto            829
        //   825: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   828: athrow         
        //   829: iconst_1       
        //   830: goto            834
        //   833: iconst_0       
        //   834: istore          21
        //   836: aload_0        
        //   837: bipush          21
        //   839: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   842: dup            
        //   843: iconst_0       
        //   844: getstatic       me/frep/vulcan/spigot/Vulcan_D.JUMP_BOOST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   847: aastore        
        //   848: dup            
        //   849: iconst_1       
        //   850: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   853: aastore        
        //   854: dup            
        //   855: iconst_2       
        //   856: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   859: aastore        
        //   860: dup            
        //   861: iconst_3       
        //   862: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   865: aastore        
        //   866: dup            
        //   867: iconst_4       
        //   868: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   871: aastore        
        //   872: dup            
        //   873: iconst_5       
        //   874: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   877: aastore        
        //   878: dup            
        //   879: bipush          6
        //   881: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   884: aastore        
        //   885: dup            
        //   886: bipush          7
        //   888: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   891: aastore        
        //   892: dup            
        //   893: bipush          8
        //   895: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   898: aastore        
        //   899: dup            
        //   900: bipush          9
        //   902: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   905: aastore        
        //   906: dup            
        //   907: bipush          10
        //   909: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   912: aastore        
        //   913: dup            
        //   914: bipush          11
        //   916: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   919: aastore        
        //   920: dup            
        //   921: bipush          12
        //   923: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   926: aastore        
        //   927: dup            
        //   928: bipush          13
        //   930: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   933: aastore        
        //   934: dup            
        //   935: bipush          14
        //   937: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   940: aastore        
        //   941: dup            
        //   942: bipush          15
        //   944: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   947: aastore        
        //   948: dup            
        //   949: bipush          16
        //   951: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   954: aastore        
        //   955: dup            
        //   956: bipush          17
        //   958: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   961: aastore        
        //   962: dup            
        //   963: bipush          18
        //   965: getstatic       me/frep/vulcan/spigot/Vulcan_D.PROJECTILE_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   968: aastore        
        //   969: dup            
        //   970: bipush          19
        //   972: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   975: aastore        
        //   976: dup            
        //   977: bipush          20
        //   979: getstatic       me/frep/vulcan/spigot/Vulcan_D.WALL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   982: aastore        
        //   983: lload           11
        //   985: iconst_2       
        //   986: anewarray       Ljava/lang/Object;
        //   989: dup_x2         
        //   990: dup_x2         
        //   991: pop            
        //   992: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   995: iconst_1       
        //   996: swap           
        //   997: aastore        
        //   998: dup_x1         
        //   999: swap           
        //  1000: iconst_0       
        //  1001: swap           
        //  1002: aastore        
        //  1003: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_H:([Ljava/lang/Object;)Z
        //  1006: istore          22
        //  1008: iload           21
        //  1010: aload           15
        //  1012: lload_3        
        //  1013: lconst_0       
        //  1014: lcmp           
        //  1015: iflt            1041
        //  1018: ifnonnull       1033
        //  1021: ifeq            1204
        //  1024: goto            1031
        //  1027: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1030: athrow         
        //  1031: iload           22
        //  1033: lload_3        
        //  1034: lconst_0       
        //  1035: lcmp           
        //  1036: ifle            1103
        //  1039: aload           15
        //  1041: ifnonnull       1103
        //  1044: ifne            1204
        //  1047: goto            1054
        //  1050: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1053: athrow         
        //  1054: aload_0        
        //  1055: aload           15
        //  1057: lload_3        
        //  1058: lconst_0       
        //  1059: lcmp           
        //  1060: ifle            1190
        //  1063: ifnonnull       1134
        //  1066: goto            1073
        //  1069: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1072: athrow         
        //  1073: lload           13
        //  1075: iconst_1       
        //  1076: anewarray       Ljava/lang/Object;
        //  1079: dup_x2         
        //  1080: dup_x2         
        //  1081: pop            
        //  1082: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1085: iconst_0       
        //  1086: swap           
        //  1087: aastore        
        //  1088: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_p:([Ljava/lang/Object;)D
        //  1091: aload_0        
        //  1092: getfield        me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_A:D
        //  1095: dcmpl          
        //  1096: goto            1103
        //  1099: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1102: athrow         
        //  1103: lload_3        
        //  1104: lconst_0       
        //  1105: lcmp           
        //  1106: iflt            1116
        //  1109: ifgt            1126
        //  1112: dload           17
        //  1114: dconst_1       
        //  1115: dcmpl          
        //  1116: ifle            1219
        //  1119: goto            1126
        //  1122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1125: athrow         
        //  1126: aload_0        
        //  1127: goto            1134
        //  1130: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1133: athrow         
        //  1134: new             Ljava/lang/StringBuilder;
        //  1137: dup            
        //  1138: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1141: getstatic       me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.b:[Ljava/lang/String;
        //  1144: iconst_0       
        //  1145: aaload         
        //  1146: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1149: dload           17
        //  1151: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //  1154: getstatic       me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.b:[Ljava/lang/String;
        //  1157: iconst_1       
        //  1158: aaload         
        //  1159: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1162: iload           16
        //  1164: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1167: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1170: lload           5
        //  1172: iconst_2       
        //  1173: anewarray       Ljava/lang/Object;
        //  1176: dup_x2         
        //  1177: dup_x2         
        //  1178: pop            
        //  1179: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //  1182: iconst_1       
        //  1183: swap           
        //  1184: aastore        
        //  1185: dup_x1         
        //  1186: swap           
        //  1187: iconst_0       
        //  1188: swap           
        //  1189: aastore        
        //  1190: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_s:([Ljava/lang/Object;)V
        //  1193: lload_3        
        //  1194: lconst_0       
        //  1195: lcmp           
        //  1196: ifle            1212
        //  1199: aload           15
        //  1201: ifnull          1219
        //  1204: aload_0        
        //  1205: iconst_0       
        //  1206: anewarray       Ljava/lang/Object;
        //  1209: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.Vulcan_f:([Ljava/lang/Object;)V
        //  1212: goto            1219
        //  1215: invokestatic    me/frep/vulcan/spigot/check/impl/movement/fastclimb/FastClimbA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1218: athrow         
        //  1219: return         
        //    StackMapTable: 00 5C FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 00 01 07 00 1A 03 54 07 00 1A 43 01 FF 00 4A 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 00 01 07 00 1A 03 5B 07 00 1A 43 01 45 07 00 1A 03 00 40 01 FF 00 31 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 01 07 00 1A 43 07 00 6C 45 07 00 1A 03 54 07 00 1A 43 07 00 6C FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 02 07 00 6C 07 00 3D 48 07 00 1A 03 54 07 00 1A 43 07 00 6C FF 00 3F 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 07 00 6C 07 00 6C 00 01 07 00 1A 03 5B 07 00 1A 43 01 FF 00 01 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 07 00 6C 07 00 6C 00 02 01 07 00 3D 48 07 00 1A 03 40 01 01 F9 00 0A 5F 07 00 1A 43 07 00 6C 45 07 00 1A 03 54 07 00 1A 43 07 00 6C FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 02 07 00 6C 07 00 3D 48 07 00 1A 03 54 07 00 1A 43 07 00 6C FF 00 39 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 07 00 6C 07 00 6C 00 01 07 00 1A 03 66 07 00 1A 43 01 45 07 00 1A 03 F9 00 02 41 01 FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 02 01 07 00 3D 4E 07 00 1A 03 00 45 01 FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 02 01 07 00 3D 4E 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 02 01 07 00 3D 4F 07 00 1A 03 44 07 00 1A 43 01 FF 00 01 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 00 02 01 07 00 3D 48 07 00 1A 03 40 01 02 40 01 FF 00 C0 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 01 01 00 01 07 00 1A 03 41 01 FF 00 07 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 01 01 00 02 01 07 00 3D 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 4C 01 45 07 00 1A 03 43 07 00 1A 43 07 00 02 FF 00 37 00 10 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 01 03 01 01 01 01 00 02 07 00 02 07 00 3C 0D 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 04 07 00 3D 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     113    116    120    Ljava/lang/RuntimeException;
        //  162    192    195    199    Ljava/lang/RuntimeException;
        //  189    224    227    231    Ljava/lang/RuntimeException;
        //  199    234    237    241    Ljava/lang/RuntimeException;
        //  245    290    293    297    Ljava/lang/RuntimeException;
        //  261    300    303    307    Ljava/lang/RuntimeException;
        //  297    325    328    332    Ljava/lang/RuntimeException;
        //  332    340    343    347    Ljava/lang/RuntimeException;
        //  337    365    368    372    Ljava/lang/RuntimeException;
        //  394    433    436    440    Ljava/lang/RuntimeException;
        //  430    465    468    472    Ljava/lang/RuntimeException;
        //  472    480    483    487    Ljava/lang/RuntimeException;
        //  490    530    533    537    Ljava/lang/RuntimeException;
        //  501    540    543    547    Ljava/lang/RuntimeException;
        //  537    565    568    572    Ljava/lang/RuntimeException;
        //  572    580    583    587    Ljava/lang/RuntimeException;
        //  577    605    608    612    Ljava/lang/RuntimeException;
        //  634    667    670    674    Ljava/lang/RuntimeException;
        //  664    710    713    717    Ljava/lang/RuntimeException;
        //  674    720    723    727    Ljava/lang/RuntimeException;
        //  732    746    749    753    Ljava/lang/RuntimeException;
        //  760    774    777    781    Ljava/lang/RuntimeException;
        //  783    798    801    805    Ljava/lang/RuntimeException;
        //  794    807    810    814    Ljava/lang/RuntimeException;
        //  814    822    825    829    Ljava/lang/RuntimeException;
        //  1008   1024   1027   1031   Ljava/lang/RuntimeException;
        //  1033   1047   1050   1054   Ljava/lang/RuntimeException;
        //  1044   1066   1069   1073   Ljava/lang/RuntimeException;
        //  1054   1096   1099   1103   Ljava/lang/RuntimeException;
        //  1103   1119   1122   1126   Ljava/lang/RuntimeException;
        //  1112   1127   1130   1134   Ljava/lang/RuntimeException;
        //  1134   1212   1215   1219   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0199:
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
    
    public static void Vulcan_M(final AbstractCheck[] vulcan_p) {
        FastClimbA.Vulcan_p = vulcan_p;
    }
    
    public static AbstractCheck[] Vulcan_J() {
        return FastClimbA.Vulcan_p;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final AbstractCheck[] array = null;
        final String s;
        final int length = (s = "4|\u0004G\u0014d\u000e\u0007pm\u0001P\u001eN\u000e").length();
        Vulcan_M(array);
        int char1 = 7;
        int index = -1;
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 46);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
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
                                case 0 -> 126;
                                case 1 -> 55;
                                case 2 -> 70;
                                case 3 -> 29;
                                case 4 -> 91;
                                case 5 -> 19;
                                default -> 29;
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
