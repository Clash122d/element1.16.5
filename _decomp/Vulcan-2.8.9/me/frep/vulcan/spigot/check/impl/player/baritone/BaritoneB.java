// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.baritone;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Baritone", type = 'B', complexType = "Large Rotation", description = "Checks for Baritone like rotations.")
public class BaritoneB extends AbstractCheck
{
    private int Vulcan_F;
    private static String Vulcan_i;
    private static final String[] b;
    
    public BaritoneB(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_F = 100;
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
        //    28: ldc2_w          49197618263586
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          22394429842471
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
        //    55: dup2           
        //    56: ldc2_w          94435839078785
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_r:()Ljava/lang/String;
        //    66: astore          17
        //    68: aload_2        
        //    69: lload           9
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    87: aload           17
        //    89: ifnull          521
        //    92: ifeq            495
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: dup            
        //   104: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_F:I
        //   107: iconst_1       
        //   108: iadd           
        //   109: dup_x1         
        //   110: putfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_F:I
        //   113: aload           17
        //   115: ifnull          521
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: iconst_5       
        //   126: if_icmpge       495
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: aload_0        
        //   137: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   140: iconst_0       
        //   141: anewarray       Ljava/lang/Object;
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   147: iconst_0       
        //   148: anewarray       Ljava/lang/Object;
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   154: fstore          18
        //   156: aload_0        
        //   157: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   160: iconst_0       
        //   161: anewarray       Ljava/lang/Object;
        //   164: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   167: iconst_0       
        //   168: anewarray       Ljava/lang/Object;
        //   171: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   174: fstore          19
        //   176: aload_0        
        //   177: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   180: iconst_0       
        //   181: anewarray       Ljava/lang/Object;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   187: iconst_0       
        //   188: anewarray       Ljava/lang/Object;
        //   191: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   194: fstore          20
        //   196: aload_0        
        //   197: iconst_1       
        //   198: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   201: dup            
        //   202: iconst_0       
        //   203: getstatic       me/frep/vulcan/spigot/Vulcan_D.PISTON:Lme/frep/vulcan/spigot/Vulcan_D;
        //   206: aastore        
        //   207: lload           11
        //   209: iconst_2       
        //   210: anewarray       Ljava/lang/Object;
        //   213: dup_x2         
        //   214: dup_x2         
        //   215: pop            
        //   216: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   219: iconst_1       
        //   220: swap           
        //   221: aastore        
        //   222: dup_x1         
        //   223: swap           
        //   224: iconst_0       
        //   225: swap           
        //   226: aastore        
        //   227: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_H:([Ljava/lang/Object;)Z
        //   230: istore          21
        //   232: fload           18
        //   234: ldc             95.0
        //   236: fcmpl          
        //   237: aload           17
        //   239: lload_3        
        //   240: lconst_0       
        //   241: lcmp           
        //   242: iflt            274
        //   245: ifnull          272
        //   248: ifle            469
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: fload           19
        //   260: f2d            
        //   261: ldc2_w          0.15
        //   264: dcmpg          
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: aload           17
        //   274: lload_3        
        //   275: lconst_0       
        //   276: lcmp           
        //   277: iflt            310
        //   280: ifnull          308
        //   283: ifge            469
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: fload           20
        //   295: invokestatic    java/lang/Math.abs:(F)F
        //   298: ldc             70.0
        //   300: fcmpg          
        //   301: goto            308
        //   304: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   307: athrow         
        //   308: aload           17
        //   310: lload_3        
        //   311: lconst_0       
        //   312: lcmp           
        //   313: ifle            333
        //   316: ifnull          331
        //   319: ifge            469
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: iload           21
        //   331: aload           17
        //   333: ifnull          395
        //   336: ifne            469
        //   339: goto            346
        //   342: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   345: athrow         
        //   346: aload_0        
        //   347: aload           17
        //   349: lload_3        
        //   350: lconst_0       
        //   351: lcmp           
        //   352: ifle            435
        //   355: ifnull          399
        //   358: goto            365
        //   361: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   364: athrow         
        //   365: lload           13
        //   367: iconst_1       
        //   368: anewarray       Ljava/lang/Object;
        //   371: dup_x2         
        //   372: dup_x2         
        //   373: pop            
        //   374: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   377: iconst_0       
        //   378: swap           
        //   379: aastore        
        //   380: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_p:([Ljava/lang/Object;)D
        //   383: aload_0        
        //   384: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_A:D
        //   387: dcmpl          
        //   388: goto            395
        //   391: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   394: athrow         
        //   395: ifle            484
        //   398: aload_0        
        //   399: new             Ljava/lang/StringBuilder;
        //   402: dup            
        //   403: invokespecial   java/lang/StringBuilder.<init>:()V
        //   406: getstatic       me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.b:[Ljava/lang/String;
        //   409: iconst_1       
        //   410: aaload         
        //   411: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   414: fload           19
        //   416: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   419: getstatic       me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.b:[Ljava/lang/String;
        //   422: iconst_0       
        //   423: aaload         
        //   424: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   427: fload           18
        //   429: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   432: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   435: lload           5
        //   437: iconst_2       
        //   438: anewarray       Ljava/lang/Object;
        //   441: dup_x2         
        //   442: dup_x2         
        //   443: pop            
        //   444: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   447: iconst_1       
        //   448: swap           
        //   449: aastore        
        //   450: dup_x1         
        //   451: swap           
        //   452: iconst_0       
        //   453: swap           
        //   454: aastore        
        //   455: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_s:([Ljava/lang/Object;)V
        //   458: aload           17
        //   460: lload_3        
        //   461: lconst_0       
        //   462: lcmp           
        //   463: ifle            492
        //   466: ifnonnull       484
        //   469: aload_0        
        //   470: iconst_0       
        //   471: anewarray       Ljava/lang/Object;
        //   474: invokevirtual   me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_f:([Ljava/lang/Object;)V
        //   477: goto            484
        //   480: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   483: athrow         
        //   484: lload_3        
        //   485: lconst_0       
        //   486: lcmp           
        //   487: iflt            581
        //   490: aload           17
        //   492: ifnonnull       581
        //   495: aload_2        
        //   496: lload           15
        //   498: iconst_1       
        //   499: anewarray       Ljava/lang/Object;
        //   502: dup_x2         
        //   503: dup_x2         
        //   504: pop            
        //   505: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   508: iconst_0       
        //   509: swap           
        //   510: aastore        
        //   511: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_L:([Ljava/lang/Object;)Z
        //   514: goto            521
        //   517: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   520: athrow         
        //   521: ifeq            581
        //   524: aload_0        
        //   525: getfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   528: iconst_0       
        //   529: anewarray       Ljava/lang/Object;
        //   532: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_t:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig;
        //   535: astore          18
        //   537: lload_3        
        //   538: lconst_0       
        //   539: lcmp           
        //   540: iflt            581
        //   543: aload           18
        //   545: lload           7
        //   547: iconst_1       
        //   548: anewarray       Ljava/lang/Object;
        //   551: dup_x2         
        //   552: dup_x2         
        //   553: pop            
        //   554: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   557: iconst_0       
        //   558: swap           
        //   559: aastore        
        //   560: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig.Vulcan_h:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   563: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType.STOP_DESTROY_BLOCK:Lio/github/repooper/packetevents/packetwrappers/play/in/blockdig/WrappedPacketInBlockDig$PlayerDigType;
        //   566: if_acmpne       581
        //   569: aload_0        
        //   570: iconst_0       
        //   571: putfield        me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_F:I
        //   574: goto            581
        //   577: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   580: athrow         
        //   581: lload_3        
        //   582: lconst_0       
        //   583: lcmp           
        //   584: iflt            598
        //   587: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   590: ifeq            605
        //   593: ldc             "G3sklb"
        //   595: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.Vulcan_Z:(Ljava/lang/String;)V
        //   598: goto            605
        //   601: invokestatic    me/frep/vulcan/spigot/check/impl/player/baritone/BaritoneB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   604: athrow         
        //   605: return         
        //    StackMapTable: 00 28 FF 00 62 00 0B 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 00 01 07 00 1E 03 52 07 00 1E 43 01 46 07 00 1E 03 FF 00 75 00 0F 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 02 02 02 01 00 01 07 00 1E 03 49 07 00 1E 43 01 FF 00 01 00 0F 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 02 02 02 01 00 02 01 07 00 44 4E 07 00 1E 03 4A 07 00 1E 43 01 FF 00 01 00 0F 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 02 02 02 01 00 02 01 07 00 44 4E 07 00 1E 03 41 01 FF 00 01 00 0F 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 02 02 02 01 00 02 01 07 00 44 48 07 00 1E 03 4E 07 00 1E 43 07 00 02 59 07 00 1E 43 01 43 07 00 02 FF 00 23 00 0F 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 02 02 02 01 00 02 07 00 02 07 00 44 21 4A 07 00 1E 03 47 07 00 44 FF 00 02 00 0B 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 00 00 55 07 00 1E 43 01 FF 00 37 00 0C 07 00 02 07 00 42 07 00 26 04 04 04 04 04 04 04 07 00 44 07 00 99 00 01 07 00 1E FA 00 03 10 42 07 00 1E 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  92     118    121    125    Ljava/lang/RuntimeException;
        //  102    129    132    136    Ljava/lang/RuntimeException;
        //  232    251    254    258    Ljava/lang/RuntimeException;
        //  248    265    268    272    Ljava/lang/RuntimeException;
        //  272    286    289    293    Ljava/lang/RuntimeException;
        //  283    301    304    308    Ljava/lang/RuntimeException;
        //  308    322    325    329    Ljava/lang/RuntimeException;
        //  331    339    342    346    Ljava/lang/RuntimeException;
        //  336    358    361    365    Ljava/lang/RuntimeException;
        //  346    388    391    395    Ljava/lang/RuntimeException;
        //  399    477    480    484    Ljava/lang/RuntimeException;
        //  484    514    517    521    Ljava/lang/RuntimeException;
        //  537    574    577    581    Ljava/lang/RuntimeException;
        //  581    598    601    605    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
    
    public static void Vulcan_Z(final String vulcan_i) {
        BaritoneB.Vulcan_i = vulcan_i;
    }
    
    public static String Vulcan_r() {
        return BaritoneB.Vulcan_i;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "0\u0014~a3A\u0003q\u0007&\u000bt\u0015wy&p3d\u0013s0").length();
        final String s2 = "Sld7r";
        int char1 = 10;
        Vulcan_Z(s2);
        int index = -1;
        Label_0027: {
            break Label_0027;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 19);
                ++index;
                final String s3 = s;
                final int beginIndex = index;
                final char[] charArray = s3.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0195: {
                        if (length2 > 1) {
                            break Label_0195;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 3;
                                case 1 -> 99;
                                case 2 -> 8;
                                case 3 -> 30;
                                case 4 -> 84;
                                case 5 -> 51;
                                default -> 73;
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
