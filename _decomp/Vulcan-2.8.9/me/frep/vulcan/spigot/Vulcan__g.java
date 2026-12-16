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
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.function.Consumer;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.Listener;

public class Vulcan__g implements Listener
{
    private static int[] Vulcan_Y;
    private static final long a;
    private static final String[] b;
    
    @EventHandler
    public void Vulcan_n(final PlayerQuitEvent playerQuitEvent) {
        final long l = Vulcan__g.a ^ 0x29C96D41128CL ^ 0x3F24151C833DL;
        final int[] vulcan_e = Vulcan_e();
        final Player player = playerQuitEvent.getPlayer();
        final int[] array = vulcan_e;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Label_0145: {
            Label_0070: {
                Vulcan_eR vulcan_eR = null;
                Label_0068: {
                    try {
                        vulcan_eR = vulcan_x;
                        if (array == null) {
                            break Label_0070;
                        }
                        if (vulcan_eR != null) {
                            break Label_0068;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    return;
                }
                try {
                    if (!vulcan_eR.Vulcan_p(new Object[0]).Vulcan_yf(new Object[0])) {
                        break Label_0145;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_b(new Object[] { Vulcan__j.Vulcan_MJ.replaceAll(Vulcan__g.b[1], player.getName()) });
            Vulcan__j.Vulcan_MK.forEach(Vulcan__g::lambda$onQuit$0);
        }
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_C(new Object[0]).remove(player);
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_w(new Object[0]).remove(player);
        Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_U(new Object[] { l, player });
        Vulcan_ez.INSTANCE.Vulcan_V().remove(player.getUniqueId());
        if (array == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    private static void lambda$onQuit$0(final Player player, final String s) {
        final long n = Vulcan__g.a ^ 0x4017C75EBF5BL;
        Vulcan_sT.Vulcan_v(new Object[] { Vulcan_E.Vulcan_F(new Object[] { n ^ 0x11ED6DD659E2L, s.replaceAll(Vulcan__g.b[0], player.getName()) }), n ^ 0x748AB6E6EDB9L });
    }
    
    public static void Vulcan_n(final int[] vulcan_Y) {
        Vulcan__g.Vulcan_Y = vulcan_Y;
    }
    
    public static int[] Vulcan_e() {
        return Vulcan__g.Vulcan_Y;
    }
    
    static {
        a = Vulcan_a.a(-7485389534895803058L, -8149729626808004097L, MethodHandles.lookup().lookupClass()).a(230900559025315L);
        final int[] array = new int[3];
        final long n = Vulcan__g.a ^ 0x7834DF812825L;
        Vulcan_n(array);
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
        final int length = (s = "v\u00d2w\u009f\u00db\u0099I5\u009f@\u0001¾²\u0096\u0084E\u0010v\u00d2w\u009f\u00db\u0099I5\u009f@\u0001¾²\u0096\u0084E").length();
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
