// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'C', complexType = "Rounded", description = "Rounded CPS values.")
public class AutoClickerC extends AbstractCheck
{
    private final Deque Vulcan_z;
    private static final String b;
    
    public AutoClickerC(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_z = Lists.newLinkedList();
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
        //    50: ldc2_w          28338028017533
        //    53: lxor           
        //    54: lstore          13
        //    56: pop2           
        //    57: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_c:()Z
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
        //    84: ifeq            150
        //    87: ifeq            471
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifeq            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            471
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   184: iflt            258
        //   187: ifeq            256
        //   190: ifle            214
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_z:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_z:Ljava/util/Deque;
        //   218: lload           16
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: ifle            274
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_z:Ljava/util/Deque;
        //   239: iload           15
        //   241: ifeq            272
        //   244: invokeinterface java/util/Deque.size:()I
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          20
        //   258: if_icmpne       471
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_z:Ljava/util/Deque;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   292: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_G:([Ljava/lang/Object;)D
        //   295: dstore          18
        //   297: dload           18
        //   299: invokestatic    java/lang/Math.round:(D)J
        //   302: l2d            
        //   303: dload           18
        //   305: dsub           
        //   306: invokestatic    java/lang/Math.abs:(D)D
        //   309: dstore          20
        //   311: dload           20
        //   313: ldc2_w          0.08
        //   316: dcmpg          
        //   317: lload_2        
        //   318: lconst_0       
        //   319: lcmp           
        //   320: iflt            381
        //   323: iload           15
        //   325: ifeq            381
        //   328: ifge            447
        //   331: goto            338
        //   334: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   337: athrow         
        //   338: aload_0        
        //   339: iload           15
        //   341: ifeq            463
        //   344: goto            351
        //   347: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   350: athrow         
        //   351: lload           11
        //   353: iconst_1       
        //   354: anewarray       Ljava/lang/Object;
        //   357: dup_x2         
        //   358: dup_x2         
        //   359: pop            
        //   360: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   363: iconst_0       
        //   364: swap           
        //   365: aastore        
        //   366: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_p:([Ljava/lang/Object;)D
        //   369: aload_0        
        //   370: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_A:D
        //   373: dcmpl          
        //   374: goto            381
        //   377: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   380: athrow         
        //   381: lload_2        
        //   382: lconst_0       
        //   383: lcmp           
        //   384: ifle            437
        //   387: ifle            462
        //   390: aload_0        
        //   391: new             Ljava/lang/StringBuilder;
        //   394: dup            
        //   395: invokespecial   java/lang/StringBuilder.<init>:()V
        //   398: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.b:Ljava/lang/String;
        //   401: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   404: dload           20
        //   406: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   409: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   412: lload           5
        //   414: iconst_2       
        //   415: anewarray       Ljava/lang/Object;
        //   418: dup_x2         
        //   419: dup_x2         
        //   420: pop            
        //   421: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   424: iconst_1       
        //   425: swap           
        //   426: aastore        
        //   427: dup_x1         
        //   428: swap           
        //   429: iconst_0       
        //   430: swap           
        //   431: aastore        
        //   432: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_s:([Ljava/lang/Object;)V
        //   435: iload           15
        //   437: ifne            462
        //   440: goto            447
        //   443: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   446: athrow         
        //   447: aload_0        
        //   448: iconst_0       
        //   449: anewarray       Ljava/lang/Object;
        //   452: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_f:([Ljava/lang/Object;)V
        //   455: goto            462
        //   458: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   461: athrow         
        //   462: aload_0        
        //   463: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerC.Vulcan_z:Ljava/util/Deque;
        //   466: invokeinterface java/util/Deque.clear:()V
        //   471: return         
        //    StackMapTable: 00 1E FF 00 5D 00 0A 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 00 01 07 00 22 03 49 07 00 22 03 65 07 00 22 43 01 FF 00 01 00 0B 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 00 02 01 01 49 07 00 22 43 07 00 67 FF 00 01 00 0B 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 00 02 07 00 67 04 FF 00 3B 00 0D 07 00 02 07 00 46 04 07 00 2A 04 04 04 04 04 01 04 03 03 00 01 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 01 45 07 00 22 03 4A 07 00 22 03 40 07 00 02 F8 00 07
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
        //  311    331    334    338    Ljava/lang/RuntimeException;
        //  328    344    347    351    Ljava/lang/RuntimeException;
        //  338    374    377    381    Ljava/lang/RuntimeException;
        //  381    440    443    447    Ljava/lang/RuntimeException;
        //  390    455    458    462    Ljava/lang/RuntimeException;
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
        final int n = n2 = (n3 = 28);
        final char[] charArray = "P5l4+\u007f3Z?oo".toCharArray();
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
                        case 0 -> 40;
                        case 1 -> 64;
                        case 2 -> 22;
                        case 3 -> 78;
                        case 4 -> 82;
                        case 5 -> 17;
                        default -> 74;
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
