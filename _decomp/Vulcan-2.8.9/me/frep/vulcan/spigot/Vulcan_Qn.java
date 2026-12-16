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
import org.bukkit.configuration.file.FileConfiguration;
import me.frep.vulcan.api.event.VulcanJudgementDayEndEvent;
import org.bukkit.plugin.Plugin;
import java.util.function.Consumer;
import org.bukkit.event.Event;
import me.frep.vulcan.api.event.VulcanJudgementDayStartEvent;
import org.bukkit.Bukkit;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Player;

public class Vulcan_Qn
{
    private static int[] Vulcan_n;
    private static final long a;
    private static final String[] b;
    
    public static void Vulcan_M(final Object[] array) {
        Vulcan_ez.INSTANCE.Vulcan_S().execute(Vulcan_Qn::lambda$executeBanWave$4);
    }
    
    public static boolean Vulcan_k(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = Vulcan_Qn.a ^ (long)array[1];
        final int[] vulcan_g = Vulcan_g();
        final String[] b = Vulcan_Qn.b;
        final Vulcan_sG vulcan_sG = new Vulcan_sG(b[4]);
        final int[] array2 = vulcan_g;
        ConfigurationSection configurationSection2 = null;
        Label_0104: {
            Label_0086: {
                ConfigurationSection configurationSection;
                try {
                    configurationSection = (configurationSection2 = vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(b[13]));
                    if (array2 == null) {
                        break Label_0104;
                    }
                    if (configurationSection == null) {
                        return false;
                    }
                    break Label_0086;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (configurationSection == null) {
                        return false;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            configurationSection2 = vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(Vulcan_Qn.b[13]);
        }
        final Iterator iterator = configurationSection2.getKeys(false).iterator();
        boolean hasNext = false;
        Label_0173: {
            Label_0172: {
                try {
                    hasNext = iterator.hasNext();
                    if (n < 0L || array2 == null) {
                        break Label_0173;
                    }
                    if (!hasNext) {
                        break Label_0172;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                return ((String)iterator.next()).equalsIgnoreCase(player.getUniqueId().toString());
            }
            try {
                final int vulcan_U = AbstractCheck.Vulcan_U();
                if (n < 0L || vulcan_U == 0) {
                    Vulcan_d(new int[vulcan_U]);
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return hasNext;
    }
    
    public static int Vulcan_c(final Object[] array) {
        final long n = Vulcan_Qn.a ^ (long)array[0];
        final int[] vulcan_g = Vulcan_g();
        final String[] b = Vulcan_Qn.b;
        final Vulcan_sG vulcan_sG = new Vulcan_sG(b[8]);
        final int[] array2 = vulcan_g;
        int n2 = 0;
        ConfigurationSection configurationSection2 = null;
        Label_0099: {
            Label_0081: {
                ConfigurationSection configurationSection;
                try {
                    configurationSection = (configurationSection2 = vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(b[20]));
                    if (array2 == null) {
                        break Label_0099;
                    }
                    if (configurationSection == null) {
                        return 0;
                    }
                    break Label_0081;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (configurationSection == null) {
                        return 0;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            configurationSection2 = vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(Vulcan_Qn.b[13]);
        }
    Label_0160:
        for (final String s : configurationSection2.getKeys(false)) {
            ++n2;
            while (array2 == null) {
                int vulcan_K = AbstractCheck.Vulcan_K();
                ++vulcan_K;
                if (n >= 0L) {
                    AbstractCheck.Vulcan_y(vulcan_K);
                    break Label_0160;
                }
            }
        }
        return n2;
    }
    
    private static void lambda$executeBanWave$4() {
        final long n = Vulcan_Qn.a ^ 0x3F7B0B669D53L;
        final int[] vulcan_g = Vulcan_g();
        final String[] b = Vulcan_Qn.b;
        final Vulcan_sG vulcan_sG = new Vulcan_sG(b[4]);
        final int[] array = vulcan_g;
        final Vulcan_sG vulcan_sG2 = new Vulcan_sG(b[23]);
        Label_0097: {
            ConfigurationSection configurationSection2 = null;
            Label_0073: {
                ConfigurationSection configurationSection;
                try {
                    configurationSection = (configurationSection2 = vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(b[13]));
                    if (array == null) {
                        break Label_0097;
                    }
                    if (configurationSection != null) {
                        break Label_0073;
                    }
                    return;
                }
                catch (final InterruptedException ex) {
                    throw a(ex);
                }
                try {
                    if (configurationSection == null) {
                        return;
                    }
                    configurationSection2 = vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(Vulcan_Qn.b[13]);
                }
                catch (final InterruptedException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (configurationSection2.getKeys(false) == null) {
                    return;
                }
            }
            catch (final InterruptedException ex3) {
                throw a(ex3);
            }
        }
        int vulcan_rb = 0;
        Label_0164: {
            Label_0128: {
                boolean b2;
                try {
                    b2 = ((vulcan_rb = (Vulcan__j.Vulcan_rb ? 1 : 0)) != 0);
                    if (array == null) {
                        break Label_0164;
                    }
                    if (b2) {
                        break Label_0128;
                    }
                    break Label_0128;
                }
                catch (final InterruptedException ex4) {
                    throw a(ex4);
                }
                try {
                    if (b2) {
                        Bukkit.getPluginManager().callEvent((Event)new VulcanJudgementDayStartEvent());
                    }
                }
                catch (final InterruptedException ex5) {
                    throw a(ex5);
                }
            }
            Vulcan__j.Vulcan_Mh.forEach(Vulcan_sT::Vulcan_f);
            vulcan_rb = 0;
        }
        int n2 = vulcan_rb;
        FileConfiguration vulcan_E;
        StringBuilder sb;
        String[] b3;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        long n3;
        int[] array2;
        int vulcan_rb2;
        boolean b4;
        Label_0872:Label_0874_Outer:
        while (true) {
            Label_0850: {
                while (true) {
                    for (final String s : vulcan_sG.Vulcan_E(new Object[0]).getConfigurationSection(Vulcan_Qn.b[13]).getKeys(false)) {
                        vulcan_E = vulcan_sG.Vulcan_E(new Object[0]);
                        sb = new StringBuilder();
                        b3 = Vulcan_Qn.b;
                        string = vulcan_E.getString(sb.append(b3[1]).append(s).append(b3[2]).toString());
                        string2 = vulcan_sG.Vulcan_E(new Object[0]).getString(b3[12] + s + b3[0]);
                        string3 = vulcan_sG.Vulcan_E(new Object[0]).getString(b3[12] + s + b3[15]);
                        string4 = vulcan_sG.Vulcan_E(new Object[0]).getString(b3[12] + s + b3[5]);
                        string5 = vulcan_sG.Vulcan_E(new Object[0]).getString(b3[12] + s + b3[16]);
                        string6 = vulcan_sG.Vulcan_E(new Object[0]).getString(b3[12] + s + b3[22]);
                        Label_0829: {
                            try {
                                Bukkit.getScheduler().runTask((Plugin)Vulcan_ez.INSTANCE.Vulcan_p(), Vulcan_Qn::lambda$executeBanWave$1);
                                Vulcan__j.Vulcan_yi.forEach(Vulcan_Qn::lambda$executeBanWave$2);
                                vulcan_sG2.Vulcan_E(new Object[0]).set(b3[7] + s + b3[10], (Object)string);
                                vulcan_sG2.Vulcan_E(new Object[0]).set(b3[18] + s + b3[9], (Object)string2);
                                vulcan_sG2.Vulcan_E(new Object[0]).set(b3[18] + s + b3[3], (Object)string6);
                                vulcan_sG2.Vulcan_E(new Object[0]).set(b3[18] + s + b3[11], (Object)string3);
                                vulcan_sG2.Vulcan_E(new Object[0]).set(b3[18] + s + b3[6], (Object)string4);
                                vulcan_sG2.Vulcan_E(new Object[0]).set(b3[18] + s + b3[14], (Object)string5);
                                vulcan_sG2.Vulcan_h(new Object[0]);
                                ++n2;
                                n3 = Vulcan__j.Vulcan_rJ;
                                Thread.sleep(n3);
                                array2 = array;
                                if (array2 != null) {
                                    break Label_0829;
                                }
                                break Label_0872;
                            }
                            catch (final RuntimeException ex6) {
                                throw a(ex6);
                            }
                            try {
                                n3 = Vulcan__j.Vulcan_rJ;
                                Thread.sleep(n3);
                                array2 = array;
                                if (array2 == null) {
                                    break Label_0872;
                                }
                            }
                            catch (final InterruptedException ex7) {
                                ex7.printStackTrace();
                            }
                        }
                        if (array == null) {
                            break;
                        }
                        continue Label_0874_Outer;
                        vulcan_rb2 = n2;
                        Vulcan__j.Vulcan_M4.forEach(Vulcan_Qn::lambda$executeBanWave$3);
                        vulcan_sG.Vulcan_E(new Object[0]).set(Vulcan_Qn.b[13], (Object)null);
                        vulcan_sG.Vulcan_h(new Object[0]);
                        Vulcan_ez.INSTANCE.Vulcan_p().saveConfig();
                        return;
                    }
                    try {
                        b4 = ((vulcan_rb2 = (Vulcan__j.Vulcan_rb ? 1 : 0)) != 0);
                        if (array == null) {
                            continue;
                        }
                        if (b4) {
                            break Label_0850;
                        }
                        continue Label_0872;
                    }
                    catch (final InterruptedException ex8) {
                        throw a(ex8);
                    }
                    break;
                }
                try {
                    if (b4) {
                        Bukkit.getPluginManager().callEvent((Event)new VulcanJudgementDayEndEvent());
                    }
                }
                catch (final InterruptedException ex9) {
                    throw a(ex9);
                }
            }
            continue Label_0872;
        }
    }
    
    private static void lambda$executeBanWave$3(final int i, final String s) {
        Vulcan_sT.Vulcan_f(s.replaceAll(Vulcan_Qn.b[17], Integer.toString(i)));
    }
    
    private static void lambda$executeBanWave$2(final String replacement, final String s) {
        Vulcan_sT.Vulcan_f(s.replaceAll(Vulcan_Qn.b[19], replacement));
    }
    
    private static void lambda$executeBanWave$1(final String s) {
        Vulcan__j.Vulcan_M_.forEach(Vulcan_Qn::lambda$executeBanWave$0);
    }
    
    private static void lambda$executeBanWave$0(final String replacement, final String s) {
        Vulcan_sT.Vulcan_v(new Object[] { s.replaceAll(Vulcan_Qn.b[21], replacement), Vulcan_Qn.a ^ 0x553EF288A7B3L ^ 0x56C5A1E5A5ABL });
    }
    
    public static void Vulcan_d(final int[] vulcan_n) {
        Vulcan_Qn.Vulcan_n = vulcan_n;
    }
    
    public static int[] Vulcan_g() {
        return Vulcan_Qn.Vulcan_n;
    }
    
    static {
        a = Vulcan_a.a(548881759716233510L, 4226649138240453729L, MethodHandles.lookup().lookupClass()).a(171186027867546L);
        final int[] array = new int[4];
        final long n = Vulcan_Qn.a ^ 0x5BE3FC0F75D6L;
        Vulcan_d(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[24];
        int n2 = 0;
        String s;
        int n3 = (s = "|=x\u00cb\u00f4\u00feI\u00f6\u0010,\u00c1-\u0086\u0088\u00d5\u00d55\r\u00cb\u00d2GN\u0089H§\b\u0017\u00e1\u00f6¹Z\u00f8Y\u0087\b\u00e8b\u0085¤\u00f2\u0016\u00935\u0010³q\u00e3¯K¦\u00c8t¶\u008bU*\u00e4:\u0082\u00de\u0010\u00d2[\u00d9\u00c5\u00df\u0011 \u0000R jTt622\u0010\u00d2[\u00d9\u00c5\u00df\u0011 \u0000R jTt622\u0010\u00fa\u00d0\u00fa\u00eb\u00c7\u00d8J\u009e¯\u00eb\u0012p\u0012§KT\u0010³q\u00e3¯K¦\u00c8t¶\u008bU*\u00e4:\u0082\u00de\b|=x\u00cb\u00f4\u00feI\u00f6\b\u0017\u00e1\u00f6¹Z\u00f8Y\u0087\b$Dxv-\u0088\u00f8\u00f5\u0010,\u00c1-\u0086\u0088\u00d5\u00d55\r\u00cb\u00d2GN\u0089H§\u0010,\u00c1-\u0086\u0088\u00d5\u00d55\u0015R\u00ce\u00ff\u009d³\u001b\u00cf\u0010\u0010w\u0090\u0000\u00f4\u00dd\u0095\u0083\u00c4\u0085_¹J5\u0085+\b$Dxv-\u0088\u00f8\u00f5\u0010\u0010w\u0090\u0000\u00f4\u00dd\u0095\u0083\u00c4\u0085_¹J5\u0085+\u0010\u009dµRk\u00e2\u00f1\"\u0001¿>\u00ea\u00ec\u0016{\u00c6?\u0010\u00fa\u00d0\u00fa\u00eb\u00c7\u00d8J\u009e¯\u00eb\u0012p\u0012§KT\u0010\u00e0V=\u0092£0\u0087¶\u00ad\u001b\u0004²\u00f0\u001dº&\u0010,\u00c1-\u0086\u0088\u00d5\u00d55\u0015R\u00ce\u00ff\u009d³\u001b\u00cf\u0010\u00e0V=\u0092£0\u0087¶\u00ad\u001b\u0004²\u00f0\u001dº&").length();
        int n4 = 8;
        int n5 = -1;
    Label_0149:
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
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0149;
                            }
                            n3 = (s = "\u00e8b\u0085¤\u00f2\u0016\u00935\u0010\b\u00e1¥\u0015%M\u00d4[\u00e9 j±\u00ef\u00fe\u0098n").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0149;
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
