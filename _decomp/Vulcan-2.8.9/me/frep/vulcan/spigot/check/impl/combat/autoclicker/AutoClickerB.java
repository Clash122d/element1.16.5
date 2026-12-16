// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'B', complexType = "Deviation", description = "Too low standard deviation.")
public class AutoClickerB extends AbstractCheck
{
    private final Deque Vulcan_l;
    private static final String[] b;
    
    public AutoClickerB(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_l = Lists.newLinkedList();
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
        //    36: ldc2_w          139869895474552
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
        //    56: dup2           
        //    57: ldc2_w          134208631568770
        //    60: lxor           
        //    61: lstore          15
        //    63: pop2           
        //    64: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerT.Vulcan_c:()Z
        //    67: istore          17
        //    69: aload           4
        //    71: lload           7
        //    73: iconst_1       
        //    74: anewarray       Ljava/lang/Object;
        //    77: dup_x2         
        //    78: dup_x2         
        //    79: pop            
        //    80: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    83: iconst_0       
        //    84: swap           
        //    85: aastore        
        //    86: invokevirtual   me/frep/vulcan/spigot/Vulcan_QF.Vulcan_J:([Ljava/lang/Object;)Z
        //    89: iload           17
        //    91: ifeq            157
        //    94: ifeq            520
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: iload           17
        //   107: ifeq            161
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: iconst_1       
        //   118: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   121: dup            
        //   122: iconst_0       
        //   123: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   126: aastore        
        //   127: lload           11
        //   129: iconst_2       
        //   130: anewarray       Ljava/lang/Object;
        //   133: dup_x2         
        //   134: dup_x2         
        //   135: pop            
        //   136: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   139: iconst_1       
        //   140: swap           
        //   141: aastore        
        //   142: dup_x1         
        //   143: swap           
        //   144: iconst_0       
        //   145: swap           
        //   146: aastore        
        //   147: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_H:([Ljava/lang/Object;)Z
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: ifne            520
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
        //   164: iconst_0       
        //   165: anewarray       Ljava/lang/Object;
        //   168: invokevirtual   me/frep/vulcan/spigot/Vulcan_eR.Vulcan_C:([Ljava/lang/Object;)Lme/frep/vulcan/spigot/Vulcan__X;
        //   171: iconst_0       
        //   172: anewarray       Ljava/lang/Object;
        //   175: invokevirtual   me/frep/vulcan/spigot/Vulcan__X.Vulcan_K:([Ljava/lang/Object;)J
        //   178: lstore          18
        //   180: lload           18
        //   182: ldc2_w          5000
        //   185: lcmp           
        //   186: iload           17
        //   188: lload_2        
        //   189: lconst_0       
        //   190: lcmp           
        //   191: iflt            265
        //   194: ifeq            263
        //   197: ifle            221
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_l:Ljava/util/Deque;
        //   211: invokeinterface java/util/Deque.clear:()V
        //   216: return         
        //   217: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   220: athrow         
        //   221: aload_0        
        //   222: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_l:Ljava/util/Deque;
        //   225: lload           18
        //   227: lload_2        
        //   228: lconst_0       
        //   229: lcmp           
        //   230: ifle            281
        //   233: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   236: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   241: pop            
        //   242: aload_0        
        //   243: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_l:Ljava/util/Deque;
        //   246: iload           17
        //   248: ifeq            279
        //   251: invokeinterface java/util/Deque.size:()I
        //   256: goto            263
        //   259: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   262: athrow         
        //   263: bipush          50
        //   265: if_icmpne       520
        //   268: aload_0        
        //   269: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_l:Ljava/util/Deque;
        //   272: goto            279
        //   275: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   278: athrow         
        //   279: lload           15
        //   281: iconst_2       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup_x2         
        //   286: dup_x2         
        //   287: pop            
        //   288: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   291: iconst_1       
        //   292: swap           
        //   293: aastore        
        //   294: dup_x1         
        //   295: swap           
        //   296: iconst_0       
        //   297: swap           
        //   298: aastore        
        //   299: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_T:([Ljava/lang/Object;)D
        //   302: dstore          20
        //   304: aload_0        
        //   305: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_l:Ljava/util/Deque;
        //   308: lload           9
        //   310: iconst_2       
        //   311: anewarray       Ljava/lang/Object;
        //   314: dup_x2         
        //   315: dup_x2         
        //   316: pop            
        //   317: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   320: iconst_1       
        //   321: swap           
        //   322: aastore        
        //   323: dup_x1         
        //   324: swap           
        //   325: iconst_0       
        //   326: swap           
        //   327: aastore        
        //   328: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_A:([Ljava/lang/Object;)D
        //   331: dstore          22
        //   333: dload           20
        //   335: ldc2_w          167.0
        //   338: dcmpg          
        //   339: lload_2        
        //   340: lconst_0       
        //   341: lcmp           
        //   342: iflt            409
        //   345: iload           17
        //   347: ifeq            409
        //   350: ifge            511
        //   353: goto            360
        //   356: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   359: athrow         
        //   360: aload_0        
        //   361: iload           17
        //   363: lload_2        
        //   364: lconst_0       
        //   365: lcmp           
        //   366: iflt            505
        //   369: ifeq            504
        //   372: goto            379
        //   375: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   378: athrow         
        //   379: lload           13
        //   381: iconst_1       
        //   382: anewarray       Ljava/lang/Object;
        //   385: dup_x2         
        //   386: dup_x2         
        //   387: pop            
        //   388: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   391: iconst_0       
        //   392: swap           
        //   393: aastore        
        //   394: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_p:([Ljava/lang/Object;)D
        //   397: aload_0        
        //   398: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_A:D
        //   401: dcmpl          
        //   402: goto            409
        //   405: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   408: athrow         
        //   409: lload_2        
        //   410: lconst_0       
        //   411: lcmp           
        //   412: iflt            486
        //   415: ifle            496
        //   418: aload_0        
        //   419: lload_2        
        //   420: lconst_0       
        //   421: lcmp           
        //   422: ifle            512
        //   425: new             Ljava/lang/StringBuilder;
        //   428: dup            
        //   429: invokespecial   java/lang/StringBuilder.<init>:()V
        //   432: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.b:[Ljava/lang/String;
        //   435: iconst_0       
        //   436: aaload         
        //   437: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   440: dload           20
        //   442: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   445: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.b:[Ljava/lang/String;
        //   448: iconst_1       
        //   449: aaload         
        //   450: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   453: dload           22
        //   455: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   458: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   461: lload           5
        //   463: iconst_2       
        //   464: anewarray       Ljava/lang/Object;
        //   467: dup_x2         
        //   468: dup_x2         
        //   469: pop            
        //   470: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   473: iconst_1       
        //   474: swap           
        //   475: aastore        
        //   476: dup_x1         
        //   477: swap           
        //   478: iconst_0       
        //   479: swap           
        //   480: aastore        
        //   481: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_s:([Ljava/lang/Object;)V
        //   484: iload           17
        //   486: ifne            511
        //   489: goto            496
        //   492: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   495: athrow         
        //   496: aload_0        
        //   497: goto            504
        //   500: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   503: athrow         
        //   504: iconst_0       
        //   505: anewarray       Ljava/lang/Object;
        //   508: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_f:([Ljava/lang/Object;)V
        //   511: aload_0        
        //   512: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerB.Vulcan_l:Ljava/util/Deque;
        //   515: invokeinterface java/util/Deque.clear:()V
        //   520: return         
        //    StackMapTable: 00 20 FF 00 64 00 0B 07 00 02 07 00 48 04 07 00 2A 04 04 04 04 04 04 01 00 01 07 00 22 03 48 07 00 22 43 07 00 02 63 07 00 22 43 01 43 07 00 02 FF 00 29 00 0C 07 00 02 07 00 48 04 07 00 2A 04 04 04 04 04 04 01 04 00 01 07 00 22 03 49 07 00 22 03 65 07 00 22 43 01 FF 00 01 00 0C 07 00 02 07 00 48 04 07 00 2A 04 04 04 04 04 04 01 04 00 02 01 01 49 07 00 22 43 07 00 69 FF 00 01 00 0C 07 00 02 07 00 48 04 07 00 2A 04 04 04 04 04 04 01 04 00 02 07 00 69 04 FF 00 4A 00 0E 07 00 02 07 00 48 04 07 00 2A 04 04 04 04 04 04 01 04 03 03 00 01 07 00 22 03 4E 07 00 22 43 07 00 02 59 07 00 22 43 01 F7 00 4C 01 45 07 00 22 03 43 07 00 22 43 07 00 02 FF 00 00 00 0E 07 00 02 07 00 48 04 07 00 2A 04 04 04 04 04 04 01 04 03 03 00 02 07 00 02 01 05 40 07 00 02 F8 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  69     97     100    104    Ljava/lang/RuntimeException;
        //  94     110    113    117    Ljava/lang/RuntimeException;
        //  104    150    153    157    Ljava/lang/RuntimeException;
        //  180    200    203    207    Ljava/lang/RuntimeException;
        //  197    217    217    221    Ljava/lang/RuntimeException;
        //  221    256    259    263    Ljava/lang/RuntimeException;
        //  263    272    275    279    Ljava/lang/RuntimeException;
        //  333    353    356    360    Ljava/lang/RuntimeException;
        //  350    372    375    379    Ljava/lang/RuntimeException;
        //  360    402    405    409    Ljava/lang/RuntimeException;
        //  409    489    492    496    Ljava/lang/RuntimeException;
        //  418    497    500    504    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0104:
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
        final int length = (s = "s1%\u0016[<&x:n\t75%\u001aH)(ri").length();
        int char1 = 10;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 46);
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
                                case 0 -> 57;
                                case 1 -> 122;
                                case 2 -> 125;
                                case 3 -> 81;
                                case 4 -> 20;
                                case 5 -> 102;
                                default -> 97;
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
