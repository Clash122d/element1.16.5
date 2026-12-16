// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'E', complexType = "Ratio", experimental = false, description = "Invalid yaw change.")
public class AimE extends AbstractCheck
{
    private static final String[] b;
    
    public AimE(final Vulcan_eR vulcan_eR) {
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
        //    22: ldc2_w          4630715109867
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          22394429842471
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
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimY.Vulcan_d:()I
        //    60: istore          15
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
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    82: iload           15
        //    84: ifne            124
        //    87: ifeq            474
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            136
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_0       
        //   111: anewarray       Ljava/lang/Object;
        //   114: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_j:([Ljava/lang/Object;)I
        //   117: goto            124
        //   120: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   123: athrow         
        //   124: iconst_3       
        //   125: if_icmpge       474
        //   128: aload_0        
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   139: iconst_0       
        //   140: anewarray       Ljava/lang/Object;
        //   143: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   146: iconst_0       
        //   147: anewarray       Ljava/lang/Object;
        //   150: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   153: fstore          16
        //   155: aload_0        
        //   156: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   159: iconst_0       
        //   160: anewarray       Ljava/lang/Object;
        //   163: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   166: iconst_0       
        //   167: anewarray       Ljava/lang/Object;
        //   170: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   173: fstore          17
        //   175: fload           16
        //   177: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   180: lload           5
        //   182: dup2_x1        
        //   183: pop2           
        //   184: iconst_2       
        //   185: anewarray       Ljava/lang/Object;
        //   188: dup_x1         
        //   189: swap           
        //   190: iconst_1       
        //   191: swap           
        //   192: aastore        
        //   193: dup_x2         
        //   194: dup_x2         
        //   195: pop            
        //   196: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   199: iconst_0       
        //   200: swap           
        //   201: aastore        
        //   202: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_Z:([Ljava/lang/Object;)Z
        //   205: iload           15
        //   207: lload_2        
        //   208: lconst_0       
        //   209: lcmp           
        //   210: ifle            240
        //   213: ifne            238
        //   216: ifeq            257
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: fload           17
        //   228: ldc             0.125
        //   230: fcmpl          
        //   231: goto            238
        //   234: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   237: athrow         
        //   238: iload           15
        //   240: ifne            254
        //   243: ifle            257
        //   246: goto            253
        //   249: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: iconst_1       
        //   254: goto            258
        //   257: iconst_0       
        //   258: istore          18
        //   260: aload_0        
        //   261: iconst_1       
        //   262: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   265: dup            
        //   266: iconst_0       
        //   267: getstatic       me/frep/vulcan/spigot/Vulcan_D.VEHICLE:Lme/frep/vulcan/spigot/Vulcan_D;
        //   270: aastore        
        //   271: lload           11
        //   273: iconst_2       
        //   274: anewarray       Ljava/lang/Object;
        //   277: dup_x2         
        //   278: dup_x2         
        //   279: pop            
        //   280: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   283: iconst_1       
        //   284: swap           
        //   285: aastore        
        //   286: dup_x1         
        //   287: swap           
        //   288: iconst_0       
        //   289: swap           
        //   290: aastore        
        //   291: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_H:([Ljava/lang/Object;)Z
        //   294: istore          19
        //   296: iload           18
        //   298: iload           15
        //   300: lload_2        
        //   301: lconst_0       
        //   302: lcmp           
        //   303: ifle            323
        //   306: ifne            321
        //   309: ifeq            459
        //   312: goto            319
        //   315: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   318: athrow         
        //   319: iload           19
        //   321: iload           15
        //   323: ifne            385
        //   326: ifne            459
        //   329: goto            336
        //   332: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: aload_0        
        //   337: lload_2        
        //   338: lconst_0       
        //   339: lcmp           
        //   340: ifle            389
        //   343: iload           15
        //   345: ifne            389
        //   348: goto            355
        //   351: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: lload           13
        //   357: iconst_1       
        //   358: anewarray       Ljava/lang/Object;
        //   361: dup_x2         
        //   362: dup_x2         
        //   363: pop            
        //   364: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   367: iconst_0       
        //   368: swap           
        //   369: aastore        
        //   370: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_p:([Ljava/lang/Object;)D
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_A:D
        //   377: dcmpl          
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: ifle            474
        //   388: aload_0        
        //   389: new             Ljava/lang/StringBuilder;
        //   392: dup            
        //   393: invokespecial   java/lang/StringBuilder.<init>:()V
        //   396: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimE.b:[Ljava/lang/String;
        //   399: iconst_0       
        //   400: aaload         
        //   401: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   404: fload           16
        //   406: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   409: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimE.b:[Ljava/lang/String;
        //   412: iconst_1       
        //   413: aaload         
        //   414: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   417: fload           17
        //   419: invokevirtual   java/lang/StringBuilder.append:(F)Ljava/lang/StringBuilder;
        //   422: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   425: lload           7
        //   427: iconst_2       
        //   428: anewarray       Ljava/lang/Object;
        //   431: dup_x2         
        //   432: dup_x2         
        //   433: pop            
        //   434: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   437: iconst_1       
        //   438: swap           
        //   439: aastore        
        //   440: dup_x1         
        //   441: swap           
        //   442: iconst_0       
        //   443: swap           
        //   444: aastore        
        //   445: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_s:([Ljava/lang/Object;)V
        //   448: lload_2        
        //   449: lconst_0       
        //   450: lcmp           
        //   451: ifle            467
        //   454: iload           15
        //   456: ifeq            474
        //   459: aload_0        
        //   460: iconst_0       
        //   461: anewarray       Ljava/lang/Object;
        //   464: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimE.Vulcan_f:([Ljava/lang/Object;)V
        //   467: goto            474
        //   470: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   473: athrow         
        //   474: return         
        //    StackMapTable: 00 21 FF 00 5D 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 48 07 00 1A 43 07 00 02 49 07 00 1A 43 01 47 07 00 1A 43 07 00 02 FF 00 55 00 0C 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 00 01 07 00 1A 03 47 07 00 1A 43 01 FF 00 01 00 0C 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 00 02 01 01 48 07 00 1A 03 40 01 02 40 01 FF 00 38 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 01 00 01 07 00 1A 03 41 01 FF 00 01 00 0E 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 02 02 01 01 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 0A 07 00 02 07 00 3E 04 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     117    120    124    Ljava/lang/RuntimeException;
        //  124    129    132    136    Ljava/lang/RuntimeException;
        //  175    219    222    226    Ljava/lang/RuntimeException;
        //  216    231    234    238    Ljava/lang/RuntimeException;
        //  238    246    249    253    Ljava/lang/RuntimeException;
        //  296    312    315    319    Ljava/lang/RuntimeException;
        //  321    329    332    336    Ljava/lang/RuntimeException;
        //  326    348    351    355    Ljava/lang/RuntimeException;
        //  336    378    381    385    Ljava/lang/RuntimeException;
        //  389    467    470    474    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0097:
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
        final int length = (s = "3\u0003hJX\u00074 [\fw\u0002aRM?\u0005>\u0012gV\u0004").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 15);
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
                                case 0 -> 88;
                                case 1 -> 105;
                                case 2 -> 11;
                                case 3 -> 49;
                                case 4 -> 54;
                                case 5 -> 81;
                                default -> 90;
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
