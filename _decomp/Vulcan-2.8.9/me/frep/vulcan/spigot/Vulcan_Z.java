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
import javax.annotation.Nullable;
import java.util.Collection;
import org.bukkit.util.StringUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import ac.vulcan.anticheat.Vulcan_sl;
import org.bukkit.command.CommandSender;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.command.TabCompleter;

public class Vulcan_Z implements TabCompleter
{
    private static AbstractCheck[] Vulcan_l;
    private static final long a;
    private static final String[] b;
    
    @Nullable
    public List onTabComplete(@Vulcan_sl final CommandSender commandSender, @Vulcan_sl final Command command, @Vulcan_sl final String s, final String[] array) {
        final long n = Vulcan_Z.a ^ 0x151CBA58D3F3L;
        final AbstractCheck[] vulcan_K = Vulcan_K();
        Label_0356: {
            String s2 = null;
            Label_0320: {
                int length2 = 0;
                Label_0305: {
                    Label_0286: {
                        int length = 0;
                        int n2 = 0;
                        Label_0270: {
                            try {
                                length = array.length;
                                n2 = 1;
                                if (vulcan_K != null) {
                                    break Label_0286;
                                }
                                if (length != n2) {
                                    break Label_0270;
                                }
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            final ArrayList list2;
                            final ArrayList list = list2 = new ArrayList();
                            final String[] b = Vulcan_Z.b;
                            list2.add(b[12]);
                            list.add(b[7]);
                            list.add(b[8]);
                            list.add(b[2]);
                            list.add(b[14]);
                            list.add(b[0]);
                            list.add(b[16]);
                            list.add(b[11]);
                            list.add(b[10]);
                            list.add(b[9]);
                            list.add(b[5]);
                            list.add(b[1]);
                            list.add(b[13]);
                            list.add(b[3]);
                            list.add(b[15]);
                            list.add(b[6]);
                            return (List)StringUtil.copyPartialMatches(array[0], (Iterable)list, (Collection)new ArrayList());
                            try {
                                length2 = array.length;
                                if (vulcan_K != null) {
                                    break Label_0320;
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            if (length != n2) {
                                break Label_0356;
                            }
                            final String[] array2 = array;
                            final int n3 = 0;
                            final String s3;
                            s2 = (s3 = array2[n3]);
                            final AbstractCheck[] array3 = vulcan_K;
                            if (array3 == null) {
                                break Label_0305;
                            }
                            return (List)StringUtil.copyPartialMatches(s2, (Iterable)Vulcan__j.Vulcan_rl.keySet(), (Collection)new ArrayList());
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        final String[] array2 = array;
                        final int n3 = 0;
                        final String s3;
                        s2 = (s3 = array2[n3]);
                        final AbstractCheck[] array3 = vulcan_K;
                        if (array3 != null) {
                            return (List)StringUtil.copyPartialMatches(s2, (Iterable)Vulcan__j.Vulcan_rl.keySet(), (Collection)new ArrayList());
                        }
                        s3.equalsIgnoreCase(Vulcan_Z.b[4]);
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    if (length2 == 0) {
                        break Label_0356;
                    }
                    s2 = array[0];
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            return (List)StringUtil.copyPartialMatches(s2, (Iterable)Vulcan__j.Vulcan_rl.keySet(), (Collection)new ArrayList());
        }
        final List list3 = null;
        if (vulcan_K != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return list3;
    }
    
    public static void Vulcan_m(final AbstractCheck[] vulcan_l) {
        Vulcan_Z.Vulcan_l = vulcan_l;
    }
    
    public static AbstractCheck[] Vulcan_K() {
        return Vulcan_Z.Vulcan_l;
    }
    
    static {
        a = Vulcan_a.a(7923797656297012378L, 4639885820423685721L, MethodHandles.lookup().lookupClass()).a(55900244015981L);
        final AbstractCheck[] array = null;
        final long n = Vulcan_Z.a ^ 0x4549E641B2BBL;
        Vulcan_m(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[17];
        int n2 = 0;
        String s;
        int n3 = (s = "\u0002\u0015\u00cf\u00ffk\u0087¬\u0011§»A\u0091\u00c2jSO\u0010\u009a\u008c\u0000´H\u008f¢Q\u008a\u00c6u\u009d\u00e2¥;²\b\u00f5\u0094¤\u00c8\u0098\u0092\u0088 \b\u00d7J\u0013¹#\u00cbr\u001e\u0010x\u0014\u00f6£m,¿m«U[\b\u00e7¦\u0012D\u0010~µ\u00e5§\u0088¢{\u00f426\u0097Q7\u00e5a\u00fe\b\u009a\u001dHO±&7\"\b\"\u009e4g\u00ca\u0085\u0007\u008c\b\u00e4\u00d8I\u0087\u00d5\u008f¿¥\b\u0016'\u00100:\u009a\u008eª\b\u00d2!!3_}\u000b®\b\u00d1\u0016³z\u0083\u009a])\b\u00f6\u009d}E£'\u001c¯\b\u00db_03\u00d3\u00e1\u00fc\u00f0\u0010x\u0014\u00f6£m,¿m«U[\b\u00e7¦\u0012D").length();
        int n4 = 16;
        int n5 = -1;
    Label_0144:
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
                                continue Label_0144;
                            }
                            n3 = (s = "\r\u009d)V²\u00e5\u00e6\u00c1\bwl\u0011\u0082z<\u00ed\u00cf").length();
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
                            break Label_0144;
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
