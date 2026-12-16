// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;

public final class Vulcan_se
{
    private Object Vulcan_U;
    private Object Vulcan_z;
    private static final long a;
    private static final String[] b;
    
    public Object Vulcan_v(final Object[] array) {
        return this.Vulcan_U;
    }
    
    public Object Vulcan_d(final Object[] array) {
        return this.Vulcan_z;
    }
    
    public void Vulcan__(final Object[] array) {
        this.Vulcan_U = array[0];
    }
    
    public void Vulcan_k(final Object[] array) {
        this.Vulcan_z = array[0];
    }
    
    @Override
    public boolean equals(final Object p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          47991606073762
        //     6: lxor           
        //     7: lstore_2       
        //     8: invokestatic    me/frep/vulcan/spigot/Vulcan_sR.Vulcan_d:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    11: astore          4
        //    13: aload_1        
        //    14: aload           4
        //    16: ifnull          37
        //    19: aload_0        
        //    20: if_acmpne       36
        //    23: goto            30
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    29: athrow         
        //    30: iconst_1       
        //    31: ireturn        
        //    32: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    35: athrow         
        //    36: aload_1        
        //    37: aload           4
        //    39: ifnull          62
        //    42: instanceof      Lme/frep/vulcan/spigot/Vulcan_se;
        //    45: ifne            61
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: iconst_0       
        //    56: ireturn        
        //    57: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: aload_1        
        //    62: checkcast       Lme/frep/vulcan/spigot/Vulcan_se;
        //    65: astore          5
        //    67: aload_0        
        //    68: iconst_0       
        //    69: anewarray       Ljava/lang/Object;
        //    72: invokevirtual   me/frep/vulcan/spigot/Vulcan_se.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/Object;
        //    75: astore          6
        //    77: aload           5
        //    79: iconst_0       
        //    80: anewarray       Ljava/lang/Object;
        //    83: invokevirtual   me/frep/vulcan/spigot/Vulcan_se.Vulcan_v:([Ljava/lang/Object;)Ljava/lang/Object;
        //    86: astore          7
        //    88: aload           6
        //    90: aload           4
        //    92: ifnull          134
        //    95: ifnonnull       132
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload           7
        //   107: aload           4
        //   109: ifnull          168
        //   112: goto            119
        //   115: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: ifnull          160
        //   122: goto            129
        //   125: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   128: athrow         
        //   129: goto            154
        //   132: aload           6
        //   134: aload           4
        //   136: ifnull          168
        //   139: aload           7
        //   141: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   144: ifne            160
        //   147: goto            154
        //   150: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   153: athrow         
        //   154: iconst_0       
        //   155: ireturn        
        //   156: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_0        
        //   161: iconst_0       
        //   162: anewarray       Ljava/lang/Object;
        //   165: invokevirtual   me/frep/vulcan/spigot/Vulcan_se.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //   168: astore          8
        //   170: aload           5
        //   172: iconst_0       
        //   173: anewarray       Ljava/lang/Object;
        //   176: invokevirtual   me/frep/vulcan/spigot/Vulcan_se.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Object;
        //   179: astore          9
        //   181: aload           8
        //   183: aload           4
        //   185: ifnull          219
        //   188: ifnonnull       217
        //   191: goto            198
        //   194: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   197: athrow         
        //   198: aload           9
        //   200: ifnull          245
        //   203: goto            210
        //   206: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   209: athrow         
        //   210: goto            239
        //   213: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload           8
        //   219: aload           9
        //   221: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   224: aload           4
        //   226: ifnull          246
        //   229: ifne            245
        //   232: goto            239
        //   235: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   238: athrow         
        //   239: iconst_0       
        //   240: ireturn        
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan_se.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   244: athrow         
        //   245: iconst_1       
        //   246: ireturn        
        //    StackMapTable: 00 23 FF 00 1A 00 04 07 00 02 07 00 04 04 07 00 25 00 01 07 00 1A 03 41 07 00 1A 03 40 07 00 04 4D 07 00 1A 03 41 07 00 1A 03 40 07 00 04 FF 00 26 00 07 07 00 02 07 00 04 04 07 00 25 07 00 02 07 00 04 07 00 04 00 01 07 00 1A 03 49 07 00 1A 43 07 00 04 45 07 00 1A 03 02 41 07 00 04 4F 07 00 1A 03 41 07 00 1A 03 47 07 00 04 FF 00 19 00 09 07 00 02 07 00 04 04 07 00 25 07 00 02 07 00 04 07 00 04 07 00 04 07 00 04 00 01 07 00 1A 03 47 07 00 1A 03 42 07 00 1A 03 41 07 00 04 4F 07 00 1A 03 41 07 00 1A 03 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  13     23     26     30     Ljava/lang/RuntimeException;
        //  19     32     32     36     Ljava/lang/RuntimeException;
        //  37     48     51     55     Ljava/lang/RuntimeException;
        //  42     57     57     61     Ljava/lang/RuntimeException;
        //  88     98     101    105    Ljava/lang/RuntimeException;
        //  95     112    115    119    Ljava/lang/RuntimeException;
        //  105    122    125    129    Ljava/lang/RuntimeException;
        //  134    147    150    154    Ljava/lang/RuntimeException;
        //  139    156    156    160    Ljava/lang/RuntimeException;
        //  181    191    194    198    Ljava/lang/RuntimeException;
        //  188    203    206    210    Ljava/lang/RuntimeException;
        //  198    213    213    217    Ljava/lang/RuntimeException;
        //  219    232    235    239    Ljava/lang/RuntimeException;
        //  229    241    241    245    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0105:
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
    
    @Override
    public int hashCode() {
        final long n = Vulcan_se.a ^ 0x5CB39CF9857CL;
        final AbstractCheck[] vulcan_d = Vulcan_sR.Vulcan_d();
        final int n2 = 1;
        final Object vulcan_v = this.Vulcan_v(new Object[0]);
        int n3 = 0;
        int hashCode = 0;
        Label_0064: {
            Object o2 = null;
            Label_0061: {
                Label_0050: {
                    Object o;
                    try {
                        n3 = n2 * 59;
                        o = (o2 = vulcan_v);
                        if (vulcan_d == null) {
                            break Label_0061;
                        }
                        if (o == null) {
                            break Label_0050;
                        }
                        break Label_0050;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (o == null) {
                            hashCode = 43;
                            break Label_0064;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                o2 = vulcan_v;
            }
            hashCode = o2.hashCode();
        }
        final int n4 = n3 + hashCode;
        final Object vulcan_d2 = this.Vulcan_d(new Object[0]);
        int n5 = 0;
        int hashCode2 = 0;
        Label_0112: {
            Object o4 = null;
            Label_0109: {
                Label_0098: {
                    Object o3;
                    try {
                        n5 = n4 * 59;
                        o3 = (o4 = vulcan_d2);
                        if (vulcan_d == null) {
                            break Label_0109;
                        }
                        if (o3 == null) {
                            break Label_0098;
                        }
                        break Label_0098;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (o3 == null) {
                            hashCode2 = 43;
                            break Label_0112;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                o4 = vulcan_d2;
            }
            hashCode2 = o4.hashCode();
        }
        final int n6 = n5 + hashCode2;
        if (vulcan_d == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return n6;
    }
    
    @Override
    public String toString() {
        final long n = Vulcan_se.a ^ 0xE8093F7DA2BL;
        Vulcan_sR.Vulcan_d();
        String string;
        try {
            string = Vulcan_se.b[1] + this.Vulcan_v(new Object[0]) + Vulcan_se.b[0] + this.Vulcan_d(new Object[0]) + ")";
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_sR.Vulcan_X(new AbstractCheck[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return string;
    }
    
    public Vulcan_se(final Object vulcan_U, final Object vulcan_z) {
        this.Vulcan_U = vulcan_U;
        this.Vulcan_z = vulcan_z;
    }
    
    static {
        a = Vulcan_a.a(2692438931165408287L, -6629652750495342924L, MethodHandles.lookup().lookupClass()).a(248952383950527L);
        final long n = Vulcan_se.a ^ 0x47D227B26194L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "($\u00f4FV\u00d2w\u0081\b\u00d5?\u00edq<\u00cb¨\u00dd").length();
        int char1 = 8;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            b2[n2++] = a(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        b = b2;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String a(final byte[] array) {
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
