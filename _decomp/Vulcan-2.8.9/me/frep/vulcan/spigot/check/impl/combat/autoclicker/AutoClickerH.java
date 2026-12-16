// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'H', complexType = "Average Deviation", description = "Similar deviation values.")
public class AutoClickerH extends AbstractCheck
{
    private final Deque Vulcan_k;
    private double Vulcan_i;
    private static final String b;
    
    public AutoClickerH(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_k = Lists.newLinkedList();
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
        //    36: ldc2_w          101805075176407
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          127598532482992
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          134208631568770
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
        //    87: ifeq            481
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: iconst_1       
        //   111: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   114: dup            
        //   115: iconst_0       
        //   116: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   119: aastore        
        //   120: lload           9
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
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            481
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_k:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_k:Ljava/util/Deque;
        //   218: lload           16
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: ifle            274
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_k:Ljava/util/Deque;
        //   239: iload           15
        //   241: ifne            272
        //   244: invokeinterface java/util/Deque.size:()I
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          20
        //   258: if_icmpne       481
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_k:Ljava/util/Deque;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: lload           13
        //   274: iconst_2       
        //   275: anewarray       Ljava/lang/Object;
        //   278: dup_x2         
        //   279: dup_x2         
        //   280: pop            
        //   281: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   284: iconst_1       
        //   285: swap           
        //   286: aastore        
        //   287: dup_x1         
        //   288: swap           
        //   289: iconst_0       
        //   290: swap           
        //   291: aastore        
        //   292: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_T:([Ljava/lang/Object;)D
        //   295: dstore          18
        //   297: dload           18
        //   299: aload_0        
        //   300: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_i:D
        //   303: dsub           
        //   304: invokestatic    java/lang/Math.abs:(D)D
        //   307: dstore          20
        //   309: dload           20
        //   311: ldc2_w          7.52
        //   314: dcmpg          
        //   315: lload_2        
        //   316: lconst_0       
        //   317: lcmp           
        //   318: iflt            379
        //   321: iload           15
        //   323: ifne            379
        //   326: ifge            451
        //   329: goto            336
        //   332: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   335: athrow         
        //   336: aload_0        
        //   337: iload           15
        //   339: ifne            473
        //   342: goto            349
        //   345: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   348: athrow         
        //   349: lload           11
        //   351: iconst_1       
        //   352: anewarray       Ljava/lang/Object;
        //   355: dup_x2         
        //   356: dup_x2         
        //   357: pop            
        //   358: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   361: iconst_0       
        //   362: swap           
        //   363: aastore        
        //   364: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_p:([Ljava/lang/Object;)D
        //   367: aload_0        
        //   368: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_A:D
        //   371: dcmpl          
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: lload_2        
        //   380: lconst_0       
        //   381: lcmp           
        //   382: iflt            441
        //   385: ifle            466
        //   388: aload_0        
        //   389: new             Ljava/lang/StringBuilder;
        //   392: dup            
        //   393: invokespecial   java/lang/StringBuilder.<init>:()V
        //   396: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.b:Ljava/lang/String;
        //   399: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   402: dload           20
        //   404: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   407: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   410: lload           5
        //   412: iconst_2       
        //   413: anewarray       Ljava/lang/Object;
        //   416: dup_x2         
        //   417: dup_x2         
        //   418: pop            
        //   419: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   422: iconst_1       
        //   423: swap           
        //   424: aastore        
        //   425: dup_x1         
        //   426: swap           
        //   427: iconst_0       
        //   428: swap           
        //   429: aastore        
        //   430: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_s:([Ljava/lang/Object;)V
        //   433: lload_2        
        //   434: lconst_0       
        //   435: lcmp           
        //   436: iflt            472
        //   439: iload           15
        //   441: ifeq            466
        //   444: goto            451
        //   447: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   450: athrow         
        //   451: aload_0        
        //   452: iconst_0       
        //   453: anewarray       Ljava/lang/Object;
        //   456: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_f:([Ljava/lang/Object;)V
        //   459: goto            466
        //   462: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   465: athrow         
        //   466: aload_0        
        //   467: dload           18
        //   469: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_i:D
        //   472: aload_0        
        //   473: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerH.Vulcan_k:Ljava/util/Deque;
        //   476: invokeinterface java/util/Deque.clear:()V
        //   481: return         
        //    StackMapTable: 00 1F FF 00 5D 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 00 01 07 00 24 03 48 07 00 24 43 07 00 02 63 07 00 24 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 01 07 00 24 03 49 07 00 24 03 65 07 00 24 43 01 FF 00 01 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 02 01 01 49 07 00 24 43 07 00 69 FF 00 01 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 02 07 00 69 04 FF 00 39 00 0D 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 03 03 00 01 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 7D 01 45 07 00 24 03 4A 07 00 24 03 05 40 07 00 02 F8 00 07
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
        //  309    329    332    336    Ljava/lang/RuntimeException;
        //  326    342    345    349    Ljava/lang/RuntimeException;
        //  336    372    375    379    Ljava/lang/RuntimeException;
        //  379    444    447    451    Ljava/lang/RuntimeException;
        //  388    459    462    466    Ljava/lang/RuntimeException;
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
        final int n = n2 = (n3 = 37);
        final char[] charArray = "R[\u000e;z\u0018EXQ\r`".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0127: {
                if (length > 1) {
                    break Label_0127;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 19;
                        case 1 -> 23;
                        case 2 -> 77;
                        case 3 -> 120;
                        case 4 -> 58;
                        case 5 -> 79;
                        default -> 5;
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
