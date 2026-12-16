// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'G', complexType = "Invalid X/Z movement", description = "Impossible X/Z change.")
public class InvalidG extends AbstractCheck
{
    private static final String[] b;
    
    public InvalidG(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          487416504364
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
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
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
        //    82: ifnonnull       122
        //    85: ifeq            797
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: aload           15
        //    98: ifnonnull       126
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_0       
        //   109: anewarray       Ljava/lang/Object;
        //   112: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_i:([Ljava/lang/Object;)Z
        //   115: goto            122
        //   118: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: ifne            797
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   143: dstore          16
        //   145: aload_0        
        //   146: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   149: lload           5
        //   151: dup2_x1        
        //   152: pop2           
        //   153: fconst_1       
        //   154: iconst_3       
        //   155: anewarray       Ljava/lang/Object;
        //   158: dup_x1         
        //   159: swap           
        //   160: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   163: iconst_2       
        //   164: swap           
        //   165: aastore        
        //   166: dup_x1         
        //   167: swap           
        //   168: iconst_1       
        //   169: swap           
        //   170: aastore        
        //   171: dup_x2         
        //   172: dup_x2         
        //   173: pop            
        //   174: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   177: iconst_0       
        //   178: swap           
        //   179: aastore        
        //   180: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   183: f2d            
        //   184: dstore          18
        //   186: aload_0        
        //   187: iconst_1       
        //   188: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   191: dup            
        //   192: iconst_0       
        //   193: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   196: aastore        
        //   197: lload           11
        //   199: iconst_2       
        //   200: anewarray       Ljava/lang/Object;
        //   203: dup_x2         
        //   204: dup_x2         
        //   205: pop            
        //   206: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   209: iconst_1       
        //   210: swap           
        //   211: aastore        
        //   212: dup_x1         
        //   213: swap           
        //   214: iconst_0       
        //   215: swap           
        //   216: aastore        
        //   217: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_H:([Ljava/lang/Object;)Z
        //   220: aload           15
        //   222: ifnonnull       372
        //   225: ifeq            258
        //   228: goto            235
        //   231: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   234: athrow         
        //   235: dload           18
        //   237: aload_0        
        //   238: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   241: iconst_0       
        //   242: anewarray       Ljava/lang/Object;
        //   245: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   248: iconst_0       
        //   249: anewarray       Ljava/lang/Object;
        //   252: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_s:([Ljava/lang/Object;)D
        //   255: dadd           
        //   256: dstore          18
        //   258: aload_0        
        //   259: bipush          13
        //   261: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   264: dup            
        //   265: iconst_0       
        //   266: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   269: aastore        
        //   270: dup            
        //   271: iconst_1       
        //   272: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_FLY_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   275: aastore        
        //   276: dup            
        //   277: iconst_2       
        //   278: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   281: aastore        
        //   282: dup            
        //   283: iconst_3       
        //   284: getstatic       me/frep/vulcan/spigot/Vulcan_D.FISHING_ROD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   287: aastore        
        //   288: dup            
        //   289: iconst_4       
        //   290: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   293: aastore        
        //   294: dup            
        //   295: iconst_5       
        //   296: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   299: aastore        
        //   300: dup            
        //   301: bipush          6
        //   303: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   306: aastore        
        //   307: dup            
        //   308: bipush          7
        //   310: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   313: aastore        
        //   314: dup            
        //   315: bipush          8
        //   317: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   320: aastore        
        //   321: dup            
        //   322: bipush          9
        //   324: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   327: aastore        
        //   328: dup            
        //   329: bipush          10
        //   331: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   334: aastore        
        //   335: dup            
        //   336: bipush          11
        //   338: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   341: aastore        
        //   342: dup            
        //   343: bipush          12
        //   345: getstatic       me/frep/vulcan/spigot/Vulcan_D.AROUND_SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   348: aastore        
        //   349: lload           11
        //   351: iconst_2       
        //   352: anewarray       Ljava/lang/Object;
        //   355: dup_x2         
        //   356: dup_x2         
        //   357: pop            
        //   358: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   361: iconst_1       
        //   362: swap           
        //   363: aastore        
        //   364: dup_x1         
        //   365: swap           
        //   366: iconst_0       
        //   367: swap           
        //   368: aastore        
        //   369: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_H:([Ljava/lang/Object;)Z
        //   372: istore          20
        //   374: aload_0        
        //   375: iconst_1       
        //   376: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   379: dup            
        //   380: iconst_0       
        //   381: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   384: aastore        
        //   385: lload           11
        //   387: iconst_2       
        //   388: anewarray       Ljava/lang/Object;
        //   391: dup_x2         
        //   392: dup_x2         
        //   393: pop            
        //   394: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   397: iconst_1       
        //   398: swap           
        //   399: aastore        
        //   400: dup_x1         
        //   401: swap           
        //   402: iconst_0       
        //   403: swap           
        //   404: aastore        
        //   405: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_H:([Ljava/lang/Object;)Z
        //   408: aload           15
        //   410: lload_3        
        //   411: lconst_0       
        //   412: lcmp           
        //   413: ifle            456
        //   416: ifnonnull       454
        //   419: ifeq            473
        //   422: goto            429
        //   425: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   428: athrow         
        //   429: aload_0        
        //   430: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   433: iconst_0       
        //   434: anewarray       Ljava/lang/Object;
        //   437: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   440: iconst_0       
        //   441: anewarray       Ljava/lang/Object;
        //   444: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yI:([Ljava/lang/Object;)Z
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: aload           15
        //   456: ifnonnull       470
        //   459: ifne            473
        //   462: goto            469
        //   465: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   468: athrow         
        //   469: iconst_1       
        //   470: goto            474
        //   473: iconst_0       
        //   474: istore          21
        //   476: aload_0        
        //   477: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   480: iconst_0       
        //   481: anewarray       Ljava/lang/Object;
        //   484: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   487: iconst_0       
        //   488: anewarray       Ljava/lang/Object;
        //   491: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)F
        //   494: ldc             0.11
        //   496: fcmpl          
        //   497: aload           15
        //   499: ifnonnull       513
        //   502: ifle            516
        //   505: goto            512
        //   508: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   511: athrow         
        //   512: iconst_1       
        //   513: goto            517
        //   516: iconst_0       
        //   517: istore          22
        //   519: dload           18
        //   521: dconst_1       
        //   522: dcmpg          
        //   523: aload           15
        //   525: lload_3        
        //   526: lconst_0       
        //   527: lcmp           
        //   528: ifle            551
        //   531: ifnonnull       549
        //   534: ifge            547
        //   537: goto            544
        //   540: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   543: athrow         
        //   544: dconst_1       
        //   545: dstore          18
        //   547: iload           21
        //   549: aload           15
        //   551: lload_3        
        //   552: lconst_0       
        //   553: lcmp           
        //   554: iflt            574
        //   557: ifnonnull       572
        //   560: ifeq            782
        //   563: goto            570
        //   566: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   569: athrow         
        //   570: iload           20
        //   572: aload           15
        //   574: lload_3        
        //   575: lconst_0       
        //   576: lcmp           
        //   577: iflt            607
        //   580: ifnonnull       605
        //   583: ifne            782
        //   586: goto            593
        //   589: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   592: athrow         
        //   593: dload           16
        //   595: dload           18
        //   597: dcmpl          
        //   598: goto            605
        //   601: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   604: athrow         
        //   605: aload           15
        //   607: lload_3        
        //   608: lconst_0       
        //   609: lcmp           
        //   610: ifle            630
        //   613: ifnonnull       628
        //   616: ifle            782
        //   619: goto            626
        //   622: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   625: athrow         
        //   626: iload           22
        //   628: aload           15
        //   630: ifnonnull       692
        //   633: ifne            782
        //   636: goto            643
        //   639: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   642: athrow         
        //   643: aload_0        
        //   644: aload           15
        //   646: lload_3        
        //   647: lconst_0       
        //   648: lcmp           
        //   649: ifle            768
        //   652: ifnonnull       696
        //   655: goto            662
        //   658: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   661: athrow         
        //   662: lload           13
        //   664: iconst_1       
        //   665: anewarray       Ljava/lang/Object;
        //   668: dup_x2         
        //   669: dup_x2         
        //   670: pop            
        //   671: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   674: iconst_0       
        //   675: swap           
        //   676: aastore        
        //   677: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_p:([Ljava/lang/Object;)D
        //   680: aload_0        
        //   681: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_A:D
        //   684: dcmpl          
        //   685: goto            692
        //   688: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   691: athrow         
        //   692: ifle            797
        //   695: aload_0        
        //   696: new             Ljava/lang/StringBuilder;
        //   699: dup            
        //   700: invokespecial   java/lang/StringBuilder.<init>:()V
        //   703: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.b:[Ljava/lang/String;
        //   706: iconst_1       
        //   707: aaload         
        //   708: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   711: dload           16
        //   713: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   716: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.b:[Ljava/lang/String;
        //   719: iconst_0       
        //   720: aaload         
        //   721: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   724: aload_0        
        //   725: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   728: iconst_0       
        //   729: anewarray       Ljava/lang/Object;
        //   732: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   735: iconst_0       
        //   736: anewarray       Ljava/lang/Object;
        //   739: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_L:([Ljava/lang/Object;)I
        //   742: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   745: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   748: lload           7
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
        //   768: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_s:([Ljava/lang/Object;)V
        //   771: lload_3        
        //   772: lconst_0       
        //   773: lcmp           
        //   774: ifle            790
        //   777: aload           15
        //   779: ifnull          797
        //   782: aload_0        
        //   783: iconst_0       
        //   784: anewarray       Ljava/lang/Object;
        //   787: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.Vulcan_f:([Ljava/lang/Object;)V
        //   790: goto            797
        //   793: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   796: athrow         
        //   797: return         
        //    StackMapTable: 00 38 FF 00 5B 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 68 00 0C 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 00 01 07 00 18 03 16 F7 00 71 01 FF 00 34 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 00 01 07 00 18 03 54 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 00 02 01 07 00 3E 48 07 00 18 03 40 01 02 40 01 FF 00 21 00 0E 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 00 01 07 00 18 03 40 01 02 40 01 FF 00 16 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 01 00 01 07 00 18 03 02 41 01 FF 00 01 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 01 00 02 01 07 00 3E 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 01 00 02 01 07 00 3E 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 47 00 0F 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 03 03 01 01 01 00 02 07 00 02 07 00 3C 0D 07 42 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3C 07 00 20 04 04 04 04 04 04 07 00 3E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     101    104    108    Ljava/lang/RuntimeException;
        //  95     115    118    122    Ljava/lang/RuntimeException;
        //  186    228    231    235    Ljava/lang/RuntimeException;
        //  374    422    425    429    Ljava/lang/RuntimeException;
        //  419    447    450    454    Ljava/lang/RuntimeException;
        //  454    462    465    469    Ljava/lang/RuntimeException;
        //  476    505    508    512    Ljava/lang/RuntimeException;
        //  519    537    540    544    Ljava/lang/RuntimeException;
        //  549    563    566    570    Ljava/lang/RuntimeException;
        //  572    586    589    593    Ljava/lang/RuntimeException;
        //  583    598    601    605    Ljava/lang/RuntimeException;
        //  605    619    622    626    Ljava/lang/RuntimeException;
        //  628    636    639    643    Ljava/lang/RuntimeException;
        //  633    655    658    662    Ljava/lang/RuntimeException;
        //  643    685    688    692    Ljava/lang/RuntimeException;
        //  696    790    793    797    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
        final int length = (s = "\\^\u0003)M\\7\b\u0018O\u0006>GwPA").length();
        int char1 = 7;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 49);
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
                                case 0 -> 77;
                                case 1 -> 27;
                                case 2 -> 91;
                                case 3 -> 123;
                                case 4 -> 23;
                                case 5 -> 30;
                                default -> 59;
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
