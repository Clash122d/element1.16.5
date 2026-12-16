// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'A', complexType = "Limit", description = "Gliding too quickly on X/Z axis.")
public class ElytraA extends AbstractCheck
{
    private static final String b;
    
    public ElytraA(final Vulcan_eR vulcan_eR) {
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
        //    80: ifeq            669
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: lload_2        
        //   108: lconst_0       
        //   109: lcmp           
        //   110: iflt            142
        //   113: ifnull          140
        //   116: ifne            669
        //   119: goto            126
        //   122: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //   133: goto            140
        //   136: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   139: athrow         
        //   140: aload           13
        //   142: ifnull          192
        //   145: ifne            195
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: aload_0        
        //   156: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   159: aload           13
        //   161: ifnull          200
        //   164: goto            171
        //   167: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   178: iconst_0       
        //   179: anewarray       Ljava/lang/Object;
        //   182: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   185: goto            192
        //   188: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: ifne            196
        //   195: return         
        //   196: aload_0        
        //   197: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   200: iconst_0       
        //   201: anewarray       Ljava/lang/Object;
        //   204: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   207: iconst_0       
        //   208: anewarray       Ljava/lang/Object;
        //   211: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   214: dstore          14
        //   216: aload_0        
        //   217: bipush          10
        //   219: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   222: dup            
        //   223: iconst_0       
        //   224: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   227: aastore        
        //   228: dup            
        //   229: iconst_1       
        //   230: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   233: aastore        
        //   234: dup            
        //   235: iconst_2       
        //   236: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   239: aastore        
        //   240: dup            
        //   241: iconst_3       
        //   242: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   245: aastore        
        //   246: dup            
        //   247: iconst_4       
        //   248: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   251: aastore        
        //   252: dup            
        //   253: iconst_5       
        //   254: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   257: aastore        
        //   258: dup            
        //   259: bipush          6
        //   261: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   264: aastore        
        //   265: dup            
        //   266: bipush          7
        //   268: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   271: aastore        
        //   272: dup            
        //   273: bipush          8
        //   275: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   278: aastore        
        //   279: dup            
        //   280: bipush          9
        //   282: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   285: aastore        
        //   286: lload           9
        //   288: iconst_2       
        //   289: anewarray       Ljava/lang/Object;
        //   292: dup_x2         
        //   293: dup_x2         
        //   294: pop            
        //   295: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   298: iconst_1       
        //   299: swap           
        //   300: aastore        
        //   301: dup_x1         
        //   302: swap           
        //   303: iconst_0       
        //   304: swap           
        //   305: aastore        
        //   306: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_H:([Ljava/lang/Object;)Z
        //   309: aload           13
        //   311: ifnull          423
        //   314: ifne            415
        //   317: goto            324
        //   320: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   323: athrow         
        //   324: aload_0        
        //   325: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   328: iconst_0       
        //   329: anewarray       Ljava/lang/Object;
        //   332: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_U:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_sS;
        //   335: iconst_0       
        //   336: anewarray       Ljava/lang/Object;
        //   339: invokevirtual   me/frep/vulcan/spigot/Vulcan_sS.Vulcan_V:([Ljava/lang/Object;)I
        //   342: aload           13
        //   344: ifnull          423
        //   347: goto            354
        //   350: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   353: athrow         
        //   354: lload_2        
        //   355: lconst_0       
        //   356: lcmp           
        //   357: iflt            416
        //   360: bipush          50
        //   362: if_icmplt       415
        //   365: goto            372
        //   368: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   371: athrow         
        //   372: aload_0        
        //   373: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   376: iconst_0       
        //   377: anewarray       Ljava/lang/Object;
        //   380: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   383: iconst_0       
        //   384: anewarray       Ljava/lang/Object;
        //   387: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_w:([Ljava/lang/Object;)I
        //   390: aload           13
        //   392: ifnull          423
        //   395: goto            402
        //   398: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   401: athrow         
        //   402: sipush          200
        //   405: if_icmpge       426
        //   408: goto            415
        //   411: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: iconst_1       
        //   416: goto            423
        //   419: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: goto            427
        //   426: iconst_0       
        //   427: istore          16
        //   429: aload_0        
        //   430: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   433: iconst_0       
        //   434: anewarray       Ljava/lang/Object;
        //   437: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   440: iconst_0       
        //   441: anewarray       Ljava/lang/Object;
        //   444: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)I
        //   447: aload           13
        //   449: ifnull          473
        //   452: sipush          400
        //   455: if_icmpge       476
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: iconst_1       
        //   466: goto            473
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: goto            477
        //   476: iconst_0       
        //   477: istore          17
        //   479: dload           14
        //   481: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_q2:D
        //   484: dcmpl          
        //   485: aload           13
        //   487: lload_2        
        //   488: lconst_0       
        //   489: lcmp           
        //   490: ifle            510
        //   493: ifnull          508
        //   496: ifle            654
        //   499: goto            506
        //   502: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   505: athrow         
        //   506: iload           16
        //   508: aload           13
        //   510: lload_2        
        //   511: lconst_0       
        //   512: lcmp           
        //   513: iflt            533
        //   516: ifnull          531
        //   519: ifne            654
        //   522: goto            529
        //   525: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   528: athrow         
        //   529: iload           17
        //   531: aload           13
        //   533: ifnull          595
        //   536: ifne            654
        //   539: goto            546
        //   542: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   545: athrow         
        //   546: aload_0        
        //   547: aload           13
        //   549: lload_2        
        //   550: lconst_0       
        //   551: lcmp           
        //   552: iflt            620
        //   555: ifnull          599
        //   558: goto            565
        //   561: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   564: athrow         
        //   565: lload           11
        //   567: iconst_1       
        //   568: anewarray       Ljava/lang/Object;
        //   571: dup_x2         
        //   572: dup_x2         
        //   573: pop            
        //   574: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   577: iconst_0       
        //   578: swap           
        //   579: aastore        
        //   580: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_p:([Ljava/lang/Object;)D
        //   583: aload_0        
        //   584: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_A:D
        //   587: dcmpl          
        //   588: goto            595
        //   591: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   594: athrow         
        //   595: ifle            669
        //   598: aload_0        
        //   599: new             Ljava/lang/StringBuilder;
        //   602: dup            
        //   603: invokespecial   java/lang/StringBuilder.<init>:()V
        //   606: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.b:Ljava/lang/String;
        //   609: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   612: dload           14
        //   614: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   617: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   620: lload           5
        //   622: iconst_2       
        //   623: anewarray       Ljava/lang/Object;
        //   626: dup_x2         
        //   627: dup_x2         
        //   628: pop            
        //   629: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   632: iconst_1       
        //   633: swap           
        //   634: aastore        
        //   635: dup_x1         
        //   636: swap           
        //   637: iconst_0       
        //   638: swap           
        //   639: aastore        
        //   640: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_s:([Ljava/lang/Object;)V
        //   643: lload_2        
        //   644: lconst_0       
        //   645: lcmp           
        //   646: iflt            662
        //   649: aload           13
        //   651: ifnonnull       669
        //   654: aload_0        
        //   655: iconst_0       
        //   656: anewarray       Ljava/lang/Object;
        //   659: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.Vulcan_f:([Ljava/lang/Object;)V
        //   662: goto            669
        //   665: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   668: athrow         
        //   669: return         
        //    StackMapTable: 00 3B FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 50 07 00 18 03 49 07 00 18 43 01 FF 00 01 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 02 01 07 00 3C 48 07 00 18 03 4B 07 00 18 43 07 00 4D 50 07 00 18 43 01 02 00 43 07 00 4D FF 00 77 00 0A 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 00 01 07 00 18 03 59 07 00 18 43 01 4D 07 00 18 03 59 07 00 18 43 01 48 07 00 18 03 40 01 42 07 00 18 43 01 02 40 01 FF 00 21 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 01 07 00 18 03 43 07 00 18 43 01 02 40 01 FF 00 18 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 14 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 F8 00 03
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
        //  216    317    320    324    Ljava/lang/RuntimeException;
        //  314    347    350    354    Ljava/lang/RuntimeException;
        //  324    365    368    372    Ljava/lang/RuntimeException;
        //  354    395    398    402    Ljava/lang/RuntimeException;
        //  372    408    411    415    Ljava/lang/RuntimeException;
        //  402    416    419    423    Ljava/lang/RuntimeException;
        //  429    458    461    465    Ljava/lang/RuntimeException;
        //  452    466    469    473    Ljava/lang/RuntimeException;
        //  479    499    502    506    Ljava/lang/RuntimeException;
        //  508    522    525    529    Ljava/lang/RuntimeException;
        //  531    539    542    546    Ljava/lang/RuntimeException;
        //  536    558    561    565    Ljava/lang/RuntimeException;
        //  546    588    591    595    Ljava/lang/RuntimeException;
        //  599    662    665    669    Ljava/lang/RuntimeException;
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 115);
        final char[] charArray = ";a:\\YbOb".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 44;
                        case 1 -> 119;
                        case 2 -> 37;
                        case 3 -> 91;
                        case 4 -> 75;
                        case 5 -> 73;
                        default -> 102;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
