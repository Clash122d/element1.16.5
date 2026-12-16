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
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.Vulcan_sR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'R', complexType = "Consistency", description = "Impossible consistency.")
public class AutoClickerR extends AbstractCheck
{
    private final Vulcan_sR Vulcan_z;
    private static final long b;
    private static final String[] d;
    
    public AutoClickerR(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
        this.Vulcan_z = new Vulcan_sR(30);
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
        //    36: ldc2_w          111366497619682
        //    39: lxor           
        //    40: lstore          9
        //    42: dup2           
        //    43: ldc2_w          139869895474552
        //    46: lxor           
        //    47: lstore          11
        //    49: dup2           
        //    50: ldc2_w          101805075176407
        //    53: lxor           
        //    54: lstore          13
        //    56: dup2           
        //    57: ldc2_w          127598532482992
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
        //    94: ifeq            485
        //    97: goto            104
        //   100: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: aload_0        
        //   105: iload           17
        //   107: ifeq            161
        //   110: goto            117
        //   113: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   116: athrow         
        //   117: iconst_1       
        //   118: anewarray       Lme/frep/vulcan/spigot/Vulcan_D;
        //   121: dup            
        //   122: iconst_0       
        //   123: getstatic       me/frep/vulcan/spigot/Vulcan_D.AUTOCLICKER:Lme/frep/vulcan/spigot/Vulcan_D;
        //   126: aastore        
        //   127: lload           13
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
        //   147: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_H:([Ljava/lang/Object;)Z
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: ifne            485
        //   160: aload_0        
        //   161: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_B:Lme/frep/vulcan/spigot/Vulcan_eR;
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
        //   191: ifle            256
        //   194: ifeq            254
        //   197: ifle            219
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   206: athrow         
        //   207: aload_0        
        //   208: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_z:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   211: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.clear:()V
        //   214: return         
        //   215: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   218: athrow         
        //   219: aload_0        
        //   220: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_z:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   223: lload           18
        //   225: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   228: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.add:(Ljava/lang/Object;)Z
        //   231: pop            
        //   232: aload_0        
        //   233: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_z:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   236: lload           9
        //   238: iconst_1       
        //   239: anewarray       Ljava/lang/Object;
        //   242: dup_x2         
        //   243: dup_x2         
        //   244: pop            
        //   245: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   248: iconst_0       
        //   249: swap           
        //   250: aastore        
        //   251: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.Vulcan_Z:([Ljava/lang/Object;)Z
        //   254: iload           17
        //   256: ifeq            299
        //   259: ifeq            485
        //   262: goto            269
        //   265: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   268: athrow         
        //   269: aload_0        
        //   270: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_z:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   273: invokevirtual   me/frep/vulcan/spigot/Vulcan_sR.stream:()Ljava/util/stream/Stream;
        //   276: invokedynamic   BootstrapMethod #0, test:()Ljava/util/function/Predicate;
        //   281: invokeinterface java/util/stream/Stream.filter:(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
        //   286: invokeinterface java/util/stream/Stream.count:()J
        //   291: l2i            
        //   292: goto            299
        //   295: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   298: athrow         
        //   299: istore          20
        //   301: aload_0        
        //   302: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_z:Lme/frep/vulcan/spigot/Vulcan_sR;
        //   305: lload           11
        //   307: iconst_2       
        //   308: anewarray       Ljava/lang/Object;
        //   311: dup_x2         
        //   312: dup_x2         
        //   313: pop            
        //   314: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   317: iconst_1       
        //   318: swap           
        //   319: aastore        
        //   320: dup_x1         
        //   321: swap           
        //   322: iconst_0       
        //   323: swap           
        //   324: aastore        
        //   325: invokestatic    me/frep/vulcan/spigot/Vulcan_Qs.Vulcan_A:([Ljava/lang/Object;)D
        //   328: dstore          21
        //   330: iload           20
        //   332: iload           17
        //   334: ifeq            396
        //   337: ifne            470
        //   340: goto            347
        //   343: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   346: athrow         
        //   347: aload_0        
        //   348: lload_2        
        //   349: lconst_0       
        //   350: lcmp           
        //   351: ifle            400
        //   354: iload           17
        //   356: ifeq            400
        //   359: goto            366
        //   362: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   365: athrow         
        //   366: lload           15
        //   368: iconst_1       
        //   369: anewarray       Ljava/lang/Object;
        //   372: dup_x2         
        //   373: dup_x2         
        //   374: pop            
        //   375: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   378: iconst_0       
        //   379: swap           
        //   380: aastore        
        //   381: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_p:([Ljava/lang/Object;)D
        //   384: aload_0        
        //   385: getfield        me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_A:D
        //   388: dcmpl          
        //   389: goto            396
        //   392: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   395: athrow         
        //   396: ifle            485
        //   399: aload_0        
        //   400: new             Ljava/lang/StringBuilder;
        //   403: dup            
        //   404: invokespecial   java/lang/StringBuilder.<init>:()V
        //   407: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.d:[Ljava/lang/String;
        //   410: iconst_1       
        //   411: aaload         
        //   412: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   415: iload           20
        //   417: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   420: getstatic       me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.d:[Ljava/lang/String;
        //   423: iconst_0       
        //   424: aaload         
        //   425: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   428: dload           21
        //   430: invokevirtual   java/lang/StringBuilder.append:(D)Ljava/lang/StringBuilder;
        //   433: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   436: lload           5
        //   438: iconst_2       
        //   439: anewarray       Ljava/lang/Object;
        //   442: dup_x2         
        //   443: dup_x2         
        //   444: pop            
        //   445: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   448: iconst_1       
        //   449: swap           
        //   450: aastore        
        //   451: dup_x1         
        //   452: swap           
        //   453: iconst_0       
        //   454: swap           
        //   455: aastore        
        //   456: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_s:([Ljava/lang/Object;)V
        //   459: lload_2        
        //   460: lconst_0       
        //   461: lcmp           
        //   462: ifle            478
        //   465: iload           17
        //   467: ifne            485
        //   470: aload_0        
        //   471: iconst_0       
        //   472: anewarray       Ljava/lang/Object;
        //   475: invokevirtual   me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.Vulcan_f:([Ljava/lang/Object;)V
        //   478: goto            485
        //   481: invokestatic    me/frep/vulcan/spigot/check/impl/combat/autoclicker/AutoClickerR.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   484: athrow         
        //   485: return         
        //    StackMapTable: 00 1C FF 00 64 00 0B 07 00 02 07 00 49 04 07 00 2B 04 04 04 04 04 04 01 00 01 07 00 23 03 48 07 00 23 43 07 00 02 63 07 00 23 43 01 43 07 00 02 FF 00 29 00 0C 07 00 02 07 00 49 04 07 00 2B 04 04 04 04 04 04 01 04 00 01 07 00 23 03 47 07 00 23 03 62 01 FF 00 01 00 0C 07 00 02 07 00 49 04 07 00 2B 04 04 04 04 04 04 01 04 00 02 01 01 48 07 00 23 03 59 07 00 23 43 01 FF 00 2B 00 0E 07 00 02 07 00 49 04 07 00 2B 04 04 04 04 04 04 01 04 01 03 00 01 07 00 23 03 4E 07 00 23 43 07 00 02 59 07 00 23 43 01 43 07 00 02 FB 00 45 07 42 07 00 23 F8 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  69     97     100    104    Ljava/lang/RuntimeException;
        //  94     110    113    117    Ljava/lang/RuntimeException;
        //  104    150    153    157    Ljava/lang/RuntimeException;
        //  180    200    203    207    Ljava/lang/RuntimeException;
        //  197    215    215    219    Ljava/lang/RuntimeException;
        //  254    262    265    269    Ljava/lang/RuntimeException;
        //  259    292    295    299    Ljava/lang/RuntimeException;
        //  330    340    343    347    Ljava/lang/RuntimeException;
        //  337    359    362    366    Ljava/lang/RuntimeException;
        //  347    389    392    396    Ljava/lang/RuntimeException;
        //  400    478    481    485    Ljava/lang/RuntimeException;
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
    
    private static boolean lambda$handle$0(final Long n) {
        final long n2 = AutoClickerR.b ^ 0x3DF65D243594L;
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
        b = Vulcan_a.a(-2285151901973639963L, -3450257360408016907L, MethodHandles.lookup().lookupClass()).a(123185616533551L);
        final long n = AutoClickerR.b ^ 0x5B7069E9FA4FL;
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
        final int length = (s = "\u000b,\u0014\u00e9t\u00e2\u00e5\u00e2\u0004\u00e0:N\u00f4JGº\u0010\u0000\u00e9¶\u0099\u009a\u00c7\u00d9¯\"\u00e9¿\u0019\u009a\u0090¹\b").length();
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
