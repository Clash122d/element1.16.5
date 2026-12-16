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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.ChatColor;

public final class Vulcan_E
{
    private static final long a;
    private static final String[] b;
    
    public static String Vulcan_F(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_E.a ^ longValue;
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        String s2 = s.replaceAll(Vulcan_E.b[2], Vulcan__j.Vulcan_yR);
        final String[] array2 = vulcan_j;
        int vulcan_H = 0;
        Label_0190: {
            try {
                vulcan_H = (Vulcan_sT.Vulcan_H(new Object[0]) ? 1 : 0);
                if (array2 == null) {
                    return ChatColor.translateAlternateColorCodes((char)vulcan_H, s2);
                }
                if (vulcan_H == '\0') {
                    break Label_0190;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            final Pattern compile = Pattern.compile(Vulcan_E.b[0]);
            Matcher matcher = compile.matcher(s2);
            String replace = null;
        Label_0087:
            while (matcher.find()) {
                final String substring = s2.substring(matcher.start(), matcher.end());
                replace = s2.replace(substring, ChatColor.of(substring) + "");
                if (n > 0L) {
                    s2 = replace;
                    matcher = compile.matcher(s2);
                    try {
                        Block_11: {
                            while (array2 != null) {
                                if (array2 != null) {
                                    continue Label_0087;
                                }
                                if (n > 0L) {
                                    break Block_11;
                                }
                            }
                            return replace;
                        }
                    }
                    catch (final UnsupportedOperationException ex2) {
                        throw a(ex2);
                    }
                    break;
                }
                return replace;
            }
            s2 = s2.replace('&', '§');
            return replace;
        }
        return ChatColor.translateAlternateColorCodes((char)vulcan_H, s2);
    }
    
    private Vulcan_E() {
        throw new UnsupportedOperationException(Vulcan_E.b[1]);
    }
    
    static {
        a = Vulcan_a.a(8960798493998138386L, 2880236633889865226L, MethodHandles.lookup().lookupClass()).a(58038799608899L);
        final long n = Vulcan_E.a ^ 0x6B6873274CAL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[3];
        int n2 = 0;
        final String s;
        final int length = (s = "\u0005\u0003\\\u00e4=£\u00fc\u00f8¸N\u0085\u0019\u009a\u0092\u00ec\u00908dCZ24¤y\u008cq\u00026\u0088\u001b\u009c-¥·\u00ce\u00e3\u001bm\u0089r¸\u00d0\u00945vc\u009f\u00d3\u0080\u0004\u008eE\u00e1\u0090\u00eb\u00e2:\u00f4r\u0084p¦q\u00f0,\u00e2M³²z§\u001e\u00fa\u0010I¤Q\u001bJ\nVfG\u00d5\u0003\u008f·\u00dc\\¯").length();
        int char1 = 16;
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
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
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
