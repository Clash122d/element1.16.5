// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'P', complexType = "Yaw Acceleration", experimental = false, description = "Large yaw acceleration.")
public class AimP extends AbstractCheck
{
    private static final String[] b;
    
    public AimP(final Vulcan_eR vulcan_eR) {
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
        //    28: ldc2_w          53825466244348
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
        //    75: ifeq            135
        //    78: ifeq            503
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iload           13
        //    91: ifeq            139
        //    94: goto            101
        //    97: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   100: athrow         
        //   101: lload           7
        //   103: iconst_3       
        //   104: iconst_2       
        //   105: anewarray       Ljava/lang/Object;
        //   108: dup_x1         
        //   109: swap           
        //   110: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   113: iconst_1       
        //   114: swap           
        //   115: aastore        
        //   116: dup_x2         
        //   117: dup_x2         
        //   118: pop            
        //   119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   122: iconst_0       
        //   123: swap           
        //   124: aastore        
        //   125: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_l:([Ljava/lang/Object;)Z
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   134: athrow         
        //   135: ifeq            503
        //   138: aload_0        
        //   139: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   142: iconst_0       
        //   143: anewarray       Ljava/lang/Object;
        //   146: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   149: iconst_0       
        //   150: anewarray       Ljava/lang/Object;
        //   153: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_o:([Ljava/lang/Object;)F
        //   156: fstore          14
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_z:([Ljava/lang/Object;)F
        //   176: fstore          15
        //   178: aload_0        
        //   179: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   182: iconst_0       
        //   183: anewarray       Ljava/lang/Object;
        //   186: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   189: iconst_0       
        //   190: anewarray       Ljava/lang/Object;
        //   193: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_U:([Ljava/lang/Object;)F
        //   196: fstore          16
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   202: iconst_0       
        //   203: anewarray       Ljava/lang/Object;
        //   206: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_R:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_QG;
        //   209: iconst_0       
        //   210: anewarray       Ljava/lang/Object;
        //   213: invokevirtual   me/frep/vulcan/spigot/Vulcan_QG.Vulcan_u:([Ljava/lang/Object;)D
        //   216: dstore          17
        //   218: fload           15
        //   220: ldc             20.0
        //   222: fcmpl          
        //   223: iload           13
        //   225: lload_3        
        //   226: lconst_0       
        //   227: lcmp           
        //   228: iflt            260
        //   231: ifeq            258
        //   234: ifle            345
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   243: athrow         
        //   244: fload           16
        //   246: f2d            
        //   247: ldc2_w          0.05
        //   250: dcmpg          
        //   251: goto            258
        //   254: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   257: athrow         
        //   258: iload           13
        //   260: lload_3        
        //   261: lconst_0       
        //   262: lcmp           
        //   263: iflt            296
        //   266: ifeq            294
        //   269: ifge            345
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: fload           14
        //   281: invokestatic    java/lang/Math.abs:(F)F
        //   284: ldc             60.0
        //   286: fcmpg          
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   293: athrow         
        //   294: iload           13
        //   296: lload_3        
        //   297: lconst_0       
        //   298: lcmp           
        //   299: iflt            328
        //   302: ifeq            326
        //   305: ifge            345
        //   308: goto            315
        //   311: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   314: athrow         
        //   315: dload           17
        //   317: dconst_1       
        //   318: dcmpl          
        //   319: goto            326
        //   322: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   325: athrow         
        //   326: iload           13
        //   328: ifeq            342
        //   331: ifle            345
        //   334: goto            341
        //   337: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   340: athrow         
        //   341: iconst_1       
        //   342: goto            346
        //   345: iconst_0       
        //   346: istore          19
        //   348: iload           19
        //   350: iload           13
        //   352: ifeq            414
        //   355: ifeq            488
        //   358: goto            365
        //   361: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   364: athrow         
        //   365: aload_0        
        //   366: lload_3        
        //   367: lconst_0       
        //   368: lcmp           
        //   369: ifle            418
        //   372: iload           13
        //   374: ifeq            418
        //   377: goto            384
        //   380: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   383: athrow         
        //   384: lload           11
        //   386: iconst_1       
        //   387: anewarray       Ljava/lang/Object;
        //   390: dup_x2         
        //   391: dup_x2         
        //   392: pop            
        //   393: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   396: iconst_0       
        //   397: swap           
        //   398: aastore        
        //   399: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_p:([Ljava/lang/Object;)D
        //   402: aload_0        
        //   403: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_A:D
        //   406: dcmpl          
        //   407: goto            414
        //   410: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   413: athrow         
        //   414: ifle            503
        //   417: aload_0        
        //   418: new             Ljava/lang/StringBuilder;
        //   421: dup            
        //   422: invokespecial   java/lang/StringBuilder.<init>:()V
        //   425: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimP.b:[Ljava/lang/String;
        //   428: iconst_0       
        //   429: aaload         
        //   430: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   433: fload           15
        //   435: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   438: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimP.b:[Ljava/lang/String;
        //   441: iconst_1       
        //   442: aaload         
        //   443: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   446: fload           16
        //   448: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   451: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   454: lload           5
        //   456: iconst_2       
        //   457: anewarray       Ljava/lang/Object;
        //   460: dup_x2         
        //   461: dup_x2         
        //   462: pop            
        //   463: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   466: iconst_1       
        //   467: swap           
        //   468: aastore        
        //   469: dup_x1         
        //   470: swap           
        //   471: iconst_0       
        //   472: swap           
        //   473: aastore        
        //   474: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_s:([Ljava/lang/Object;)V
        //   477: lload_3        
        //   478: lconst_0       
        //   479: lcmp           
        //   480: iflt            496
        //   483: iload           13
        //   485: ifne            503
        //   488: aload_0        
        //   489: iconst_0       
        //   490: anewarray       Ljava/lang/Object;
        //   493: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimP.Vulcan_f:([Ljava/lang/Object;)V
        //   496: goto            503
        //   499: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimP.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   502: athrow         
        //   503: return         
        //    StackMapTable: 00 26 FF 00 54 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 5D 07 00 1A 43 01 43 07 00 02 FF 00 64 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 00 01 07 00 1A 03 49 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 00 02 01 01 4E 07 00 1A 03 4A 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 00 02 01 01 4E 07 00 1A 03 46 07 00 1A 43 01 FF 00 01 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 0E 00 0E 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 02 02 02 03 01 00 01 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     94     97     101    Ljava/lang/RuntimeException;
        //  88     128    131    135    Ljava/lang/RuntimeException;
        //  218    237    240    244    Ljava/lang/RuntimeException;
        //  234    251    254    258    Ljava/lang/RuntimeException;
        //  258    272    275    279    Ljava/lang/RuntimeException;
        //  269    287    290    294    Ljava/lang/RuntimeException;
        //  294    308    311    315    Ljava/lang/RuntimeException;
        //  305    319    322    326    Ljava/lang/RuntimeException;
        //  326    334    337    341    Ljava/lang/RuntimeException;
        //  348    358    361    365    Ljava/lang/RuntimeException;
        //  355    377    380    384    Ljava/lang/RuntimeException;
        //  365    407    410    414    Ljava/lang/RuntimeException;
        //  418    496    499    503    Ljava/lang/RuntimeException;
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
        final int length = (s = "6\u0005wu\r^\u0007#Y\fo\u0014i@\rU#,\u0007eXS").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 95);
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
                                case 0 -> 16;
                                case 1 -> 59;
                                case 2 -> 95;
                                case 3 -> 107;
                                case 4 -> 49;
                                case 5 -> 98;
                                default -> 61;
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
