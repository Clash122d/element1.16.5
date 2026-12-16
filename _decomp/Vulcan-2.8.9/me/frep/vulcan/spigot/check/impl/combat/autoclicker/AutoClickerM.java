// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'M', complexType = "Variance Difference", description = "Similar variance values.")
public class AutoClickerM extends AbstractCheck
{
    private final Deque Vulcan_G;
    private double Vulcan_K;
    private static final String b;
    
    public AutoClickerM(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_G = Lists.newLinkedList();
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
        //    22: ldc2_w          25444863180945
        //    25: lxor           
        //    26: lstore          5
        //    28: dup2           
        //    29: ldc2_w          99927444616179
        //    32: lxor           
        //    33: lstore          7
        //    35: dup2           
        //    36: ldc2_w          84912472943740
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
        //    79: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    82: iload           15
        //    84: ifne            150
        //    87: ifeq            485
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            485
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_G:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_G:Ljava/util/Deque;
        //   218: lload           16
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: iflt            274
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_G:Ljava/util/Deque;
        //   239: iload           15
        //   241: ifne            272
        //   244: invokeinterface java/util/Deque.size:()I
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          50
        //   258: if_icmpne       485
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_G:Ljava/util/Deque;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   271: athrow         
        //   272: lload           5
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
        //   292: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_m:([Ljava/lang/Object;)D
        //   295: ldc2_w          1000.0
        //   298: ddiv           
        //   299: dstore          18
        //   301: dload           18
        //   303: aload_0        
        //   304: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_K:D
        //   307: dsub           
        //   308: invokestatic    java/lang/Math.abs:(D)D
        //   311: dstore          20
        //   313: dload           20
        //   315: ldc2_w          5.28
        //   318: dcmpg          
        //   319: lload_2        
        //   320: lconst_0       
        //   321: lcmp           
        //   322: ifle            383
        //   325: iload           15
        //   327: ifne            383
        //   330: ifge            455
        //   333: goto            340
        //   336: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   339: athrow         
        //   340: aload_0        
        //   341: iload           15
        //   343: ifne            477
        //   346: goto            353
        //   349: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   352: athrow         
        //   353: lload           13
        //   355: iconst_1       
        //   356: anewarray       Ljava/lang/Object;
        //   359: dup_x2         
        //   360: dup_x2         
        //   361: pop            
        //   362: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   365: iconst_0       
        //   366: swap           
        //   367: aastore        
        //   368: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_p:([Ljava/lang/Object;)D
        //   371: aload_0        
        //   372: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_A:D
        //   375: dcmpl          
        //   376: goto            383
        //   379: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   382: athrow         
        //   383: lload_2        
        //   384: lconst_0       
        //   385: lcmp           
        //   386: iflt            445
        //   389: ifle            470
        //   392: aload_0        
        //   393: new             Ljava/lang/StringBuilder;
        //   396: dup            
        //   397: invokespecial   java/lang/StringBuilder.<init>:()V
        //   400: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.b:Ljava/lang/String;
        //   403: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   406: dload           20
        //   408: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   411: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   414: lload           7
        //   416: iconst_2       
        //   417: anewarray       Ljava/lang/Object;
        //   420: dup_x2         
        //   421: dup_x2         
        //   422: pop            
        //   423: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   426: iconst_1       
        //   427: swap           
        //   428: aastore        
        //   429: dup_x1         
        //   430: swap           
        //   431: iconst_0       
        //   432: swap           
        //   433: aastore        
        //   434: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_s:([Ljava/lang/Object;)V
        //   437: lload_2        
        //   438: lconst_0       
        //   439: lcmp           
        //   440: ifle            476
        //   443: iload           15
        //   445: ifeq            470
        //   448: goto            455
        //   451: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   454: athrow         
        //   455: aload_0        
        //   456: iconst_0       
        //   457: anewarray       Ljava/lang/Object;
        //   460: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_f:([Ljava/lang/Object;)V
        //   463: goto            470
        //   466: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   469: athrow         
        //   470: aload_0        
        //   471: dload           18
        //   473: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_K:D
        //   476: aload_0        
        //   477: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerM.Vulcan_G:Ljava/util/Deque;
        //   480: invokeinterface java/util/Deque.clear:()V
        //   485: return         
        //    StackMapTable: 00 1F FF 00 5D 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 00 01 07 00 24 03 48 07 00 24 43 07 00 02 63 07 00 24 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 01 07 00 24 03 49 07 00 24 03 65 07 00 24 43 01 FF 00 01 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 02 01 01 49 07 00 24 43 07 00 68 FF 00 01 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 02 07 00 68 04 FF 00 3D 00 0D 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 03 03 00 01 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 7D 01 45 07 00 24 03 4A 07 00 24 03 05 40 07 00 02 F8 00 07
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
        //  313    333    336    340    Ljava/lang/RuntimeException;
        //  330    346    349    353    Ljava/lang/RuntimeException;
        //  340    376    379    383    Ljava/lang/RuntimeException;
        //  383    448    451    455    Ljava/lang/RuntimeException;
        //  392    463    466    470    Ljava/lang/RuntimeException;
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
        final int n = n2 = (n3 = 99);
        final char[] charArray = "51\u001b\n\n\u0017\u001f?;\u0018Q".toCharArray();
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
                        case 0 -> 50;
                        case 1 -> 59;
                        case 2 -> 30;
                        case 3 -> 15;
                        case 4 -> 12;
                        case 5 -> 6;
                        default -> 25;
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
