// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'Y', complexType = "Rotation", description = "Generic rotation analysis heuristic.")
public class AimY extends AbstractCheck
{
    private static int Vulcan_Z;
    private static final String[] b;
    
    public AimY(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          22394429842471
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          101805075176407
        //    38: lxor           
        //    39: lstore          9
        //    41: pop2           
        //    42: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
        //    45: istore          11
        //    47: aload_2        
        //    48: lload           7
        //    50: iconst_1       
        //    51: anewarray       Ljava/lang/Object;
        //    54: dup_x2         
        //    55: dup_x2         
        //    56: pop            
        //    57: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    60: iconst_0       
        //    61: swap           
        //    62: aastore        
        //    63: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    66: iload           11
        //    68: ifeq            108
        //    71: ifeq            473
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: iload           11
        //    84: ifeq            120
        //    87: goto            94
        //    90: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: iconst_0       
        //    95: anewarray       Ljava/lang/Object;
        //    98: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_j:([Ljava/lang/Object;)I
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_3       
        //   109: if_icmpge       473
        //   112: aload_0        
        //   113: goto            120
        //   116: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   119: athrow         
        //   120: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   123: iconst_0       
        //   124: anewarray       Ljava/lang/Object;
        //   127: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_M:([Ljava/lang/Object;)F
        //   137: fstore          12
        //   139: aload_0        
        //   140: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   143: iconst_0       
        //   144: anewarray       Ljava/lang/Object;
        //   147: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_D:([Ljava/lang/Object;)F
        //   157: fstore          13
        //   159: fload           13
        //   161: fload           12
        //   163: fsub           
        //   164: invokestatic    java/lang/Math.abs:(F)F
        //   167: fstore          14
        //   169: aload_0        
        //   170: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   173: iconst_0       
        //   174: anewarray       Ljava/lang/Object;
        //   177: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   180: iconst_0       
        //   181: anewarray       Ljava/lang/Object;
        //   184: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_k:([Ljava/lang/Object;)D
        //   187: dstore          15
        //   189: aload_0        
        //   190: iconst_3       
        //   191: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   194: dup            
        //   195: iconst_0       
        //   196: getstatic       me/frep/vulcan/spigot/Vulcan_D.TELEPORT:Lme/frep/vulcan/spigot/Vulcan_D;
        //   199: aastore        
        //   200: dup            
        //   201: iconst_1       
        //   202: getstatic       me/frep/vulcan/spigot/Vulcan_D.DEATH:Lme/frep/vulcan/spigot/Vulcan_D;
        //   205: aastore        
        //   206: dup            
        //   207: iconst_2       
        //   208: getstatic       me/frep/vulcan/spigot/Vulcan_D.WORLD_CHANGE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   211: aastore        
        //   212: lload           9
        //   214: iconst_2       
        //   215: anewarray       Ljava/lang/Object;
        //   218: dup_x2         
        //   219: dup_x2         
        //   220: pop            
        //   221: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   224: iconst_1       
        //   225: swap           
        //   226: aastore        
        //   227: dup_x1         
        //   228: swap           
        //   229: iconst_0       
        //   230: swap           
        //   231: aastore        
        //   232: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_H:([Ljava/lang/Object;)Z
        //   235: iload           11
        //   237: ifeq            300
        //   240: ifne            292
        //   243: goto            250
        //   246: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   249: athrow         
        //   250: aload_0        
        //   251: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   254: iconst_0       
        //   255: anewarray       Ljava/lang/Object;
        //   258: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_F:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_e5;
        //   261: iconst_0       
        //   262: anewarray       Ljava/lang/Object;
        //   265: invokevirtual   me/frep/vulcan/spigot/Vulcan_e5.Vulcan_H:([Ljava/lang/Object;)I
        //   268: iload           11
        //   270: ifeq            300
        //   273: goto            280
        //   276: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   279: athrow         
        //   280: bipush          20
        //   282: if_icmpge       303
        //   285: goto            292
        //   288: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: iconst_1       
        //   293: goto            300
        //   296: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   299: athrow         
        //   300: goto            304
        //   303: iconst_0       
        //   304: istore          17
        //   306: iload           17
        //   308: iload           11
        //   310: lload_3        
        //   311: lconst_0       
        //   312: lcmp           
        //   313: iflt            338
        //   316: ifeq            336
        //   319: ifeq            330
        //   322: goto            329
        //   325: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   328: athrow         
        //   329: return         
        //   330: dload           15
        //   332: ldc2_w          0.6
        //   335: dcmpl          
        //   336: iload           11
        //   338: lload_3        
        //   339: lconst_0       
        //   340: lcmp           
        //   341: ifle            377
        //   344: ifeq            369
        //   347: ifle            473
        //   350: goto            357
        //   353: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   356: athrow         
        //   357: fload           14
        //   359: ldc             20.0
        //   361: fcmpl          
        //   362: goto            369
        //   365: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   368: athrow         
        //   369: lload_3        
        //   370: lconst_0       
        //   371: lcmp           
        //   372: ifle            403
        //   375: iload           11
        //   377: ifeq            403
        //   380: ifle            473
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: dload           15
        //   392: ldc2_w          10.0
        //   395: dcmpg          
        //   396: goto            403
        //   399: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: ifge            473
        //   406: aload_0        
        //   407: new             Ljava/lang/StringBuilder;
        //   410: dup            
        //   411: invokespecial   java/lang/StringBuilder.<init>:()V
        //   414: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimY.b:[Ljava/lang/String;
        //   417: iconst_0       
        //   418: aaload         
        //   419: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   422: fload           14
        //   424: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   427: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimY.b:[Ljava/lang/String;
        //   430: iconst_1       
        //   431: aaload         
        //   432: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   435: dload           15
        //   437: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   440: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   443: lload           5
        //   445: iconst_2       
        //   446: anewarray       Ljava/lang/Object;
        //   449: dup_x2         
        //   450: dup_x2         
        //   451: pop            
        //   452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   455: iconst_1       
        //   456: swap           
        //   457: aastore        
        //   458: dup_x1         
        //   459: swap           
        //   460: iconst_0       
        //   461: swap           
        //   462: aastore        
        //   463: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_s:([Ljava/lang/Object;)V
        //   466: goto            473
        //   469: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   472: athrow         
        //   473: return         
        //    StackMapTable: 00 22 FF 00 4D 00 08 07 00 02 07 00 37 07 00 21 04 04 04 04 01 00 01 07 00 19 03 48 07 00 19 43 07 00 02 49 07 00 19 43 01 47 07 00 19 43 07 00 02 FF 00 7D 00 0C 07 00 02 07 00 37 07 00 21 04 04 04 04 01 02 02 02 03 00 01 07 00 19 03 59 07 00 19 43 01 47 07 00 19 03 43 07 00 19 43 01 02 40 01 FF 00 14 00 0D 07 00 02 07 00 37 07 00 21 04 04 04 04 01 02 02 02 03 01 00 01 07 00 19 03 00 45 01 FF 00 01 00 0D 07 00 02 07 00 37 07 00 21 04 04 04 04 01 02 02 02 03 01 00 02 01 01 4E 07 00 19 03 47 07 00 19 43 01 FF 00 07 00 0D 07 00 02 07 00 37 07 00 21 04 04 04 04 01 02 02 02 03 01 00 02 01 01 48 07 00 19 03 48 07 00 19 43 01 F7 00 41 07 00 19 FF 00 03 00 08 07 00 02 07 00 37 07 00 21 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  47     74     77     81     Ljava/lang/RuntimeException;
        //  71     87     90     94     Ljava/lang/RuntimeException;
        //  81     101    104    108    Ljava/lang/RuntimeException;
        //  108    113    116    120    Ljava/lang/RuntimeException;
        //  189    243    246    250    Ljava/lang/RuntimeException;
        //  240    273    276    280    Ljava/lang/RuntimeException;
        //  250    285    288    292    Ljava/lang/RuntimeException;
        //  280    293    296    300    Ljava/lang/RuntimeException;
        //  306    322    325    329    Ljava/lang/RuntimeException;
        //  336    350    353    357    Ljava/lang/RuntimeException;
        //  347    362    365    369    Ljava/lang/RuntimeException;
        //  369    383    386    390    Ljava/lang/RuntimeException;
        //  380    396    399    403    Ljava/lang/RuntimeException;
        //  403    466    469    473    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0081:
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
    
    public static void Vulcan_R(final int vulcan_Z) {
        AimY.Vulcan_Z = vulcan_Z;
    }
    
    public static int Vulcan_p() {
        return AimY.Vulcan_Z;
    }
    
    public static int Vulcan_d() {
        final int vulcan_p = Vulcan_p();
        try {
            if (vulcan_p == 0) {
                return 21;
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
        final String[] b2 = new String[2];
        final int n = 27;
        int n2 = 0;
        final String s;
        final int length = (s = "*\u000ei\u0006\u001a\u0006n\u0003f\u0013S?").length();
        int char1 = 5;
        Vulcan_R(n);
        int index = -1;
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n5;
                int n4;
                final int n3 = n4 = (n5 = 112);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n6 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n5 = (n4 = n6);
                        do {
                            final char c = charArray[n4];
                            charArray[n5] = (char)(c ^ (n3 ^ switch (n6 % 7) {
                                case 0 -> 62;
                                case 1 -> 23;
                                case 2 -> 127;
                                case 3 -> 16;
                                case 4 -> 87;
                                case 5 -> 114;
                                default -> 32;
                            }));
                            ++n6;
                        } while (n3 == 0);
                    }
                    if (length2 > n6) {
                        continue;
                    }
                    break;
                }
                b2[n2++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
