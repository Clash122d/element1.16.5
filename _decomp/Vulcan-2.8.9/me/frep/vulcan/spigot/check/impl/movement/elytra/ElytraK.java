// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'K', complexType = "Acceleration", description = "Accelerating while ascending.")
public class ElytraK extends AbstractCheck
{
    private static final String[] b;
    
    public ElytraK(final Vulcan_eR vulcan_eR) {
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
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
        //    77: ifnull          105
        //    80: ifeq            690
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            142
        //   113: ifnull          140
        //   116: ifne            690
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           13
        //   142: ifnull          192
        //   145: ifne            195
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_0        
        //   156: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   159: aload           13
        //   161: ifnull          200
        //   164: goto            171
        //   167: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: ifne            196
        //   195: return         
        //   196: aload_0        
        //   197: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   200: iconst_0       
        //   201: anewarray       Ljava/lang/Object;
        //   204: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   207: iconst_0       
        //   208: anewarray       Ljava/lang/Object;
        //   211: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   214: dstore          14
        //   216: aload_0        
        //   217: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   220: iconst_0       
        //   221: anewarray       Ljava/lang/Object;
        //   224: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   227: iconst_0       
        //   228: anewarray       Ljava/lang/Object;
        //   231: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   234: dstore          16
        //   236: aload_0        
        //   237: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   240: iconst_0       
        //   241: anewarray       Ljava/lang/Object;
        //   244: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   247: iconst_0       
        //   248: anewarray       Ljava/lang/Object;
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   254: dstore          18
        //   256: dload           16
        //   258: dload           18
        //   260: dsub           
        //   261: dstore          20
        //   263: aload_0        
        //   264: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   267: iconst_0       
        //   268: anewarray       Ljava/lang/Object;
        //   271: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   274: iconst_0       
        //   275: anewarray       Ljava/lang/Object;
        //   278: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_O:([Ljava/lang/Object;)I
        //   281: istore          22
        //   283: dload           14
        //   285: dconst_0       
        //   286: dcmpl          
        //   287: aload           13
        //   289: ifnull          303
        //   292: ifle            306
        //   295: goto            302
        //   298: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   301: athrow         
        //   302: iconst_1       
        //   303: goto            307
        //   306: iconst_0       
        //   307: istore          23
        //   309: dload           20
        //   311: ldc2_w          0.005
        //   314: dcmpl          
        //   315: aload           13
        //   317: ifnull          331
        //   320: ifle            334
        //   323: goto            330
        //   326: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   329: athrow         
        //   330: iconst_1       
        //   331: goto            335
        //   334: iconst_0       
        //   335: istore          24
        //   337: aload_0        
        //   338: bipush          9
        //   340: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   343: dup            
        //   344: iconst_0       
        //   345: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   348: aastore        
        //   349: dup            
        //   350: iconst_1       
        //   351: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   354: aastore        
        //   355: dup            
        //   356: iconst_2       
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   360: aastore        
        //   361: dup            
        //   362: iconst_3       
        //   363: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   366: aastore        
        //   367: dup            
        //   368: iconst_4       
        //   369: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   372: aastore        
        //   373: dup            
        //   374: iconst_5       
        //   375: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   378: aastore        
        //   379: dup            
        //   380: bipush          6
        //   382: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   385: aastore        
        //   386: dup            
        //   387: bipush          7
        //   389: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   392: aastore        
        //   393: dup            
        //   394: bipush          8
        //   396: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   399: aastore        
        //   400: lload           9
        //   402: iconst_2       
        //   403: anewarray       Ljava/lang/Object;
        //   406: dup_x2         
        //   407: dup_x2         
        //   408: pop            
        //   409: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   412: iconst_1       
        //   413: swap           
        //   414: aastore        
        //   415: dup_x1         
        //   416: swap           
        //   417: iconst_0       
        //   418: swap           
        //   419: aastore        
        //   420: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_H:([Ljava/lang/Object;)Z
        //   423: istore          25
        //   425: dload           16
        //   427: ldc2_w          0.3
        //   430: dcmpl          
        //   431: aload           13
        //   433: lload_2        
        //   434: lconst_0       
        //   435: lcmp           
        //   436: iflt            456
        //   439: ifnull          454
        //   442: ifle            675
        //   445: goto            452
        //   448: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   451: athrow         
        //   452: iload           23
        //   454: aload           13
        //   456: lload_2        
        //   457: lconst_0       
        //   458: lcmp           
        //   459: iflt            479
        //   462: ifnull          477
        //   465: ifeq            675
        //   468: goto            475
        //   471: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   474: athrow         
        //   475: iload           24
        //   477: aload           13
        //   479: lload_2        
        //   480: lconst_0       
        //   481: lcmp           
        //   482: ifle            502
        //   485: ifnull          500
        //   488: ifeq            675
        //   491: goto            498
        //   494: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   497: athrow         
        //   498: iload           25
        //   500: aload           13
        //   502: lload_2        
        //   503: lconst_0       
        //   504: lcmp           
        //   505: iflt            525
        //   508: ifnull          523
        //   511: ifne            675
        //   514: goto            521
        //   517: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: iload           22
        //   523: aload           13
        //   525: ifnull          588
        //   528: iconst_5       
        //   529: if_icmple       675
        //   532: goto            539
        //   535: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   538: athrow         
        //   539: aload_0        
        //   540: aload           13
        //   542: lload_2        
        //   543: lconst_0       
        //   544: lcmp           
        //   545: iflt            641
        //   548: ifnull          592
        //   551: goto            558
        //   554: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   557: athrow         
        //   558: lload           11
        //   560: iconst_1       
        //   561: anewarray       Ljava/lang/Object;
        //   564: dup_x2         
        //   565: dup_x2         
        //   566: pop            
        //   567: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   570: iconst_0       
        //   571: swap           
        //   572: aastore        
        //   573: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_p:([Ljava/lang/Object;)D
        //   576: aload_0        
        //   577: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_A:D
        //   580: dcmpl          
        //   581: goto            588
        //   584: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   587: athrow         
        //   588: ifle            690
        //   591: aload_0        
        //   592: new             Ljava/lang/StringBuilder;
        //   595: dup            
        //   596: invokespecial   java/lang/StringBuilder.<init>:()V
        //   599: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.b:[Ljava/lang/String;
        //   602: iconst_0       
        //   603: aaload         
        //   604: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   607: dload           16
        //   609: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   612: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.b:[Ljava/lang/String;
        //   615: iconst_2       
        //   616: aaload         
        //   617: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   620: iload           24
        //   622: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   625: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.b:[Ljava/lang/String;
        //   628: iconst_1       
        //   629: aaload         
        //   630: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   633: iload           22
        //   635: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   638: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   641: lload           5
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
        //   661: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_s:([Ljava/lang/Object;)V
        //   664: lload_2        
        //   665: lconst_0       
        //   666: lcmp           
        //   667: iflt            683
        //   670: aload           13
        //   672: ifnonnull       690
        //   675: aload_0        
        //   676: iconst_0       
        //   677: anewarray       Ljava/lang/Object;
        //   680: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.Vulcan_f:([Ljava/lang/Object;)V
        //   683: goto            690
        //   686: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraK.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   689: athrow         
        //   690: return         
        //    StackMapTable: 00 38 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 49 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 02 01 07 00 3C 48 07 00 18 03 4B 07 00 18 43 07 00 4D 50 07 00 18 43 01 02 00 43 07 00 4D FF 00 61 00 0E 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 00 01 07 00 18 03 40 01 02 40 01 FF 00 12 00 0F 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 00 01 07 00 18 03 40 01 02 40 01 FF 00 70 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 01 01 00 02 01 07 00 3C 49 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 30 00 11 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 03 03 01 01 01 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    119    122    126    Ljava/lang/RuntimeException;
        //  116    133    136    140    Ljava/lang/RuntimeException;
        //  140    148    151    155    Ljava/lang/RuntimeException;
        //  145    164    167    171    Ljava/lang/RuntimeException;
        //  155    185    188    192    Ljava/lang/RuntimeException;
        //  283    295    298    302    Ljava/lang/RuntimeException;
        //  309    323    326    330    Ljava/lang/RuntimeException;
        //  425    445    448    452    Ljava/lang/RuntimeException;
        //  454    468    471    475    Ljava/lang/RuntimeException;
        //  477    491    494    498    Ljava/lang/RuntimeException;
        //  500    514    517    521    Ljava/lang/RuntimeException;
        //  523    532    535    539    Ljava/lang/RuntimeException;
        //  528    551    554    558    Ljava/lang/RuntimeException;
        //  539    581    584    588    Ljava/lang/RuntimeException;
        //  592    683    686    690    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0155:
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
        final int length = (s = "S\u0007\u0002j=u\u000b\n\u0007\u0017\u0016\u0007}7^l\u0007\u0017\u0003\r}9Al").length();
        int char1 = 8;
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
                                case 0 -> 6;
                                case 1 -> 83;
                                case 2 -> 95;
                                case 3 -> 47;
                                case 4 -> 109;
                                case 5 -> 28;
                                default -> 96;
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
