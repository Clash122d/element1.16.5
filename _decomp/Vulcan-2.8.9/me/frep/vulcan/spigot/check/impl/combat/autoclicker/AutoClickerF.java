// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'F', complexType = "Distinct", description = "Not enough distinct values.")
public class AutoClickerF extends AbstractCheck
{
    private final Deque Vulcan_g;
    private static final String b;
    
    public AutoClickerF(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_g = Lists.newLinkedList();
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
        //    49: pop2           
        //    50: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
        //    53: istore          13
        //    55: aload           4
        //    57: lload           7
        //    59: iconst_1       
        //    60: anewarray       Ljava/lang/Object;
        //    63: dup_x2         
        //    64: dup_x2         
        //    65: pop            
        //    66: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    69: iconst_0       
        //    70: swap           
        //    71: aastore        
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    75: iload           13
        //    77: ifne            143
        //    80: ifeq            437
        //    83: goto            90
        //    86: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    89: athrow         
        //    90: aload_0        
        //    91: iload           13
        //    93: ifne            147
        //    96: goto            103
        //    99: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_1       
        //   104: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   107: dup            
        //   108: iconst_0       
        //   109: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   112: aastore        
        //   113: lload           9
        //   115: iconst_2       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x2         
        //   120: dup_x2         
        //   121: pop            
        //   122: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   125: iconst_1       
        //   126: swap           
        //   127: aastore        
        //   128: dup_x1         
        //   129: swap           
        //   130: iconst_0       
        //   131: swap           
        //   132: aastore        
        //   133: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_H:([Ljava/lang/Object;)Z
        //   136: goto            143
        //   139: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: ifne            437
        //   146: aload_0        
        //   147: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   150: iconst_0       
        //   151: anewarray       Ljava/lang/Object;
        //   154: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   157: iconst_0       
        //   158: anewarray       Ljava/lang/Object;
        //   161: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   164: lstore          14
        //   166: lload           14
        //   168: ldc2_w          5000
        //   171: lcmp           
        //   172: iload           13
        //   174: lload_2        
        //   175: lconst_0       
        //   176: lcmp           
        //   177: iflt            233
        //   180: ifne            231
        //   183: ifle            207
        //   186: goto            193
        //   189: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: aload_0        
        //   194: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_g:Ljava/util/Deque;
        //   197: invokeinterface java/util/Deque.clear:()V
        //   202: return         
        //   203: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_g:Ljava/util/Deque;
        //   211: lload           14
        //   213: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   216: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   221: pop            
        //   222: aload_0        
        //   223: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_g:Ljava/util/Deque;
        //   226: invokeinterface java/util/Deque.size:()I
        //   231: iload           13
        //   233: lload_2        
        //   234: lconst_0       
        //   235: lcmp           
        //   236: ifle            244
        //   239: ifne            277
        //   242: bipush          50
        //   244: if_icmpne       437
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: aload_0        
        //   255: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_g:Ljava/util/Deque;
        //   258: iconst_1       
        //   259: anewarray       Ljava/lang/Object;
        //   262: dup_x1         
        //   263: swap           
        //   264: iconst_0       
        //   265: swap           
        //   266: aastore        
        //   267: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_l:([Ljava/lang/Object;)I
        //   270: goto            277
        //   273: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   276: athrow         
        //   277: istore          16
        //   279: iload           16
        //   281: lload_2        
        //   282: lconst_0       
        //   283: lcmp           
        //   284: iflt            347
        //   287: iload           13
        //   289: ifne            347
        //   292: bipush          13
        //   294: if_icmpge       413
        //   297: goto            304
        //   300: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   303: athrow         
        //   304: aload_0        
        //   305: iload           13
        //   307: ifne            429
        //   310: goto            317
        //   313: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   316: athrow         
        //   317: lload           11
        //   319: iconst_1       
        //   320: anewarray       Ljava/lang/Object;
        //   323: dup_x2         
        //   324: dup_x2         
        //   325: pop            
        //   326: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   329: iconst_0       
        //   330: swap           
        //   331: aastore        
        //   332: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_p:([Ljava/lang/Object;)D
        //   335: aload_0        
        //   336: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_A:D
        //   339: dcmpl          
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: lload_2        
        //   348: lconst_0       
        //   349: lcmp           
        //   350: ifle            403
        //   353: ifle            428
        //   356: aload_0        
        //   357: new             Ljava/lang/StringBuilder;
        //   360: dup            
        //   361: invokespecial   java/lang/StringBuilder.<init>:()V
        //   364: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.b:Ljava/lang/String;
        //   367: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   370: iload           16
        //   372: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   375: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   378: lload           5
        //   380: iconst_2       
        //   381: anewarray       Ljava/lang/Object;
        //   384: dup_x2         
        //   385: dup_x2         
        //   386: pop            
        //   387: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   390: iconst_1       
        //   391: swap           
        //   392: aastore        
        //   393: dup_x1         
        //   394: swap           
        //   395: iconst_0       
        //   396: swap           
        //   397: aastore        
        //   398: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_s:([Ljava/lang/Object;)V
        //   401: iload           13
        //   403: ifeq            428
        //   406: goto            413
        //   409: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   412: athrow         
        //   413: aload_0        
        //   414: iconst_0       
        //   415: anewarray       Ljava/lang/Object;
        //   418: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_f:([Ljava/lang/Object;)V
        //   421: goto            428
        //   424: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   427: athrow         
        //   428: aload_0        
        //   429: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerF.Vulcan_g:Ljava/util/Deque;
        //   432: invokeinterface java/util/Deque.clear:()V
        //   437: return         
        //    StackMapTable: 00 1F FF 00 56 00 09 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0A 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 00 01 07 00 22 03 49 07 00 22 03 57 01 FF 00 01 00 0A 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 00 02 01 01 FF 00 0A 00 0A 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 00 02 01 01 45 07 00 22 03 52 07 00 22 43 01 FF 00 16 00 0B 07 00 02 07 00 44 04 07 00 2A 04 04 04 04 01 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 01 45 07 00 22 03 4A 07 00 22 03 40 07 00 02 F9 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     96     99     103    Ljava/lang/RuntimeException;
        //  90     136    139    143    Ljava/lang/RuntimeException;
        //  166    186    189    193    Ljava/lang/RuntimeException;
        //  183    203    203    207    Ljava/lang/RuntimeException;
        //  231    247    250    254    Ljava/lang/RuntimeException;
        //  242    270    273    277    Ljava/lang/RuntimeException;
        //  279    297    300    304    Ljava/lang/RuntimeException;
        //  292    310    313    317    Ljava/lang/RuntimeException;
        //  304    340    343    347    Ljava/lang/RuntimeException;
        //  347    406    409    413    Ljava/lang/RuntimeException;
        //  356    421    424    428    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
        final int n = n2 = (n3 = 53);
        final char[] charArray = "\u0011\u000f\u001d[$v\u0000\u0001[".toCharArray();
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
                        case 0 -> 64;
                        case 1 -> 83;
                        case 2 -> 91;
                        case 3 -> 26;
                        case 4 -> 120;
                        case 5 -> 45;
                        default -> 86;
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
