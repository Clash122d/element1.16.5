// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.invalid;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Invalid", type = 'E', complexType = "X/Z", description = "Too large X/Z-Axis movement.")
public class InvalidE extends AbstractCheck
{
    private static final String b;
    
    public InvalidE(final Vulcan_eR vulcan_eR) {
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidJ.Vulcan_J:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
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
        //    77: ifnonnull       105
        //    80: ifeq            574
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: ifnonnull       147
        //   110: ifne            574
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: aload           13
        //   123: ifnonnull       151
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: iconst_0       
        //   134: anewarray       Ljava/lang/Object;
        //   137: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_n:([Ljava/lang/Object;)Z
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   146: athrow         
        //   147: ifne            574
        //   150: aload_0        
        //   151: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   154: iconst_0       
        //   155: anewarray       Ljava/lang/Object;
        //   158: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   168: dstore          14
        //   170: aload_0        
        //   171: bipush          22
        //   173: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   176: dup            
        //   177: iconst_0       
        //   178: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   181: aastore        
        //   182: dup            
        //   183: iconst_1       
        //   184: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   187: aastore        
        //   188: dup            
        //   189: iconst_2       
        //   190: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   193: aastore        
        //   194: dup            
        //   195: iconst_3       
        //   196: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   199: aastore        
        //   200: dup            
        //   201: iconst_4       
        //   202: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   205: aastore        
        //   206: dup            
        //   207: iconst_5       
        //   208: getstatic       me/frep/vulcan/spigot/Vulcan_D.JOINED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   211: aastore        
        //   212: dup            
        //   213: bipush          6
        //   215: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   218: aastore        
        //   219: dup            
        //   220: bipush          7
        //   222: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   225: aastore        
        //   226: dup            
        //   227: bipush          8
        //   229: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   232: aastore        
        //   233: dup            
        //   234: bipush          9
        //   236: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   239: aastore        
        //   240: dup            
        //   241: bipush          10
        //   243: getstatic       me/frep/vulcan/spigot/Vulcan_D.DOLPHINS_GRACE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   246: aastore        
        //   247: dup            
        //   248: bipush          11
        //   250: getstatic       me/frep/vulcan/spigot/Vulcan_D.SOUL_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   253: aastore        
        //   254: dup            
        //   255: bipush          12
        //   257: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   260: aastore        
        //   261: dup            
        //   262: bipush          13
        //   264: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   267: aastore        
        //   268: dup            
        //   269: bipush          14
        //   271: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLEEPING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   274: aastore        
        //   275: dup            
        //   276: bipush          15
        //   278: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   281: aastore        
        //   282: dup            
        //   283: bipush          16
        //   285: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   288: aastore        
        //   289: dup            
        //   290: bipush          17
        //   292: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENTITY_CRAM_FIX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   295: aastore        
        //   296: dup            
        //   297: bipush          18
        //   299: getstatic       me/frep/vulcan/spigot/Vulcan_D.HIGH_SPEED:Lme/frep/vulcan/spigot/Vulcan_D;
        //   302: aastore        
        //   303: dup            
        //   304: bipush          19
        //   306: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER_BOX:Lme/frep/vulcan/spigot/Vulcan_D;
        //   309: aastore        
        //   310: dup            
        //   311: bipush          20
        //   313: getstatic       me/frep/vulcan/spigot/Vulcan_D.SHULKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   316: aastore        
        //   317: dup            
        //   318: bipush          21
        //   320: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHUNK:Lme/frep/vulcan/spigot/Vulcan_D;
        //   323: aastore        
        //   324: lload           9
        //   326: iconst_2       
        //   327: anewarray       Ljava/lang/Object;
        //   330: dup_x2         
        //   331: dup_x2         
        //   332: pop            
        //   333: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   336: iconst_1       
        //   337: swap           
        //   338: aastore        
        //   339: dup_x1         
        //   340: swap           
        //   341: iconst_0       
        //   342: swap           
        //   343: aastore        
        //   344: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_H:([Ljava/lang/Object;)Z
        //   347: istore          16
        //   349: dload           14
        //   351: ldc2_w          3.5
        //   354: dcmpl          
        //   355: aload           13
        //   357: lload_2        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: iflt            391
        //   363: ifnonnull       389
        //   366: ifle            408
        //   369: goto            376
        //   372: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   375: athrow         
        //   376: dload           14
        //   378: ldc2_w          100.0
        //   381: dcmpg          
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: aload           13
        //   391: ifnonnull       405
        //   394: ifge            408
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: iconst_1       
        //   405: goto            409
        //   408: iconst_0       
        //   409: istore          17
        //   411: iload           17
        //   413: aload           13
        //   415: lload_2        
        //   416: lconst_0       
        //   417: lcmp           
        //   418: iflt            438
        //   421: ifnonnull       436
        //   424: ifeq            559
        //   427: goto            434
        //   430: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   433: athrow         
        //   434: iload           16
        //   436: aload           13
        //   438: ifnonnull       500
        //   441: ifne            559
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: aload_0        
        //   452: aload           13
        //   454: lload_2        
        //   455: lconst_0       
        //   456: lcmp           
        //   457: iflt            545
        //   460: ifnonnull       504
        //   463: goto            470
        //   466: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   469: athrow         
        //   470: lload           11
        //   472: iconst_1       
        //   473: anewarray       Ljava/lang/Object;
        //   476: dup_x2         
        //   477: dup_x2         
        //   478: pop            
        //   479: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   482: iconst_0       
        //   483: swap           
        //   484: aastore        
        //   485: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_p:([Ljava/lang/Object;)D
        //   488: aload_0        
        //   489: getfield        me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_A:D
        //   492: dcmpl          
        //   493: goto            500
        //   496: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: ifle            574
        //   503: aload_0        
        //   504: new             Ljava/lang/StringBuilder;
        //   507: dup            
        //   508: invokespecial   java/lang/StringBuilder.<init>:()V
        //   511: getstatic       me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.b:Ljava/lang/String;
        //   514: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   517: dload           14
        //   519: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   522: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   525: lload           5
        //   527: iconst_2       
        //   528: anewarray       Ljava/lang/Object;
        //   531: dup_x2         
        //   532: dup_x2         
        //   533: pop            
        //   534: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   537: iconst_1       
        //   538: swap           
        //   539: aastore        
        //   540: dup_x1         
        //   541: swap           
        //   542: iconst_0       
        //   543: swap           
        //   544: aastore        
        //   545: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_s:([Ljava/lang/Object;)V
        //   548: lload_2        
        //   549: lconst_0       
        //   550: lcmp           
        //   551: ifle            567
        //   554: aload           13
        //   556: ifnull          574
        //   559: aload_0        
        //   560: iconst_0       
        //   561: anewarray       Ljava/lang/Object;
        //   564: invokevirtual   me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.Vulcan_f:([Ljava/lang/Object;)V
        //   567: goto            574
        //   570: invokestatic    me/frep/vulcan/spigot/check/impl/player/invalid/InvalidE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   573: athrow         
        //   574: return         
        //    StackMapTable: 00 25 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 43 07 00 02 FF 00 DC 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 01 07 00 18 03 48 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 00 02 01 07 00 3C 48 07 00 18 03 40 01 02 40 01 FF 00 14 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 01 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 28 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 01 01 00 02 07 00 02 07 00 3A 0D 07 42 07 00 18 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    113    116    120    Ljava/lang/RuntimeException;
        //  110    126    129    133    Ljava/lang/RuntimeException;
        //  120    140    143    147    Ljava/lang/RuntimeException;
        //  349    369    372    376    Ljava/lang/RuntimeException;
        //  366    382    385    389    Ljava/lang/RuntimeException;
        //  389    397    400    404    Ljava/lang/RuntimeException;
        //  411    427    430    434    Ljava/lang/RuntimeException;
        //  436    444    447    451    Ljava/lang/RuntimeException;
        //  441    463    466    470    Ljava/lang/RuntimeException;
        //  451    493    496    500    Ljava/lang/RuntimeException;
        //  504    567    570    574    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0120:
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
        final int n = n2 = (n3 = 35);
        final char[] charArray = "Oe\u0013>o]7\u0016".toCharArray();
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
                        case 0 -> 8;
                        case 1 -> 35;
                        case 2 -> 92;
                        case 3 -> 105;
                        case 4 -> 45;
                        case 5 -> 38;
                        default -> 78;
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
