// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.groundspoof;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Ground Spoof", type = 'C', complexType = "Spoof", description = "Spoofed OnGround value.")
public class GroundSpoofC extends AbstractCheck
{
    private static AbstractCheck[] Vulcan__;
    private static final String[] b;
    
    public GroundSpoofC(final Vulcan_eR vulcan_eR) {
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_H:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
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
        //    78: ifeq            688
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_n:([Ljava/lang/Object;)Z
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: aload           13
        //   105: ifnonnull       143
        //   108: ifne            688
        //   111: goto            118
        //   114: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: aload_0        
        //   119: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_q:([Ljava/lang/Object;)I
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: istore          14
        //   145: aload_0        
        //   146: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   156: iconst_0       
        //   157: anewarray       Ljava/lang/Object;
        //   160: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   163: dstore          15
        //   165: aload_0        
        //   166: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   176: iconst_0       
        //   177: anewarray       Ljava/lang/Object;
        //   180: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //   183: aload           13
        //   185: ifnonnull       208
        //   188: bipush          40
        //   190: if_icmpge       211
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: iconst_1       
        //   201: goto            208
        //   204: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   207: athrow         
        //   208: goto            212
        //   211: iconst_0       
        //   212: istore          17
        //   214: aload_0        
        //   215: bipush          27
        //   217: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   220: dup            
        //   221: iconst_0       
        //   222: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   225: aastore        
        //   226: dup            
        //   227: iconst_1       
        //   228: getstatic       me/frep/vulcan/spigot/Vulcan_D.ANVIL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   231: aastore        
        //   232: dup            
        //   233: iconst_2       
        //   234: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   237: aastore        
        //   238: dup            
        //   239: iconst_3       
        //   240: getstatic       me/frep/vulcan/spigot/Vulcan_D.WATERLOGGED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   243: aastore        
        //   244: dup            
        //   245: iconst_4       
        //   246: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   249: aastore        
        //   250: dup            
        //   251: iconst_5       
        //   252: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   255: aastore        
        //   256: dup            
        //   257: bipush          6
        //   259: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   262: aastore        
        //   263: dup            
        //   264: bipush          7
        //   266: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   269: aastore        
        //   270: dup            
        //   271: bipush          8
        //   273: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIMBABLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   276: aastore        
        //   277: dup            
        //   278: bipush          9
        //   280: getstatic       me/frep/vulcan/spigot/Vulcan_D.LILY_PAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   283: aastore        
        //   284: dup            
        //   285: bipush          10
        //   287: getstatic       me/frep/vulcan/spigot/Vulcan_D.SNOW:Lme/frep/vulcan/spigot/Vulcan_D;
        //   290: aastore        
        //   291: dup            
        //   292: bipush          11
        //   294: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   297: aastore        
        //   298: dup            
        //   299: bipush          12
        //   301: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   304: aastore        
        //   305: dup            
        //   306: bipush          13
        //   308: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   311: aastore        
        //   312: dup            
        //   313: bipush          14
        //   315: getstatic       me/frep/vulcan/spigot/Vulcan_D.NEAR_GROUND:Lme/frep/vulcan/spigot/Vulcan_D;
        //   318: aastore        
        //   319: dup            
        //   320: bipush          15
        //   322: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   325: aastore        
        //   326: dup            
        //   327: bipush          16
        //   329: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   332: aastore        
        //   333: dup            
        //   334: bipush          17
        //   336: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   339: aastore        
        //   340: dup            
        //   341: bipush          18
        //   343: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   346: aastore        
        //   347: dup            
        //   348: bipush          19
        //   350: getstatic       me/frep/vulcan/spigot/Vulcan_D.HONEY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   353: aastore        
        //   354: dup            
        //   355: bipush          20
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   360: aastore        
        //   361: dup            
        //   362: bipush          21
        //   364: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   367: aastore        
        //   368: dup            
        //   369: bipush          22
        //   371: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   374: aastore        
        //   375: dup            
        //   376: bipush          23
        //   378: getstatic       me/frep/vulcan/spigot/Vulcan_D.VOID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   381: aastore        
        //   382: dup            
        //   383: bipush          24
        //   385: getstatic       me/frep/vulcan/spigot/Vulcan_D.CANCELLED_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   388: aastore        
        //   389: dup            
        //   390: bipush          25
        //   392: getstatic       me/frep/vulcan/spigot/Vulcan_D.PLACED_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   395: aastore        
        //   396: dup            
        //   397: bipush          26
        //   399: getstatic       me/frep/vulcan/spigot/Vulcan_D.BLOCK_PLACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   402: aastore        
        //   403: lload           9
        //   405: iconst_2       
        //   406: anewarray       Ljava/lang/Object;
        //   409: dup_x2         
        //   410: dup_x2         
        //   411: pop            
        //   412: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   415: iconst_1       
        //   416: swap           
        //   417: aastore        
        //   418: dup_x1         
        //   419: swap           
        //   420: iconst_0       
        //   421: swap           
        //   422: aastore        
        //   423: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_H:([Ljava/lang/Object;)Z
        //   426: istore          18
        //   428: dload           15
        //   430: ldc2_w          -0.5
        //   433: dcmpg          
        //   434: aload           13
        //   436: lload_3        
        //   437: lconst_0       
        //   438: lcmp           
        //   439: ifle            459
        //   442: ifnonnull       457
        //   445: ifge            484
        //   448: goto            455
        //   451: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   454: athrow         
        //   455: iload           14
        //   457: aload           13
        //   459: ifnonnull       481
        //   462: iconst_5       
        //   463: if_icmpge       484
        //   466: goto            473
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: iconst_1       
        //   474: goto            481
        //   477: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   480: athrow         
        //   481: goto            485
        //   484: iconst_0       
        //   485: istore          19
        //   487: iload           19
        //   489: aload           13
        //   491: lload_3        
        //   492: lconst_0       
        //   493: lcmp           
        //   494: iflt            514
        //   497: ifnonnull       512
        //   500: ifeq            673
        //   503: goto            510
        //   506: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   509: athrow         
        //   510: iload           18
        //   512: aload           13
        //   514: lload_3        
        //   515: lconst_0       
        //   516: lcmp           
        //   517: iflt            537
        //   520: ifnonnull       535
        //   523: ifne            673
        //   526: goto            533
        //   529: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   532: athrow         
        //   533: iload           17
        //   535: aload           13
        //   537: ifnonnull       599
        //   540: ifne            673
        //   543: goto            550
        //   546: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   549: athrow         
        //   550: aload_0        
        //   551: aload           13
        //   553: lload_3        
        //   554: lconst_0       
        //   555: lcmp           
        //   556: ifle            659
        //   559: ifnonnull       603
        //   562: goto            569
        //   565: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   568: athrow         
        //   569: lload           11
        //   571: iconst_1       
        //   572: anewarray       Ljava/lang/Object;
        //   575: dup_x2         
        //   576: dup_x2         
        //   577: pop            
        //   578: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   581: iconst_0       
        //   582: swap           
        //   583: aastore        
        //   584: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_p:([Ljava/lang/Object;)D
        //   587: aload_0        
        //   588: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_A:D
        //   591: dcmpl          
        //   592: goto            599
        //   595: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   598: athrow         
        //   599: ifle            688
        //   602: aload_0        
        //   603: new             Ljava/lang/StringBuilder;
        //   606: dup            
        //   607: invokespecial   java/lang/StringBuilder.<init>:()V
        //   610: getstatic       me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.b:[Ljava/lang/String;
        //   613: iconst_0       
        //   614: aaload         
        //   615: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   618: dload           15
        //   620: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   623: getstatic       me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.b:[Ljava/lang/String;
        //   626: iconst_1       
        //   627: aaload         
        //   628: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   631: iload           14
        //   633: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   636: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   639: lload           5
        //   641: iconst_2       
        //   642: anewarray       Ljava/lang/Object;
        //   645: dup_x2         
        //   646: dup_x2         
        //   647: pop            
        //   648: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   651: iconst_1       
        //   652: swap           
        //   653: aastore        
        //   654: dup_x1         
        //   655: swap           
        //   656: iconst_0       
        //   657: swap           
        //   658: aastore        
        //   659: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_s:([Ljava/lang/Object;)V
        //   662: lload_3        
        //   663: lconst_0       
        //   664: lcmp           
        //   665: ifle            681
        //   668: aload           13
        //   670: ifnull          688
        //   673: aload_0        
        //   674: iconst_0       
        //   675: anewarray       Ljava/lang/Object;
        //   678: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.Vulcan_f:([Ljava/lang/Object;)V
        //   681: goto            688
        //   684: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   687: athrow         
        //   688: return         
        //    StackMapTable: 00 2C FF 00 54 00 09 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 00 01 07 00 1A 03 4A 07 00 1A 43 01 4A 07 00 1A 03 54 07 00 1A 43 01 FF 00 34 00 0B 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 00 01 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 EE 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 01 01 00 02 01 07 00 3B 49 07 00 1A 03 43 07 00 1A 43 01 02 40 01 FF 00 14 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 01 01 01 00 02 01 07 00 3B 4E 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 01 01 01 00 02 01 07 00 3B 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 37 00 0E 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 01 03 01 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3A 07 00 22 04 04 04 04 04 07 00 3B 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    111    114    118    Ljava/lang/RuntimeException;
        //  108    136    139    143    Ljava/lang/RuntimeException;
        //  165    193    196    200    Ljava/lang/RuntimeException;
        //  188    201    204    208    Ljava/lang/RuntimeException;
        //  428    448    451    455    Ljava/lang/RuntimeException;
        //  457    466    469    473    Ljava/lang/RuntimeException;
        //  462    474    477    481    Ljava/lang/RuntimeException;
        //  487    503    506    510    Ljava/lang/RuntimeException;
        //  512    526    529    533    Ljava/lang/RuntimeException;
        //  535    543    546    550    Ljava/lang/RuntimeException;
        //  540    562    565    569    Ljava/lang/RuntimeException;
        //  550    592    595    599    Ljava/lang/RuntimeException;
        //  603    681    684    688    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0550:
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
    
    public static void Vulcan_C(final AbstractCheck[] vulcan__) {
        GroundSpoofC.Vulcan__ = vulcan__;
    }
    
    public static AbstractCheck[] Vulcan_H() {
        return GroundSpoofC.Vulcan__;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final AbstractCheck[] array = null;
        final String s;
        final int length = (s = "Ux\u0010!\u007fp`\n\u0011|\u0015'J@>ZnA").length();
        int char1 = 7;
        int index = -1;
        Vulcan_C(array);
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 83);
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
                                case 0 -> 98;
                                case 1 -> 78;
                                case 2 -> 47;
                                case 3 -> 6;
                                case 4 -> 77;
                                case 5 -> 122;
                                default -> 14;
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
