// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.Vulcan_sR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'N', complexType = "Deviation Difference", description = "Low deviation difference.")
public class AutoClickerN extends AbstractCheck
{
    private final Vulcan_sR Vulcan_g;
    private double Vulcan_I;
    private static final String[] b;
    
    public AutoClickerN(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_g = new Vulcan_sR(25);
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
        //    28: ldc2_w          84912472943740
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          111366497619682
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          101805075176407
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          127598532482992
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          134208631568770
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_c:()Z
        //    66: istore          17
        //    68: aload_2        
        //    69: lload           7
        //    71: iconst_1       
        //    72: anewarray       Ljava/lang/Object;
        //    75: dup_x2         
        //    76: dup_x2         
        //    77: pop            
        //    78: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    81: iconst_0       
        //    82: swap           
        //    83: aastore        
        //    84: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    87: iload           17
        //    89: ifeq            155
        //    92: ifeq            543
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: iload           17
        //   105: ifeq            159
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_1       
        //   116: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   119: dup            
        //   120: iconst_0       
        //   121: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   124: aastore        
        //   125: lload           11
        //   127: iconst_2       
        //   128: anewarray       Ljava/lang/Object;
        //   131: dup_x2         
        //   132: dup_x2         
        //   133: pop            
        //   134: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   137: iconst_1       
        //   138: swap           
        //   139: aastore        
        //   140: dup_x1         
        //   141: swap           
        //   142: iconst_0       
        //   143: swap           
        //   144: aastore        
        //   145: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_H:([Ljava/lang/Object;)Z
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: ifne            543
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   169: iconst_0       
        //   170: anewarray       Ljava/lang/Object;
        //   173: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   176: lstore          18
        //   178: lload           18
        //   180: ldc2_w          5000
        //   183: lcmp           
        //   184: lload_3        
        //   185: lconst_0       
        //   186: lcmp           
        //   187: ifle            270
        //   190: iload           17
        //   192: ifeq            270
        //   195: ifle            217
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: aload_0        
        //   206: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_g:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   209: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.clear:()V
        //   212: return         
        //   213: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload_0        
        //   218: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_g:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   221: lload           18
        //   223: lload_3        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: iflt            286
        //   229: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   232: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   235: pop            
        //   236: aload_0        
        //   237: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_g:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   240: iload           17
        //   242: ifeq            284
        //   245: lload           9
        //   247: iconst_1       
        //   248: anewarray       Ljava/lang/Object;
        //   251: dup_x2         
        //   252: dup_x2         
        //   253: pop            
        //   254: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   257: iconst_0       
        //   258: swap           
        //   259: aastore        
        //   260: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.Vulcan_Z:([Ljava/lang/Object;)Z
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: ifeq            543
        //   273: aload_0        
        //   274: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_g:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: lload           15
        //   286: iconst_2       
        //   287: anewarray       Ljava/lang/Object;
        //   290: dup_x2         
        //   291: dup_x2         
        //   292: pop            
        //   293: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   296: iconst_1       
        //   297: swap           
        //   298: aastore        
        //   299: dup_x1         
        //   300: swap           
        //   301: iconst_0       
        //   302: swap           
        //   303: aastore        
        //   304: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_T:([Ljava/lang/Object;)D
        //   307: dstore          20
        //   309: dload           20
        //   311: aload_0        
        //   312: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_I:D
        //   315: dsub           
        //   316: invokestatic    java/lang/Math.abs:(D)D
        //   319: dstore          22
        //   321: dload           20
        //   323: aload_0        
        //   324: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_I:D
        //   327: dadd           
        //   328: invokestatic    java/lang/Math.abs:(D)D
        //   331: ldc2_w          2.0
        //   334: ddiv           
        //   335: dstore          24
        //   337: dload           22
        //   339: ldc2_w          0.25
        //   342: dcmpg          
        //   343: iload           17
        //   345: lload_3        
        //   346: lconst_0       
        //   347: lcmp           
        //   348: ifle            385
        //   351: ifeq            377
        //   354: ifge            522
        //   357: goto            364
        //   360: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   363: athrow         
        //   364: dload           24
        //   366: ldc2_w          150.0
        //   369: dcmpg          
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: lload_3        
        //   378: lconst_0       
        //   379: lcmp           
        //   380: iflt            441
        //   383: iload           17
        //   385: ifeq            441
        //   388: ifge            522
        //   391: goto            398
        //   394: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   397: athrow         
        //   398: aload_0        
        //   399: iload           17
        //   401: ifeq            538
        //   404: goto            411
        //   407: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: lload           13
        //   413: iconst_1       
        //   414: anewarray       Ljava/lang/Object;
        //   417: dup_x2         
        //   418: dup_x2         
        //   419: pop            
        //   420: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   423: iconst_0       
        //   424: swap           
        //   425: aastore        
        //   426: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_p:([Ljava/lang/Object;)D
        //   429: aload_0        
        //   430: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_A:D
        //   433: dcmpl          
        //   434: goto            441
        //   437: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   440: athrow         
        //   441: lload_3        
        //   442: lconst_0       
        //   443: lcmp           
        //   444: iflt            512
        //   447: ifle            537
        //   450: aload_0        
        //   451: new             Ljava/lang/StringBuilder;
        //   454: dup            
        //   455: invokespecial   java/lang/StringBuilder.<init>:()V
        //   458: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.b:[Ljava/lang/String;
        //   461: iconst_1       
        //   462: aaload         
        //   463: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   466: dload           22
        //   468: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   471: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.b:[Ljava/lang/String;
        //   474: iconst_0       
        //   475: aaload         
        //   476: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   479: dload           24
        //   481: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   484: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   487: lload           5
        //   489: iconst_2       
        //   490: anewarray       Ljava/lang/Object;
        //   493: dup_x2         
        //   494: dup_x2         
        //   495: pop            
        //   496: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   499: iconst_1       
        //   500: swap           
        //   501: aastore        
        //   502: dup_x1         
        //   503: swap           
        //   504: iconst_0       
        //   505: swap           
        //   506: aastore        
        //   507: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_s:([Ljava/lang/Object;)V
        //   510: iload           17
        //   512: ifne            537
        //   515: goto            522
        //   518: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   521: athrow         
        //   522: aload_0        
        //   523: iconst_0       
        //   524: anewarray       Ljava/lang/Object;
        //   527: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_f:([Ljava/lang/Object;)V
        //   530: goto            537
        //   533: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   536: athrow         
        //   537: aload_0        
        //   538: dload           20
        //   540: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerN.Vulcan_I:D
        //   543: return         
        //    StackMapTable: 00 22 FF 00 62 00 0B 07 00 02 07 00 49 07 00 2B 04 04 04 04 04 04 04 01 00 01 07 00 23 03 48 07 00 23 43 07 00 02 63 07 00 23 43 01 43 07 00 02 FF 00 29 00 0C 07 00 02 07 00 49 07 00 2B 04 04 04 04 04 04 04 01 04 00 01 07 00 23 03 47 07 00 23 03 70 07 00 23 43 01 49 07 00 23 43 07 00 1A FF 00 01 00 0C 07 00 02 07 00 49 07 00 2B 04 04 04 04 04 04 04 01 04 00 02 07 00 1A 04 FF 00 49 00 0F 07 00 02 07 00 49 07 00 2B 04 04 04 04 04 04 04 01 04 03 03 03 00 01 07 00 23 03 48 07 00 23 43 01 FF 00 07 00 0F 07 00 02 07 00 49 07 00 2B 04 04 04 04 04 04 04 01 04 03 03 03 00 02 01 01 48 07 00 23 03 48 07 00 23 43 07 00 02 59 07 00 23 43 01 F7 00 46 01 45 07 00 23 03 4A 07 00 23 03 40 07 00 02 FF 00 04 00 0B 07 00 02 07 00 49 07 00 2B 04 04 04 04 04 04 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     95     98     102    Ljava/lang/RuntimeException;
        //  92     108    111    115    Ljava/lang/RuntimeException;
        //  102    148    151    155    Ljava/lang/RuntimeException;
        //  178    198    201    205    Ljava/lang/RuntimeException;
        //  195    213    213    217    Ljava/lang/RuntimeException;
        //  217    263    266    270    Ljava/lang/RuntimeException;
        //  270    277    280    284    Ljava/lang/RuntimeException;
        //  337    357    360    364    Ljava/lang/RuntimeException;
        //  354    370    373    377    Ljava/lang/RuntimeException;
        //  377    391    394    398    Ljava/lang/RuntimeException;
        //  388    404    407    411    Ljava/lang/RuntimeException;
        //  398    434    437    441    Ljava/lang/RuntimeException;
        //  441    515    518    522    Ljava/lang/RuntimeException;
        //  450    530    533    537    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
        final int length = (s = "\u000bN\u001f\u001coG~N\u0012\u000bOF\u000f\u001fxT|EL\fD").length();
        int char1 = 9;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 56);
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
                                case 0 -> 19;
                                case 1 -> 23;
                                case 2 -> 81;
                                case 3 -> 65;
                                case 4 -> 37;
                                case 5 -> 30;
                                default -> 33;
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
