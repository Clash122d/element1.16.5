// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.Vulcan_sR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'T', complexType = "Kurtosis", description = "Too low kurtosis")
public class AutoClickerT extends AbstractCheck
{
    private final Vulcan_sR Vulcan_S;
    private static boolean Vulcan_T;
    private static final String b;
    
    public AutoClickerT(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_S = new Vulcan_sR(25);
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
        //    35: ldc2_w          7422634115151
        //    38: lxor           
        //    39: lstore          9
        //    41: dup2           
        //    42: ldc2_w          111366497619682
        //    45: lxor           
        //    46: lstore          11
        //    48: dup2           
        //    49: ldc2_w          101805075176407
        //    52: lxor           
        //    53: lstore          13
        //    55: dup2           
        //    56: ldc2_w          127598532482992
        //    59: lxor           
        //    60: lstore          15
        //    62: pop2           
        //    63: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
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
        //    89: ifne            155
        //    92: ifeq            501
        //    95: goto            102
        //    98: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   101: athrow         
        //   102: aload_0        
        //   103: iload           17
        //   105: ifne            159
        //   108: goto            115
        //   111: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   114: athrow         
        //   115: iconst_1       
        //   116: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   119: dup            
        //   120: iconst_0       
        //   121: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   124: aastore        
        //   125: lload           13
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
        //   145: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_H:([Ljava/lang/Object;)Z
        //   148: goto            155
        //   151: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   154: athrow         
        //   155: ifne            501
        //   158: aload_0        
        //   159: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   187: iflt            270
        //   190: iload           17
        //   192: ifne            270
        //   195: ifle            217
        //   198: goto            205
        //   201: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: aload_0        
        //   206: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_S:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   209: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.clear:()V
        //   212: return         
        //   213: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload_0        
        //   218: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_S:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   221: lload           18
        //   223: lload_3        
        //   224: lconst_0       
        //   225: lcmp           
        //   226: ifle            286
        //   229: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   232: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   235: pop            
        //   236: aload_0        
        //   237: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_S:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   240: iload           17
        //   242: ifne            284
        //   245: lload           11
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
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: ifeq            501
        //   273: aload_0        
        //   274: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_S:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   277: goto            284
        //   280: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   283: athrow         
        //   284: lload           9
        //   286: dup2_x1        
        //   287: pop2           
        //   288: iconst_2       
        //   289: anewarray       Ljava/lang/Object;
        //   292: dup_x1         
        //   293: swap           
        //   294: iconst_1       
        //   295: swap           
        //   296: aastore        
        //   297: dup_x2         
        //   298: dup_x2         
        //   299: pop            
        //   300: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   303: iconst_0       
        //   304: swap           
        //   305: aastore        
        //   306: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_N:([Ljava/lang/Object;)D
        //   309: ldc2_w          1000.0
        //   312: ddiv           
        //   313: dstore          20
        //   315: aload_0        
        //   316: iload           17
        //   318: lload_3        
        //   319: lconst_0       
        //   320: lcmp           
        //   321: ifle            495
        //   324: ifne            494
        //   327: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   330: iconst_0       
        //   331: anewarray       Ljava/lang/Object;
        //   334: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   337: dload           20
        //   339: iconst_1       
        //   340: anewarray       Ljava/lang/Object;
        //   343: dup_x2         
        //   344: dup_x2         
        //   345: pop            
        //   346: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   349: iconst_0       
        //   350: swap           
        //   351: aastore        
        //   352: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_U:([Ljava/lang/Object;)V
        //   355: dload           20
        //   357: getstatic       me/frep/vulcan/spigot/Vulcan__j.Vulcan_qk:D
        //   360: dcmpg          
        //   361: ifge            486
        //   364: goto            371
        //   367: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   370: athrow         
        //   371: aload_0        
        //   372: lload_3        
        //   373: lconst_0       
        //   374: lcmp           
        //   375: ifle            431
        //   378: iload           17
        //   380: ifne            431
        //   383: goto            390
        //   386: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   389: athrow         
        //   390: lload           15
        //   392: iconst_1       
        //   393: anewarray       Ljava/lang/Object;
        //   396: dup_x2         
        //   397: dup_x2         
        //   398: pop            
        //   399: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   402: iconst_0       
        //   403: swap           
        //   404: aastore        
        //   405: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_p:([Ljava/lang/Object;)D
        //   408: aload_0        
        //   409: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_A:D
        //   412: dcmpl          
        //   413: ifle            501
        //   416: goto            423
        //   419: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   422: athrow         
        //   423: aload_0        
        //   424: goto            431
        //   427: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   430: athrow         
        //   431: lload_3        
        //   432: lconst_0       
        //   433: lcmp           
        //   434: iflt            487
        //   437: new             Ljava/lang/StringBuilder;
        //   440: dup            
        //   441: invokespecial   java/lang/StringBuilder.<init>:()V
        //   444: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.b:Ljava/lang/String;
        //   447: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   450: dload           20
        //   452: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   455: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   458: lload           5
        //   460: iconst_2       
        //   461: anewarray       Ljava/lang/Object;
        //   464: dup_x2         
        //   465: dup_x2         
        //   466: pop            
        //   467: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   470: iconst_1       
        //   471: swap           
        //   472: aastore        
        //   473: dup_x1         
        //   474: swap           
        //   475: iconst_0       
        //   476: swap           
        //   477: aastore        
        //   478: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_s:([Ljava/lang/Object;)V
        //   481: iload           17
        //   483: ifeq            501
        //   486: aload_0        
        //   487: goto            494
        //   490: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   493: athrow         
        //   494: iconst_0       
        //   495: anewarray       Ljava/lang/Object;
        //   498: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_f:([Ljava/lang/Object;)V
        //   501: return         
        //    StackMapTable: 00 1E FF 00 62 00 0B 07 00 02 07 00 47 07 00 2B 04 04 04 04 04 04 04 01 00 01 07 00 23 03 48 07 00 23 43 07 00 02 63 07 00 23 43 01 43 07 00 02 FF 00 29 00 0C 07 00 02 07 00 47 07 00 2B 04 04 04 04 04 04 04 01 04 00 01 07 00 23 03 47 07 00 23 03 70 07 00 23 43 01 49 07 00 23 43 07 00 1A FF 00 01 00 0C 07 00 02 07 00 47 07 00 2B 04 04 04 04 04 04 04 01 04 00 02 07 00 1A 04 FF 00 50 00 0D 07 00 02 07 00 47 07 00 2B 04 04 04 04 04 04 04 01 04 03 00 01 07 00 23 03 4E 07 00 23 43 07 00 02 5C 07 00 23 03 43 07 00 23 43 07 00 02 36 40 07 00 02 42 07 00 23 43 07 00 02 FF 00 00 00 0D 07 00 02 07 00 47 07 00 2B 04 04 04 04 04 04 04 01 04 03 00 02 07 00 02 01 F9 00 05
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
        //  315    364    367    371    Ljava/lang/RuntimeException;
        //  327    383    386    390    Ljava/lang/RuntimeException;
        //  371    416    419    423    Ljava/lang/RuntimeException;
        //  390    424    427    431    Ljava/lang/RuntimeException;
        //  431    487    490    494    Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_k(final boolean vulcan_T) {
        AutoClickerT.Vulcan_T = vulcan_T;
    }
    
    public static boolean Vulcan_I() {
        return AutoClickerT.Vulcan_T;
    }
    
    public static boolean Vulcan_c() {
        final boolean vulcan_I = Vulcan_I();
        try {
            if (!vulcan_I) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_I()) {
            Vulcan_k(true);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 61);
        final char[] charArray = "+9TEvjU3q".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0139: {
                if (length > 1) {
                    break Label_0139;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 125;
                        case 1 -> 113;
                        case 2 -> 27;
                        case 3 -> 12;
                        case 4 -> 36;
                        case 5 -> 36;
                        default -> 1;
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
