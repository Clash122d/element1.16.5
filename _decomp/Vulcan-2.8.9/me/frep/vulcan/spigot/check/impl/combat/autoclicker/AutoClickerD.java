// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'D', complexType = "Skewness", description = "Too low skewness values.")
public class AutoClickerD extends AbstractCheck
{
    private final Deque Vulcan_Y;
    private static final String b;
    
    public AutoClickerD(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_Y = Lists.newLinkedList();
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
        //    36: ldc2_w          105653342544474
        //    39: lxor           
        //    40: dup2           
        //    41: bipush          32
        //    43: lushr          
        //    44: l2i            
        //    45: istore          9
        //    47: dup2           
        //    48: bipush          32
        //    50: lshl           
        //    51: bipush          48
        //    53: lushr          
        //    54: l2i            
        //    55: istore          10
        //    57: dup2           
        //    58: bipush          48
        //    60: lshl           
        //    61: bipush          48
        //    63: lushr          
        //    64: l2i            
        //    65: istore          11
        //    67: pop2           
        //    68: dup2           
        //    69: ldc2_w          101805075176407
        //    72: lxor           
        //    73: lstore          12
        //    75: dup2           
        //    76: ldc2_w          127598532482992
        //    79: lxor           
        //    80: lstore          14
        //    82: pop2           
        //    83: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
        //    86: istore          17
        //    88: aload           4
        //    90: lload           7
        //    92: iconst_1       
        //    93: anewarray       Ljava/lang/Object;
        //    96: dup_x2         
        //    97: dup_x2         
        //    98: pop            
        //    99: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   102: iconst_0       
        //   103: swap           
        //   104: aastore        
        //   105: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //   108: iload           17
        //   110: ifne            176
        //   113: ifeq            507
        //   116: goto            123
        //   119: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: aload_0        
        //   124: iload           17
        //   126: ifne            180
        //   129: goto            136
        //   132: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: iconst_1       
        //   137: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   140: dup            
        //   141: iconst_0       
        //   142: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   145: aastore        
        //   146: lload           12
        //   148: iconst_2       
        //   149: anewarray       Ljava/lang/Object;
        //   152: dup_x2         
        //   153: dup_x2         
        //   154: pop            
        //   155: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   158: iconst_1       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x1         
        //   162: swap           
        //   163: iconst_0       
        //   164: swap           
        //   165: aastore        
        //   166: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_H:([Ljava/lang/Object;)Z
        //   169: goto            176
        //   172: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   175: athrow         
        //   176: ifne            507
        //   179: aload_0        
        //   180: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   183: iconst_0       
        //   184: anewarray       Ljava/lang/Object;
        //   187: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   197: lstore          18
        //   199: lload           18
        //   201: ldc2_w          5000
        //   204: lcmp           
        //   205: iload           17
        //   207: lload_2        
        //   208: lconst_0       
        //   209: lcmp           
        //   210: ifle            284
        //   213: ifne            282
        //   216: ifle            240
        //   219: goto            226
        //   222: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   225: athrow         
        //   226: aload_0        
        //   227: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_Y:Ljava/util/Deque;
        //   230: invokeinterface java/util/Deque.clear:()V
        //   235: return         
        //   236: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   239: athrow         
        //   240: aload_0        
        //   241: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_Y:Ljava/util/Deque;
        //   244: lload           18
        //   246: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   249: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   254: lload_2        
        //   255: lconst_0       
        //   256: lcmp           
        //   257: iflt            275
        //   260: pop            
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_Y:Ljava/util/Deque;
        //   265: iload           17
        //   267: ifne            298
        //   270: invokeinterface java/util/Deque.size:()I
        //   275: goto            282
        //   278: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   281: athrow         
        //   282: bipush          50
        //   284: if_icmpne       507
        //   287: aload_0        
        //   288: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_Y:Ljava/util/Deque;
        //   291: goto            298
        //   294: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   297: athrow         
        //   298: astore          16
        //   300: iload           9
        //   302: iload           10
        //   304: i2c            
        //   305: iload           11
        //   307: aload           16
        //   309: iconst_4       
        //   310: anewarray       Ljava/lang/Object;
        //   313: dup_x1         
        //   314: swap           
        //   315: iconst_3       
        //   316: swap           
        //   317: aastore        
        //   318: dup_x1         
        //   319: swap           
        //   320: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   323: iconst_2       
        //   324: swap           
        //   325: aastore        
        //   326: dup_x1         
        //   327: swap           
        //   328: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   331: iconst_1       
        //   332: swap           
        //   333: aastore        
        //   334: dup_x1         
        //   335: swap           
        //   336: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   339: iconst_0       
        //   340: swap           
        //   341: aastore        
        //   342: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_R:([Ljava/lang/Object;)D
        //   345: dstore          20
        //   347: dload           20
        //   349: ldc2_w          -0.01
        //   352: dcmpg          
        //   353: lload_2        
        //   354: lconst_0       
        //   355: lcmp           
        //   356: iflt            417
        //   359: iload           17
        //   361: ifne            417
        //   364: ifge            483
        //   367: goto            374
        //   370: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   373: athrow         
        //   374: aload_0        
        //   375: iload           17
        //   377: ifne            499
        //   380: goto            387
        //   383: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   386: athrow         
        //   387: lload           14
        //   389: iconst_1       
        //   390: anewarray       Ljava/lang/Object;
        //   393: dup_x2         
        //   394: dup_x2         
        //   395: pop            
        //   396: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   399: iconst_0       
        //   400: swap           
        //   401: aastore        
        //   402: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_p:([Ljava/lang/Object;)D
        //   405: aload_0        
        //   406: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_A:D
        //   409: dcmpl          
        //   410: goto            417
        //   413: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   416: athrow         
        //   417: lload_2        
        //   418: lconst_0       
        //   419: lcmp           
        //   420: ifle            473
        //   423: ifle            498
        //   426: aload_0        
        //   427: new             Ljava/lang/StringBuilder;
        //   430: dup            
        //   431: invokespecial   java/lang/StringBuilder.<init>:()V
        //   434: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.b:Ljava/lang/String;
        //   437: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   440: dload           20
        //   442: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   445: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   448: lload           5
        //   450: iconst_2       
        //   451: anewarray       Ljava/lang/Object;
        //   454: dup_x2         
        //   455: dup_x2         
        //   456: pop            
        //   457: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   460: iconst_1       
        //   461: swap           
        //   462: aastore        
        //   463: dup_x1         
        //   464: swap           
        //   465: iconst_0       
        //   466: swap           
        //   467: aastore        
        //   468: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_s:([Ljava/lang/Object;)V
        //   471: iload           17
        //   473: ifeq            498
        //   476: goto            483
        //   479: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   482: athrow         
        //   483: aload_0        
        //   484: iconst_0       
        //   485: anewarray       Ljava/lang/Object;
        //   488: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_f:([Ljava/lang/Object;)V
        //   491: goto            498
        //   494: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   497: athrow         
        //   498: aload_0        
        //   499: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerD.Vulcan_Y:Ljava/util/Deque;
        //   502: invokeinterface java/util/Deque.clear:()V
        //   507: return         
        //    StackMapTable: 00 1E FF 00 77 00 0D 07 00 02 07 00 46 04 07 00 2A 04 04 01 01 01 04 04 00 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0E 07 00 02 07 00 46 04 07 00 2A 04 04 01 01 01 04 04 00 01 04 00 01 07 00 22 03 49 07 00 22 03 62 01 42 07 00 22 43 01 FF 00 01 00 0E 07 00 02 07 00 46 04 07 00 2A 04 04 01 01 01 04 04 00 01 04 00 02 01 01 49 07 00 22 43 07 00 67 FF 00 47 00 0F 07 00 02 07 00 46 04 07 00 2A 04 04 01 01 01 04 04 07 00 67 01 04 03 00 01 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 01 45 07 00 22 03 4A 07 00 22 03 40 07 00 02 FF 00 07 00 0D 07 00 02 07 00 46 04 07 00 2A 04 04 01 01 01 04 04 00 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  88     116    119    123    Ljava/lang/RuntimeException;
        //  113    129    132    136    Ljava/lang/RuntimeException;
        //  123    169    172    176    Ljava/lang/RuntimeException;
        //  199    219    222    226    Ljava/lang/RuntimeException;
        //  216    236    236    240    Ljava/lang/RuntimeException;
        //  240    275    278    282    Ljava/lang/RuntimeException;
        //  282    291    294    298    Ljava/lang/RuntimeException;
        //  347    367    370    374    Ljava/lang/RuntimeException;
        //  364    380    383    387    Ljava/lang/RuntimeException;
        //  374    410    413    417    Ljava/lang/RuntimeException;
        //  417    476    479    483    Ljava/lang/RuntimeException;
        //  426    491    494    498    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0123:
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
        final int n = n2 = (n3 = 11);
        final char[] charArray = "\u0015?%X';I\u0015".toCharArray();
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
                        case 0 -> 109;
                        case 1 -> 95;
                        case 2 -> 75;
                        case 3 -> 36;
                        case 4 -> 66;
                        case 5 -> 85;
                        default -> 49;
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
