// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.noslow;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "No Slow", type = 'C', complexType = "Web", description = "Moving too quickly in a web.")
public class NoSlowC extends AbstractCheck
{
    private static String Vulcan_d;
    private static final String[] b;
    
    public NoSlowC(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          487416504364
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          73208193498323
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          101805075176407
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          127598532482992
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_U:()Ljava/lang/String;
        //    60: astore          15
        //    62: aload           4
        //    64: lload           9
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_s:([Ljava/lang/Object;)Z
        //    82: ifeq            532
        //    85: aload_0        
        //    86: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //    96: iconst_0       
        //    97: anewarray       Ljava/lang/Object;
        //   100: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_I:([Ljava/lang/Object;)D
        //   103: dstore          16
        //   105: aload_0        
        //   106: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   109: lload           5
        //   111: dup2_x1        
        //   112: pop2           
        //   113: ldc             0.09
        //   115: iconst_3       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x1         
        //   120: swap           
        //   121: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   124: iconst_2       
        //   125: swap           
        //   126: aastore        
        //   127: dup_x1         
        //   128: swap           
        //   129: iconst_1       
        //   130: swap           
        //   131: aastore        
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   138: iconst_0       
        //   139: swap           
        //   140: aastore        
        //   141: invokestatic    me/frep/vulcan/spigot/Vulcan_eS.Vulcan_K:([Ljava/lang/Object;)F
        //   144: f2d            
        //   145: dstore          18
        //   147: aload_0        
        //   148: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   151: iconst_0       
        //   152: anewarray       Ljava/lang/Object;
        //   155: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   158: iconst_0       
        //   159: anewarray       Ljava/lang/Object;
        //   162: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_yV:([Ljava/lang/Object;)Z
        //   165: istore          20
        //   167: aload_0        
        //   168: bipush          15
        //   170: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   173: dup            
        //   174: iconst_0       
        //   175: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   178: aastore        
        //   179: dup            
        //   180: iconst_1       
        //   181: getstatic       me/frep/vulcan/spigot/Vulcan_D.CREATIVE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   184: aastore        
        //   185: dup            
        //   186: iconst_2       
        //   187: getstatic       me/frep/vulcan/spigot/Vulcan_D.VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   190: aastore        
        //   191: dup            
        //   192: iconst_3       
        //   193: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   196: aastore        
        //   197: dup            
        //   198: iconst_4       
        //   199: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   202: aastore        
        //   203: dup            
        //   204: iconst_5       
        //   205: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   208: aastore        
        //   209: dup            
        //   210: bipush          6
        //   212: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   215: aastore        
        //   216: dup            
        //   217: bipush          7
        //   219: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   222: aastore        
        //   223: dup            
        //   224: bipush          8
        //   226: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   229: aastore        
        //   230: dup            
        //   231: bipush          9
        //   233: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEPTH_STRIDER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   236: aastore        
        //   237: dup            
        //   238: bipush          10
        //   240: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION_FAST:Lme/frep/vulcan/spigot/Vulcan_D;
        //   243: aastore        
        //   244: dup            
        //   245: bipush          11
        //   247: getstatic       me/frep/vulcan/spigot/Vulcan_D.ELYTRA:Lme/frep/vulcan/spigot/Vulcan_D;
        //   250: aastore        
        //   251: dup            
        //   252: bipush          12
        //   254: getstatic       me/frep/vulcan/spigot/Vulcan_D.GLIDING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   257: aastore        
        //   258: dup            
        //   259: bipush          13
        //   261: getstatic       me/frep/vulcan/spigot/Vulcan_D.ATTRIBUTE_MODIFIER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   264: aastore        
        //   265: dup            
        //   266: bipush          14
        //   268: getstatic       me/frep/vulcan/spigot/Vulcan_D.SWIMMING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   271: aastore        
        //   272: lload           11
        //   274: iconst_2       
        //   275: anewarray       Ljava/lang/Object;
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   284: iconst_1       
        //   285: swap           
        //   286: aastore        
        //   287: dup_x1         
        //   288: swap           
        //   289: iconst_0       
        //   290: swap           
        //   291: aastore        
        //   292: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_H:([Ljava/lang/Object;)Z
        //   295: istore          21
        //   297: iload           20
        //   299: aload           15
        //   301: lload_2        
        //   302: lconst_0       
        //   303: lcmp           
        //   304: ifle            334
        //   307: ifnull          332
        //   310: ifeq            351
        //   313: goto            320
        //   316: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   319: athrow         
        //   320: dload           16
        //   322: dload           18
        //   324: dcmpl          
        //   325: goto            332
        //   328: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   331: athrow         
        //   332: aload           15
        //   334: ifnull          348
        //   337: ifle            351
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: iconst_1       
        //   348: goto            352
        //   351: iconst_0       
        //   352: istore          22
        //   354: iload           22
        //   356: aload           15
        //   358: lload_2        
        //   359: lconst_0       
        //   360: lcmp           
        //   361: iflt            381
        //   364: ifnull          379
        //   367: ifeq            517
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: iload           21
        //   379: aload           15
        //   381: ifnull          443
        //   384: ifne            517
        //   387: goto            394
        //   390: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   393: athrow         
        //   394: aload_0        
        //   395: aload           15
        //   397: lload_2        
        //   398: lconst_0       
        //   399: lcmp           
        //   400: iflt            483
        //   403: ifnull          447
        //   406: goto            413
        //   409: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: lload           13
        //   415: iconst_1       
        //   416: anewarray       Ljava/lang/Object;
        //   419: dup_x2         
        //   420: dup_x2         
        //   421: pop            
        //   422: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   425: iconst_0       
        //   426: swap           
        //   427: aastore        
        //   428: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_p:([Ljava/lang/Object;)D
        //   431: aload_0        
        //   432: getfield        me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_A:D
        //   435: dcmpl          
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: ifle            532
        //   446: aload_0        
        //   447: new             Ljava/lang/StringBuilder;
        //   450: dup            
        //   451: invokespecial   java/lang/StringBuilder.<init>:()V
        //   454: getstatic       me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.b:[Ljava/lang/String;
        //   457: iconst_0       
        //   458: aaload         
        //   459: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   462: dload           16
        //   464: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   467: getstatic       me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.b:[Ljava/lang/String;
        //   470: iconst_1       
        //   471: aaload         
        //   472: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   475: dload           18
        //   477: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   480: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   483: lload           7
        //   485: iconst_2       
        //   486: anewarray       Ljava/lang/Object;
        //   489: dup_x2         
        //   490: dup_x2         
        //   491: pop            
        //   492: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   495: iconst_1       
        //   496: swap           
        //   497: aastore        
        //   498: dup_x1         
        //   499: swap           
        //   500: iconst_0       
        //   501: swap           
        //   502: aastore        
        //   503: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_s:([Ljava/lang/Object;)V
        //   506: lload_2        
        //   507: lconst_0       
        //   508: lcmp           
        //   509: ifle            525
        //   512: aload           15
        //   514: ifnonnull       532
        //   517: aload_0        
        //   518: iconst_0       
        //   519: anewarray       Ljava/lang/Object;
        //   522: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.Vulcan_f:([Ljava/lang/Object;)V
        //   525: goto            532
        //   528: invokestatic    me/frep/vulcan/spigot/check/impl/movement/noslow/NoSlowC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   531: athrow         
        //   532: return         
        //    StackMapTable: 00 1A FF 01 3C 00 0E 07 00 02 07 00 88 04 07 00 22 04 04 04 04 04 07 00 8A 03 03 01 01 00 01 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 0E 07 00 02 07 00 88 04 07 00 22 04 04 04 04 04 07 00 8A 03 03 01 01 00 02 01 07 00 8A 48 07 00 1A 03 40 01 02 40 01 FF 00 14 00 0F 07 00 02 07 00 88 04 07 00 22 04 04 04 04 04 07 00 8A 03 03 01 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0F 07 00 02 07 00 88 04 07 00 22 04 04 04 04 04 07 00 8A 03 03 01 01 01 00 02 01 07 00 8A 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FF 00 23 00 0F 07 00 02 07 00 88 04 07 00 22 04 04 04 04 04 07 00 8A 03 03 01 01 01 00 02 07 00 02 07 00 8A 21 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 88 04 07 00 22 04 04 04 04 04 07 00 8A 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  297    313    316    320    Ljava/lang/RuntimeException;
        //  310    325    328    332    Ljava/lang/RuntimeException;
        //  332    340    343    347    Ljava/lang/RuntimeException;
        //  354    370    373    377    Ljava/lang/RuntimeException;
        //  379    387    390    394    Ljava/lang/RuntimeException;
        //  384    406    409    413    Ljava/lang/RuntimeException;
        //  394    436    439    443    Ljava/lang/RuntimeException;
        //  447    525    528    532    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0394:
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
    
    public static void Vulcan_U(final String vulcan_d) {
        NoSlowC.Vulcan_d = vulcan_d;
    }
    
    public static String Vulcan_U() {
        return NoSlowC.Vulcan_d;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        final String[] b2 = new String[2];
        final String s = "zKSJG";
        int n = 0;
        Vulcan_U(s);
        final String s2;
        final int length = (s2 = "1/\u000b\"8T\u0002h\u0005u'\u0006.d").length();
        int char1 = 8;
        int index = -1;
        Label_0027: {
            break Label_0027;
            do {
                char1 = s2.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 18);
                ++index;
                final String s3 = s2;
                final int beginIndex = index;
                final char[] charArray = s3.substring(beginIndex, beginIndex + char1).toCharArray();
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
                                case 0 -> 71;
                                case 1 -> 88;
                                case 2 -> 117;
                                case 3 -> 68;
                                case 4 -> 75;
                                case 5 -> 30;
                                default -> 74;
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
