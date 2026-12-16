// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'E', complexType = "Variance", description = "Too low variance.")
public class AutoClickerE extends AbstractCheck
{
    private final Deque Vulcan__;
    private static final String b;
    
    public AutoClickerE(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan__ = Lists.newLinkedList();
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
        //    21: ldc2_w          25444863180945
        //    24: lxor           
        //    25: lstore          5
        //    27: dup2           
        //    28: ldc2_w          99927444616179
        //    31: lxor           
        //    32: lstore          7
        //    34: dup2           
        //    35: ldc2_w          84912472943740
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
        //    55: pop2           
        //    56: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_I:()Z
        //    59: istore          15
        //    61: aload_2        
        //    62: lload           9
        //    64: iconst_1       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x2         
        //    69: dup_x2         
        //    70: pop            
        //    71: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    80: iload           15
        //    82: ifne            148
        //    85: ifeq            463
        //    88: goto            95
        //    91: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    94: athrow         
        //    95: aload_0        
        //    96: iload           15
        //    98: ifne            152
        //   101: goto            108
        //   104: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   107: athrow         
        //   108: iconst_1       
        //   109: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   112: dup            
        //   113: iconst_0       
        //   114: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   117: aastore        
        //   118: lload           11
        //   120: iconst_2       
        //   121: anewarray       Ljava/lang/Object;
        //   124: dup_x2         
        //   125: dup_x2         
        //   126: pop            
        //   127: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   130: iconst_1       
        //   131: swap           
        //   132: aastore        
        //   133: dup_x1         
        //   134: swap           
        //   135: iconst_0       
        //   136: swap           
        //   137: aastore        
        //   138: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan_H:([Ljava/lang/Object;)Z
        //   141: goto            148
        //   144: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: ifne            463
        //   151: aload_0        
        //   152: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   155: iconst_0       
        //   156: anewarray       Ljava/lang/Object;
        //   159: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   162: iconst_0       
        //   163: anewarray       Ljava/lang/Object;
        //   166: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   169: lstore          16
        //   171: lload           16
        //   173: ldc2_w          5000
        //   176: lcmp           
        //   177: iload           15
        //   179: lload_3        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: iflt            256
        //   185: ifne            254
        //   188: ifle            212
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload_0        
        //   199: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan__:Ljava/util/Deque;
        //   202: invokeinterface java/util/Deque.clear:()V
        //   207: return         
        //   208: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   211: athrow         
        //   212: aload_0        
        //   213: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan__:Ljava/util/Deque;
        //   216: lload           16
        //   218: lload_3        
        //   219: lconst_0       
        //   220: lcmp           
        //   221: iflt            272
        //   224: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   227: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   232: pop            
        //   233: aload_0        
        //   234: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan__:Ljava/util/Deque;
        //   237: iload           15
        //   239: ifne            270
        //   242: invokeinterface java/util/Deque.size:()I
        //   247: goto            254
        //   250: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: bipush          50
        //   256: if_icmpne       463
        //   259: aload_0        
        //   260: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan__:Ljava/util/Deque;
        //   263: goto            270
        //   266: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: lload           5
        //   272: iconst_2       
        //   273: anewarray       Ljava/lang/Object;
        //   276: dup_x2         
        //   277: dup_x2         
        //   278: pop            
        //   279: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   282: iconst_1       
        //   283: swap           
        //   284: aastore        
        //   285: dup_x1         
        //   286: swap           
        //   287: iconst_0       
        //   288: swap           
        //   289: aastore        
        //   290: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_m:([Ljava/lang/Object;)D
        //   293: dstore          18
        //   295: dload           18
        //   297: ldc2_w          1000.0
        //   300: ddiv           
        //   301: dstore          20
        //   303: dload           20
        //   305: ldc2_w          28.2
        //   308: dcmpg          
        //   309: lload_3        
        //   310: lconst_0       
        //   311: lcmp           
        //   312: ifle            373
        //   315: iload           15
        //   317: ifne            373
        //   320: ifge            439
        //   323: goto            330
        //   326: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   329: athrow         
        //   330: aload_0        
        //   331: iload           15
        //   333: ifne            455
        //   336: goto            343
        //   339: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   342: athrow         
        //   343: lload           13
        //   345: iconst_1       
        //   346: anewarray       Ljava/lang/Object;
        //   349: dup_x2         
        //   350: dup_x2         
        //   351: pop            
        //   352: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   355: iconst_0       
        //   356: swap           
        //   357: aastore        
        //   358: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan_p:([Ljava/lang/Object;)D
        //   361: aload_0        
        //   362: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan_A:D
        //   365: dcmpl          
        //   366: goto            373
        //   369: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   372: athrow         
        //   373: lload_3        
        //   374: lconst_0       
        //   375: lcmp           
        //   376: iflt            429
        //   379: ifle            454
        //   382: aload_0        
        //   383: new             Ljava/lang/StringBuilder;
        //   386: dup            
        //   387: invokespecial   java/lang/StringBuilder.<init>:()V
        //   390: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.b:Ljava/lang/String;
        //   393: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   396: dload           20
        //   398: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   401: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   404: lload           7
        //   406: iconst_2       
        //   407: anewarray       Ljava/lang/Object;
        //   410: dup_x2         
        //   411: dup_x2         
        //   412: pop            
        //   413: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   416: iconst_1       
        //   417: swap           
        //   418: aastore        
        //   419: dup_x1         
        //   420: swap           
        //   421: iconst_0       
        //   422: swap           
        //   423: aastore        
        //   424: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan_s:([Ljava/lang/Object;)V
        //   427: iload           15
        //   429: ifeq            454
        //   432: goto            439
        //   435: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   438: athrow         
        //   439: aload_0        
        //   440: iconst_0       
        //   441: anewarray       Ljava/lang/Object;
        //   444: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan_f:([Ljava/lang/Object;)V
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   453: athrow         
        //   454: aload_0        
        //   455: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerE.Vulcan__:Ljava/util/Deque;
        //   458: invokeinterface java/util/Deque.clear:()V
        //   463: return         
        //    StackMapTable: 00 1E FF 00 5B 00 0A 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 01 04 00 01 07 00 22 03 49 07 00 22 03 65 07 00 22 43 01 FF 00 01 00 0B 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 01 04 00 02 01 01 49 07 00 22 43 07 00 67 FF 00 01 00 0B 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 01 04 00 02 07 00 67 04 FF 00 35 00 0D 07 00 02 07 00 46 07 00 2A 04 04 04 04 04 04 01 04 03 03 00 01 07 00 22 03 48 07 00 22 43 07 00 02 59 07 00 22 43 01 77 01 45 07 00 22 03 4A 07 00 22 03 40 07 00 02 F8 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  61     88     91     95     Ljava/lang/RuntimeException;
        //  85     101    104    108    Ljava/lang/RuntimeException;
        //  95     141    144    148    Ljava/lang/RuntimeException;
        //  171    191    194    198    Ljava/lang/RuntimeException;
        //  188    208    208    212    Ljava/lang/RuntimeException;
        //  212    247    250    254    Ljava/lang/RuntimeException;
        //  254    263    266    270    Ljava/lang/RuntimeException;
        //  303    323    326    330    Ljava/lang/RuntimeException;
        //  320    336    339    343    Ljava/lang/RuntimeException;
        //  330    366    369    373    Ljava/lang/RuntimeException;
        //  373    432    435    439    Ljava/lang/RuntimeException;
        //  382    447    450    454    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0095:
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
        final int n = n2 = (n3 = 30);
        final char[] charArray = "\u0015\u00118\u001bx%\u0006\u0006M".toCharArray();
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
                        case 0 -> 125;
                        case 1 -> 110;
                        case 2 -> 84;
                        case 3 -> 108;
                        case 4 -> 7;
                        case 5 -> 85;
                        default -> 123;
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
