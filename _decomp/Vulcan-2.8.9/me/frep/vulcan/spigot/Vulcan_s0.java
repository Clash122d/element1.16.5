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
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class Vulcan_s0 implements PluginMessageListener
{
    private static int Vulcan_q;
    private static final long a;
    private static final String[] b;
    
    public void onPluginMessageReceived(final String p0, final Player p1, final byte[] p2) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          57510767307348
        //     6: lxor           
        //     7: lstore          4
        //     9: lload           4
        //    11: dup2           
        //    12: ldc2_w          39334746250585
        //    15: lxor           
        //    16: lstore          6
        //    18: dup2           
        //    19: ldc2_w          6952277354286
        //    22: lxor           
        //    23: lstore          8
        //    25: pop2           
        //    26: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.Vulcan_T:()I
        //    29: istore          10
        //    31: aload_3        
        //    32: arraylength    
        //    33: ifne            37
        //    36: return         
        //    37: new             Ljava/lang/String;
        //    40: dup            
        //    41: aload_3        
        //    42: getstatic       me/frep/vulcan/spigot/Vulcan_s0.b:[Ljava/lang/String;
        //    45: astore          12
        //    47: aload           12
        //    49: iconst_1       
        //    50: aaload         
        //    51: invokespecial   java/lang/String.<init>:([BLjava/lang/String;)V
        //    54: iconst_1       
        //    55: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //    58: lload           6
        //    60: dup2_x1        
        //    61: pop2           
        //    62: iconst_2       
        //    63: anewarray       Ljava/lang/Object;
        //    66: dup_x1         
        //    67: swap           
        //    68: iconst_1       
        //    69: swap           
        //    70: aastore        
        //    71: dup_x2         
        //    72: dup_x2         
        //    73: pop            
        //    74: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    77: iconst_0       
        //    78: swap           
        //    79: aastore        
        //    80: invokestatic    me/frep/vulcan/spigot/Vulcan__F.Vulcan_J:([Ljava/lang/Object;)Ljava/lang/String;
        //    83: aload           12
        //    85: iconst_3       
        //    86: aaload         
        //    87: ldc             ""
        //    89: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        //    92: astore          11
        //    94: iload           10
        //    96: ifeq            207
        //    99: aload           11
        //   101: invokevirtual   java/lang/String.length:()I
        //   104: bipush          55
        //   106: if_icmpgt       145
        //   109: goto            116
        //   112: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   115: athrow         
        //   116: aload           11
        //   118: ldc             "\n"
        //   120: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   123: iload           10
        //   125: ifeq            215
        //   128: goto            135
        //   131: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   134: athrow         
        //   135: ifeq            208
        //   138: goto            145
        //   141: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: aload_2        
        //   146: lload           8
        //   148: getstatic       me/frep/vulcan/spigot/Vulcan_s0.b:[Ljava/lang/String;
        //   151: iconst_2       
        //   152: aaload         
        //   153: iconst_2       
        //   154: anewarray       Ljava/lang/Object;
        //   157: dup_x1         
        //   158: swap           
        //   159: iconst_1       
        //   160: swap           
        //   161: aastore        
        //   162: dup_x2         
        //   163: dup_x2         
        //   164: pop            
        //   165: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   168: iconst_0       
        //   169: swap           
        //   170: aastore        
        //   171: invokestatic    me/frep/vulcan/spigot/Vulcan_E.Vulcan_F:([Ljava/lang/Object;)Ljava/lang/String;
        //   174: invokeinterface org/bukkit/entity/Player.sendMessage:(Ljava/lang/String;)V
        //   179: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   182: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   185: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   188: aload_2        
        //   189: invokedynamic   BootstrapMethod #0, run:(Lorg/bukkit/entity/Player;)Ljava/lang/Runnable;
        //   194: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   199: pop            
        //   200: goto            207
        //   203: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   206: athrow         
        //   207: return         
        //   208: aload           11
        //   210: ldc             "%"
        //   212: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   215: iload           10
        //   217: ifeq            256
        //   220: ifne            259
        //   223: goto            230
        //   226: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   229: athrow         
        //   230: aload           11
        //   232: iload           10
        //   234: ifeq            300
        //   237: goto            244
        //   240: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   243: athrow         
        //   244: ldc             "$"
        //   246: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //   249: goto            256
        //   252: invokestatic    me/frep/vulcan/spigot/Vulcan_s0.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   255: athrow         
        //   256: ifeq            281
        //   259: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   262: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   265: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_p:()Lme/frep/vulcan/spigot/VulcanPlugin;
        //   268: aload_2        
        //   269: invokedynamic   BootstrapMethod #1, run:(Lorg/bukkit/entity/Player;)Ljava/lang/Runnable;
        //   274: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTask:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;)Lorg/bukkit/scheduler/BukkitTask;
        //   279: pop            
        //   280: return         
        //   281: getstatic       me/frep/vulcan/spigot/Vulcan_ez.INSTANCE:Lme/frep/vulcan/spigot/Vulcan_ez;
        //   284: invokevirtual   me/frep/vulcan/spigot/Vulcan_ez.Vulcan_V:()Ljava/util/Map;
        //   287: aload_2        
        //   288: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   293: aload           11
        //   295: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   300: pop            
        //   301: goto            311
        //   304: astore          11
        //   306: aload           11
        //   308: invokevirtual   java/lang/Exception.printStackTrace:()V
        //   311: return         
        //    StackMapTable: 00 16 FF 00 25 00 08 07 00 02 07 00 23 07 00 25 07 00 27 04 04 04 01 00 00 FF 00 4A 00 0A 07 00 02 07 00 23 07 00 25 07 00 27 04 04 04 01 07 00 23 07 00 46 00 01 07 00 15 03 4E 07 00 15 43 01 45 07 00 15 03 79 07 00 15 03 00 46 01 4A 07 00 15 03 49 07 00 15 43 07 00 23 47 07 00 15 43 01 02 15 52 07 00 04 FF 00 03 00 08 07 00 02 07 00 23 07 00 25 07 00 27 04 04 04 01 00 01 07 00 15 FC 00 06 07 00 9B
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  31     36     304    311    Ljava/lang/Exception;
        //  135    200    203    207    Ljava/lang/Exception;
        //  116    138    141    145    Ljava/lang/Exception;
        //  99     128    131    135    Ljava/lang/Exception;
        //  94     109    112    116    Ljava/lang/Exception;
        //  37     207    304    311    Ljava/lang/Exception;
        //  230    249    252    256    Ljava/lang/Exception;
        //  220    237    240    244    Ljava/lang/Exception;
        //  215    223    226    230    Ljava/lang/Exception;
        //  208    280    304    311    Ljava/lang/Exception;
        //  281    301    304    311    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0116:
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
    
    private static void lambda$onPluginMessageReceived$1(final Player player) {
        player.kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_s0.a ^ 0x168AF0EF95FBL ^ 0x249600311881L, Vulcan_s0.b[0] }));
    }
    
    private static void lambda$onPluginMessageReceived$0(final Player player) {
        player.kickPlayer(Vulcan_E.Vulcan_F(new Object[] { Vulcan_s0.a ^ 0x3F9D1599D866L ^ 0xD81E547551CL, Vulcan_s0.b[4] }));
    }
    
    public static void Vulcan_o(final int vulcan_q) {
        Vulcan_s0.Vulcan_q = vulcan_q;
    }
    
    public static int Vulcan_T() {
        return Vulcan_s0.Vulcan_q;
    }
    
    public static int Vulcan_h() {
        final int vulcan_T = Vulcan_T();
        try {
            if (vulcan_T == 0) {
                return 93;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(1442056762656485584L, -689594308827103367L, MethodHandles.lookup().lookupClass()).a(150853248005071L);
        final int n = 41;
        final long n2 = Vulcan_s0.a ^ 0x191281E20585L;
        Vulcan_o(n);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n2 >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n2 << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[5];
        int n3 = 0;
        String s;
        int n4 = (s = "\u00c2\u0015°\u00d4\u009fF,chnsW\u00e2F?R\\o¯0\u00cdlC»R\u008d\u00cfPº`v\r\bDs©}\u00e8\u0094\bn\u0018\u00c2\u0015°\u00d4\u009fF,chnsW\u00e2F?R³-\u00c8\u00efT\r\u001f\u001f").length();
        int n5 = 32;
        int n6 = -1;
    Label_0144:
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
                                continue Label_0144;
                            }
                            n4 = (s = "¯ S$#\u00ff\u0082\u0087\u00feµ8'T©\u00e5\u001b\u0018\u00c2\u0015°\u00d4\u009fF,chnsW\u00e2F?R³-\u00c8\u00efT\r\u001f\u001f").length();
                            n5 = 16;
                            n6 = -1;
                            break;
                        }
                        case 0: {
                            b2[n3++] = intern;
                            if ((n6 += n5) < n4) {
                                n5 = s.charAt(n6);
                                break;
                            }
                            break Label_0144;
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
