// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'A', complexType = "Slope", description = "Invalid pitch change.")
public class AimA extends AbstractCheck
{
    private static final String[] b;
    
    public AimA(final Vulcan_eR vulcan_eR) {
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
        //    21: ldc2_w          4630715109867
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          22394429842471
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          127598532482992
        //    45: lxor           
        //    46: lstore          11
        //    48: pop2           
        //    49: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_p:()I
        //    52: istore          13
        //    54: aload_2        
        //    55: lload           9
        //    57: iconst_1       
        //    58: anewarray       Ljava/lang/Object;
        //    61: dup_x2         
        //    62: dup_x2         
        //    63: pop            
        //    64: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    73: iload           13
        //    75: ifeq            115
        //    78: ifeq            406
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iload           13
        //    91: ifeq            127
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: iconst_0       
        //   102: anewarray       Ljava/lang/Object;
        //   105: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_j:([Ljava/lang/Object;)I
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_3       
        //   116: if_icmpge       406
        //   119: aload_0        
        //   120: goto            127
        //   123: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   126: athrow         
        //   127: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   130: iconst_0       
        //   131: anewarray       Ljava/lang/Object;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   137: iconst_0       
        //   138: anewarray       Ljava/lang/Object;
        //   141: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   144: fstore          14
        //   146: aload_0        
        //   147: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   164: fstore          15
        //   166: fload           15
        //   168: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   171: lload           5
        //   173: dup2_x1        
        //   174: pop2           
        //   175: iconst_2       
        //   176: anewarray       Ljava/lang/Object;
        //   179: dup_x1         
        //   180: swap           
        //   181: iconst_1       
        //   182: swap           
        //   183: aastore        
        //   184: dup_x2         
        //   185: dup_x2         
        //   186: pop            
        //   187: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   190: iconst_0       
        //   191: swap           
        //   192: aastore        
        //   193: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_Z:([Ljava/lang/Object;)Z
        //   196: iload           13
        //   198: lload_3        
        //   199: lconst_0       
        //   200: lcmp           
        //   201: iflt            231
        //   204: ifeq            229
        //   207: ifeq            248
        //   210: goto            217
        //   213: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: fload           14
        //   219: ldc             0.5
        //   221: fcmpl          
        //   222: goto            229
        //   225: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   228: athrow         
        //   229: iload           13
        //   231: ifeq            245
        //   234: ifle            248
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: iconst_1       
        //   245: goto            249
        //   248: iconst_0       
        //   249: istore          16
        //   251: iload           16
        //   253: iload           13
        //   255: ifeq            317
        //   258: ifeq            391
        //   261: goto            268
        //   264: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: aload_0        
        //   269: lload_3        
        //   270: lconst_0       
        //   271: lcmp           
        //   272: iflt            321
        //   275: iload           13
        //   277: ifeq            321
        //   280: goto            287
        //   283: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   286: athrow         
        //   287: lload           11
        //   289: iconst_1       
        //   290: anewarray       Ljava/lang/Object;
        //   293: dup_x2         
        //   294: dup_x2         
        //   295: pop            
        //   296: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   299: iconst_0       
        //   300: swap           
        //   301: aastore        
        //   302: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_p:([Ljava/lang/Object;)D
        //   305: aload_0        
        //   306: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_A:D
        //   309: dcmpl          
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: ifle            406
        //   320: aload_0        
        //   321: new             Ljava/lang/StringBuilder;
        //   324: dup            
        //   325: invokespecial   java/lang/StringBuilder.<init>:()V
        //   328: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimA.b:[Ljava/lang/String;
        //   331: iconst_1       
        //   332: aaload         
        //   333: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   336: fload           14
        //   338: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   341: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimA.b:[Ljava/lang/String;
        //   344: iconst_0       
        //   345: aaload         
        //   346: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   349: fload           15
        //   351: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   354: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   357: lload           7
        //   359: iconst_2       
        //   360: anewarray       Ljava/lang/Object;
        //   363: dup_x2         
        //   364: dup_x2         
        //   365: pop            
        //   366: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   369: iconst_1       
        //   370: swap           
        //   371: aastore        
        //   372: dup_x1         
        //   373: swap           
        //   374: iconst_0       
        //   375: swap           
        //   376: aastore        
        //   377: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_s:([Ljava/lang/Object;)V
        //   380: lload_3        
        //   381: lconst_0       
        //   382: lcmp           
        //   383: ifle            399
        //   386: iload           13
        //   388: ifne            406
        //   391: aload_0        
        //   392: iconst_0       
        //   393: anewarray       Ljava/lang/Object;
        //   396: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimA.Vulcan_f:([Ljava/lang/Object;)V
        //   399: goto            406
        //   402: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimA.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   405: athrow         
        //   406: return         
        //    StackMapTable: 00 1D FF 00 54 00 09 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 00 01 07 00 18 03 48 07 00 18 43 07 00 02 49 07 00 18 43 01 47 07 00 18 43 07 00 02 FF 00 55 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 02 02 00 01 07 00 18 03 47 07 00 18 43 01 FF 00 01 00 0B 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 02 02 00 02 01 01 48 07 00 18 03 40 01 02 40 01 FF 00 0E 00 0C 07 00 02 07 00 3A 07 00 20 04 04 04 04 04 01 02 02 01 00 01 07 00 18 03 4E 07 00 18 43 07 00 02 59 07 00 18 43 01 43 07 00 02 FB 00 45 07 42 07 00 18 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     94     97     101    Ljava/lang/RuntimeException;
        //  88     108    111    115    Ljava/lang/RuntimeException;
        //  115    120    123    127    Ljava/lang/RuntimeException;
        //  166    210    213    217    Ljava/lang/RuntimeException;
        //  207    222    225    229    Ljava/lang/RuntimeException;
        //  229    237    240    244    Ljava/lang/RuntimeException;
        //  251    261    264    268    Ljava/lang/RuntimeException;
        //  258    280    283    287    Ljava/lang/RuntimeException;
        //  268    310    313    317    Ljava/lang/RuntimeException;
        //  321    399    402    406    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0088:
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
        final int length = (s = "%Tb7{/\flDd32\taUk/n\u0017=r\r").length();
        int char1 = 12;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 107);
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
                                case 0 -> 110;
                                case 1 -> 91;
                                case 2 -> 108;
                                case 3 -> 48;
                                case 4 -> 100;
                                case 5 -> 37;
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
