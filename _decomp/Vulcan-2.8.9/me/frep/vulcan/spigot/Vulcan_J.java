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
import org.bukkit.command.CommandSender;

public class Vulcan_j
{
    private static int[] Vulcan_y;
    private static final long a;
    private static final String[] c;
    
    public void Vulcan_W(final Object[] array) {
        final CommandSender commandSender = (CommandSender)array[0];
        final String s = (String)array[1];
        final long n = Vulcan_j.a ^ (long)array[2] ^ 0xB135F376D5CL;
        final int[] vulcan_W = Vulcan_W();
        commandSender.sendMessage(Vulcan_E.Vulcan_F(new Object[] { n, s.replaceAll(Vulcan_j.c[0], Vulcan_E.Vulcan_F(new Object[] { n, Vulcan__j.Vulcan_yR })) }));
        if (vulcan_W != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public void Vulcan_C(final Object[] array) {
        this.Vulcan_W(new Object[] { array[0], Vulcan_j.c[1], Vulcan_j.a ^ (long)array[1] ^ 0x2F3F36051819L });
    }
    
    public static void Vulcan_a(final int[] vulcan_y) {
        Vulcan_j.Vulcan_y = vulcan_y;
    }
    
    public static int[] Vulcan_W() {
        return Vulcan_j.Vulcan_y;
    }
    
    static {
        a = Vulcan_a.a(-3621589885112868313L, 4354343931763540365L, MethodHandles.lookup().lookupClass()).a(152606879172793L);
        final int[] array = null;
        final long n = Vulcan_j.a ^ 0x2457BEB5E4CL;
        Vulcan_a(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] c2 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = "\u00c6\u00dd\u00ef\u001f\u008c#\u000f\u00ca:\u00f95¹\u0089Lk\u00fc@|F¬\u00d0F\u00f8\u0006¦\u00cb¸\u00839NbC\u00d7~\u00121\u0003@$.z\u00dc9\"i¨iH\u0004\u00e8\fg\u008e\u0094%\u0092\u00d2e\u00da\u0082F\u0011f\u00f1\u0018ª\u009eNq\u00c5I/\u008e\u009c.\u00e9\u00eb/*\u00e2¦").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            c2[n2++] = a(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        c = c2;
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
