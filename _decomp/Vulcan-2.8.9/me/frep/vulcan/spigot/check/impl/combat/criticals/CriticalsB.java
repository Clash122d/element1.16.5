// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.criticals;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Criticals", type = 'B', complexType = "Modulo", description = "Tried to hit Critical hit on ground.")
public class CriticalsB extends AbstractCheck
{
    private static int Vulcan_y;
    private static final String b;
    
    public CriticalsB(final Vulcan_eR vulcan_eR) {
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
        //    29: ldc2_w          46507136319829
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
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_L:()I
        //    53: istore          13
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
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_U:([Ljava/lang/Object;)Z
        //    75: iload           13
        //    77: ifeq            117
        //    80: ifeq            484
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifeq            129
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_0       
        //   104: anewarray       Ljava/lang/Object;
        //   107: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_j:([Ljava/lang/Object;)I
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: iconst_2       
        //   118: if_icmpge       484
        //   121: aload_0        
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: getfield        me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   132: iconst_0       
        //   133: anewarray       Ljava/lang/Object;
        //   136: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_p:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QO;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_QO.Vulcan_l:([Ljava/lang/Object;)D
        //   146: ldc2_w          0.015625
        //   149: drem           
        //   150: dstore          14
        //   152: dload           14
        //   154: ldc2_w          1.0E-5
        //   157: dcmpg          
        //   158: iload           13
        //   160: lload_2        
        //   161: lconst_0       
        //   162: lcmp           
        //   163: ifle            192
        //   166: ifeq            190
        //   169: ifge            209
        //   172: goto            179
        //   175: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: dload           14
        //   181: dconst_0       
        //   182: dcmpl          
        //   183: goto            190
        //   186: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: iload           13
        //   192: ifeq            206
        //   195: ifle            209
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: iconst_1       
        //   206: goto            210
        //   209: iconst_0       
        //   210: istore          16
        //   212: aload_0        
        //   213: bipush          12
        //   215: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   218: dup            
        //   219: iconst_0       
        //   220: getstatic       me/frep/vulcan/spigot/Vulcan_D.LIQUID:Lme/frep/vulcan/spigot/Vulcan_D;
        //   223: aastore        
        //   224: dup            
        //   225: iconst_1       
        //   226: getstatic       me/frep/vulcan/spigot/Vulcan_D.TRAPDOOR:Lme/frep/vulcan/spigot/Vulcan_D;
        //   229: aastore        
        //   230: dup            
        //   231: iconst_2       
        //   232: getstatic       me/frep/vulcan/spigot/Vulcan_D.COLLIDING_VERTICALLY:Lme/frep/vulcan/spigot/Vulcan_D;
        //   235: aastore        
        //   236: dup            
        //   237: iconst_3       
        //   238: getstatic       me/frep/vulcan/spigot/Vulcan_D.BOAT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   241: aastore        
        //   242: dup            
        //   243: iconst_4       
        //   244: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   247: aastore        
        //   248: dup            
        //   249: iconst_5       
        //   250: getstatic       me/frep/vulcan/spigot/Vulcan_D.WEB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   253: aastore        
        //   254: dup            
        //   255: bipush          6
        //   257: getstatic       me/frep/vulcan/spigot/Vulcan_D.ENDER_PEARL:Lme/frep/vulcan/spigot/Vulcan_D;
        //   260: aastore        
        //   261: dup            
        //   262: bipush          7
        //   264: getstatic       me/frep/vulcan/spigot/Vulcan_D.CHORUS_FRUIT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   267: aastore        
        //   268: dup            
        //   269: bipush          8
        //   271: getstatic       me/frep/vulcan/spigot/Vulcan_D.SERVER_POSITION:Lme/frep/vulcan/spigot/Vulcan_D;
        //   274: aastore        
        //   275: dup            
        //   276: bipush          9
        //   278: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   281: aastore        
        //   282: dup            
        //   283: bipush          10
        //   285: getstatic       me/frep/vulcan/spigot/Vulcan_D.FLIGHT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   288: aastore        
        //   289: dup            
        //   290: bipush          11
        //   292: getstatic       me/frep/vulcan/spigot/Vulcan_D.SLAB:Lme/frep/vulcan/spigot/Vulcan_D;
        //   295: aastore        
        //   296: lload           9
        //   298: iconst_2       
        //   299: anewarray       Ljava/lang/Object;
        //   302: dup_x2         
        //   303: dup_x2         
        //   304: pop            
        //   305: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   308: iconst_1       
        //   309: swap           
        //   310: aastore        
        //   311: dup_x1         
        //   312: swap           
        //   313: iconst_0       
        //   314: swap           
        //   315: aastore        
        //   316: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_H:([Ljava/lang/Object;)Z
        //   319: istore          17
        //   321: iload           16
        //   323: iload           13
        //   325: lload_2        
        //   326: lconst_0       
        //   327: lcmp           
        //   328: ifle            348
        //   331: ifeq            346
        //   334: ifeq            469
        //   337: goto            344
        //   340: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: iload           17
        //   346: iload           13
        //   348: ifeq            410
        //   351: ifne            469
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: aload_0        
        //   362: lload_2        
        //   363: lconst_0       
        //   364: lcmp           
        //   365: ifle            414
        //   368: iload           13
        //   370: ifeq            414
        //   373: goto            380
        //   376: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   379: athrow         
        //   380: lload           11
        //   382: iconst_1       
        //   383: anewarray       Ljava/lang/Object;
        //   386: dup_x2         
        //   387: dup_x2         
        //   388: pop            
        //   389: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   392: iconst_0       
        //   393: swap           
        //   394: aastore        
        //   395: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_p:([Ljava/lang/Object;)D
        //   398: aload_0        
        //   399: getfield        me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_A:D
        //   402: dcmpl          
        //   403: goto            410
        //   406: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   409: athrow         
        //   410: ifle            484
        //   413: aload_0        
        //   414: new             Ljava/lang/StringBuilder;
        //   417: dup            
        //   418: invokespecial   java/lang/StringBuilder.<init>:()V
        //   421: getstatic       me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.b:Ljava/lang/String;
        //   424: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   427: dload           14
        //   429: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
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
        //   455: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_s:([Ljava/lang/Object;)V
        //   458: lload_2        
        //   459: lconst_0       
        //   460: lcmp           
        //   461: ifle            477
        //   464: iload           13
        //   466: ifne            484
        //   469: aload_0        
        //   470: iconst_0       
        //   471: anewarray       Ljava/lang/Object;
        //   474: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.Vulcan_f:([Ljava/lang/Object;)V
        //   477: goto            484
        //   480: invokestatic    me/frep/vulcan/spigot/check/impl/combat/criticals/CriticalsB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   483: athrow         
        //   484: return         
        //    StackMapTable: 00 21 FF 00 56 00 09 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 00 2D 00 0A 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 01 03 00 01 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 0A 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 01 03 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 81 00 0C 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 01 03 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0C 07 00 02 07 00 3A 04 07 00 22 04 04 04 04 01 03 01 01 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 36 07 42 07 00 1A F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     110    113    117    Ljava/lang/RuntimeException;
        //  117    122    125    129    Ljava/lang/RuntimeException;
        //  152    172    175    179    Ljava/lang/RuntimeException;
        //  169    183    186    190    Ljava/lang/RuntimeException;
        //  190    198    201    205    Ljava/lang/RuntimeException;
        //  321    337    340    344    Ljava/lang/RuntimeException;
        //  346    354    357    361    Ljava/lang/RuntimeException;
        //  351    373    376    380    Ljava/lang/RuntimeException;
        //  361    403    406    410    Ljava/lang/RuntimeException;
        //  414    477    480    484    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    
    public static void Vulcan_I(final int vulcan_y) {
        CriticalsB.Vulcan_y = vulcan_y;
    }
    
    public static int Vulcan_L() {
        return CriticalsB.Vulcan_y;
    }
    
    public static int Vulcan_b() {
        final int vulcan_L = Vulcan_L();
        try {
            if (vulcan_L == 0) {
                return 94;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_L() == 0) {
            Vulcan_I(61);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 99);
        final char[] charArray = "$rIGL\u007f.".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0140: {
                if (length > 1) {
                    break Label_0140;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 42;
                        case 1 -> 126;
                        case 2 -> 78;
                        case 3 -> 81;
                        case 4 -> 67;
                        case 5 -> 115;
                        default -> 112;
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
