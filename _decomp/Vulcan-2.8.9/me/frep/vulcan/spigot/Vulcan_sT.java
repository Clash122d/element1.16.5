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
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;

public class Vulcan_st
{
    private static int Vulcan_r;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_st() {
        try {
            this.Vulcan_N();
        }
        catch (final Exception ex) {
            Bukkit.getPluginManager().disablePlugin((Plugin)Vulcan_ez.INSTANCE.Vulcan_p());
        }
    }
    
    public void Vulcan_N() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: istore_1       
        //     4: getstatic       me/frep/vulcan/spigot/Vulcan_st.b:[Ljava/lang/String;
        //     7: astore          12
        //     9: aload           12
        //    11: iconst_3       
        //    12: aaload         
        //    13: iconst_0       
        //    14: invokestatic    java/lang/ClassLoader.getSystemClassLoader:()Ljava/lang/ClassLoader;
        //    17: invokestatic    java/lang/Class.forName:(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
        //    20: astore_2       
        //    21: goto            301
        //    24: astore_2       
        //    25: getstatic       me/frep/vulcan/spigot/Vulcan_st.b:[Ljava/lang/String;
        //    28: astore          12
        //    30: aload           12
        //    32: bipush          10
        //    34: aaload         
        //    35: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //    38: astore_3       
        //    39: aload_3        
        //    40: aload           12
        //    42: bipush          7
        //    44: aaload         
        //    45: iconst_0       
        //    46: anewarray       Ljava/lang/Class;
        //    49: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //    52: astore          4
        //    54: aload           4
        //    56: iconst_1       
        //    57: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //    60: aload           4
        //    62: aconst_null    
        //    63: iconst_0       
        //    64: anewarray       Ljava/lang/Object;
        //    67: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //    70: checkcast       Ljava/lang/String;
        //    73: astore          5
        //    75: aload_3        
        //    76: aload           12
        //    78: bipush          6
        //    80: aaload         
        //    81: iconst_0       
        //    82: anewarray       Ljava/lang/Class;
        //    85: invokevirtual   java/lang/Class.getDeclaredMethod:(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //    88: astore          6
        //    90: aload           6
        //    92: iconst_1       
        //    93: invokevirtual   java/lang/reflect/Method.setAccessible:(Z)V
        //    96: aload           6
        //    98: aconst_null    
        //    99: iconst_0       
        //   100: anewarray       Ljava/lang/Object;
        //   103: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   106: checkcast       Ljava/lang/String;
        //   109: astore          7
        //   111: aload_0        
        //   112: aload           12
        //   114: bipush          9
        //   116: aaload         
        //   117: iconst_2       
        //   118: anewarray       Ljava/lang/Object;
        //   121: dup            
        //   122: iconst_0       
        //   123: aload           5
        //   125: aastore        
        //   126: dup            
        //   127: iconst_1       
        //   128: aload           7
        //   130: aastore        
        //   131: invokestatic    java/lang/String.format:(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
        //   134: invokevirtual   me/frep/vulcan/spigot/Vulcan_st.Vulcan_t:(Ljava/lang/String;)Ljava/lang/String;
        //   137: astore          8
        //   139: aload           12
        //   141: iconst_0       
        //   142: aaload         
        //   143: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //   146: astore          9
        //   148: aload           8
        //   150: invokevirtual   java/lang/String.length:()I
        //   153: iload_1        
        //   154: ifeq            194
        //   157: iconst_2       
        //   158: if_icmple       283
        //   161: goto            168
        //   164: invokestatic    me/frep/vulcan/spigot/Vulcan_st.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   167: athrow         
        //   168: aload           8
        //   170: ldc             "\n"
        //   172: invokevirtual   java/lang/String.split:(Ljava/lang/String;)[Ljava/lang/String;
        //   175: iload_1        
        //   176: ifeq            211
        //   179: goto            186
        //   182: invokestatic    me/frep/vulcan/spigot/Vulcan_st.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   185: athrow         
        //   186: arraylength    
        //   187: goto            194
        //   190: invokestatic    me/frep/vulcan/spigot/Vulcan_st.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   193: athrow         
        //   194: ifle            283
        //   197: aload           8
        //   199: ldc             "\n"
        //   201: invokevirtual   java/lang/String.split:(Ljava/lang/String;)[Ljava/lang/String;
        //   204: goto            211
        //   207: invokestatic    me/frep/vulcan/spigot/Vulcan_st.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   210: athrow         
        //   211: astore          10
        //   213: aload           9
        //   215: new             Ljava/lang/String;
        //   218: dup            
        //   219: invokestatic    java/util/Base64.getDecoder:()Ljava/util/Base64$Decoder;
        //   222: aload           10
        //   224: iconst_0       
        //   225: aaload         
        //   226: invokevirtual   java/util/Base64$Decoder.decode:(Ljava/lang/String;)[B
        //   229: invokespecial   java/lang/String.<init>:([B)V
        //   232: dup2           
        //   233: invokestatic    me/frep/vulcan/spigot/Vulcan_u.c:(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
        //   236: swap           
        //   237: pop            
        //   238: invokevirtual   java/lang/Class.getDeclaredField:(Ljava/lang/String;)Ljava/lang/reflect/Field;
        //   241: astore          11
        //   243: aload           11
        //   245: iconst_1       
        //   246: invokevirtual   java/lang/reflect/Field.setAccessible:(Z)V
        //   249: aload           11
        //   251: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   254: new             Ljava/lang/String;
        //   257: dup            
        //   258: invokestatic    java/util/Base64.getDecoder:()Ljava/util/Base64$Decoder;
        //   261: aload           10
        //   263: iconst_1       
        //   264: aaload         
        //   265: invokevirtual   java/util/Base64$Decoder.decode:(Ljava/lang/String;)[B
        //   268: invokespecial   java/lang/String.<init>:([B)V
        //   271: invokestatic    me/frep/vulcan/spigot/Vulcan_u.a:(Ljava/lang/String;)Ljava/lang/String;
        //   274: invokestatic    java/lang/Class.forName:(Ljava/lang/String;)Ljava/lang/Class;
        //   277: invokevirtual   java/lang/Class.newInstance:()Ljava/lang/Object;
        //   280: invokevirtual   java/lang/reflect/Field.set:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   283: goto            301
        //   286: astore_3       
        //   287: invokestatic    org/bukkit/Bukkit.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   290: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   296: invokeinterface org/bukkit/plugin/PluginManager.disablePlugin:(Lorg/bukkit/plugin/Plugin;)V
        //   301: return         
        //    StackMapTable: 00 0C FF 00 18 00 02 07 00 02 01 00 01 07 00 0F FF 00 8B 00 0D 07 00 02 01 07 00 0F 07 00 44 07 00 51 07 00 5B 07 00 51 07 00 5B 07 00 5B 07 00 44 00 00 07 00 67 00 01 07 00 0F 03 4D 07 00 0F 43 07 00 67 43 07 00 0F 43 01 4C 07 00 0F 43 07 00 67 FB 00 47 FF 00 02 00 03 07 00 02 01 07 00 0F 00 01 07 00 98 F9 00 0E
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  4      21     24     301    Ljava/lang/Exception;
        //  194    204    207    211    Ljava/lang/Exception;
        //  168    187    190    194    Ljava/lang/Exception;
        //  157    179    182    186    Ljava/lang/Exception;
        //  148    161    164    168    Ljava/lang/Exception;
        //  25     283    286    301    Ljava/lang/ClassNotFoundException;
        //  25     283    286    301    Ljava/lang/NoSuchFieldException;
        //  25     283    286    301    Ljava/lang/IllegalAccessException;
        //  25     283    286    301    Ljava/lang/NoSuchMethodException;
        //  25     283    286    301    Ljava/lang/reflect/InvocationTargetException;
        //  25     283    286    301    Ljava/lang/InstantiationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0168:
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
    
    public String Vulcan_t(final String spec) {
        final long n = Vulcan_st.a ^ 0x3BC379E37928L;
        final int vulcan_O = Vulcan_O();
        try {
            final HttpURLConnection httpURLConnection2;
            final HttpURLConnection httpURLConnection = httpURLConnection2 = (HttpURLConnection)new URL(spec).openConnection();
            final String[] b = Vulcan_st.b;
            httpURLConnection2.setRequestMethod(b[2]);
            httpURLConnection.setRequestProperty(b[4], b[8]);
            httpURLConnection.setRequestProperty(b[1], b[5]);
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            final StringBuilder sb = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                try {
                    final StringBuilder append = sb.append(line).append("\n");
                    if (vulcan_O == 0) {
                        return append.toString();
                    }
                    if (vulcan_O != 0) {
                        continue;
                    }
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                break;
            }
            final StringBuilder append = sb;
            return append.toString();
        }
        catch (final Exception ex2) {
            return "";
        }
    }
    
    public static void Vulcan_e(final int vulcan_r) {
        Vulcan_st.Vulcan_r = vulcan_r;
    }
    
    public static int Vulcan_R() {
        return Vulcan_st.Vulcan_r;
    }
    
    public static int Vulcan_O() {
        final int vulcan_R = Vulcan_R();
        try {
            if (vulcan_R == 0) {
                return 92;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-1817617390616566301L, 4350880808934383333L, MethodHandles.lookup().lookupClass()).a(44758815070447L);
        final int n = 0;
        final long n2 = Vulcan_st.a ^ 0xE192A716D86L;
        Vulcan_e(n);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n2 >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n2 << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[11];
        int n3 = 0;
        String s;
        int n4 = (s = "\u0001P\u00efµ\u00f8L`+\u00e3²`5\u009a\u00cb¤\u0097Q\u00ad\u0016\u0012\u00d6J/f\u00dd\u00c9D\u0084\u00d4\u00d4\f\u0099\b\u00f1\u00132\u0012¬»\u0000p\b½\u00fb\u000fC¤\u00e4\u0086\u0098\u0018\u00d3\u00c7\u00ff\u009f@\u0006`®«\u00ca\u0098b\u00dc\u00de\u0090O¾©)K¡\u00eaA\u00ed\u0010ig\u0007j¾+P\u00df¶\u0092\u00f1\u009dS\u0017[!\b¨q>\u00f3pb,¨\bT/fh\u00fbt¼4\b².Wh:5¡\u0002 )\u0001k¨\u008e-\u00d8hg\u00ebV5\u00e8ªS\u00d7O\u0017v\u00c6\u0093Pp$¸¦\u0088C\u000f£~\u0001").length();
        int n5 = 32;
        int n6 = -1;
    Label_0146:
        while (true) {
            while (true) {
                ++n6;
                final String s2 = s;
                final int beginIndex = n6;
                String s3 = s2.substring(beginIndex, beginIndex + n5);
                int n7 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n7) {
                        default: {
                            b2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                continue Label_0146;
                            }
                            n4 = (s = "\u008ar\u00ddsl.\u0015\u00e4Y!&\u00f4\u00fe\u00ece^-n4\n\u00f8\u00ec \u00c6HiD\u00e9,&\u00f1\u00c77/1\u0092y\u00f3\u008b \u00c1\u00de\b³\u00e5\u00c2c\u0084r\u0013¢OX\u00c7¿\u00fd\f\u00c5w\u0086L\u009eA S\u00fc.o\u00046\u00967 \u0001P\u00efµ\u00f8L`+\u00e3²`5\u009a\u00cb¤\u0097Q\u00ad\u0016\u0012\u00d6J/f«@\bg\u009cµ\u000f;").length();
                            n5 = 72;
                            n6 = -1;
                            break;
                        }
                        case 0: {
                            b2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                break;
                            }
                            break Label_0146;
                        }
                    }
                    ++n6;
                    final String s4 = s;
                    final int beginIndex2 = n6;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n5);
                    n7 = 0;
                }
            }
            break;
        }
        b = b2;
    }
    
    private static Exception a(final Exception ex) {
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
