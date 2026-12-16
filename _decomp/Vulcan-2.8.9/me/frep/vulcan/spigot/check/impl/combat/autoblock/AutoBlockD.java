// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoblock;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Block", type = 'D', complexType = "Order", description = "Invalid attack order.")
public class AutoBlockD extends AbstractCheck
{
    private boolean Vulcan_J;
    private boolean Vulcan_N;
    private static int[] Vulcan_s;
    private static final String[] b;
    
    public AutoBlockD(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          121101361525539
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          38415638806639
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          99927444616179
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          46507136319829
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          101805075176407
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan__:()[I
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
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_P:([Ljava/lang/Object;)Z
        //    87: aload           17
        //    89: ifnonnull       156
        //    92: ifeq            137
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: iconst_0       
        //   104: putfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_N:Z
        //   107: aload_0        
        //   108: iconst_0       
        //   109: putfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_J:Z
        //   112: aload           17
        //   114: ifnull          566
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   127: istore          18
        //   129: iinc            18, 1
        //   132: iload           18
        //   134: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   137: aload_2        
        //   138: lload           13
        //   140: iconst_1       
        //   141: anewarray       Ljava/lang/Object;
        //   144: dup_x2         
        //   145: dup_x2         
        //   146: pop            
        //   147: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   150: iconst_0       
        //   151: swap           
        //   152: aastore        
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //   156: aload           17
        //   158: lload_3        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: ifle            368
        //   164: ifnonnull       366
        //   167: ifeq            340
        //   170: goto            177
        //   173: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: aload_0        
        //   178: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   181: iconst_0       
        //   182: anewarray       Ljava/lang/Object;
        //   185: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_y:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity;
        //   188: astore          19
        //   190: aload           19
        //   192: lload           5
        //   194: iconst_1       
        //   195: anewarray       Ljava/lang/Object;
        //   198: dup_x2         
        //   199: dup_x2         
        //   200: pop            
        //   201: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   204: iconst_0       
        //   205: swap           
        //   206: aastore        
        //   207: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   210: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.ATTACK:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   213: aload           17
        //   215: lload_3        
        //   216: lconst_0       
        //   217: lcmp           
        //   218: ifle            277
        //   221: ifnonnull       269
        //   224: if_acmpne       246
        //   227: goto            234
        //   230: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   233: athrow         
        //   234: aload_0        
        //   235: iconst_1       
        //   236: putfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_N:Z
        //   239: goto            246
        //   242: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: aload           19
        //   248: lload           5
        //   250: iconst_1       
        //   251: anewarray       Ljava/lang/Object;
        //   254: dup_x2         
        //   255: dup_x2         
        //   256: pop            
        //   257: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   260: iconst_0       
        //   261: swap           
        //   262: aastore        
        //   263: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   266: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   269: lload_3        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: iflt            320
        //   275: aload           17
        //   277: ifnonnull       320
        //   280: if_acmpeq       323
        //   283: goto            290
        //   286: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   289: athrow         
        //   290: aload           19
        //   292: lload           5
        //   294: iconst_1       
        //   295: anewarray       Ljava/lang/Object;
        //   298: dup_x2         
        //   299: dup_x2         
        //   300: pop            
        //   301: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   304: iconst_0       
        //   305: swap           
        //   306: aastore        
        //   307: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity.Vulcan_M:([Ljava/lang/Object;)Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   310: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction.INTERACT_AT:Lio/github/repooper/packetevents/packetwrappers/play/in/useentity/WrappedPacketInUseEntity$EntityUseAction;
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: if_acmpne       335
        //   323: aload_0        
        //   324: iconst_1       
        //   325: putfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_J:Z
        //   328: goto            335
        //   331: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   334: athrow         
        //   335: aload           17
        //   337: ifnull          566
        //   340: aload_2        
        //   341: lload           7
        //   343: iconst_1       
        //   344: anewarray       Ljava/lang/Object;
        //   347: dup_x2         
        //   348: dup_x2         
        //   349: pop            
        //   350: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   353: iconst_0       
        //   354: swap           
        //   355: aastore        
        //   356: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_x:([Ljava/lang/Object;)Z
        //   359: goto            366
        //   362: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: aload           17
        //   368: ifnonnull       422
        //   371: ifeq            566
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: aload_0        
        //   382: iconst_1       
        //   383: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   386: dup            
        //   387: iconst_0       
        //   388: getstatic       me/frep/vulcan/spigot/Vulcan_D.CLIENT_VERSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   391: aastore        
        //   392: lload           15
        //   394: iconst_2       
        //   395: anewarray       Ljava/lang/Object;
        //   398: dup_x2         
        //   399: dup_x2         
        //   400: pop            
        //   401: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   404: iconst_1       
        //   405: swap           
        //   406: aastore        
        //   407: dup_x1         
        //   408: swap           
        //   409: iconst_0       
        //   410: swap           
        //   411: aastore        
        //   412: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_H:([Ljava/lang/Object;)Z
        //   415: goto            422
        //   418: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   421: athrow         
        //   422: istore          19
        //   424: iload           19
        //   426: aload           17
        //   428: lload_3        
        //   429: lconst_0       
        //   430: lcmp           
        //   431: ifle            460
        //   434: ifnonnull       458
        //   437: ifne            566
        //   440: goto            447
        //   443: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   446: athrow         
        //   447: aload_0        
        //   448: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_N:Z
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: aload           17
        //   460: ifnonnull       496
        //   463: ifeq            566
        //   466: goto            473
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: aload_0        
        //   474: aload           17
        //   476: ifnonnull       500
        //   479: goto            486
        //   482: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   485: athrow         
        //   486: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_J:Z
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: ifne            566
        //   499: aload_0        
        //   500: new             Ljava/lang/StringBuilder;
        //   503: dup            
        //   504: invokespecial   java/lang/StringBuilder.<init>:()V
        //   507: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.b:[Ljava/lang/String;
        //   510: astore          20
        //   512: aload           20
        //   514: iconst_1       
        //   515: aaload         
        //   516: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   519: aload_0        
        //   520: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_N:Z
        //   523: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   526: aload           20
        //   528: iconst_0       
        //   529: aaload         
        //   530: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   533: aload_0        
        //   534: getfield        me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_J:Z
        //   537: invokevirtual   java/lang/StringBuilder.append:(Z)Ljava/lang/StringBuilder;
        //   540: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   543: lload           11
        //   545: iconst_2       
        //   546: anewarray       Ljava/lang/Object;
        //   549: dup_x2         
        //   550: dup_x2         
        //   551: pop            
        //   552: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   555: iconst_1       
        //   556: swap           
        //   557: aastore        
        //   558: dup_x1         
        //   559: swap           
        //   560: iconst_0       
        //   561: swap           
        //   562: aastore        
        //   563: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoblock/AutoBlockD.Vulcan_s:([Ljava/lang/Object;)V
        //   566: return         
        //    StackMapTable: 00 2A FF 00 62 00 0B 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 01 07 00 1D 03 51 07 00 1D 03 0C 52 01 50 07 00 1D 03 FF 00 34 00 0D 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 07 00 60 00 01 07 00 1D 03 47 07 00 1D 03 FF 00 16 00 0D 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 07 00 60 00 02 07 00 66 07 00 66 FF 00 07 00 0D 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 07 00 60 00 03 07 00 66 07 00 66 07 00 42 48 07 00 1D 03 59 07 00 1D FF 00 03 00 0D 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 07 00 60 00 02 07 00 66 07 00 66 02 47 07 00 1D 03 F9 00 04 55 07 00 1D 43 01 FF 00 01 00 0B 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 02 01 07 00 42 48 07 00 1D 03 64 07 00 1D 43 01 FF 00 14 00 0D 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 01 00 01 07 00 1D 03 46 07 00 1D 43 01 FF 00 01 00 0D 07 00 02 07 00 41 07 00 25 04 04 04 04 04 04 04 07 00 42 00 01 00 02 01 07 00 42 48 07 00 1D 03 48 07 00 1D 43 07 00 02 45 07 00 1D 43 01 43 07 00 02 F9 00 41
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  92     117    120    124    Ljava/lang/RuntimeException;
        //  156    170    173    177    Ljava/lang/RuntimeException;
        //  190    227    230    234    Ljava/lang/RuntimeException;
        //  224    239    242    246    Ljava/lang/RuntimeException;
        //  269    283    286    290    Ljava/lang/RuntimeException;
        //  280    313    316    320    Ljava/lang/RuntimeException;
        //  320    328    331    335    Ljava/lang/RuntimeException;
        //  335    359    362    366    Ljava/lang/RuntimeException;
        //  366    374    377    381    Ljava/lang/RuntimeException;
        //  371    415    418    422    Ljava/lang/RuntimeException;
        //  424    440    443    447    Ljava/lang/RuntimeException;
        //  437    451    454    458    Ljava/lang/RuntimeException;
        //  458    466    469    473    Ljava/lang/RuntimeException;
        //  463    479    482    486    Ljava/lang/RuntimeException;
        //  473    489    492    496    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0473:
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
    
    public static void Vulcan_g(final int[] vulcan_s) {
        AutoBlockD.Vulcan_s = vulcan_s;
    }
    
    public static int[] Vulcan__() {
        return AutoBlockD.Vulcan_s;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        final int[] array = null;
        int n = 0;
        Vulcan_g(array);
        final String s;
        final int length = (s = "Vh\u0007\u0002\u0017<").length();
        int char1 = 3;
        int index = -1;
        Label_0025: {
            break Label_0025;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 36);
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
                                case 0 -> 82;
                                case 1 -> 37;
                                case 2 -> 30;
                                case 3 -> 17;
                                case 4 -> 39;
                                case 5 -> 125;
                                default -> 112;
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
