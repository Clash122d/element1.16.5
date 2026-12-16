// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'A', complexType = "Abilities", description = "Spoofed abilities packets.")
public class BadPacketsA extends AbstractCheck
{
    private int Vulcan_f;
    private static final String[] b;
    
    public BadPacketsA(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          130419034240506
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
        //    48: dup2           
        //    49: ldc2_w          15559015446449
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          105188567876767
        //    59: lxor           
        //    60: lstore          15
        //    62: dup2           
        //    63: ldc2_w          39356691166423
        //    66: lxor           
        //    67: lstore          17
        //    69: pop2           
        //    70: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsZ.Vulcan_m:()Ljava/lang/String;
        //    73: astore          19
        //    75: aload_2        
        //    76: lload           13
        //    78: iconst_1       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x2         
        //    83: dup_x2         
        //    84: pop            
        //    85: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    88: iconst_0       
        //    89: swap           
        //    90: aastore        
        //    91: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan__:([Ljava/lang/Object;)Z
        //    94: aload           19
        //    96: ifnonnull       788
        //    99: ifeq            762
        //   102: goto            109
        //   105: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: aload_0        
        //   110: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/Object;
        //   117: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   120: iconst_0       
        //   121: anewarray       Ljava/lang/Object;
        //   124: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_Z:([Ljava/lang/Object;)Z
        //   127: ifeq            142
        //   130: goto            137
        //   133: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   136: athrow         
        //   137: return         
        //   138: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   141: athrow         
        //   142: new             Lio/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities;
        //   145: dup            
        //   146: aload_2        
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   154: invokespecial   io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   157: astore          20
        //   159: aload_0        
        //   160: iconst_1       
        //   161: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   164: dup            
        //   165: iconst_0       
        //   166: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   169: aastore        
        //   170: lload           9
        //   172: iconst_2       
        //   173: anewarray       Ljava/lang/Object;
        //   176: dup_x2         
        //   177: dup_x2         
        //   178: pop            
        //   179: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   182: iconst_1       
        //   183: swap           
        //   184: aastore        
        //   185: dup_x1         
        //   186: swap           
        //   187: iconst_0       
        //   188: swap           
        //   189: aastore        
        //   190: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_H:([Ljava/lang/Object;)Z
        //   193: istore          21
        //   195: aload_0        
        //   196: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   199: iconst_0       
        //   200: anewarray       Ljava/lang/Object;
        //   203: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_h:([Ljava/lang/Object;)Lorg/bukkit/entity/Player;
        //   206: invokeinterface org/bukkit/entity/Player.getAllowFlight:()Z
        //   211: aload           19
        //   213: lload_3        
        //   214: lconst_0       
        //   215: lcmp           
        //   216: ifle            236
        //   219: ifnonnull       234
        //   222: ifne            757
        //   225: goto            232
        //   228: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   231: athrow         
        //   232: iload           21
        //   234: aload           19
        //   236: lload_3        
        //   237: lconst_0       
        //   238: lcmp           
        //   239: iflt            277
        //   242: ifnonnull       275
        //   245: ifne            757
        //   248: goto            255
        //   251: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   254: athrow         
        //   255: aload_0        
        //   256: iconst_0       
        //   257: anewarray       Ljava/lang/Object;
        //   260: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_A:([Ljava/lang/Object;)I
        //   263: aload_0        
        //   264: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_f:I
        //   267: isub           
        //   268: goto            275
        //   271: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   274: athrow         
        //   275: aload           19
        //   277: ifnonnull       318
        //   280: sipush          200
        //   283: if_icmplt       757
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: aload_0        
        //   294: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   297: iconst_0       
        //   298: anewarray       Ljava/lang/Object;
        //   301: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   304: iconst_0       
        //   305: anewarray       Ljava/lang/Object;
        //   308: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yI:([Ljava/lang/Object;)Z
        //   311: goto            318
        //   314: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   317: athrow         
        //   318: ifeq            324
        //   321: goto            757
        //   324: aload           20
        //   326: lload           17
        //   328: iconst_1       
        //   329: anewarray       Ljava/lang/Object;
        //   332: dup_x2         
        //   333: dup_x2         
        //   334: pop            
        //   335: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   338: iconst_0       
        //   339: swap           
        //   340: aastore        
        //   341: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.Vulcan_M:([Ljava/lang/Object;)Ljava/util/Optional;
        //   344: astore          22
        //   346: iconst_0       
        //   347: anewarray       Ljava/lang/Object;
        //   350: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_i:([Ljava/lang/Object;)Z
        //   353: aload           19
        //   355: lload_3        
        //   356: lconst_0       
        //   357: lcmp           
        //   358: ifle            555
        //   361: ifnonnull       553
        //   364: ifeq            541
        //   367: goto            374
        //   370: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   373: athrow         
        //   374: aload_0        
        //   375: lload_3        
        //   376: lconst_0       
        //   377: lcmp           
        //   378: ifle            523
        //   381: aload           19
        //   383: ifnonnull       523
        //   386: goto            393
        //   389: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: lload_3        
        //   394: lconst_0       
        //   395: lcmp           
        //   396: ifle            516
        //   399: lload           11
        //   401: iconst_1       
        //   402: anewarray       Ljava/lang/Object;
        //   405: dup_x2         
        //   406: dup_x2         
        //   407: pop            
        //   408: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   411: iconst_0       
        //   412: swap           
        //   413: aastore        
        //   414: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_p:([Ljava/lang/Object;)D
        //   417: aload_0        
        //   418: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_A:D
        //   421: dcmpl          
        //   422: ifle            515
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: aload_0        
        //   433: new             Ljava/lang/StringBuilder;
        //   436: dup            
        //   437: invokespecial   java/lang/StringBuilder.<init>:()V
        //   440: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.b:[Ljava/lang/String;
        //   443: iconst_1       
        //   444: aaload         
        //   445: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   448: aload           20
        //   450: lload           15
        //   452: iconst_1       
        //   453: anewarray       Ljava/lang/Object;
        //   456: dup_x2         
        //   457: dup_x2         
        //   458: pop            
        //   459: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   462: iconst_0       
        //   463: swap           
        //   464: aastore        
        //   465: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.Vulcan_B:([Ljava/lang/Object;)Z
        //   468: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   471: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   474: lload           5
        //   476: iconst_2       
        //   477: anewarray       Ljava/lang/Object;
        //   480: dup_x2         
        //   481: dup_x2         
        //   482: pop            
        //   483: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   486: iconst_1       
        //   487: swap           
        //   488: aastore        
        //   489: dup_x1         
        //   490: swap           
        //   491: iconst_0       
        //   492: swap           
        //   493: aastore        
        //   494: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_s:([Ljava/lang/Object;)V
        //   497: aload           19
        //   499: lload_3        
        //   500: lconst_0       
        //   501: lcmp           
        //   502: ifle            759
        //   505: ifnull          757
        //   508: goto            515
        //   511: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   514: athrow         
        //   515: aload_0        
        //   516: goto            523
        //   519: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   522: athrow         
        //   523: iconst_0       
        //   524: anewarray       Ljava/lang/Object;
        //   527: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_f:([Ljava/lang/Object;)V
        //   530: aload           19
        //   532: lload_3        
        //   533: lconst_0       
        //   534: lcmp           
        //   535: iflt            759
        //   538: ifnull          757
        //   541: aload           22
        //   543: invokevirtual   java/util/Optional.isPresent:()Z
        //   546: goto            553
        //   549: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   552: athrow         
        //   553: aload           19
        //   555: lload_3        
        //   556: lconst_0       
        //   557: lcmp           
        //   558: iflt            600
        //   561: ifnonnull       592
        //   564: ifeq            757
        //   567: goto            574
        //   570: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   573: athrow         
        //   574: aload           22
        //   576: invokevirtual   java/util/Optional.get:()Ljava/lang/Object;
        //   579: checkcast       Ljava/lang/Boolean;
        //   582: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   585: goto            592
        //   588: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   591: athrow         
        //   592: lload_3        
        //   593: lconst_0       
        //   594: lcmp           
        //   595: iflt            656
        //   598: aload           19
        //   600: ifnonnull       656
        //   603: ifeq            757
        //   606: goto            613
        //   609: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   612: athrow         
        //   613: aload_0        
        //   614: aload           19
        //   616: ifnonnull       750
        //   619: goto            626
        //   622: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   625: athrow         
        //   626: lload           11
        //   628: iconst_1       
        //   629: anewarray       Ljava/lang/Object;
        //   632: dup_x2         
        //   633: dup_x2         
        //   634: pop            
        //   635: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   638: iconst_0       
        //   639: swap           
        //   640: aastore        
        //   641: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_p:([Ljava/lang/Object;)D
        //   644: aload_0        
        //   645: getfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_A:D
        //   648: dcmpl          
        //   649: goto            656
        //   652: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   655: athrow         
        //   656: ifle            742
        //   659: aload_0        
        //   660: new             Ljava/lang/StringBuilder;
        //   663: dup            
        //   664: invokespecial   java/lang/StringBuilder.<init>:()V
        //   667: getstatic       me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.b:[Ljava/lang/String;
        //   670: iconst_0       
        //   671: aaload         
        //   672: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   675: aload           20
        //   677: lload           17
        //   679: iconst_1       
        //   680: anewarray       Ljava/lang/Object;
        //   683: dup_x2         
        //   684: dup_x2         
        //   685: pop            
        //   686: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   689: iconst_0       
        //   690: swap           
        //   691: aastore        
        //   692: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/abilities/WrappedPacketInAbilities.Vulcan_M:([Ljava/lang/Object;)Ljava/util/Optional;
        //   695: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   698: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   701: lload           5
        //   703: iconst_2       
        //   704: anewarray       Ljava/lang/Object;
        //   707: dup_x2         
        //   708: dup_x2         
        //   709: pop            
        //   710: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   713: iconst_1       
        //   714: swap           
        //   715: aastore        
        //   716: dup_x1         
        //   717: swap           
        //   718: iconst_0       
        //   719: swap           
        //   720: aastore        
        //   721: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_s:([Ljava/lang/Object;)V
        //   724: aload           19
        //   726: lload_3        
        //   727: lconst_0       
        //   728: lcmp           
        //   729: ifle            759
        //   732: ifnull          757
        //   735: goto            742
        //   738: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   741: athrow         
        //   742: aload_0        
        //   743: goto            750
        //   746: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   749: athrow         
        //   750: iconst_0       
        //   751: anewarray       Ljava/lang/Object;
        //   754: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_f:([Ljava/lang/Object;)V
        //   757: aload           19
        //   759: ifnull          810
        //   762: aload_2        
        //   763: lload           7
        //   765: iconst_1       
        //   766: anewarray       Ljava/lang/Object;
        //   769: dup_x2         
        //   770: dup_x2         
        //   771: pop            
        //   772: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   775: iconst_0       
        //   776: swap           
        //   777: aastore        
        //   778: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_V:([Ljava/lang/Object;)Z
        //   781: goto            788
        //   784: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   787: athrow         
        //   788: ifeq            810
        //   791: aload_0        
        //   792: aload_0        
        //   793: iconst_0       
        //   794: anewarray       Ljava/lang/Object;
        //   797: invokevirtual   me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_A:([Ljava/lang/Object;)I
        //   800: putfield        me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.Vulcan_f:I
        //   803: goto            810
        //   806: invokestatic    me/frep/vulcan/spigot/check/impl/player/badpackets/BadPacketsA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   809: athrow         
        //   810: return         
        //    StackMapTable: 00 39 FF 00 69 00 0C 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 00 01 07 00 1A 03 57 07 00 1A 03 40 07 00 1A 03 FF 00 55 00 0E 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 07 00 58 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 07 00 58 01 00 02 01 07 00 44 4E 07 00 1A 03 4F 07 00 1A 43 01 FF 00 01 00 0E 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 07 00 58 01 00 02 01 07 00 44 4B 07 00 1A 03 54 07 00 1A 43 01 05 FF 00 2D 00 0F 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 07 00 58 01 07 00 86 00 01 07 00 1A 03 4E 07 00 1A 43 07 00 02 62 07 00 1A 03 F7 00 4E 07 00 1A 03 40 07 00 02 42 07 00 1A 43 07 00 02 11 47 07 00 1A 43 01 FF 00 01 00 0F 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 07 00 58 01 07 00 86 00 02 01 07 00 44 4E 07 00 1A 03 4D 07 00 1A 43 01 FF 00 07 00 0F 07 00 02 07 00 42 07 00 22 04 04 04 04 04 04 04 04 07 00 44 07 00 58 01 07 00 86 00 02 01 07 00 44 48 07 00 1A 03 48 07 00 1A 43 07 00 02 59 07 00 1A 43 01 F7 00 51 07 00 1A 03 43 07 00 1A 43 07 00 02 FA 00 06 41 07 00 44 F9 00 02 55 07 00 1A 43 01 51 07 00 1A 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  75     102    105    109    Ljava/lang/RuntimeException;
        //  99     130    133    137    Ljava/lang/RuntimeException;
        //  109    138    138    142    Ljava/lang/RuntimeException;
        //  195    225    228    232    Ljava/lang/RuntimeException;
        //  234    248    251    255    Ljava/lang/RuntimeException;
        //  245    268    271    275    Ljava/lang/RuntimeException;
        //  275    286    289    293    Ljava/lang/RuntimeException;
        //  280    311    314    318    Ljava/lang/RuntimeException;
        //  346    367    370    374    Ljava/lang/RuntimeException;
        //  364    386    389    393    Ljava/lang/RuntimeException;
        //  374    425    428    432    Ljava/lang/RuntimeException;
        //  393    508    511    515    Ljava/lang/RuntimeException;
        //  432    516    519    523    Ljava/lang/RuntimeException;
        //  523    546    549    553    Ljava/lang/RuntimeException;
        //  553    567    570    574    Ljava/lang/RuntimeException;
        //  564    585    588    592    Ljava/lang/RuntimeException;
        //  592    606    609    613    Ljava/lang/RuntimeException;
        //  603    619    622    626    Ljava/lang/RuntimeException;
        //  613    649    652    656    Ljava/lang/RuntimeException;
        //  656    735    738    742    Ljava/lang/RuntimeException;
        //  659    743    746    750    Ljava/lang/RuntimeException;
        //  757    781    784    788    Ljava/lang/RuntimeException;
        //  788    803    806    810    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0109:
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "\u000fgs\u0019:\bH\u0005gu\t7\u00184\u0007\u000fgc\u0017<\u001b4").length();
        int char1 = 14;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 24);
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
                                case 0 -> 113;
                                case 1 -> 19;
                                case 2 -> 2;
                                case 3 -> 102;
                                case 4 -> 74;
                                case 5 -> 100;
                                default -> 17;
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
