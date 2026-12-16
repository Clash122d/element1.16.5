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
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.BufferedReader;
import java.io.Reader;
import java.util.logging.Logger;
import java.io.FileNotFoundException;
import org.bukkit.Bukkit;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.Iterator;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.configuration.file.YamlConfiguration;

public final class Vulcan__6 extends YamlConfiguration
{
    private final Map Vulcan_V;
    private boolean Vulcan_d;
    private static boolean Vulcan_e;
    private static final long a;
    private static final String[] b;
    
    public Vulcan__6() {
        this.Vulcan_V = new HashMap();
        this.Vulcan_d = false;
    }
    
    public void Vulcan_N(final Object[] array) {
        final File file = (File)array[0];
        final InputStream inputStream = (InputStream)array[1];
        final String[] a = (String[])array[2];
        final long n = Vulcan__6.a ^ (long)array[3];
        final long l = n ^ 0x51979150D5E3L;
        final long i = n ^ 0x30334522AFABL;
        final boolean vulcan_P = Vulcan_P();
        Vulcan__6 vulcan_c = null;
        Label_0112: {
            Label_0087: {
                try {
                    vulcan_c = this;
                    if (!vulcan_P) {
                        break Label_0112;
                    }
                    final boolean b = this.Vulcan_d;
                    if (b) {
                        return;
                    }
                    break Label_0087;
                }
                catch (final IOException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = this.Vulcan_d;
                    if (b) {
                        return;
                    }
                }
                catch (final IOException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_c = Vulcan_c(new Object[] { inputStream, l });
        }
        final Vulcan__6 vulcan__6 = vulcan_c;
        Label_0177: {
            try {
                if (!this.Vulcan_b(new Object[] { vulcan__6, vulcan__6.getConfigurationSection(""), Arrays.asList(a), i })) {
                    return;
                }
                final File file2 = file;
                if (file2 != null) {
                    break Label_0177;
                }
                return;
            }
            catch (final IOException ex3) {
                throw a(ex3);
            }
            try {
                final File file2 = file;
                if (file2 != null) {
                    this.save(file);
                }
            }
            catch (final IOException ex4) {
                throw a(ex4);
            }
        }
    }
    
    public void Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/String;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: getstatic       me/frep/vulcan/spigot/Vulcan__6.a:J
        //    30: lload_3        
        //    31: lxor           
        //    32: lstore_3       
        //    33: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_T:()Z
        //    36: istore          6
        //    38: aload           5
        //    40: iload           6
        //    42: ifne            97
        //    45: ifnonnull       78
        //    48: goto            55
        //    51: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    54: athrow         
        //    55: aload_0        
        //    56: getfield        me/frep/vulcan/spigot/Vulcan__6.Vulcan_V:Ljava/util/Map;
        //    59: aload_2        
        //    60: invokeinterface java/util/Map.remove:(Ljava/lang/Object;)Ljava/lang/Object;
        //    65: pop            
        //    66: iload           6
        //    68: ifeq            98
        //    71: goto            78
        //    74: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    77: athrow         
        //    78: aload_0        
        //    79: getfield        me/frep/vulcan/spigot/Vulcan__6.Vulcan_V:Ljava/util/Map;
        //    82: aload_2        
        //    83: aload           5
        //    85: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    90: goto            97
        //    93: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    96: athrow         
        //    97: pop            
        //    98: return         
        //    StackMapTable: 00 07 FF 00 33 00 06 07 00 02 07 00 34 07 00 5A 04 07 00 5A 01 00 01 07 00 58 03 52 07 00 58 03 4E 07 00 58 43 07 00 39 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  38     48     51     55     Ljava/lang/RuntimeException;
        //  45     71     74     78     Ljava/lang/RuntimeException;
        //  55     90     93     97     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0055:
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
    
    public String Vulcan_G(final Object[] array) {
        return this.Vulcan_c(new Object[] { array[0], null });
    }
    
    public String Vulcan_c(final Object[] array) {
        return this.Vulcan_V.getOrDefault(array[0], array[1]);
    }
    
    public boolean Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan__6.a ^ longValue;
        try {
            if (this.Vulcan_G(new Object[] { s }) != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public boolean Vulcan_v(final Object[] array) {
        return this.Vulcan_d;
    }
    
    public void loadFromString(final String p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          73224480081747
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          33329322314652
        //    13: lxor           
        //    14: lstore          4
        //    16: dup2           
        //    17: ldc2_w          13099209573898
        //    20: lxor           
        //    21: lstore          6
        //    23: dup2           
        //    24: ldc2_w          44340213948382
        //    27: lxor           
        //    28: lstore          8
        //    30: pop2           
        //    31: aload_0        
        //    32: aload_1        
        //    33: invokespecial   org/bukkit/configuration/file/YamlConfiguration.loadFromString:(Ljava/lang/String;)V
        //    36: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_P:()Z
        //    39: aload_1        
        //    40: ldc             "\n"
        //    42: invokevirtual   java/lang/String.split:(Ljava/lang/String;)[Ljava/lang/String;
        //    45: astore          11
        //    47: iconst_0       
        //    48: istore          12
        //    50: new             Ljava/lang/StringBuilder;
        //    53: dup            
        //    54: invokespecial   java/lang/StringBuilder.<init>:()V
        //    57: astore          13
        //    59: ldc             ""
        //    61: astore          14
        //    63: istore          10
        //    65: iload           12
        //    67: aload           11
        //    69: arraylength    
        //    70: if_icmpge       320
        //    73: aload           11
        //    75: iload           12
        //    77: aaload         
        //    78: iconst_1       
        //    79: anewarray       Ljava/lang/Object;
        //    82: dup_x1         
        //    83: swap           
        //    84: iconst_0       
        //    85: swap           
        //    86: aastore        
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_N:([Ljava/lang/Object;)Z
        //    90: iload           10
        //    92: ifeq            170
        //    95: ifeq            133
        //    98: goto            105
        //   101: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   104: athrow         
        //   105: aload           13
        //   107: aload           11
        //   109: iload           12
        //   111: aaload         
        //   112: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   115: ldc             "\n"
        //   117: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   120: pop            
        //   121: iload           10
        //   123: ifne            312
        //   126: goto            133
        //   129: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   132: athrow         
        //   133: aload           11
        //   135: iload           12
        //   137: aaload         
        //   138: lload           4
        //   140: dup2_x1        
        //   141: pop2           
        //   142: iconst_2       
        //   143: anewarray       Ljava/lang/Object;
        //   146: dup_x1         
        //   147: swap           
        //   148: iconst_1       
        //   149: swap           
        //   150: aastore        
        //   151: dup_x2         
        //   152: dup_x2         
        //   153: pop            
        //   154: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   157: iconst_0       
        //   158: swap           
        //   159: aastore        
        //   160: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_u:([Ljava/lang/Object;)Z
        //   163: goto            170
        //   166: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   169: athrow         
        //   170: iload           10
        //   172: ifeq            245
        //   175: ifeq            312
        //   178: goto            185
        //   181: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   184: athrow         
        //   185: aload_0        
        //   186: aload           11
        //   188: iload           12
        //   190: aaload         
        //   191: lload           8
        //   193: aload           14
        //   195: iconst_4       
        //   196: anewarray       Ljava/lang/Object;
        //   199: dup_x1         
        //   200: swap           
        //   201: iconst_3       
        //   202: swap           
        //   203: aastore        
        //   204: dup_x2         
        //   205: dup_x2         
        //   206: pop            
        //   207: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   210: iconst_2       
        //   211: swap           
        //   212: aastore        
        //   213: dup_x1         
        //   214: swap           
        //   215: iconst_1       
        //   216: swap           
        //   217: aastore        
        //   218: dup_x1         
        //   219: swap           
        //   220: iconst_0       
        //   221: swap           
        //   222: aastore        
        //   223: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_X:([Ljava/lang/Object;)Ljava/lang/String;
        //   226: astore          14
        //   228: aload           13
        //   230: iload           10
        //   232: ifeq            310
        //   235: invokevirtual   java/lang/StringBuilder.length:()I
        //   238: goto            245
        //   241: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   244: athrow         
        //   245: iconst_1       
        //   246: if_icmple       303
        //   249: aload_0        
        //   250: aload           14
        //   252: aload           13
        //   254: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   257: iconst_0       
        //   258: aload           13
        //   260: invokevirtual   java/lang/StringBuilder.length:()I
        //   263: iconst_1       
        //   264: isub           
        //   265: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   268: lload           6
        //   270: iconst_3       
        //   271: anewarray       Ljava/lang/Object;
        //   274: dup_x2         
        //   275: dup_x2         
        //   276: pop            
        //   277: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   280: iconst_2       
        //   281: swap           
        //   282: aastore        
        //   283: dup_x1         
        //   284: swap           
        //   285: iconst_1       
        //   286: swap           
        //   287: aastore        
        //   288: dup_x1         
        //   289: swap           
        //   290: iconst_0       
        //   291: swap           
        //   292: aastore        
        //   293: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.Vulcan_E:([Ljava/lang/Object;)V
        //   296: goto            303
        //   299: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   302: athrow         
        //   303: new             Ljava/lang/StringBuilder;
        //   306: dup            
        //   307: invokespecial   java/lang/StringBuilder.<init>:()V
        //   310: astore          13
        //   312: iinc            12, 1
        //   315: iload           10
        //   317: ifne            65
        //   320: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   323: ifeq            350
        //   326: iload           10
        //   328: ifeq            346
        //   331: goto            338
        //   334: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   337: athrow         
        //   338: iconst_0       
        //   339: goto            347
        //   342: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   345: athrow         
        //   346: iconst_1       
        //   347: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_p:(Z)V
        //   350: return         
        //    StackMapTable: 00 16 FF 00 41 00 0B 07 00 02 07 00 5A 04 04 04 04 01 07 00 22 01 07 00 88 07 00 5A 00 00 63 07 00 76 03 57 07 00 76 03 60 07 00 76 43 01 4A 07 00 76 03 77 07 00 76 43 01 75 07 00 76 03 46 07 00 88 01 07 4D 07 00 76 03 43 07 00 76 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                    
        //  -----  -----  -----  -----  --------------------------------------------------------
        //  73     98     101    105    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  95     126    129    133    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  105    163    166    170    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  170    178    181    185    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  228    238    241    245    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  245    296    299    303    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  320    331    334    338    Lorg/bukkit/configuration/InvalidConfigurationException;
        //  326    342    342    346    Lorg/bukkit/configuration/InvalidConfigurationException;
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
    
    public String saveToString() {
        final long n = Vulcan__6.a ^ 0x4E047795948AL;
        final long l = n ^ 0x12CC86E09845L;
        final long n2 = n ^ 0x61C7C800FCFBL;
        final long i = n ^ 0x24CF5239CC07L;
        this.options().header((String)null);
        final ArrayList list = new ArrayList((Collection<? extends E>)Arrays.asList(super.saveToString().split("\n")));
        final boolean vulcan_T = Vulcan_T();
        int j = 0;
        String vulcan_X = "";
        final boolean b = vulcan_T;
        while (j < list.size()) {
            final String s = (String)list.get(j);
            Label_0255: {
                Label_0252: {
                    try {
                        if (b) {
                            break Label_0255;
                        }
                        if (!Vulcan_u(new Object[] { l, s })) {
                            break Label_0252;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    vulcan_X = Vulcan_X(new Object[] { this, s, i, vulcan_X });
                    Label_0218: {
                        try {
                            if (b) {
                                break Label_0255;
                            }
                            final Vulcan__6 vulcan__6 = this;
                            final long n3 = n2;
                            final String s2 = vulcan_X;
                            final int n4 = 2;
                            final Object[] array = new Object[n4];
                            final int n5 = 1;
                            array[n5] = s2;
                            final Long n6 = n3;
                            final int n7 = 0;
                            array[n7] = n6;
                            final boolean b2 = vulcan__6.Vulcan_p(array);
                            if (b2) {
                                break Label_0218;
                            }
                            break Label_0252;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                        try {
                            final Vulcan__6 vulcan__6 = this;
                            final long n3 = n2;
                            final String s2 = vulcan_X;
                            final int n4 = 2;
                            final Object[] array = new Object[n4];
                            final int n5 = 1;
                            array[n5] = s2;
                            final Long n6 = n3;
                            final int n7 = 0;
                            array[n7] = n6;
                            final boolean b2 = vulcan__6.Vulcan_p(array);
                            if (b2) {
                                list.add(j, this.Vulcan_G(new Object[] { vulcan_X }));
                                ++j;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                }
                ++j;
            }
            if (b) {
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
                break;
            }
        }
        final StringBuilder sb = new StringBuilder();
    Label_0372:
        while (true) {
            for (final String str : list) {
                try {
                    sb.append("\n").append(str);
                    if (b) {
                        break Label_0372;
                    }
                    if (!b) {
                        continue;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
                break;
                final StringBuilder sb2 = sb;
                return sb2.substring();
            }
            Label_0363: {
                StringBuilder sb3;
                try {
                    final StringBuilder sb2;
                    sb3 = (sb2 = sb);
                    if (b) {
                        return sb2.substring();
                    }
                    final int n8 = sb3.length();
                    if (n8 == 0) {
                        break Label_0363;
                    }
                    continue Label_0372;
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
                try {
                    final int n8 = sb3.length();
                    if (n8 == 0) {
                        return "";
                    }
                }
                catch (final RuntimeException ex6) {
                    throw a(ex6);
                }
            }
            continue Label_0372;
        }
    }
    
    private boolean Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan__6;
        //     7: astore          6
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Lorg/bukkit/configuration/ConfigurationSection;
        //    15: astore_2       
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/util/List;
        //    22: astore          5
        //    24: dup            
        //    25: iconst_3       
        //    26: aaload         
        //    27: checkcast       Ljava/lang/Long;
        //    30: invokevirtual   java/lang/Long.longValue:()J
        //    33: lstore_3       
        //    34: pop            
        //    35: getstatic       me/frep/vulcan/spigot/Vulcan__6.a:J
        //    38: lload_3        
        //    39: lxor           
        //    40: lstore_3       
        //    41: lload_3        
        //    42: dup2           
        //    43: ldc2_w          54726165449995
        //    46: lxor           
        //    47: lstore          7
        //    49: dup2           
        //    50: ldc2_w          123541108238518
        //    53: lxor           
        //    54: lstore          9
        //    56: dup2           
        //    57: ldc2_w          61647281222512
        //    60: lxor           
        //    61: lstore          11
        //    63: dup2           
        //    64: ldc2_w          25214057333150
        //    67: lxor           
        //    68: lstore          13
        //    70: pop2           
        //    71: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_T:()Z
        //    74: iconst_0       
        //    75: istore          16
        //    77: istore          15
        //    79: aload_2        
        //    80: iconst_0       
        //    81: invokeinterface org/bukkit/configuration/ConfigurationSection.getKeys:(Z)Ljava/util/Set;
        //    86: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    91: astore          17
        //    93: aload           17
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            637
        //   103: aload           17
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: checkcast       Ljava/lang/String;
        //   113: astore          18
        //   115: aload_2        
        //   116: invokeinterface org/bukkit/configuration/ConfigurationSection.getCurrentPath:()Ljava/lang/String;
        //   121: iload           15
        //   123: ifne            159
        //   126: invokevirtual   java/lang/String.isEmpty:()Z
        //   129: iload           15
        //   131: lload_3        
        //   132: lconst_0       
        //   133: lcmp           
        //   134: ifle            647
        //   137: ifne            645
        //   140: goto            147
        //   143: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   146: athrow         
        //   147: ifeq            162
        //   150: goto            157
        //   153: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   156: athrow         
        //   157: aload           18
        //   159: goto            192
        //   162: new             Ljava/lang/StringBuilder;
        //   165: dup            
        //   166: invokespecial   java/lang/StringBuilder.<init>:()V
        //   169: aload_2        
        //   170: invokeinterface org/bukkit/configuration/ConfigurationSection.getCurrentPath:()Ljava/lang/String;
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: ldc_w           "."
        //   181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   184: aload           18
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   192: astore          19
        //   194: aload_2        
        //   195: aload           18
        //   197: invokeinterface org/bukkit/configuration/ConfigurationSection.isConfigurationSection:(Ljava/lang/String;)Z
        //   202: iload           15
        //   204: lload_3        
        //   205: lconst_0       
        //   206: lcmp           
        //   207: ifle            435
        //   210: ifne            433
        //   213: ifeq            420
        //   216: goto            223
        //   219: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   222: athrow         
        //   223: aload           5
        //   225: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //   230: aload           19
        //   232: dup            
        //   233: invokestatic    java/util/Objects.requireNonNull:(Ljava/lang/Object;)Ljava/lang/Object;
        //   236: pop            
        //   237: invokedynamic   BootstrapMethod #0, test:(Ljava/lang/String;)Ljava/util/function/Predicate;
        //   242: invokeinterface java/util/stream/Stream.anyMatch:(Ljava/util/function/Predicate;)Z
        //   247: istore          20
        //   249: aload_0        
        //   250: aload           19
        //   252: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.contains:(Ljava/lang/String;)Z
        //   255: istore          21
        //   257: iload           21
        //   259: iload           15
        //   261: ifne            363
        //   264: ifeq            310
        //   267: goto            274
        //   270: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   273: athrow         
        //   274: iload           20
        //   276: iload           15
        //   278: lload_3        
        //   279: lconst_0       
        //   280: lcmp           
        //   281: iflt            365
        //   284: ifne            363
        //   287: goto            294
        //   290: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   293: athrow         
        //   294: lload_3        
        //   295: lconst_0       
        //   296: lcmp           
        //   297: ifle            411
        //   300: ifne            409
        //   303: goto            310
        //   306: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   309: athrow         
        //   310: aload_0        
        //   311: aload           6
        //   313: aload_2        
        //   314: aload           18
        //   316: invokeinterface org/bukkit/configuration/ConfigurationSection.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //   321: aload           5
        //   323: lload           7
        //   325: iconst_4       
        //   326: anewarray       Ljava/lang/Object;
        //   329: dup_x2         
        //   330: dup_x2         
        //   331: pop            
        //   332: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   335: iconst_3       
        //   336: swap           
        //   337: aastore        
        //   338: dup_x1         
        //   339: swap           
        //   340: iconst_2       
        //   341: swap           
        //   342: aastore        
        //   343: dup_x1         
        //   344: swap           
        //   345: iconst_1       
        //   346: swap           
        //   347: aastore        
        //   348: dup_x1         
        //   349: swap           
        //   350: iconst_0       
        //   351: swap           
        //   352: aastore        
        //   353: invokespecial   me/frep/vulcan/spigot/Vulcan__6.Vulcan_b:([Ljava/lang/Object;)Z
        //   356: goto            363
        //   359: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   362: athrow         
        //   363: iload           15
        //   365: ifne            403
        //   368: ifne            402
        //   371: goto            378
        //   374: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   377: athrow         
        //   378: iload           16
        //   380: iload           15
        //   382: ifne            403
        //   385: goto            392
        //   388: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   391: athrow         
        //   392: ifeq            406
        //   395: goto            402
        //   398: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   401: athrow         
        //   402: iconst_1       
        //   403: goto            407
        //   406: iconst_0       
        //   407: istore          16
        //   409: iload           15
        //   411: lload_3        
        //   412: lconst_0       
        //   413: lcmp           
        //   414: iflt            426
        //   417: ifeq            471
        //   420: aload_0        
        //   421: aload           19
        //   423: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.contains:(Ljava/lang/String;)Z
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   432: athrow         
        //   433: iload           15
        //   435: lload_3        
        //   436: lconst_0       
        //   437: lcmp           
        //   438: ifle            500
        //   441: ifne            498
        //   444: ifne            471
        //   447: goto            454
        //   450: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   453: athrow         
        //   454: aload_0        
        //   455: aload           19
        //   457: aload_2        
        //   458: aload           18
        //   460: invokeinterface org/bukkit/configuration/ConfigurationSection.get:(Ljava/lang/String;)Ljava/lang/Object;
        //   465: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.set:(Ljava/lang/String;Ljava/lang/Object;)V
        //   468: iconst_1       
        //   469: istore          16
        //   471: aload           6
        //   473: lload           13
        //   475: aload           19
        //   477: iconst_2       
        //   478: anewarray       Ljava/lang/Object;
        //   481: dup_x1         
        //   482: swap           
        //   483: iconst_1       
        //   484: swap           
        //   485: aastore        
        //   486: dup_x2         
        //   487: dup_x2         
        //   488: pop            
        //   489: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   492: iconst_0       
        //   493: swap           
        //   494: aastore        
        //   495: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.Vulcan_p:([Ljava/lang/Object;)Z
        //   498: iload           15
        //   500: lload_3        
        //   501: lconst_0       
        //   502: lcmp           
        //   503: iflt            562
        //   506: ifne            560
        //   509: ifeq            632
        //   512: goto            519
        //   515: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   518: athrow         
        //   519: aload           6
        //   521: aload           19
        //   523: iconst_1       
        //   524: anewarray       Ljava/lang/Object;
        //   527: dup_x1         
        //   528: swap           
        //   529: iconst_0       
        //   530: swap           
        //   531: aastore        
        //   532: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/String;
        //   535: aload_0        
        //   536: aload           19
        //   538: iconst_1       
        //   539: anewarray       Ljava/lang/Object;
        //   542: dup_x1         
        //   543: swap           
        //   544: iconst_0       
        //   545: swap           
        //   546: aastore        
        //   547: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/String;
        //   550: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   553: goto            560
        //   556: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   559: athrow         
        //   560: iload           15
        //   562: ifne            630
        //   565: ifne            632
        //   568: goto            575
        //   571: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   574: athrow         
        //   575: aload_0        
        //   576: aload           19
        //   578: aload           6
        //   580: aload           19
        //   582: iconst_1       
        //   583: anewarray       Ljava/lang/Object;
        //   586: dup_x1         
        //   587: swap           
        //   588: iconst_0       
        //   589: swap           
        //   590: aastore        
        //   591: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.Vulcan_G:([Ljava/lang/Object;)Ljava/lang/String;
        //   594: lload           9
        //   596: iconst_3       
        //   597: anewarray       Ljava/lang/Object;
        //   600: dup_x2         
        //   601: dup_x2         
        //   602: pop            
        //   603: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   606: iconst_2       
        //   607: swap           
        //   608: aastore        
        //   609: dup_x1         
        //   610: swap           
        //   611: iconst_1       
        //   612: swap           
        //   613: aastore        
        //   614: dup_x1         
        //   615: swap           
        //   616: iconst_0       
        //   617: swap           
        //   618: aastore        
        //   619: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.Vulcan_E:([Ljava/lang/Object;)V
        //   622: iconst_1       
        //   623: goto            630
        //   626: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   629: athrow         
        //   630: istore          16
        //   632: iload           15
        //   634: ifeq            93
        //   637: lload_3        
        //   638: lconst_0       
        //   639: lcmp           
        //   640: ifle            706
        //   643: iload           16
        //   645: iload           15
        //   647: ifne            708
        //   650: ifeq            706
        //   653: goto            660
        //   656: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   659: athrow         
        //   660: lload           11
        //   662: aload_2        
        //   663: aload_0        
        //   664: aload_2        
        //   665: invokeinterface org/bukkit/configuration/ConfigurationSection.getCurrentPath:()Ljava/lang/String;
        //   670: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.getConfigurationSection:(Ljava/lang/String;)Lorg/bukkit/configuration/ConfigurationSection;
        //   673: iconst_3       
        //   674: anewarray       Ljava/lang/Object;
        //   677: dup_x1         
        //   678: swap           
        //   679: iconst_2       
        //   680: swap           
        //   681: aastore        
        //   682: dup_x1         
        //   683: swap           
        //   684: iconst_1       
        //   685: swap           
        //   686: aastore        
        //   687: dup_x2         
        //   688: dup_x2         
        //   689: pop            
        //   690: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   693: iconst_0       
        //   694: swap           
        //   695: aastore        
        //   696: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_J:([Ljava/lang/Object;)V
        //   699: goto            706
        //   702: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   705: athrow         
        //   706: iload           16
        //   708: ireturn        
        //    StackMapTable: 00 3A FF 00 5D 00 0D 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 00 00 FF 00 31 00 0E 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 00 01 07 00 58 43 01 45 07 00 58 03 41 07 00 5A 02 5D 07 00 5A FF 00 1A 00 0F 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 07 00 5A 00 01 07 00 58 03 FF 00 2E 00 11 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 07 00 5A 01 01 00 01 07 00 58 03 4F 07 00 58 43 01 4B 07 00 58 03 70 07 00 58 43 01 FF 00 01 00 11 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 07 00 5A 01 01 00 02 01 01 48 07 00 58 03 49 07 00 58 43 01 45 07 00 58 03 40 01 02 40 01 01 41 01 F9 00 08 45 01 42 07 00 58 43 01 FF 00 01 00 0F 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 07 00 5A 00 02 01 01 4E 07 00 58 03 10 5A 01 FF 00 01 00 0F 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 07 00 5A 00 02 01 01 4E 07 00 58 03 64 07 00 58 43 01 FF 00 01 00 0F 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 07 00 5A 07 00 5A 00 02 01 01 48 07 00 58 03 72 07 00 58 43 01 01 F9 00 04 47 01 FF 00 01 00 0D 07 00 02 07 00 34 07 00 ED 04 07 00 C7 07 00 02 04 04 04 04 01 01 07 00 E1 00 02 01 01 48 07 00 58 03 69 07 00 58 03 41 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  115    140    143    147    Ljava/lang/RuntimeException;
        //  126    150    153    157    Ljava/lang/RuntimeException;
        //  194    216    219    223    Ljava/lang/RuntimeException;
        //  257    267    270    274    Ljava/lang/RuntimeException;
        //  264    287    290    294    Ljava/lang/RuntimeException;
        //  274    303    306    310    Ljava/lang/RuntimeException;
        //  294    356    359    363    Ljava/lang/RuntimeException;
        //  363    371    374    378    Ljava/lang/RuntimeException;
        //  368    385    388    392    Ljava/lang/RuntimeException;
        //  378    395    398    402    Ljava/lang/RuntimeException;
        //  409    426    429    433    Ljava/lang/RuntimeException;
        //  433    447    450    454    Ljava/lang/RuntimeException;
        //  498    512    515    519    Ljava/lang/RuntimeException;
        //  509    553    556    560    Ljava/lang/RuntimeException;
        //  560    568    571    575    Ljava/lang/RuntimeException;
        //  565    623    626    630    Ljava/lang/RuntimeException;
        //  645    653    656    660    Ljava/lang/RuntimeException;
        //  650    699    702    706    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0274:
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
    
    private Vulcan__6 Vulcan_O(final Object[] array) {
        this.Vulcan_d = true;
        return this;
    }
    
    public static Vulcan__6 Vulcan_u(final Object[] array) {
        final long longValue = (long)array[0];
        final File file = (File)array[1];
        final long l = Vulcan__6.a ^ longValue ^ 0x2B5261F2C12DL;
        try {
            return Vulcan_j(new Object[] { new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8), l });
        }
        catch (final FileNotFoundException ex) {
            final Logger logger = Bukkit.getLogger();
            final StringBuilder sb = new StringBuilder();
            final String[] b = Vulcan__6.b;
            logger.warning(sb.append(b[2]).append(file.getName()).append(b[4]).toString());
            return new Vulcan__6().Vulcan_O(new Object[0]);
        }
    }
    
    public static Vulcan__6 Vulcan_c(final Object[] array) {
        return Vulcan_j(new Object[] { new InputStreamReader((InputStream)array[0], StandardCharsets.UTF_8), Vulcan__6.a ^ (long)array[1] ^ 0x4B9E4F9D3F61L });
    }
    
    public static Vulcan__6 Vulcan_j(final Object[] array) {
        final Reader in = (Reader)array[0];
        final long n = Vulcan__6.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        final Vulcan__6 vulcan__6 = new Vulcan__6();
        final boolean b = vulcan_P;
        try {
            BufferedReader bufferedReader2 = null;
            Label_0080: {
                Label_0072: {
                    Reader reader = null;
                    Label_0058: {
                        BufferedReader bufferedReader;
                        try {
                            bufferedReader = (BufferedReader)(reader = in);
                            if (!b) {
                                break Label_0058;
                            }
                            final boolean b2 = bufferedReader instanceof BufferedReader;
                            if (b2) {
                                break Label_0058;
                            }
                            break Label_0072;
                        }
                        catch (final Throwable t) {
                            throw a(t);
                        }
                        try {
                            final boolean b2 = bufferedReader instanceof BufferedReader;
                            if (!b2) {
                                break Label_0072;
                            }
                            reader = in;
                        }
                        catch (final Throwable t2) {
                            throw a(t2);
                        }
                    }
                    bufferedReader2 = (BufferedReader)reader;
                    break Label_0080;
                }
                bufferedReader2 = new BufferedReader(in);
            }
            final BufferedReader bufferedReader3 = bufferedReader2;
            try {
                final StringBuilder sb = new StringBuilder();
            Label_0091:
                while (true) {
                    String line;
                    while ((line = bufferedReader3.readLine()) != null) {
                        BufferedReader bufferedReader4 = null;
                        Label_0154: {
                            try {
                                sb.append(line).append('\n');
                                Block_20: {
                                    while (n >= 0L && b) {
                                        if (b) {
                                            continue Label_0091;
                                        }
                                        if (n > 0L) {
                                            break Block_20;
                                        }
                                    }
                                    break Label_0154;
                                }
                            }
                            catch (final Throwable t3) {
                                throw a(t3);
                            }
                            break;
                            try {
                                if (n < 0L) {
                                    return vulcan__6;
                                }
                                bufferedReader4 = bufferedReader3;
                                if (!b) {
                                    break Label_0154;
                                }
                                if (bufferedReader4 == null) {
                                    return vulcan__6;
                                }
                            }
                            catch (final Throwable t4) {
                                throw a(t4);
                            }
                        }
                        bufferedReader4.close();
                        return vulcan__6;
                    }
                    vulcan__6.loadFromString(sb.toString());
                    continue;
                }
            }
            catch (final Throwable t5) {
                Label_0215: {
                    BufferedReader bufferedReader5;
                    try {
                        if (n < 0L) {
                            break Label_0215;
                        }
                        bufferedReader5 = bufferedReader3;
                        if (b) {
                            if (bufferedReader5 == null) {
                                throw t5;
                            }
                        }
                    }
                    catch (final Throwable t6) {
                        throw a(t6);
                    }
                    try {
                        bufferedReader5.close();
                    }
                    catch (final Throwable exception) {
                        t5.addSuppressed(exception);
                    }
                }
                throw t5;
            }
        }
        catch (final IOException | InvalidConfigurationException ex) {
            vulcan__6.Vulcan_O(new Object[0]);
            ((Throwable)ex).printStackTrace();
        }
        return vulcan__6;
    }
    
    private static boolean Vulcan_u(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_1       
        //    18: pop            
        //    19: getstatic       me/frep/vulcan/spigot/Vulcan__6.a:J
        //    22: lload_2        
        //    23: lxor           
        //    24: lstore_2       
        //    25: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_T:()Z
        //    28: aload_1        
        //    29: invokevirtual   java/lang/String.trim:()Ljava/lang/String;
        //    32: astore          5
        //    34: istore          4
        //    36: aload           5
        //    38: getstatic       me/frep/vulcan/spigot/Vulcan__6.b:[Ljava/lang/String;
        //    41: iconst_1       
        //    42: aaload         
        //    43: invokevirtual   java/lang/String.contains:(Ljava/lang/CharSequence;)Z
        //    46: iload           4
        //    48: ifne            92
        //    51: ifne            91
        //    54: goto            61
        //    57: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    60: athrow         
        //    61: aload           5
        //    63: ldc_w           ":"
        //    66: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //    69: iload           4
        //    71: ifne            92
        //    74: goto            81
        //    77: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    80: athrow         
        //    81: ifeq            95
        //    84: goto            91
        //    87: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    90: athrow         
        //    91: iconst_1       
        //    92: goto            96
        //    95: iconst_0       
        //    96: ireturn        
        //    StackMapTable: 00 09 FF 00 39 00 05 07 00 34 07 00 5A 04 01 07 00 5A 00 01 07 00 58 03 4F 07 00 58 43 01 45 07 00 58 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  36     54     57     61     Ljava/lang/RuntimeException;
        //  51     74     77     81     Ljava/lang/RuntimeException;
        //  61     84     87     91     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0061:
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
    
    private static String Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lme/frep/vulcan/spigot/Vulcan__6;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/String;
        //    14: astore_1       
        //    15: dup            
        //    16: iconst_2       
        //    17: aaload         
        //    18: checkcast       Ljava/lang/Long;
        //    21: invokevirtual   java/lang/Long.longValue:()J
        //    24: lstore          4
        //    26: dup            
        //    27: iconst_3       
        //    28: aaload         
        //    29: checkcast       Ljava/lang/String;
        //    32: astore_3       
        //    33: pop            
        //    34: getstatic       me/frep/vulcan/spigot/Vulcan__6.a:J
        //    37: lload           4
        //    39: lxor           
        //    40: lstore          4
        //    42: lload           4
        //    44: dup2           
        //    45: ldc2_w          70793668852004
        //    48: lxor           
        //    49: lstore          6
        //    51: pop2           
        //    52: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_P:()Z
        //    55: aload_1        
        //    56: invokevirtual   java/lang/String.trim:()Ljava/lang/String;
        //    59: getstatic       me/frep/vulcan/spigot/Vulcan__6.b:[Ljava/lang/String;
        //    62: iconst_0       
        //    63: aaload         
        //    64: invokevirtual   java/lang/String.split:(Ljava/lang/String;)[Ljava/lang/String;
        //    67: iconst_0       
        //    68: aaload         
        //    69: astore          9
        //    71: istore          8
        //    73: aload           9
        //    75: ldc_w           ":"
        //    78: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //    81: iload           8
        //    83: ifeq            119
        //    86: ifeq            111
        //    89: goto            96
        //    92: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    95: athrow         
        //    96: aload           9
        //    98: iconst_0       
        //    99: aload           9
        //   101: invokevirtual   java/lang/String.length:()I
        //   104: iconst_1       
        //   105: isub           
        //   106: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   109: astore          9
        //   111: aload           9
        //   113: ldc_w           "."
        //   116: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   119: iload           8
        //   121: lload           4
        //   123: lconst_0       
        //   124: lcmp           
        //   125: ifle            159
        //   128: ifeq            157
        //   131: ifeq            149
        //   134: goto            141
        //   137: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   140: athrow         
        //   141: aload           9
        //   143: iconst_1       
        //   144: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   147: astore          9
        //   149: aload           9
        //   151: ldc_w           "'"
        //   154: invokevirtual   java/lang/String.startsWith:(Ljava/lang/String;)Z
        //   157: iload           8
        //   159: ifeq            240
        //   162: ifeq            224
        //   165: goto            172
        //   168: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   171: athrow         
        //   172: aload           9
        //   174: ldc_w           "'"
        //   177: invokevirtual   java/lang/String.endsWith:(Ljava/lang/String;)Z
        //   180: lload           4
        //   182: lconst_0       
        //   183: lcmp           
        //   184: ifle            240
        //   187: iload           8
        //   189: ifeq            240
        //   192: goto            199
        //   195: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   198: athrow         
        //   199: ifeq            224
        //   202: goto            209
        //   205: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   208: athrow         
        //   209: aload           9
        //   211: iconst_1       
        //   212: aload           9
        //   214: invokevirtual   java/lang/String.length:()I
        //   217: iconst_1       
        //   218: isub           
        //   219: invokevirtual   java/lang/String.substring:(II)Ljava/lang/String;
        //   222: astore          9
        //   224: aload_3        
        //   225: iload           8
        //   227: ifeq            336
        //   230: invokevirtual   java/lang/String.isEmpty:()Z
        //   233: goto            240
        //   236: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   239: athrow         
        //   240: lload           4
        //   242: lconst_0       
        //   243: lcmp           
        //   244: iflt            279
        //   247: ifne            328
        //   250: aload_2        
        //   251: new             Ljava/lang/StringBuilder;
        //   254: dup            
        //   255: invokespecial   java/lang/StringBuilder.<init>:()V
        //   258: aload_3        
        //   259: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   262: ldc_w           "."
        //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   268: aload           9
        //   270: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   273: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   276: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.contains:(Ljava/lang/String;)Z
        //   279: ifeq            328
        //   282: goto            289
        //   285: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   288: athrow         
        //   289: new             Ljava/lang/StringBuilder;
        //   292: dup            
        //   293: invokespecial   java/lang/StringBuilder.<init>:()V
        //   296: aload_3        
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: ldc_w           "."
        //   303: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   306: aload           9
        //   308: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   311: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   314: lload           4
        //   316: lconst_0       
        //   317: lcmp           
        //   318: ifle            508
        //   321: astore          9
        //   323: iload           8
        //   325: ifne            506
        //   328: aload_3        
        //   329: goto            336
        //   332: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   335: athrow         
        //   336: astore          10
        //   338: aload           10
        //   340: invokevirtual   java/lang/String.isEmpty:()Z
        //   343: ifne            450
        //   346: aload_2        
        //   347: new             Ljava/lang/StringBuilder;
        //   350: dup            
        //   351: invokespecial   java/lang/StringBuilder.<init>:()V
        //   354: aload           10
        //   356: lload           6
        //   358: iconst_2       
        //   359: anewarray       Ljava/lang/Object;
        //   362: dup_x2         
        //   363: dup_x2         
        //   364: pop            
        //   365: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   368: iconst_1       
        //   369: swap           
        //   370: aastore        
        //   371: dup_x1         
        //   372: swap           
        //   373: iconst_0       
        //   374: swap           
        //   375: aastore        
        //   376: invokestatic    me/frep/vulcan/spigot/Vulcan__6.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/String;
        //   379: dup            
        //   380: astore          10
        //   382: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   385: ldc_w           "."
        //   388: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   391: aload           9
        //   393: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   396: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   399: invokevirtual   me/frep/vulcan/spigot/Vulcan__6.contains:(Ljava/lang/String;)Z
        //   402: lload           4
        //   404: lconst_0       
        //   405: lcmp           
        //   406: ifle            463
        //   409: iload           8
        //   411: lload           4
        //   413: lconst_0       
        //   414: lcmp           
        //   415: iflt            423
        //   418: ifeq            470
        //   421: iload           8
        //   423: ifeq            470
        //   426: goto            433
        //   429: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   432: athrow         
        //   433: ifne            450
        //   436: goto            443
        //   439: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   442: athrow         
        //   443: lload           4
        //   445: lconst_0       
        //   446: lcmp           
        //   447: ifgt            338
        //   450: aload           10
        //   452: invokevirtual   java/lang/String.trim:()Ljava/lang/String;
        //   455: iload           8
        //   457: ifeq            475
        //   460: invokevirtual   java/lang/String.isEmpty:()Z
        //   463: goto            470
        //   466: invokestatic    me/frep/vulcan/spigot/Vulcan__6.a:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //   469: athrow         
        //   470: ifeq            478
        //   473: aload           9
        //   475: goto            504
        //   478: new             Ljava/lang/StringBuilder;
        //   481: dup            
        //   482: invokespecial   java/lang/StringBuilder.<init>:()V
        //   485: aload           10
        //   487: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   490: ldc_w           "."
        //   493: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   496: aload           9
        //   498: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   501: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   504: astore          9
        //   506: aload           9
        //   508: areturn        
        //    StackMapTable: 00 27 FF 00 5C 00 08 07 00 34 07 00 5A 07 00 02 07 00 5A 04 04 01 07 00 5A 00 01 07 00 58 03 0E 47 01 51 07 00 58 03 07 47 01 FF 00 01 00 08 07 00 34 07 00 5A 07 00 02 07 00 5A 04 04 01 07 00 5A 00 02 01 01 48 07 00 58 03 56 07 00 58 43 01 45 07 00 58 03 0E 4B 07 00 58 43 01 66 01 45 07 00 58 03 26 43 07 00 58 43 07 00 5A FC 00 01 07 00 5A FF 00 54 00 09 07 00 34 07 00 5A 07 00 02 07 00 5A 04 04 01 07 00 5A 07 00 5A 00 02 01 01 45 07 00 58 43 01 45 07 00 58 03 06 4C 01 42 07 00 58 43 01 44 07 00 5A 02 59 07 00 5A FA 00 01 41 07 00 5A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  73     89     92     96     Ljava/lang/RuntimeException;
        //  119    134    137    141    Ljava/lang/RuntimeException;
        //  157    165    168    172    Ljava/lang/RuntimeException;
        //  162    192    195    199    Ljava/lang/RuntimeException;
        //  172    202    205    209    Ljava/lang/RuntimeException;
        //  224    233    236    240    Ljava/lang/RuntimeException;
        //  240    282    285    289    Ljava/lang/RuntimeException;
        //  323    329    332    336    Ljava/lang/RuntimeException;
        //  382    426    429    433    Ljava/lang/RuntimeException;
        //  421    436    439    443    Ljava/lang/RuntimeException;
        //  450    463    466    470    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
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
    
    private static boolean Vulcan_N(final Object[] array) {
        return ((String)array[0]).trim().startsWith(Vulcan__6.b[3]);
    }
    
    private static String Vulcan_K(final Object[] array) {
        final String s = (String)array[0];
        final long n = Vulcan__6.a ^ (long)array[1];
        final boolean vulcan_P = Vulcan_P();
        String substring = null;
        Label_0052: {
            String s2;
            try {
                s2 = (substring = s);
                if (!vulcan_P) {
                    return substring;
                }
                final String s3 = ".";
                final boolean b = s2.contains(s3);
                if (b) {
                    break Label_0052;
                }
                return "";
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final String s3 = ".";
                final boolean b = s2.contains(s3);
                if (!b) {
                    return "";
                }
                substring = s.substring(0, s.lastIndexOf(46));
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return substring;
        substring = "";
        return substring;
    }
    
    private static void Vulcan_J(final Object[] array) {
        final long longValue = (long)array[0];
        final ConfigurationSection configurationSection = (ConfigurationSection)array[1];
        final ConfigurationSection configurationSection2 = (ConfigurationSection)array[2];
        final long n2;
        final long n = n2 = (Vulcan__6.a ^ longValue);
        final long l = n2 ^ 0x66C47D25C9A9L;
        final long i = n2 ^ 0x43D4AD7A50FAL;
        final boolean vulcan_P = Vulcan_P();
        final List vulcan_e = Vulcan_e(new Object[] { i, configurationSection });
        final ArrayList list = new ArrayList();
        final Iterator iterator = vulcan_e.iterator();
        final boolean b = vulcan_P;
    Label_0230:
        while (true) {
            while (iterator.hasNext()) {
                final Vulcan_QD vulcan_QD = (Vulcan_QD)iterator.next();
                ArrayList list2 = null;
                Label_0232: {
                    try {
                        list2 = list;
                        if (n < 0L) {
                            break Label_0232;
                        }
                        list2.add(new Vulcan_QD(Vulcan_QD.Vulcan_P(new Object[] { vulcan_QD }), configurationSection2.get((String)Vulcan_QD.Vulcan_P(new Object[] { vulcan_QD }))));
                        Block_8: {
                            while (b) {
                                if (b) {
                                    continue Label_0230;
                                }
                                if (n > 0L) {
                                    break Block_8;
                                }
                            }
                            break Label_0230;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    break;
                }
                for (final Vulcan_QD vulcan_QD2 : list2) {
                    configurationSection2.set((String)Vulcan_QD.Vulcan_P(new Object[] { vulcan_QD2 }), Vulcan_QD.Vulcan_B(new Object[] { vulcan_QD2 }));
                    if (!b) {
                        break;
                    }
                }
                return;
            }
            Vulcan_G(new Object[] { l, configurationSection2 });
            continue Label_0230;
        }
    }
    
    private static List Vulcan_e(final Object[] array) {
        final long longValue = (long)array[0];
        final ConfigurationSection configurationSection = (ConfigurationSection)array[1];
        final long n = Vulcan__6.a ^ longValue;
        final boolean vulcan_P = Vulcan_P();
        final ArrayList list = new ArrayList();
        final Iterator iterator = configurationSection.getKeys(false).iterator();
        final boolean b = vulcan_P;
        ArrayList list2 = null;
    Label_0053:
        while (iterator.hasNext()) {
            final String s = (String)iterator.next();
            try {
                do {
                    if (n > 0L) {
                        list2 = list;
                        if (!b) {
                            return list2;
                        }
                        list2.add(new Vulcan_QD(s, configurationSection.get(s)));
                    }
                    if (!b) {
                        continue;
                    }
                    continue Label_0053;
                } while (n <= 0L);
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            break;
        }
        return list2;
    }
    
    private static void Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final ConfigurationSection configurationSection = (ConfigurationSection)array[1];
        final long n = Vulcan__6.a ^ longValue;
        final boolean vulcan_T = Vulcan_T();
        final Iterator iterator = configurationSection.getKeys(false).iterator();
        final boolean b = vulcan_T;
        while (iterator.hasNext()) {
            configurationSection.set((String)iterator.next(), (Object)null);
            if (b) {
                break;
            }
        }
    }
    
    public static void Vulcan_p(final boolean vulcan_e) {
        Vulcan__6.Vulcan_e = vulcan_e;
    }
    
    public static boolean Vulcan_P() {
        return Vulcan__6.Vulcan_e;
    }
    
    public static boolean Vulcan_T() {
        final boolean vulcan_P = Vulcan_P();
        try {
            if (!vulcan_P) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-5110399492718322098L, -2474310081230859578L, MethodHandles.lookup().lookupClass()).a(184324012538497L);
        final boolean b2 = true;
        final long n = Vulcan__6.a ^ 0x165EEC26FABFL;
        Vulcan_p(b2);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b3 = new String[5];
        int n2 = 0;
        String s;
        int n3 = (s = "\u00f2'\u00ed\n#n\u001ct\b\u00f2'\u00ed\n#n\u001ct\b\u0090'\u008f\u00d1X\u007f\u00efn").length();
        int n4 = 8;
        int n5 = -1;
    Label_0146:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b3[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0146;
                            }
                            n3 = (s = "\u00cam\nª#\u008c\u00fc*\u00148G\u0013Id(\u0081\u0000\u0091¦\u00d0\u00d3.&\u00f1¿+\u008e\u0099-bgG\u0010\u0007\u00c36H\u00d9\u0088¥s\u00e4° \u00fdl\u00dd\u0080\u0089").length();
                            n4 = 32;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b3[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0146;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b3;
    }
    
    private static Throwable a(final Throwable t) {
        return t;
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
