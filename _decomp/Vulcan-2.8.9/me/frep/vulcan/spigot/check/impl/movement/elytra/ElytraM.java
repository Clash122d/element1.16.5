// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.movement.elytra;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Elytra", type = 'M', complexType = "Ascending", description = "Invalid ascension pattern.")
public class ElytraM extends AbstractCheck
{
    private static final String[] b;
    
    public ElytraM(final Vulcan_eR vulcan_eR) {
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
        //    80: ifeq            500
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iconst_0       
        //    92: anewarray       Ljava/lang/Object;
        //    95: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_i:([Ljava/lang/Object;)Z
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           13
        //   107: ifnull          157
        //   110: ifne            500
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: aload_0        
        //   121: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   124: aload           13
        //   126: ifnull          165
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iconst_0       
        //   137: anewarray       Ljava/lang/Object;
        //   140: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_w:([Ljava/lang/Object;)Z
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: ifne            161
        //   160: return         
        //   161: aload_0        
        //   162: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   165: iconst_0       
        //   166: anewarray       Ljava/lang/Object;
        //   169: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_F:([Ljava/lang/Object;)D
        //   179: dstore          14
        //   181: dload           14
        //   183: invokestatic    java/lang/Math.abs:(D)D
        //   186: lload_2        
        //   187: lconst_0       
        //   188: lcmp           
        //   189: ifle            228
        //   192: ldc2_w          0.01
        //   195: aload           13
        //   197: ifnull          227
        //   200: dcmpl          
        //   201: ifle            500
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   210: athrow         
        //   211: ldc2_w          0.01
        //   214: dload           14
        //   216: ldc2_w          0.01
        //   219: drem           
        //   220: goto            227
        //   223: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   226: athrow         
        //   227: drem           
        //   228: dstore          16
        //   230: aload_0        
        //   231: bipush          9
        //   233: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   236: dup            
        //   237: iconst_0       
        //   238: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   241: aastore        
        //   242: dup            
        //   243: iconst_1       
        //   244: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLIME:Lme/frep/vulcan/spigot/Vulcan_D;
        //   247: aastore        
        //   248: dup            
        //   249: iconst_2       
        //   250: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLOW_FALLING:Lme/frep/vulcan/spigot/Vulcan_D;
        //   253: aastore        
        //   254: dup            
        //   255: iconst_3       
        //   256: getstatic       me/frep/vulcan/spigot/Vulcan_D.LEVITATION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   259: aastore        
        //   260: dup            
        //   261: iconst_4       
        //   262: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   265: aastore        
        //   266: dup            
        //   267: iconst_5       
        //   268: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUBBLE_COLUMN:Lme/frep/vulcan/spigot/Vulcan_D;
        //   271: aastore        
        //   272: dup            
        //   273: bipush          6
        //   275: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   278: aastore        
        //   279: dup            
        //   280: bipush          7
        //   282: getstatic       me/frep/vulcan/spigot/Vulcan_D.RIPTIDE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   285: aastore        
        //   286: dup            
        //   287: bipush          8
        //   289: getstatic       me/frep/vulcan/spigot/Vulcan_D.BUKKIT_VELOCITY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   292: aastore        
        //   293: lload           9
        //   295: iconst_2       
        //   296: anewarray       Ljava/lang/Object;
        //   299: dup_x2         
        //   300: dup_x2         
        //   301: pop            
        //   302: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   305: iconst_1       
        //   306: swap           
        //   307: aastore        
        //   308: dup_x1         
        //   309: swap           
        //   310: iconst_0       
        //   311: swap           
        //   312: aastore        
        //   313: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_H:([Ljava/lang/Object;)Z
        //   316: istore          18
        //   318: dload           16
        //   320: ldc2_w          1.0E-8
        //   323: dcmpg          
        //   324: aload           13
        //   326: lload_2        
        //   327: lconst_0       
        //   328: lcmp           
        //   329: ifle            349
        //   332: ifnull          347
        //   335: ifge            485
        //   338: goto            345
        //   341: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: iload           18
        //   347: aload           13
        //   349: ifnull          411
        //   352: ifne            485
        //   355: goto            362
        //   358: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   361: athrow         
        //   362: aload_0        
        //   363: aload           13
        //   365: lload_2        
        //   366: lconst_0       
        //   367: lcmp           
        //   368: ifle            451
        //   371: ifnull          415
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: lload           11
        //   383: iconst_1       
        //   384: anewarray       Ljava/lang/Object;
        //   387: dup_x2         
        //   388: dup_x2         
        //   389: pop            
        //   390: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   393: iconst_0       
        //   394: swap           
        //   395: aastore        
        //   396: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_p:([Ljava/lang/Object;)D
        //   399: aload_0        
        //   400: getfield        me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_A:D
        //   403: dcmpl          
        //   404: goto            411
        //   407: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: ifle            500
        //   414: aload_0        
        //   415: new             Ljava/lang/StringBuilder;
        //   418: dup            
        //   419: invokespecial   java/lang/StringBuilder.<init>:()V
        //   422: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.b:[Ljava/lang/String;
        //   425: iconst_0       
        //   426: aaload         
        //   427: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   430: dload           14
        //   432: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   435: getstatic       me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.b:[Ljava/lang/String;
        //   438: iconst_1       
        //   439: aaload         
        //   440: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   443: dload           16
        //   445: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   448: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   451: lload           5
        //   453: iconst_2       
        //   454: anewarray       Ljava/lang/Object;
        //   457: dup_x2         
        //   458: dup_x2         
        //   459: pop            
        //   460: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   463: iconst_1       
        //   464: swap           
        //   465: aastore        
        //   466: dup_x1         
        //   467: swap           
        //   468: iconst_0       
        //   469: swap           
        //   470: aastore        
        //   471: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_s:([Ljava/lang/Object;)V
        //   474: lload_2        
        //   475: lconst_0       
        //   476: lcmp           
        //   477: ifle            493
        //   480: aload           13
        //   482: ifnonnull       500
        //   485: aload_0        
        //   486: iconst_0       
        //   487: anewarray       Ljava/lang/Object;
        //   490: invokevirtual   me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.Vulcan_f:([Ljava/lang/Object;)V
        //   493: goto            500
        //   496: invokestatic    me/frep/vulcan/spigot/check/impl/movement/elytra/ElytraM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   499: athrow         
        //   500: return         
        //    StackMapTable: 00 21 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 00 01 07 00 18 03 4A 07 00 18 43 01 4A 07 00 18 03 4B 07 00 18 43 07 00 48 50 07 00 18 43 01 03 43 07 00 48 FF 00 29 00 0A 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 00 01 07 00 18 03 4B 07 00 18 FF 00 03 00 0A 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 00 02 03 03 40 03 FF 00 70 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 00 01 07 00 18 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 00 02 01 07 00 3C 48 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FF 00 23 00 0C 07 00 02 07 00 3A 04 07 00 20 04 04 04 04 07 00 3C 03 03 01 00 02 07 00 02 07 00 3C 21 07 42 07 00 18 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     98     101    105    Ljava/lang/RuntimeException;
        //  105    113    116    120    Ljava/lang/RuntimeException;
        //  110    129    132    136    Ljava/lang/RuntimeException;
        //  120    150    153    157    Ljava/lang/RuntimeException;
        //  181    204    207    211    Ljava/lang/RuntimeException;
        //  200    220    223    227    Ljava/lang/RuntimeException;
        //  318    338    341    345    Ljava/lang/RuntimeException;
        //  347    355    358    362    Ljava/lang/RuntimeException;
        //  352    374    377    381    Ljava/lang/RuntimeException;
        //  362    404    407    411    Ljava/lang/RuntimeException;
        //  415    493    496    500    Ljava/lang/RuntimeException;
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
        final String[] b2 = new String[2];
        int n = 0;
        final String s;
        final int length = (s = "3\u0011&\u00030\u000e[\u0003w\u0019w").length();
        int char1 = 7;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 114);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0191: {
                        if (length2 > 1) {
                            break Label_0191;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 37;
                                case 1 -> 6;
                                case 2 -> 56;
                                case 3 -> 5;
                                case 4 -> 35;
                                case 5 -> 37;
                                default -> 20;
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
