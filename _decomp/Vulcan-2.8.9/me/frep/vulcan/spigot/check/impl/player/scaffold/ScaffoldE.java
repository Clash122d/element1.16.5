// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.scaffold;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Scaffold", type = 'E', complexType = "Rotations [2]", experimental = false, description = "Invalid rotations.")
public class ScaffoldE extends AbstractCheck
{
    private long Vulcan_W;
    private long Vulcan_N;
    private boolean Vulcan_d;
    private int Vulcan_i;
    private static final String[] b;
    
    public ScaffoldE(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          134294113324725
        //    24: lxor           
        //    25: dup2           
        //    26: bipush          32
        //    28: lushr          
        //    29: l2i            
        //    30: istore          5
        //    32: dup2           
        //    33: bipush          32
        //    35: lshl           
        //    36: bipush          40
        //    38: lushr          
        //    39: l2i            
        //    40: istore          6
        //    42: dup2           
        //    43: bipush          56
        //    45: lshl           
        //    46: bipush          56
        //    48: lushr          
        //    49: l2i            
        //    50: istore          7
        //    52: pop2           
        //    53: dup2           
        //    54: ldc2_w          38415638806639
        //    57: lxor           
        //    58: lstore          8
        //    60: dup2           
        //    61: ldc2_w          99927444616179
        //    64: lxor           
        //    65: lstore          10
        //    67: dup2           
        //    68: ldc2_w          127598532482992
        //    71: lxor           
        //    72: lstore          12
        //    74: dup2           
        //    75: ldc2_w          81541055647596
        //    78: lxor           
        //    79: lstore          14
        //    81: pop2           
        //    82: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldO.Vulcan_W:()Z
        //    85: istore          16
        //    87: aload_2        
        //    88: lload           14
        //    90: iconst_1       
        //    91: anewarray       Ljava/lang/Object;
        //    94: dup_x2         
        //    95: dup_x2         
        //    96: pop            
        //    97: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   100: iconst_0       
        //   101: swap           
        //   102: aastore        
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_D:([Ljava/lang/Object;)Z
        //   106: iload           16
        //   108: ifne            282
        //   111: ifeq            256
        //   114: goto            121
        //   117: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   120: athrow         
        //   121: aload_2        
        //   122: iconst_0       
        //   123: anewarray       Ljava/lang/Object;
        //   126: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_T:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   io/github/repooper/packetevents/packetwrappers/NMSPacket.Vulcan_y:([Ljava/lang/Object;)Ljava/lang/Object;
        //   136: checkcast       Lorg/bukkit/event/block/BlockPlaceEvent;
        //   139: astore          17
        //   141: iload           16
        //   143: lload_3        
        //   144: lconst_0       
        //   145: lcmp           
        //   146: iflt            247
        //   149: ifne            245
        //   152: aload           17
        //   154: invokevirtual   org/bukkit/event/block/BlockPlaceEvent.isCancelled:()Z
        //   157: ifeq            172
        //   160: goto            167
        //   163: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: return         
        //   168: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   171: athrow         
        //   172: aload_0        
        //   173: iload           5
        //   175: iload           6
        //   177: aload           17
        //   179: iload           7
        //   181: i2b            
        //   182: iconst_4       
        //   183: anewarray       Ljava/lang/Object;
        //   186: dup_x1         
        //   187: swap           
        //   188: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   191: iconst_3       
        //   192: swap           
        //   193: aastore        
        //   194: dup_x1         
        //   195: swap           
        //   196: iconst_2       
        //   197: swap           
        //   198: aastore        
        //   199: dup_x1         
        //   200: swap           
        //   201: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   204: iconst_1       
        //   205: swap           
        //   206: aastore        
        //   207: dup_x1         
        //   208: swap           
        //   209: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   212: iconst_0       
        //   213: swap           
        //   214: aastore        
        //   215: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_S:([Ljava/lang/Object;)Z
        //   218: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_d:Z
        //   221: aload_0        
        //   222: invokestatic    java/lang/System.currentTimeMillis:()J
        //   225: aload_0        
        //   226: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_W:J
        //   229: lsub           
        //   230: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_N:J
        //   233: aload_0        
        //   234: iconst_0       
        //   235: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_i:I
        //   238: aload_0        
        //   239: invokestatic    java/lang/System.currentTimeMillis:()J
        //   242: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_W:J
        //   245: iload           16
        //   247: lload_3        
        //   248: lconst_0       
        //   249: lcmp           
        //   250: iflt            275
        //   253: ifeq            630
        //   256: aload_2        
        //   257: lload           8
        //   259: iconst_1       
        //   260: anewarray       Ljava/lang/Object;
        //   263: dup_x2         
        //   264: dup_x2         
        //   265: pop            
        //   266: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   269: iconst_0       
        //   270: swap           
        //   271: aastore        
        //   272: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //   275: goto            282
        //   278: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: iload           16
        //   284: lload_3        
        //   285: lconst_0       
        //   286: lcmp           
        //   287: ifle            323
        //   290: ifne            321
        //   293: ifeq            630
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   302: athrow         
        //   303: aload_0        
        //   304: dup            
        //   305: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_i:I
        //   308: iconst_1       
        //   309: iadd           
        //   310: dup_x1         
        //   311: putfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_i:I
        //   314: goto            321
        //   317: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   320: athrow         
        //   321: iload           16
        //   323: lload_3        
        //   324: lconst_0       
        //   325: lcmp           
        //   326: iflt            356
        //   329: ifne            354
        //   332: iconst_3       
        //   333: if_icmpge       630
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: aload_0        
        //   344: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_d:Z
        //   347: goto            354
        //   350: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   353: athrow         
        //   354: iload           16
        //   356: ifne            396
        //   359: ifeq            630
        //   362: goto            369
        //   365: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   368: athrow         
        //   369: aload_0        
        //   370: iload           16
        //   372: ifne            400
        //   375: goto            382
        //   378: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   381: athrow         
        //   382: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_N:J
        //   385: ldc2_w          400
        //   388: lcmp           
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   395: athrow         
        //   396: ifge            630
        //   399: aload_0        
        //   400: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   403: iconst_0       
        //   404: anewarray       Ljava/lang/Object;
        //   407: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   410: iconst_0       
        //   411: anewarray       Ljava/lang/Object;
        //   414: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   417: fstore          17
        //   419: aload_0        
        //   420: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   423: iconst_0       
        //   424: anewarray       Ljava/lang/Object;
        //   427: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   430: iconst_0       
        //   431: anewarray       Ljava/lang/Object;
        //   434: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   437: fstore          18
        //   439: fload           17
        //   441: ldc             8.0
        //   443: fcmpl          
        //   444: iload           16
        //   446: lload_3        
        //   447: lconst_0       
        //   448: lcmp           
        //   449: ifle            479
        //   452: ifne            477
        //   455: ifle            615
        //   458: goto            465
        //   461: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   464: athrow         
        //   465: fload           18
        //   467: ldc             100.0
        //   469: fcmpl          
        //   470: goto            477
        //   473: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   476: athrow         
        //   477: iload           16
        //   479: ifne            541
        //   482: ifle            615
        //   485: goto            492
        //   488: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   491: athrow         
        //   492: aload_0        
        //   493: lload_3        
        //   494: lconst_0       
        //   495: lcmp           
        //   496: iflt            545
        //   499: iload           16
        //   501: ifne            545
        //   504: goto            511
        //   507: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   510: athrow         
        //   511: lload           12
        //   513: iconst_1       
        //   514: anewarray       Ljava/lang/Object;
        //   517: dup_x2         
        //   518: dup_x2         
        //   519: pop            
        //   520: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   523: iconst_0       
        //   524: swap           
        //   525: aastore        
        //   526: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_p:([Ljava/lang/Object;)D
        //   529: aload_0        
        //   530: getfield        me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_A:D
        //   533: dcmpl          
        //   534: goto            541
        //   537: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   540: athrow         
        //   541: ifle            630
        //   544: aload_0        
        //   545: new             Ljava/lang/StringBuilder;
        //   548: dup            
        //   549: invokespecial   java/lang/StringBuilder.<init>:()V
        //   552: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.b:[Ljava/lang/String;
        //   555: iconst_0       
        //   556: aaload         
        //   557: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   560: fload           18
        //   562: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   565: getstatic       me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.b:[Ljava/lang/String;
        //   568: iconst_1       
        //   569: aaload         
        //   570: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   573: fload           17
        //   575: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   578: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   581: lload           10
        //   583: iconst_2       
        //   584: anewarray       Ljava/lang/Object;
        //   587: dup_x2         
        //   588: dup_x2         
        //   589: pop            
        //   590: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   593: iconst_1       
        //   594: swap           
        //   595: aastore        
        //   596: dup_x1         
        //   597: swap           
        //   598: iconst_0       
        //   599: swap           
        //   600: aastore        
        //   601: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_s:([Ljava/lang/Object;)V
        //   604: lload_3        
        //   605: lconst_0       
        //   606: lcmp           
        //   607: ifle            623
        //   610: iload           16
        //   612: ifeq            630
        //   615: aload_0        
        //   616: iconst_0       
        //   617: anewarray       Ljava/lang/Object;
        //   620: invokevirtual   me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.Vulcan_f:([Ljava/lang/Object;)V
        //   623: goto            630
        //   626: invokestatic    me/frep/vulcan/spigot/check/impl/player/scaffold/ScaffoldE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   629: athrow         
        //   630: return         
        //    StackMapTable: 00 2D FF 00 75 00 0C 07 00 02 07 00 44 07 00 29 04 01 01 01 04 04 04 04 01 00 01 07 00 21 03 FF 00 29 00 0D 07 00 02 07 00 44 07 00 29 04 01 01 01 04 04 04 04 01 07 00 54 00 01 07 00 21 03 40 07 00 21 03 FB 00 48 41 01 FA 00 08 52 01 42 07 00 21 43 01 50 07 00 21 03 4D 07 00 21 43 01 FF 00 01 00 0C 07 00 02 07 00 44 07 00 29 04 01 01 01 04 04 04 04 01 00 02 01 01 4F 07 00 21 03 46 07 00 21 43 01 FF 00 01 00 0C 07 00 02 07 00 44 07 00 29 04 01 01 01 04 04 04 04 01 00 02 01 01 48 07 00 21 03 48 07 00 21 43 07 00 02 49 07 00 21 43 01 43 07 00 02 FF 00 3C 00 0E 07 00 02 07 00 44 07 00 29 04 01 01 01 04 04 04 04 01 02 02 00 01 07 00 21 03 47 07 00 21 43 01 FF 00 01 00 0E 07 00 02 07 00 44 07 00 29 04 01 01 01 04 04 04 04 01 02 02 00 02 01 01 48 07 00 21 03 4E 07 00 21 43 07 00 02 59 07 00 21 43 01 43 07 00 02 FB 00 45 07 42 07 00 21 F9 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  87     114    117    121    Ljava/lang/RuntimeException;
        //  141    160    163    167    Ljava/lang/RuntimeException;
        //  152    168    168    172    Ljava/lang/RuntimeException;
        //  245    275    278    282    Ljava/lang/RuntimeException;
        //  282    296    299    303    Ljava/lang/RuntimeException;
        //  293    314    317    321    Ljava/lang/RuntimeException;
        //  321    336    339    343    Ljava/lang/RuntimeException;
        //  332    347    350    354    Ljava/lang/RuntimeException;
        //  354    362    365    369    Ljava/lang/RuntimeException;
        //  359    375    378    382    Ljava/lang/RuntimeException;
        //  369    389    392    396    Ljava/lang/RuntimeException;
        //  439    458    461    465    Ljava/lang/RuntimeException;
        //  455    470    473    477    Ljava/lang/RuntimeException;
        //  477    485    488    492    Ljava/lang/RuntimeException;
        //  482    504    507    511    Ljava/lang/RuntimeException;
        //  492    534    537    541    Ljava/lang/RuntimeException;
        //  545    623    626    630    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0369:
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
        final int length = (s = "\u001ba([N\bo\b9\f_`!C[0^\u0016p'G\u0012").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 57);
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
                                case 0 -> 70;
                                case 1 -> 61;
                                case 2 -> 125;
                                case 3 -> 22;
                                case 4 -> 22;
                                case 5 -> 104;
                                default -> 55;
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
