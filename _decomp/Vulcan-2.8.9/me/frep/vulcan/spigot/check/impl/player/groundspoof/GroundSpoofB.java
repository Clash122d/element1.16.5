// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.groundspoof;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Ground Spoof", type = 'B', complexType = "Spoof", description = "Spoofed OnGround value.")
public class GroundSpoofB extends AbstractCheck
{
    private static final String[] b;
    
    public GroundSpoofB(final Vulcan_eR vulcan_eR) {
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
        //    75: ifnonnull       113
        //    78: ifeq            586
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/Object;
        //    96: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)Z
        //   106: goto            113
        //   109: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   112: athrow         
        //   113: istore          14
        //   115: aload_0        
        //   116: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   119: iconst_0       
        //   120: anewarray       Ljava/lang/Object;
        //   123: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   126: iconst_0       
        //   127: anewarray       Ljava/lang/Object;
        //   130: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_h:([Ljava/lang/Object;)Z
        //   133: istore          15
        //   135: aload_0        
        //   136: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_pE:([Ljava/lang/Object;)Z
        //   153: istore          16
        //   155: aload_0        
        //   156: bipush          11
        //   158: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   161: dup            
        //   162: iconst_0       
        //   163: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   166: aastore        
        //   167: dup            
        //   168: iconst_1       
        //   169: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   172: aastore        
        //   173: dup            
        //   174: iconst_2       
        //   175: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   178: aastore        
        //   179: dup            
        //   180: iconst_3       
        //   181: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   184: aastore        
        //   185: dup            
        //   186: iconst_4       
        //   187: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   190: aastore        
        //   191: dup            
        //   192: iconst_5       
        //   193: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   196: aastore        
        //   197: dup            
        //   198: bipush          6
        //   200: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   203: aastore        
        //   204: dup            
        //   205: bipush          7
        //   207: getstatic       me/frep/vulcan/spigot/Vulcan_D.CARPET:Lme/frep/vulcan/spigot/Vulcan_D;
        //   210: aastore        
        //   211: dup            
        //   212: bipush          8
        //   214: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   217: aastore        
        //   218: dup            
        //   219: bipush          9
        //   221: getstatic       me/frep/vulcan/spigot/Vulcan_D.SCAFFOLDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   224: aastore        
        //   225: dup            
        //   226: bipush          10
        //   228: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEAD:Lme/frep/vulcan/spigot/Vulcan_D;
        //   231: aastore        
        //   232: lload           9
        //   234: iconst_2       
        //   235: anewarray       Ljava/lang/Object;
        //   238: dup_x2         
        //   239: dup_x2         
        //   240: pop            
        //   241: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   244: iconst_1       
        //   245: swap           
        //   246: aastore        
        //   247: dup_x1         
        //   248: swap           
        //   249: iconst_0       
        //   250: swap           
        //   251: aastore        
        //   252: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_H:([Ljava/lang/Object;)Z
        //   255: istore          17
        //   257: aload_0        
        //   258: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   261: iconst_0       
        //   262: anewarray       Ljava/lang/Object;
        //   265: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   268: iconst_0       
        //   269: anewarray       Ljava/lang/Object;
        //   272: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   275: dstore          18
        //   277: dload           18
        //   279: dconst_1       
        //   280: drem           
        //   281: ldc2_w          0.6
        //   284: dcmpl          
        //   285: aload           13
        //   287: ifnonnull       333
        //   290: ifeq            332
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: dload           18
        //   302: ldc2_w          0.1
        //   305: drem           
        //   306: ldc2_w          0.5625
        //   309: dcmpl          
        //   310: aload           13
        //   312: ifnonnull       333
        //   315: goto            322
        //   318: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   321: athrow         
        //   322: ifne            336
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: iconst_1       
        //   333: goto            337
        //   336: iconst_0       
        //   337: istore          20
        //   339: iload           15
        //   341: aload           13
        //   343: lload_3        
        //   344: lconst_0       
        //   345: lcmp           
        //   346: ifle            366
        //   349: ifnonnull       364
        //   352: ifeq            571
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: iload           14
        //   364: aload           13
        //   366: lload_3        
        //   367: lconst_0       
        //   368: lcmp           
        //   369: iflt            389
        //   372: ifnonnull       387
        //   375: ifne            571
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: iload           17
        //   387: aload           13
        //   389: lload_3        
        //   390: lconst_0       
        //   391: lcmp           
        //   392: ifle            412
        //   395: ifnonnull       410
        //   398: ifne            571
        //   401: goto            408
        //   404: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   407: athrow         
        //   408: iload           16
        //   410: aload           13
        //   412: lload_3        
        //   413: lconst_0       
        //   414: lcmp           
        //   415: ifle            435
        //   418: ifnonnull       433
        //   421: ifeq            571
        //   424: goto            431
        //   427: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   430: athrow         
        //   431: iload           20
        //   433: aload           13
        //   435: ifnonnull       497
        //   438: ifne            571
        //   441: goto            448
        //   444: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   447: athrow         
        //   448: aload_0        
        //   449: aload           13
        //   451: lload_3        
        //   452: lconst_0       
        //   453: lcmp           
        //   454: ifle            557
        //   457: ifnonnull       501
        //   460: goto            467
        //   463: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   466: athrow         
        //   467: lload           11
        //   469: iconst_1       
        //   470: anewarray       Ljava/lang/Object;
        //   473: dup_x2         
        //   474: dup_x2         
        //   475: pop            
        //   476: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   479: iconst_0       
        //   480: swap           
        //   481: aastore        
        //   482: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_p:([Ljava/lang/Object;)D
        //   485: aload_0        
        //   486: getfield        me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_A:D
        //   489: dcmpl          
        //   490: goto            497
        //   493: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   496: athrow         
        //   497: ifle            586
        //   500: aload_0        
        //   501: new             Ljava/lang/StringBuilder;
        //   504: dup            
        //   505: invokespecial   java/lang/StringBuilder.<init>:()V
        //   508: getstatic       me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.b:[Ljava/lang/String;
        //   511: iconst_1       
        //   512: aaload         
        //   513: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   516: iload           15
        //   518: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   521: getstatic       me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.b:[Ljava/lang/String;
        //   524: iconst_0       
        //   525: aaload         
        //   526: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   529: iload           14
        //   531: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   534: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   537: lload           5
        //   539: iconst_2       
        //   540: anewarray       Ljava/lang/Object;
        //   543: dup_x2         
        //   544: dup_x2         
        //   545: pop            
        //   546: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   549: iconst_1       
        //   550: swap           
        //   551: aastore        
        //   552: dup_x1         
        //   553: swap           
        //   554: iconst_0       
        //   555: swap           
        //   556: aastore        
        //   557: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_s:([Ljava/lang/Object;)V
        //   560: lload_3        
        //   561: lconst_0       
        //   562: lcmp           
        //   563: iflt            579
        //   566: aload           13
        //   568: ifnull          586
        //   571: aload_0        
        //   572: iconst_0       
        //   573: anewarray       Ljava/lang/Object;
        //   576: invokevirtual   me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.Vulcan_f:([Ljava/lang/Object;)V
        //   579: goto            586
        //   582: invokestatic    me/frep/vulcan/spigot/check/impl/player/groundspoof/GroundSpoofB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   585: athrow         
        //   586: return         
        //    StackMapTable: 00 29 FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 01 07 00 18 03 54 07 00 18 43 01 FF 00 B6 00 0E 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 00 01 07 00 18 03 51 07 00 18 43 01 45 07 00 18 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 01 00 02 01 07 00 3C 4E 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 37 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 01 01 01 01 03 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     106    109    113    Ljava/lang/RuntimeException;
        //  277    293    296    300    Ljava/lang/RuntimeException;
        //  290    315    318    322    Ljava/lang/RuntimeException;
        //  300    325    328    332    Ljava/lang/RuntimeException;
        //  339    355    358    362    Ljava/lang/RuntimeException;
        //  364    378    381    385    Ljava/lang/RuntimeException;
        //  387    401    404    408    Ljava/lang/RuntimeException;
        //  410    424    427    431    Ljava/lang/RuntimeException;
        //  433    441    444    448    Ljava/lang/RuntimeException;
        //  438    460    463    467    Ljava/lang/RuntimeException;
        //  448    490    493    497    Ljava/lang/RuntimeException;
        //  501    579    582    586    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0300:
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
        final int length = (s = ">c\u0013\u001c\u0006\f7#\u0007}|\u001f\u000b\u001e\u001dx").length();
        int char1 = 8;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 42);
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
                                case 0 -> 52;
                                case 1 -> 58;
                                case 2 -> 92;
                                case 3 -> 68;
                                case 4 -> 90;
                                case 5 -> 67;
                                default -> 111;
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
