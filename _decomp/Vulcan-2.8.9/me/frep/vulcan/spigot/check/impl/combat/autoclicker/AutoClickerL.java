// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'L', complexType = "Kurtosis Difference", description = "Similar kurtosis values.")
public class AutoClickerL extends AbstractCheck
{
    private final Deque Vulcan_p;
    private double Vulcan_c;
    private static final String b;
    
    public AutoClickerL(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_p = Lists.newLinkedList();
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
        //    87: ifeq            487
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifeq            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            487
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   187: ifeq            256
        //   190: ifle            214
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_p:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_p:Ljava/util/Deque;
        //   218: lload           16
        //   220: lload_2        
        //   221: lconst_0       
        //   222: lcmp           
        //   223: ifle            274
        //   226: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   229: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: aload_0        
        //   236: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_p:Ljava/util/Deque;
        //   239: iload           15
        //   241: ifeq            272
        //   244: invokeinterface java/util/Deque.size:()I
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: bipush          50
        //   258: if_icmpne       487
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_p:Ljava/util/Deque;
        //   265: goto            272
        //   268: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   297: ldc2_w          1000.0
        //   300: ddiv           
        //   301: dstore          18
        //   303: dload           18
        //   305: aload_0        
        //   306: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_c:D
        //   309: dsub           
        //   310: invokestatic    java/lang/Math.abs:(D)D
        //   313: dstore          20
        //   315: dload           20
        //   317: ldc2_w          8.35
        //   320: dcmpg          
        //   321: lload_2        
        //   322: lconst_0       
        //   323: lcmp           
        //   324: ifle            385
        //   327: iload           15
        //   329: ifeq            385
        //   332: ifge            457
        //   335: goto            342
        //   338: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   341: athrow         
        //   342: aload_0        
        //   343: iload           15
        //   345: ifeq            479
        //   348: goto            355
        //   351: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   370: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_p:([Ljava/lang/Object;)D
        //   373: aload_0        
        //   374: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_A:D
        //   377: dcmpl          
        //   378: goto            385
        //   381: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   384: athrow         
        //   385: lload_2        
        //   386: lconst_0       
        //   387: lcmp           
        //   388: ifle            447
        //   391: ifle            472
        //   394: aload_0        
        //   395: new             Ljava/lang/StringBuilder;
        //   398: dup            
        //   399: invokespecial   java/lang/StringBuilder.<init>:()V
        //   402: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.b:Ljava/lang/String;
        //   405: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   408: dload           20
        //   410: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   413: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   416: lload           5
        //   418: iconst_2       
        //   419: anewarray       Ljava/lang/Object;
        //   422: dup_x2         
        //   423: dup_x2         
        //   424: pop            
        //   425: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   428: iconst_1       
        //   429: swap           
        //   430: aastore        
        //   431: dup_x1         
        //   432: swap           
        //   433: iconst_0       
        //   434: swap           
        //   435: aastore        
        //   436: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_s:([Ljava/lang/Object;)V
        //   439: lload_2        
        //   440: lconst_0       
        //   441: lcmp           
        //   442: ifle            478
        //   445: iload           15
        //   447: ifne            472
        //   450: goto            457
        //   453: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   456: athrow         
        //   457: aload_0        
        //   458: iconst_0       
        //   459: anewarray       Ljava/lang/Object;
        //   462: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_f:([Ljava/lang/Object;)V
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: aload_0        
        //   473: dload           18
        //   475: putfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_c:D
        //   478: aload_0        
        //   479: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerL.Vulcan_p:Ljava/util/Deque;
        //   482: invokeinterface java/util/Deque.clear:()V
        //   487: return         
        //    StackMapTable: 00 1F FF 00 5D 00 0A 07 00 02 07 00 47 04 07 00 2C 04 04 04 04 04 01 00 01 07 00 24 03 48 07 00 24 43 07 00 02 63 07 00 24 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 47 04 07 00 2C 04 04 04 04 04 01 04 00 01 07 00 24 03 49 07 00 24 03 65 07 00 24 43 01 FF 00 01 00 0B 07 00 02 07 00 47 04 07 00 2C 04 04 04 04 04 01 04 00 02 01 01 49 07 00 24 43 07 00 68 FF 00 01 00 0B 07 00 02 07 00 47 04 07 00 2C 04 04 04 04 04 01 04 00 02 07 00 68 04 FF 00 3F 00 0D 07 00 02 07 00 47 04 07 00 2C 04 04 04 04 04 01 04 03 03 00 01 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 7D 01 45 07 00 24 03 4A 07 00 24 03 05 40 07 00 02 F8 00 07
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
        //  315    335    338    342    Ljava/lang/RuntimeException;
        //  332    348    351    355    Ljava/lang/RuntimeException;
        //  342    378    381    385    Ljava/lang/RuntimeException;
        //  385    450    453    457    Ljava/lang/RuntimeException;
        //  394    465    468    472    Ljava/lang/RuntimeException;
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
        final int n = n2 = (n3 = 50);
        final char[] charArray = "y;@3[fVs1Ch".toCharArray();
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
                        case 0 -> 47;
                        case 1 -> 96;
                        case 2 -> 20;
                        case 3 -> 103;
                        case 4 -> 12;
                        case 5 -> 38;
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
