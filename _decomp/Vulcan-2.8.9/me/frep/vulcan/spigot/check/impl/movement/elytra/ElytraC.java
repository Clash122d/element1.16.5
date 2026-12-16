// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'C', complexType = "Acceleration", description = "Invalid acceleration.")
public class ElytraC extends AbstractCheck
{
    private static final String[] b;
    
    public ElytraC(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          135246122541196
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          73208193498323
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
        //    59: astore          15
        //    61: aload_2        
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
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnull          109
        //    85: ifeq            767
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: iconst_0       
        //    96: anewarray       Ljava/lang/Object;
        //    99: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //   102: goto            109
        //   105: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload           15
        //   111: lload_3        
        //   112: lconst_0       
        //   113: lcmp           
        //   114: iflt            157
        //   117: ifnull          155
        //   120: ifne            170
        //   123: goto            130
        //   126: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   129: athrow         
        //   130: aload_0        
        //   131: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   134: iconst_0       
        //   135: anewarray       Ljava/lang/Object;
        //   138: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   141: iconst_0       
        //   142: anewarray       Ljava/lang/Object;
        //   145: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload           15
        //   157: ifnull          189
        //   160: ifne            171
        //   163: goto            170
        //   166: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   169: athrow         
        //   170: return         
        //   171: aload_0        
        //   172: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   175: iconst_0       
        //   176: anewarray       Ljava/lang/Object;
        //   179: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:([Ljava/lang/Object;)I
        //   189: istore          16
        //   191: aload_0        
        //   192: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   195: iconst_0       
        //   196: anewarray       Ljava/lang/Object;
        //   199: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   202: iconst_0       
        //   203: anewarray       Ljava/lang/Object;
        //   206: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_He:([Ljava/lang/Object;)I
        //   209: istore          17
        //   211: aload_0        
        //   212: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   215: iconst_0       
        //   216: anewarray       Ljava/lang/Object;
        //   219: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   222: iconst_0       
        //   223: anewarray       Ljava/lang/Object;
        //   226: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   229: dstore          18
        //   231: aload_0        
        //   232: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   235: iconst_0       
        //   236: anewarray       Ljava/lang/Object;
        //   239: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   242: iconst_0       
        //   243: anewarray       Ljava/lang/Object;
        //   246: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   249: dstore          20
        //   251: aload_0        
        //   252: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   255: iconst_0       
        //   256: anewarray       Ljava/lang/Object;
        //   259: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   262: iconst_0       
        //   263: anewarray       Ljava/lang/Object;
        //   266: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   269: dstore          22
        //   271: aload_0        
        //   272: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   275: iconst_0       
        //   276: anewarray       Ljava/lang/Object;
        //   279: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   282: lload           5
        //   284: dup2_x1        
        //   285: pop2           
        //   286: iconst_2       
        //   287: anewarray       Ljava/lang/Object;
        //   290: dup_x1         
        //   291: swap           
        //   292: iconst_1       
        //   293: swap           
        //   294: aastore        
        //   295: dup_x2         
        //   296: dup_x2         
        //   297: pop            
        //   298: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   301: iconst_0       
        //   302: swap           
        //   303: aastore        
        //   304: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_U:([Ljava/lang/Object;)Z
        //   307: istore          24
        //   309: aload_0        
        //   310: bipush          7
        //   312: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   315: dup            
        //   316: iconst_0       
        //   317: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   320: aastore        
        //   321: dup            
        //   322: iconst_1       
        //   323: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   326: aastore        
        //   327: dup            
        //   328: iconst_2       
        //   329: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   332: aastore        
        //   333: dup            
        //   334: iconst_3       
        //   335: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   338: aastore        
        //   339: dup            
        //   340: iconst_4       
        //   341: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   344: aastore        
        //   345: dup            
        //   346: iconst_5       
        //   347: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   350: aastore        
        //   351: dup            
        //   352: bipush          6
        //   354: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   357: aastore        
        //   358: lload           11
        //   360: iconst_2       
        //   361: anewarray       Ljava/lang/Object;
        //   364: dup_x2         
        //   365: dup_x2         
        //   366: pop            
        //   367: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   370: iconst_1       
        //   371: swap           
        //   372: aastore        
        //   373: dup_x1         
        //   374: swap           
        //   375: iconst_0       
        //   376: swap           
        //   377: aastore        
        //   378: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_H:([Ljava/lang/Object;)Z
        //   381: aload           15
        //   383: ifnull          446
        //   386: ifne            438
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   395: athrow         
        //   396: aload_0        
        //   397: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   400: iconst_0       
        //   401: anewarray       Ljava/lang/Object;
        //   404: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   407: iconst_0       
        //   408: anewarray       Ljava/lang/Object;
        //   411: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_V:([Ljava/lang/Object;)I
        //   414: aload           15
        //   416: ifnull          446
        //   419: goto            426
        //   422: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   425: athrow         
        //   426: bipush          50
        //   428: if_icmpge       449
        //   431: goto            438
        //   434: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   437: athrow         
        //   438: iconst_1       
        //   439: goto            446
        //   442: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   445: athrow         
        //   446: goto            450
        //   449: iconst_0       
        //   450: istore          25
        //   452: dload           20
        //   454: dload           22
        //   456: dsub           
        //   457: dstore          26
        //   459: iload           16
        //   461: iconst_3       
        //   462: aload           15
        //   464: ifnull          505
        //   467: if_icmple       752
        //   470: goto            477
        //   473: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   476: athrow         
        //   477: iload           17
        //   479: aload           15
        //   481: lload_3        
        //   482: lconst_0       
        //   483: lcmp           
        //   484: ifle            512
        //   487: ifnull          510
        //   490: goto            497
        //   493: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: iconst_3       
        //   498: goto            505
        //   501: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   504: athrow         
        //   505: if_icmple       752
        //   508: iload           24
        //   510: aload           15
        //   512: lload_3        
        //   513: lconst_0       
        //   514: lcmp           
        //   515: iflt            535
        //   518: ifnull          533
        //   521: ifeq            752
        //   524: goto            531
        //   527: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   530: athrow         
        //   531: iload           25
        //   533: aload           15
        //   535: lload_3        
        //   536: lconst_0       
        //   537: lcmp           
        //   538: ifle            569
        //   541: ifnull          567
        //   544: ifne            752
        //   547: goto            554
        //   550: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   553: athrow         
        //   554: dload           26
        //   556: ldc2_w          0.035
        //   559: dcmpl          
        //   560: goto            567
        //   563: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   566: athrow         
        //   567: aload           15
        //   569: lload_3        
        //   570: lconst_0       
        //   571: lcmp           
        //   572: ifle            603
        //   575: ifnull          601
        //   578: ifle            752
        //   581: goto            588
        //   584: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   587: athrow         
        //   588: dload           18
        //   590: ldc2_w          -0.6
        //   593: dcmpl          
        //   594: goto            601
        //   597: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   600: athrow         
        //   601: aload           15
        //   603: ifnull          665
        //   606: ifle            752
        //   609: goto            616
        //   612: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   615: athrow         
        //   616: aload_0        
        //   617: aload           15
        //   619: lload_3        
        //   620: lconst_0       
        //   621: lcmp           
        //   622: ifle            718
        //   625: ifnull          669
        //   628: goto            635
        //   631: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   634: athrow         
        //   635: lload           13
        //   637: iconst_1       
        //   638: anewarray       Ljava/lang/Object;
        //   641: dup_x2         
        //   642: dup_x2         
        //   643: pop            
        //   644: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   647: iconst_0       
        //   648: swap           
        //   649: aastore        
        //   650: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_p:([Ljava/lang/Object;)D
        //   653: aload_0        
        //   654: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_A:D
        //   657: dcmpl          
        //   658: goto            665
        //   661: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   664: athrow         
        //   665: ifle            767
        //   668: aload_0        
        //   669: new             Ljava/lang/StringBuilder;
        //   672: dup            
        //   673: invokespecial   java/lang/StringBuilder.<init>:()V
        //   676: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.b:[Ljava/lang/String;
        //   679: iconst_1       
        //   680: aaload         
        //   681: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   684: dload           26
        //   686: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   689: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.b:[Ljava/lang/String;
        //   692: iconst_0       
        //   693: aaload         
        //   694: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   697: dload           20
        //   699: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   702: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.b:[Ljava/lang/String;
        //   705: iconst_2       
        //   706: aaload         
        //   707: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   710: dload           18
        //   712: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   715: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   718: lload           7
        //   720: iconst_2       
        //   721: anewarray       Ljava/lang/Object;
        //   724: dup_x2         
        //   725: dup_x2         
        //   726: pop            
        //   727: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   730: iconst_1       
        //   731: swap           
        //   732: aastore        
        //   733: dup_x1         
        //   734: swap           
        //   735: iconst_0       
        //   736: swap           
        //   737: aastore        
        //   738: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_s:([Ljava/lang/Object;)V
        //   741: lload_3        
        //   742: lconst_0       
        //   743: lcmp           
        //   744: ifle            760
        //   747: aload           15
        //   749: ifnonnull       767
        //   752: aload_0        
        //   753: iconst_0       
        //   754: anewarray       Ljava/lang/Object;
        //   757: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.Vulcan_f:([Ljava/lang/Object;)V
        //   760: goto            767
        //   763: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   766: athrow         
        //   767: return         
        //    StackMapTable: 00 39 FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 01 07 00 18 03 49 07 00 18 43 01 50 07 00 18 03 54 07 00 18 43 01 FF 00 01 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 02 01 07 00 3E 48 07 00 18 03 00 51 01 FF 00 CA 00 10 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 00 01 07 00 18 03 59 07 00 18 43 01 47 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 16 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 01 07 00 18 03 4F 07 00 18 43 01 43 07 00 18 FF 00 03 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 02 01 01 44 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 02 01 07 00 3E 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 02 01 07 00 3E 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 30 00 12 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 01 01 03 03 03 01 01 03 00 02 07 00 02 07 00 3E 21 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     102    105    109    Ljava/lang/RuntimeException;
        //  109    123    126    130    Ljava/lang/RuntimeException;
        //  120    148    151    155    Ljava/lang/RuntimeException;
        //  155    163    166    170    Ljava/lang/RuntimeException;
        //  309    389    392    396    Ljava/lang/RuntimeException;
        //  386    419    422    426    Ljava/lang/RuntimeException;
        //  396    431    434    438    Ljava/lang/RuntimeException;
        //  426    439    442    446    Ljava/lang/RuntimeException;
        //  459    470    473    477    Ljava/lang/RuntimeException;
        //  467    490    493    497    Ljava/lang/RuntimeException;
        //  477    498    501    505    Ljava/lang/RuntimeException;
        //  510    524    527    531    Ljava/lang/RuntimeException;
        //  533    547    550    554    Ljava/lang/RuntimeException;
        //  544    560    563    567    Ljava/lang/RuntimeException;
        //  567    581    584    588    Ljava/lang/RuntimeException;
        //  578    594    597    601    Ljava/lang/RuntimeException;
        //  601    609    612    616    Ljava/lang/RuntimeException;
        //  606    628    631    635    Ljava/lang/RuntimeException;
        //  616    658    661    665    Ljava/lang/RuntimeException;
        //  669    760    763    767    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0396:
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
        final int length = (s = "T\ro|\u00147\u0017.T\u0006\u0015\niu\fk\bT\ro|\u00147\u0016I").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 102);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 18;
                                case 1 -> 15;
                                case 2 -> 108;
                                case 3 -> 118;
                                case 4 -> 6;
                                case 5 -> 48;
                                default -> 41;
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
