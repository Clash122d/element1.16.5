// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'G', complexType = "Outliers", description = "Too low outliers.")
public class AutoClickerG extends AbstractCheck
{
    private final Deque Vulcan_C;
    private static final long b;
    private static final String[] d;
    
    public AutoClickerG(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_C = Lists.newLinkedList();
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
        //    87: ifeq            496
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    96: athrow         
        //    97: aload_0        
        //    98: iload           15
        //   100: ifne            154
        //   103: goto            110
        //   106: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
        //   140: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_H:([Ljava/lang/Object;)Z
        //   143: goto            150
        //   146: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: ifne            496
        //   153: aload_0        
        //   154: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   184: ifle            240
        //   187: ifne            238
        //   190: ifle            214
        //   193: goto            200
        //   196: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   199: athrow         
        //   200: aload_0        
        //   201: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_C:Ljava/util/Deque;
        //   204: invokeinterface java/util/Deque.clear:()V
        //   209: return         
        //   210: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: aload_0        
        //   215: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_C:Ljava/util/Deque;
        //   218: lload           16
        //   220: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   223: invokeinterface java/util/Deque.add:(Ljava/lang/Object;)Z
        //   228: pop            
        //   229: aload_0        
        //   230: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_C:Ljava/util/Deque;
        //   233: invokeinterface java/util/Deque.size:()I
        //   238: iload           15
        //   240: lload_2        
        //   241: lconst_0       
        //   242: lcmp           
        //   243: ifle            251
        //   246: ifne            293
        //   249: bipush          50
        //   251: if_icmpne       496
        //   254: goto            261
        //   257: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   260: athrow         
        //   261: aload_0        
        //   262: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_C:Ljava/util/Deque;
        //   265: invokeinterface java/util/Deque.stream:()Ljava/util/stream/Stream;
        //   270: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   275: invokeinterface java/util/stream/Stream.filter:(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
        //   280: invokeinterface java/util/stream/Stream.count:()J
        //   285: l2i            
        //   286: goto            293
        //   289: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   292: athrow         
        //   293: istore          18
        //   295: aload_0        
        //   296: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_C:Ljava/util/Deque;
        //   299: lload           9
        //   301: iconst_2       
        //   302: anewarray       Ljava/lang/Object;
        //   305: dup_x2         
        //   306: dup_x2         
        //   307: pop            
        //   308: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   311: iconst_1       
        //   312: swap           
        //   313: aastore        
        //   314: dup_x1         
        //   315: swap           
        //   316: iconst_0       
        //   317: swap           
        //   318: aastore        
        //   319: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_A:([Ljava/lang/Object;)D
        //   322: dstore          19
        //   324: iload           18
        //   326: lload_2        
        //   327: lconst_0       
        //   328: lcmp           
        //   329: ifle            391
        //   332: iload           15
        //   334: ifne            391
        //   337: iconst_3       
        //   338: if_icmpge       472
        //   341: goto            348
        //   344: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   347: athrow         
        //   348: aload_0        
        //   349: iload           15
        //   351: ifne            488
        //   354: goto            361
        //   357: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   360: athrow         
        //   361: lload           13
        //   363: iconst_1       
        //   364: anewarray       Ljava/lang/Object;
        //   367: dup_x2         
        //   368: dup_x2         
        //   369: pop            
        //   370: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   373: iconst_0       
        //   374: swap           
        //   375: aastore        
        //   376: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_p:([Ljava/lang/Object;)D
        //   379: aload_0        
        //   380: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_A:D
        //   383: dcmpl          
        //   384: goto            391
        //   387: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   390: athrow         
        //   391: lload_2        
        //   392: lconst_0       
        //   393: lcmp           
        //   394: iflt            462
        //   397: ifle            487
        //   400: aload_0        
        //   401: new             Ljava/lang/StringBuilder;
        //   404: dup            
        //   405: invokespecial   java/lang/StringBuilder.<init>:()V
        //   408: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.d:[Ljava/lang/String;
        //   411: iconst_0       
        //   412: aaload         
        //   413: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   416: iload           18
        //   418: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   421: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.d:[Ljava/lang/String;
        //   424: iconst_1       
        //   425: aaload         
        //   426: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   429: dload           19
        //   431: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   434: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   437: lload           5
        //   439: iconst_2       
        //   440: anewarray       Ljava/lang/Object;
        //   443: dup_x2         
        //   444: dup_x2         
        //   445: pop            
        //   446: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   449: iconst_1       
        //   450: swap           
        //   451: aastore        
        //   452: dup_x1         
        //   453: swap           
        //   454: iconst_0       
        //   455: swap           
        //   456: aastore        
        //   457: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_s:([Ljava/lang/Object;)V
        //   460: iload           15
        //   462: ifeq            487
        //   465: goto            472
        //   468: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   471: athrow         
        //   472: aload_0        
        //   473: iconst_0       
        //   474: anewarray       Ljava/lang/Object;
        //   477: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_f:([Ljava/lang/Object;)V
        //   480: goto            487
        //   483: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: aload_0        
        //   488: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerG.Vulcan_C:Ljava/util/Deque;
        //   491: invokeinterface java/util/Deque.clear:()V
        //   496: return         
        //    StackMapTable: 00 1F FF 00 5D 00 0A 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 00 01 07 00 24 03 48 07 00 24 43 07 00 02 63 07 00 24 43 01 43 07 00 02 FF 00 29 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 01 07 00 24 03 49 07 00 24 03 57 01 FF 00 01 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 02 01 01 FF 00 0A 00 0B 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 00 02 01 01 45 07 00 24 03 5B 07 00 24 43 01 FF 00 32 00 0D 07 00 02 07 00 48 04 07 00 2C 04 04 04 04 04 01 04 01 03 00 01 07 00 24 03 48 07 00 24 43 07 00 02 59 07 00 24 43 01 F7 00 46 01 45 07 00 24 03 4A 07 00 24 03 40 07 00 02 F8 00 07
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  62     90     93     97     Ljava/lang/RuntimeException;
        //  87     103    106    110    Ljava/lang/RuntimeException;
        //  97     143    146    150    Ljava/lang/RuntimeException;
        //  173    193    196    200    Ljava/lang/RuntimeException;
        //  190    210    210    214    Ljava/lang/RuntimeException;
        //  238    254    257    261    Ljava/lang/RuntimeException;
        //  249    286    289    293    Ljava/lang/RuntimeException;
        //  324    341    344    348    Ljava/lang/RuntimeException;
        //  337    354    357    361    Ljava/lang/RuntimeException;
        //  348    384    387    391    Ljava/lang/RuntimeException;
        //  391    465    468    472    Ljava/lang/RuntimeException;
        //  400    480    483    487    Ljava/lang/RuntimeException;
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
    
    private static boolean lambda$handle$0(final Long n) {
        final long n2 = AutoClickerG.b ^ 0x33DDA438E8AEL;
        final boolean vulcan_I = AutoClickerT.Vulcan_I();
        long n3 = 0L;
        Label_0038: {
            try {
                n3 = lcmp((long)n, 150L);
                if (vulcan_I) {
                    return n3 != 0L;
                }
                if (n3 <= 0) {
                    break Label_0038;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return n3 != 0L;
        }
        return n3 != 0L;
    }
    
    static {
        b = Vulcan_a.a(-3403708132101516527L, -6917787123499583819L, MethodHandles.lookup().lookupClass()).a(168612466334736L);
        final long n = AutoClickerG.b ^ 0x585ED29D71FCL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] d2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "\u00c7\u008d\u00026\u0086\u008bI\u00f6\u00ee\u0001\u00d1*_\u0087\u00d5¥\u0010\u0001\"18:TO~¾\u0093{o\u00dbF\u00f5F").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            d2[n2++] = b(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        d = d2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
