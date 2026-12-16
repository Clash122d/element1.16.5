// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'G', complexType = "Acceleration", description = "Invalid acceleration.")
public class ElytraG extends AbstractCheck
{
    private static final String[] b;
    
    public ElytraG(final Vulcan_eR vulcan_eR) {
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
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraN.Vulcan_B:()Ljava/lang/String;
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
        //    75: ifnull          102
        //    78: ifeq            600
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: iconst_0       
        //    89: anewarray       Ljava/lang/Object;
        //    92: invokestatic    me/frep/vulcan/spigot/Vulcan_sT.Vulcan_q:([Ljava/lang/Object;)Z
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload           13
        //   104: ifnull          154
        //   107: ifne            157
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: aload_0        
        //   118: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   121: aload           13
        //   123: ifnull          162
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   140: iconst_0       
        //   141: anewarray       Ljava/lang/Object;
        //   144: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: ifne            158
        //   157: return         
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   176: dstore          14
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   196: dstore          16
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   202: iconst_0       
        //   203: anewarray       Ljava/lang/Object;
        //   206: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   209: iconst_0       
        //   210: anewarray       Ljava/lang/Object;
        //   213: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_T:([Ljava/lang/Object;)D
        //   216: dstore          18
        //   218: dload           16
        //   220: dload           18
        //   222: dsub           
        //   223: dstore          20
        //   225: dload           20
        //   227: ldc2_w          0.031
        //   230: dcmpl          
        //   231: aload           13
        //   233: lload_3        
        //   234: lconst_0       
        //   235: lcmp           
        //   236: iflt            267
        //   239: ifnull          265
        //   242: ifle            318
        //   245: goto            252
        //   248: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   251: athrow         
        //   252: dload           14
        //   254: ldc2_w          -0.5
        //   257: dcmpl          
        //   258: goto            265
        //   261: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: aload           13
        //   267: lload_3        
        //   268: lconst_0       
        //   269: lcmp           
        //   270: ifle            301
        //   273: ifnull          299
        //   276: ifle            318
        //   279: goto            286
        //   282: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   285: athrow         
        //   286: dload           16
        //   288: ldc2_w          0.65
        //   291: dcmpl          
        //   292: goto            299
        //   295: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: aload           13
        //   301: ifnull          315
        //   304: ifle            318
        //   307: goto            314
        //   310: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   313: athrow         
        //   314: iconst_1       
        //   315: goto            319
        //   318: iconst_0       
        //   319: istore          22
        //   321: aload_0        
        //   322: bipush          9
        //   324: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   327: dup            
        //   328: iconst_0       
        //   329: getstatic       me/frep/vulcan/spigot/Vulcan_D.FIREWORK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   332: aastore        
        //   333: dup            
        //   334: iconst_1       
        //   335: getstatic       me/frep/vulcan/spigot/Vulcan_D.EXPLOSION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   338: aastore        
        //   339: dup            
        //   340: iconst_2       
        //   341: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   344: aastore        
        //   345: dup            
        //   346: iconst_3       
        //   347: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   350: aastore        
        //   351: dup            
        //   352: iconst_4       
        //   353: getstatic       me/frep/vulcan/spigot/Vulcan_D.DRAGON_DAMAGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   356: aastore        
        //   357: dup            
        //   358: iconst_5       
        //   359: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   362: aastore        
        //   363: dup            
        //   364: bipush          6
        //   366: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   369: aastore        
        //   370: dup            
        //   371: bipush          7
        //   373: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   376: aastore        
        //   377: dup            
        //   378: bipush          8
        //   380: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   383: aastore        
        //   384: lload           9
        //   386: iconst_2       
        //   387: anewarray       Ljava/lang/Object;
        //   390: dup_x2         
        //   391: dup_x2         
        //   392: pop            
        //   393: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   396: iconst_1       
        //   397: swap           
        //   398: aastore        
        //   399: dup_x1         
        //   400: swap           
        //   401: iconst_0       
        //   402: swap           
        //   403: aastore        
        //   404: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_H:([Ljava/lang/Object;)Z
        //   407: istore          23
        //   409: iload           22
        //   411: aload           13
        //   413: lload_3        
        //   414: lconst_0       
        //   415: lcmp           
        //   416: iflt            436
        //   419: ifnull          434
        //   422: ifeq            585
        //   425: goto            432
        //   428: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: iload           23
        //   434: aload           13
        //   436: ifnull          498
        //   439: ifne            585
        //   442: goto            449
        //   445: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   448: athrow         
        //   449: aload_0        
        //   450: aload           13
        //   452: lload_3        
        //   453: lconst_0       
        //   454: lcmp           
        //   455: iflt            551
        //   458: ifnull          502
        //   461: goto            468
        //   464: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   467: athrow         
        //   468: lload           11
        //   470: iconst_1       
        //   471: anewarray       Ljava/lang/Object;
        //   474: dup_x2         
        //   475: dup_x2         
        //   476: pop            
        //   477: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   480: iconst_0       
        //   481: swap           
        //   482: aastore        
        //   483: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_p:([Ljava/lang/Object;)D
        //   486: aload_0        
        //   487: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_A:D
        //   490: dcmpl          
        //   491: goto            498
        //   494: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   497: athrow         
        //   498: ifle            600
        //   501: aload_0        
        //   502: new             Ljava/lang/StringBuilder;
        //   505: dup            
        //   506: invokespecial   java/lang/StringBuilder.<init>:()V
        //   509: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.b:[Ljava/lang/String;
        //   512: iconst_1       
        //   513: aaload         
        //   514: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   517: dload           20
        //   519: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   522: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.b:[Ljava/lang/String;
        //   525: iconst_0       
        //   526: aaload         
        //   527: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   530: dload           16
        //   532: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   535: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.b:[Ljava/lang/String;
        //   538: iconst_2       
        //   539: aaload         
        //   540: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   543: dload           14
        //   545: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   548: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   551: lload           5
        //   553: iconst_2       
        //   554: anewarray       Ljava/lang/Object;
        //   557: dup_x2         
        //   558: dup_x2         
        //   559: pop            
        //   560: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   563: iconst_1       
        //   564: swap           
        //   565: aastore        
        //   566: dup_x1         
        //   567: swap           
        //   568: iconst_0       
        //   569: swap           
        //   570: aastore        
        //   571: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_s:([Ljava/lang/Object;)V
        //   574: lload_3        
        //   575: lconst_0       
        //   576: lcmp           
        //   577: iflt            593
        //   580: aload           13
        //   582: ifnonnull       600
        //   585: aload_0        
        //   586: iconst_0       
        //   587: anewarray       Ljava/lang/Object;
        //   590: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.Vulcan_f:([Ljava/lang/Object;)V
        //   593: goto            600
        //   596: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   599: athrow         
        //   600: return         
        //    StackMapTable: 00 2C FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 01 07 00 18 03 49 07 00 18 43 01 4A 07 00 18 03 4B 07 00 18 43 07 00 4A 50 07 00 18 43 01 02 00 43 07 00 4A FF 00 55 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 03 03 00 01 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 03 03 00 02 01 07 00 3C 4E 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0D 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 03 03 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 6C 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 03 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 03 03 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 30 00 0F 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 03 03 03 03 01 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 FF 00 03 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 07 00 3C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     95     98     102    Ljava/lang/RuntimeException;
        //  102    110    113    117    Ljava/lang/RuntimeException;
        //  107    126    129    133    Ljava/lang/RuntimeException;
        //  117    147    150    154    Ljava/lang/RuntimeException;
        //  225    245    248    252    Ljava/lang/RuntimeException;
        //  242    258    261    265    Ljava/lang/RuntimeException;
        //  265    279    282    286    Ljava/lang/RuntimeException;
        //  276    292    295    299    Ljava/lang/RuntimeException;
        //  299    307    310    314    Ljava/lang/RuntimeException;
        //  409    425    428    432    Ljava/lang/RuntimeException;
        //  434    442    445    449    Ljava/lang/RuntimeException;
        //  439    461    464    468    Ljava/lang/RuntimeException;
        //  449    491    494    498    Ljava/lang/RuntimeException;
        //  502    593    596    600    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0117:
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
        final int length = (s = "r^\u0018el}I\b\u0007\u00063Y\u001elt!\br^\u0018el}Ho").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 89);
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
                                case 0 -> 11;
                                case 1 -> 99;
                                case 2 -> 36;
                                case 3 -> 80;
                                case 4 -> 65;
                                case 5 -> 69;
                                default -> 72;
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
