// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'I', complexType = "Kurtosis", description = "Too low kurtosis.")
public class AutoClickerI extends AbstractCheck
{
    private final Deque Vulcan_W;
    private static final String b;
    
    public AutoClickerI(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_W = Lists.newLinkedList();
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
        //    29: ldc2_w          84912472943740
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          7422634115151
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
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
        //    60: istore          15
        //    62: aload           4
        //    64: lload           7
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x2         
        //    71: dup_x2         
        //    72: pop            
        //    73: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    76: iconst_0       
        //    77: swap           
        //    78: aastore        
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    82: iload           15
        //    84: ifne            150
        //    87: ifeq            467
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_1       
        //   111: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   114: dup            
        //   115: iconst_0       
        //   116: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   119: aastore        
        //   120: lload           11
        //   122: iconst_2       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   132: iconst_1       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_0       
        //   138: swap           
        //   139: aastore        
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            467
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   171: lstore          16
        //   173: lload           16
        //   175: ldc2_w          5000
        //   178: lcmp           
        //   179: iload           15
        //   181: lload_2        
        //   182: lconst_0       
        //   183: lcmp           
        //   184: ifle            258
        //   187: ifne            256
        //   190: ifle            214
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_W:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_W:Ljava/util/Deque;
        //   218: lload           16
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: iflt            274
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_W:Ljava/util/Deque;
        //   239: iload           15
        //   241: ifne            272
        //   244: invokeinterface java/util/Deque.size:()I
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          50
        //   258: if_icmpne       467
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_W:Ljava/util/Deque;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: lload           9
        //   274: dup2_x1        
        //   275: pop2           
        //   276: iconst_2       
        //   277: anewarray       Ljava/lang/Object;
        //   280: dup_x1         
        //   281: swap           
        //   282: iconst_1       
        //   283: swap           
        //   284: aastore        
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   291: iconst_0       
        //   292: swap           
        //   293: aastore        
        //   294: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_N:([Ljava/lang/Object;)D
        //   297: dstore          18
        //   299: dload           18
        //   301: ldc2_w          1000.0
        //   304: ddiv           
        //   305: dstore          20
        //   307: dload           20
        //   309: ldc2_w          41.78
        //   312: dcmpg          
        //   313: lload_2        
        //   314: lconst_0       
        //   315: lcmp           
        //   316: iflt            377
        //   319: iload           15
        //   321: ifne            377
        //   324: ifge            443
        //   327: goto            334
        //   330: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   333: athrow         
        //   334: aload_0        
        //   335: iload           15
        //   337: ifne            459
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: lload           13
        //   349: iconst_1       
        //   350: anewarray       Ljava/lang/Object;
        //   353: dup_x2         
        //   354: dup_x2         
        //   355: pop            
        //   356: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   359: iconst_0       
        //   360: swap           
        //   361: aastore        
        //   362: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_p:([Ljava/lang/Object;)D
        //   365: aload_0        
        //   366: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_A:D
        //   369: dcmpl          
        //   370: goto            377
        //   373: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   376: athrow         
        //   377: lload_2        
        //   378: lconst_0       
        //   379: lcmp           
        //   380: ifle            433
        //   383: ifle            458
        //   386: aload_0        
        //   387: new             Ljava/lang/StringBuilder;
        //   390: dup            
        //   391: invokespecial   java/lang/StringBuilder.<init>:()V
        //   394: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.b:Ljava/lang/String;
        //   397: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   400: dload           20
        //   402: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   405: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   408: lload           5
        //   410: iconst_2       
        //   411: anewarray       Ljava/lang/Object;
        //   414: dup_x2         
        //   415: dup_x2         
        //   416: pop            
        //   417: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   420: iconst_1       
        //   421: swap           
        //   422: aastore        
        //   423: dup_x1         
        //   424: swap           
        //   425: iconst_0       
        //   426: swap           
        //   427: aastore        
        //   428: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_s:([Ljava/lang/Object;)V
        //   431: iload           15
        //   433: ifeq            458
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: aload_0        
        //   444: iconst_0       
        //   445: anewarray       Ljava/lang/Object;
        //   448: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_f:([Ljava/lang/Object;)V
        //   451: goto            458
        //   454: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   457: athrow         
        //   458: aload_0        
        //   459: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerI.Vulcan_W:Ljava/util/Deque;
        //   462: invokeinterface java/util/Deque.clear:()V
        //   467: return         
        //    StackMapTable: 00 1E FF 00 5D 00 0A 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 00 01 07 00 22 03 49 07 00 22 03 65 07 00 22 43 01 FF 00 01 00 0B 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 00 02 01 01 49 07 00 22 43 07 00 67 FF 00 01 00 0B 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 00 02 07 00 67 04 FF 00 37 00 0D 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 03 03 00 01 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 01 45 07 00 22 03 4A 07 00 22 03 40 07 00 02 F8 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     143    146    150    Ljava/lang/RuntimeException;
        //  173    193    196    200    Ljava/lang/RuntimeException;
        //  190    210    210    214    Ljava/lang/RuntimeException;
        //  214    249    252    256    Ljava/lang/RuntimeException;
        //  256    265    268    272    Ljava/lang/RuntimeException;
        //  307    327    330    334    Ljava/lang/RuntimeException;
        //  324    340    343    347    Ljava/lang/RuntimeException;
        //  334    370    373    377    Ljava/lang/RuntimeException;
        //  377    436    439    443    Ljava/lang/RuntimeException;
        //  386    451    454    458    Ljava/lang/RuntimeException;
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
        int n3;
        int n2;
        final int n = n2 = (n3 = 46);
        final char[] charArray = "f$6=\u00171(~l".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 35;
                        case 1 -> 127;
                        case 2 -> 106;
                        case 3 -> 103;
                        case 4 -> 86;
                        case 5 -> 108;
                        default -> 111;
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
