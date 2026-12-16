// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'S', complexType = "Divisor Y", experimental = false, description = "Subtle aim assist modifications.")
public class AimS extends AbstractCheck
{
    private static final String[] b;
    
    public AimS(final Vulcan_eR vulcan_eR) {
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
        //    35: ldc2_w          61933837691838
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
        //    70: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_n:([Ljava/lang/Object;)Z
        //    73: iload           13
        //    75: ifeq            103
        //    78: ifeq            542
        //    81: goto            88
        //    84: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    87: athrow         
        //    88: aload_0        
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_j:([Ljava/lang/Object;)I
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iload           13
        //   105: lload_3        
        //   106: lconst_0       
        //   107: lcmp           
        //   108: iflt            115
        //   111: ifeq            161
        //   114: iconst_3       
        //   115: if_icmpge       542
        //   118: goto            125
        //   121: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: aload_0        
        //   126: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   129: iconst_0       
        //   130: anewarray       Ljava/lang/Object;
        //   133: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   136: lload           9
        //   138: iconst_1       
        //   139: anewarray       Ljava/lang/Object;
        //   142: dup_x2         
        //   143: dup_x2         
        //   144: pop            
        //   145: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   148: iconst_0       
        //   149: swap           
        //   150: aastore        
        //   151: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_b:([Ljava/lang/Object;)Z
        //   154: goto            161
        //   157: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   160: athrow         
        //   161: istore          14
        //   163: iload           14
        //   165: ifeq            542
        //   168: aload_0        
        //   169: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_F:([Ljava/lang/Object;)D
        //   186: dstore          15
        //   188: dload           15
        //   190: iload           13
        //   192: ifeq            216
        //   195: ldc2_w          0.01
        //   198: dcmpg          
        //   199: ifge            214
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: dload           15
        //   216: d2f            
        //   217: ldc             0.6
        //   219: fmul           
        //   220: ldc             0.2
        //   222: fadd           
        //   223: fstore          17
        //   225: fload           17
        //   227: fload           17
        //   229: fmul           
        //   230: fload           17
        //   232: fmul           
        //   233: ldc             1.2
        //   235: fmul           
        //   236: fstore          18
        //   238: fload           18
        //   240: iload           13
        //   242: ifeq            283
        //   245: f2d            
        //   246: ldc2_w          1.0E-4
        //   249: dcmpg          
        //   250: ifge            265
        //   253: goto            260
        //   256: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   259: athrow         
        //   260: return         
        //   261: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   264: athrow         
        //   265: aload_0        
        //   266: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   269: iconst_0       
        //   270: anewarray       Ljava/lang/Object;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   276: iconst_0       
        //   277: anewarray       Ljava/lang/Object;
        //   280: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_Y:([Ljava/lang/Object;)F
        //   283: fstore          19
        //   285: aload_0        
        //   286: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   289: iconst_0       
        //   290: anewarray       Ljava/lang/Object;
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_j:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan_s_;
        //   296: iconst_0       
        //   297: anewarray       Ljava/lang/Object;
        //   300: invokevirtual   me/frep/vulcan/spigot/Vulcan_s_.Vulcan_T:([Ljava/lang/Object;)F
        //   303: fstore          20
        //   305: fload           19
        //   307: fload           18
        //   309: fdiv           
        //   310: f2d            
        //   311: dstore          21
        //   313: fload           20
        //   315: fload           18
        //   317: fdiv           
        //   318: f2d            
        //   319: dstore          23
        //   321: dload           21
        //   323: invokestatic    java/lang/Math.round:(D)J
        //   326: l2d            
        //   327: dload           21
        //   329: dsub           
        //   330: invokestatic    java/lang/Math.abs:(D)D
        //   333: dstore          25
        //   335: dload           23
        //   337: invokestatic    java/lang/Math.round:(D)J
        //   340: l2d            
        //   341: dload           23
        //   343: dsub           
        //   344: invokestatic    java/lang/Math.abs:(D)D
        //   347: dstore          27
        //   349: dload           27
        //   351: ldc2_w          0.03
        //   354: dcmpl          
        //   355: iload           13
        //   357: lload_3        
        //   358: lconst_0       
        //   359: lcmp           
        //   360: iflt            391
        //   363: ifeq            389
        //   366: ifle            527
        //   369: goto            376
        //   372: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   375: athrow         
        //   376: dload           25
        //   378: ldc2_w          1.0E-4
        //   381: dcmpg          
        //   382: goto            389
        //   385: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   388: athrow         
        //   389: iload           13
        //   391: ifeq            453
        //   394: ifge            527
        //   397: goto            404
        //   400: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   403: athrow         
        //   404: aload_0        
        //   405: lload_3        
        //   406: lconst_0       
        //   407: lcmp           
        //   408: ifle            457
        //   411: iload           13
        //   413: ifeq            457
        //   416: goto            423
        //   419: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: lload           11
        //   425: iconst_1       
        //   426: anewarray       Ljava/lang/Object;
        //   429: dup_x2         
        //   430: dup_x2         
        //   431: pop            
        //   432: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   435: iconst_0       
        //   436: swap           
        //   437: aastore        
        //   438: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_p:([Ljava/lang/Object;)D
        //   441: aload_0        
        //   442: getfield        me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_A:D
        //   445: dcmpl          
        //   446: goto            453
        //   449: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   452: athrow         
        //   453: ifle            542
        //   456: aload_0        
        //   457: new             Ljava/lang/StringBuilder;
        //   460: dup            
        //   461: invokespecial   java/lang/StringBuilder.<init>:()V
        //   464: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimS.b:[Ljava/lang/String;
        //   467: iconst_1       
        //   468: aaload         
        //   469: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   472: dload           25
        //   474: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   477: getstatic       me/frep/vulcan/spigot/check/impl/combat/aim/AimS.b:[Ljava/lang/String;
        //   480: iconst_0       
        //   481: aaload         
        //   482: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   485: dload           27
        //   487: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   490: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   493: lload           5
        //   495: iconst_2       
        //   496: anewarray       Ljava/lang/Object;
        //   499: dup_x2         
        //   500: dup_x2         
        //   501: pop            
        //   502: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   505: iconst_1       
        //   506: swap           
        //   507: aastore        
        //   508: dup_x1         
        //   509: swap           
        //   510: iconst_0       
        //   511: swap           
        //   512: aastore        
        //   513: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_s:([Ljava/lang/Object;)V
        //   516: lload_3        
        //   517: lconst_0       
        //   518: lcmp           
        //   519: iflt            535
        //   522: iload           13
        //   524: ifne            542
        //   527: aload_0        
        //   528: iconst_0       
        //   529: anewarray       Ljava/lang/Object;
        //   532: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/aim/AimS.Vulcan_f:([Ljava/lang/Object;)V
        //   535: goto            542
        //   538: invokestatic    me/frep/vulcan/spigot/check/impl/combat/aim/AimS.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   541: athrow         
        //   542: return         
        //    StackMapTable: 00 23 FF 00 54 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 01 07 00 1A 03 4A 07 00 1A 43 01 FF 00 0B 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 02 01 01 45 07 00 1A 03 5F 07 00 1A 43 01 FF 00 2B 00 0B 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 01 03 00 01 07 00 1A 03 40 07 00 1A 03 41 03 FF 00 27 00 0D 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 01 03 02 02 00 01 07 00 1A 03 40 07 00 1A 03 51 02 FF 00 58 00 13 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 01 03 02 02 02 02 03 03 03 03 00 01 07 00 1A 03 48 07 00 1A 43 01 FF 00 01 00 13 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 01 03 02 02 02 02 03 03 03 03 00 02 01 01 48 07 00 1A 03 4E 07 00 1A 43 07 00 02 59 07 00 1A 43 01 43 07 00 02 FB 00 45 07 42 07 00 1A FF 00 03 00 09 07 00 02 07 00 3C 07 00 22 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  54     81     84     88     Ljava/lang/RuntimeException;
        //  78     96     99     103    Ljava/lang/RuntimeException;
        //  103    118    121    125    Ljava/lang/RuntimeException;
        //  114    154    157    161    Ljava/lang/RuntimeException;
        //  188    202    205    209    Ljava/lang/RuntimeException;
        //  195    210    210    214    Ljava/lang/RuntimeException;
        //  238    253    256    260    Ljava/lang/RuntimeException;
        //  245    261    261    265    Ljava/lang/RuntimeException;
        //  349    369    372    376    Ljava/lang/RuntimeException;
        //  366    382    385    389    Ljava/lang/RuntimeException;
        //  389    397    400    404    Ljava/lang/RuntimeException;
        //  394    416    419    423    Ljava/lang/RuntimeException;
        //  404    446    449    453    Ljava/lang/RuntimeException;
        //  457    535    538    542    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0115:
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
        final int length = (s = "x0m&5rn*\r9\t<=r9/ns\u0000i").length();
        int char1 = 10;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 110);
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
                                case 0 -> 54;
                                case 1 -> 58;
                                case 2 -> 106;
                                case 3 -> 62;
                                case 4 -> 50;
                                case 5 -> 111;
                                default -> 111;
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
