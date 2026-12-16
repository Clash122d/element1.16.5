// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.killaura;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Kill Aura", type = 'J', complexType = "Frequency", experimental = false, description = "Attack frequency.")
public class KillAuraJ extends AbstractCheck
{
    private int Vulcan_D;
    private int Vulcan_T;
    private int Vulcan_z;
    private int Vulcan_Z;
    private static final String b;
    
    public KillAuraJ(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          87751047727932
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          38415638806639
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          46507136319829
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraL.Vulcan_U:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    59: astore          15
        //    61: aload_2        
        //    62: lload           11
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    80: aload           15
        //    82: ifnonnull       606
        //    85: ifeq            580
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   106: astore          16
        //   108: lload_3        
        //   109: lconst_0       
        //   110: lcmp           
        //   111: iflt            575
        //   114: aload           16
        //   116: lload           5
        //   118: iconst_1       
        //   119: anewarray       Ljava/lang/Object;
        //   122: dup_x2         
        //   123: dup_x2         
        //   124: pop            
        //   125: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   128: iconst_0       
        //   129: swap           
        //   130: aastore        
        //   131: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   134: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   137: if_acmpne       575
        //   140: aload_0        
        //   141: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   144: iconst_0       
        //   145: anewarray       Ljava/lang/Object;
        //   148: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_a:([Ljava/lang/Object;)D
        //   158: ldc2_w          7.2
        //   161: dcmpl          
        //   162: lload_3        
        //   163: lconst_0       
        //   164: lcmp           
        //   165: iflt            201
        //   168: aload           15
        //   170: ifnonnull       201
        //   173: goto            180
        //   176: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   179: athrow         
        //   180: ifle            248
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: aload_0        
        //   191: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_D:I
        //   194: goto            201
        //   197: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   200: athrow         
        //   201: iconst_4       
        //   202: aload           15
        //   204: ifnonnull       241
        //   207: if_icmpge       248
        //   210: goto            217
        //   213: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload_0        
        //   218: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_T:I
        //   221: aload           15
        //   223: ifnonnull       245
        //   226: goto            233
        //   229: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   232: athrow         
        //   233: iconst_4       
        //   234: goto            241
        //   237: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   240: athrow         
        //   241: if_icmpge       248
        //   244: iconst_1       
        //   245: goto            249
        //   248: iconst_0       
        //   249: istore          17
        //   251: aload           15
        //   253: ifnonnull       570
        //   256: iload           17
        //   258: ifeq            562
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: aload_0        
        //   269: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_D:I
        //   272: aload           15
        //   274: ifnonnull       306
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: aload_0        
        //   285: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_T:I
        //   288: if_icmpne       309
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: iconst_1       
        //   299: goto            306
        //   302: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   305: athrow         
        //   306: goto            310
        //   309: iconst_0       
        //   310: istore          18
        //   312: iload           18
        //   314: lload_3        
        //   315: lconst_0       
        //   316: lcmp           
        //   317: iflt            375
        //   320: aload           15
        //   322: ifnonnull       375
        //   325: ifeq            352
        //   328: goto            335
        //   331: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   334: athrow         
        //   335: aload_0        
        //   336: dup            
        //   337: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_Z:I
        //   340: iconst_1       
        //   341: iadd           
        //   342: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_Z:I
        //   345: goto            352
        //   348: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   351: athrow         
        //   352: aload_0        
        //   353: dup            
        //   354: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_z:I
        //   357: iconst_1       
        //   358: iadd           
        //   359: aload           15
        //   361: ifnonnull       572
        //   364: dup_x1         
        //   365: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_z:I
        //   368: goto            375
        //   371: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   374: athrow         
        //   375: bipush          30
        //   377: if_icmpne       562
        //   380: aload_0        
        //   381: aload           15
        //   383: lload_3        
        //   384: lconst_0       
        //   385: lcmp           
        //   386: ifle            549
        //   389: ifnonnull       545
        //   392: goto            399
        //   395: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   398: athrow         
        //   399: lload_3        
        //   400: lconst_0       
        //   401: lcmp           
        //   402: iflt            538
        //   405: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_Z:I
        //   408: bipush          28
        //   410: if_icmple       537
        //   413: goto            420
        //   416: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   419: athrow         
        //   420: aload_0        
        //   421: aload           15
        //   423: ifnonnull       558
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   432: athrow         
        //   433: lload_3        
        //   434: lconst_0       
        //   435: lcmp           
        //   436: iflt            553
        //   439: lload           13
        //   441: iconst_1       
        //   442: anewarray       Ljava/lang/Object;
        //   445: dup_x2         
        //   446: dup_x2         
        //   447: pop            
        //   448: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   451: iconst_0       
        //   452: swap           
        //   453: aastore        
        //   454: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_p:([Ljava/lang/Object;)D
        //   457: aload_0        
        //   458: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_A:D
        //   461: dcmpl          
        //   462: ifle            552
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: aload_0        
        //   473: new             Ljava/lang/StringBuilder;
        //   476: dup            
        //   477: invokespecial   java/lang/StringBuilder.<init>:()V
        //   480: getstatic       me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.b:Ljava/lang/String;
        //   483: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   486: aload_0        
        //   487: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_Z:I
        //   490: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   493: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   496: lload           7
        //   498: iconst_2       
        //   499: anewarray       Ljava/lang/Object;
        //   502: dup_x2         
        //   503: dup_x2         
        //   504: pop            
        //   505: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   508: iconst_1       
        //   509: swap           
        //   510: aastore        
        //   511: dup_x1         
        //   512: swap           
        //   513: iconst_0       
        //   514: swap           
        //   515: aastore        
        //   516: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_s:([Ljava/lang/Object;)V
        //   519: lload_3        
        //   520: lconst_0       
        //   521: lcmp           
        //   522: iflt            557
        //   525: aload           15
        //   527: ifnull          552
        //   530: goto            537
        //   533: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   536: athrow         
        //   537: aload_0        
        //   538: goto            545
        //   541: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   544: athrow         
        //   545: iconst_0       
        //   546: anewarray       Ljava/lang/Object;
        //   549: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_f:([Ljava/lang/Object;)V
        //   552: aload_0        
        //   553: iconst_0       
        //   554: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_Z:I
        //   557: aload_0        
        //   558: iconst_0       
        //   559: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_z:I
        //   562: aload_0        
        //   563: aload_0        
        //   564: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_D:I
        //   567: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_T:I
        //   570: aload_0        
        //   571: iconst_0       
        //   572: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_D:I
        //   575: aload           15
        //   577: ifnull          626
        //   580: aload_2        
        //   581: lload           9
        //   583: iconst_1       
        //   584: anewarray       Ljava/lang/Object;
        //   587: dup_x2         
        //   588: dup_x2         
        //   589: pop            
        //   590: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   593: iconst_0       
        //   594: swap           
        //   595: aastore        
        //   596: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   599: goto            606
        //   602: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   605: athrow         
        //   606: ifeq            626
        //   609: aload_0        
        //   610: dup            
        //   611: getfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_D:I
        //   614: iconst_1       
        //   615: iadd           
        //   616: putfield        me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.Vulcan_D:I
        //   619: goto            626
        //   622: invokestatic    me/frep/vulcan/spigot/check/impl/combat/killaura/KillAuraJ.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   625: athrow         
        //   626: return         
        //    StackMapTable: 00 3C FF 00 5B 00 0A 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 00 01 07 00 1E 03 FF 00 50 00 0B 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 07 00 53 00 01 07 00 1E 43 01 45 07 00 1E 03 46 07 00 1E 43 01 4B 07 00 1E 03 4B 07 00 1E 43 01 43 07 00 1E FF 00 03 00 0B 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 07 00 53 00 02 01 01 43 01 02 40 01 FF 00 0E 00 0C 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 07 00 53 01 00 01 07 00 1E 03 4B 07 00 1E 43 01 49 07 00 1E 03 43 07 00 1E 43 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 07 00 53 01 01 00 01 07 00 1E 03 4C 07 00 1E 03 52 07 00 1E 43 01 53 07 00 1E 43 07 00 02 50 07 00 1E 03 48 07 00 1E 43 07 00 02 62 07 00 1E 03 7C 07 00 1E 03 40 07 00 02 42 07 00 1E 43 07 00 02 FF 00 03 00 0D 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 07 00 53 01 01 00 02 07 00 02 07 00 41 02 40 07 00 02 03 40 07 00 02 FA 00 03 07 FF 00 01 00 0C 07 00 02 07 00 41 07 00 26 04 04 04 04 04 04 07 00 43 07 00 53 01 00 02 07 00 02 01 FA 00 02 FA 00 04 55 07 00 1E 43 01 4F 07 00 1E 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  108    173    176    180    Ljava/lang/RuntimeException;
        //  140    183    186    190    Ljava/lang/RuntimeException;
        //  180    194    197    201    Ljava/lang/RuntimeException;
        //  201    210    213    217    Ljava/lang/RuntimeException;
        //  207    226    229    233    Ljava/lang/RuntimeException;
        //  217    234    237    241    Ljava/lang/RuntimeException;
        //  251    261    264    268    Ljava/lang/RuntimeException;
        //  256    277    280    284    Ljava/lang/RuntimeException;
        //  268    291    294    298    Ljava/lang/RuntimeException;
        //  284    299    302    306    Ljava/lang/RuntimeException;
        //  312    328    331    335    Ljava/lang/RuntimeException;
        //  325    345    348    352    Ljava/lang/RuntimeException;
        //  352    368    371    375    Ljava/lang/RuntimeException;
        //  375    392    395    399    Ljava/lang/RuntimeException;
        //  380    413    416    420    Ljava/lang/RuntimeException;
        //  399    426    429    433    Ljava/lang/RuntimeException;
        //  420    465    468    472    Ljava/lang/RuntimeException;
        //  433    530    533    537    Ljava/lang/RuntimeException;
        //  472    538    541    545    Ljava/lang/RuntimeException;
        //  575    599    602    606    Ljava/lang/RuntimeException;
        //  606    619    622    626    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0180:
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
        final int n = n2 = (n3 = 13);
        final char[] charArray = "AB5L7\u0007\u001c\u0015".toCharArray();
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
                        case 0 -> 37;
                        case 1 -> 33;
                        case 2 -> 78;
                        case 3 -> 32;
                        case 4 -> 86;
                        case 5 -> 99;
                        default -> 117;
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
