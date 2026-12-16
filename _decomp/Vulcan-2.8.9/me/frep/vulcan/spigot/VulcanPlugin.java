// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.net.URLConnection;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.api.VulcanAPI;
import me.frep.vulcan.api.VulcanAPI$Factory;
import me.frep.vulcan.spigot.api.VulcanSpigotAPI;
import io.github.repooper.packetevents.settings.PacketEventsSettings;
import org.bukkit.plugin.Plugin;
import io.github.repooper.packetevents.PacketEvents;
import org.bukkit.plugin.java.JavaPlugin;

public final class VulcanPlugin extends JavaPlugin
{
    private static final long a;
    private static final String b;
    
    public void onLoad() {
        final long n = VulcanPlugin.a ^ 0x200483082DB8L;
        final long l = n ^ 0x29EEE625CD5FL;
        final long i = n ^ 0x41D67F7AF3F9L;
        final boolean vulcan_T = Vulcan_ez.Vulcan_T();
        PacketEvents.Vulcan_O((Plugin)this);
        final boolean b = vulcan_T;
        PacketEventsSettings vulcan_S = null;
        boolean boolean1 = false;
        Label_0068: {
            Label_0065: {
                try {
                    vulcan_S = PacketEvents.Vulcan_g().Vulcan_S();
                    boolean1 = this.getConfig().getBoolean(VulcanPlugin.b);
                    if (b) {
                        break Label_0065;
                    }
                    if (boolean1) {
                        break Label_0068;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            break Label_0068;
        }
        vulcan_S.Vulcan_c(new Object[] { l, boolean1 });
        PacketEvents.Vulcan_g().Vulcan_S().Vulcan_J(new Object[] { false, i });
        PacketEvents.Vulcan_g().Vulcan_M();
    }
    
    public void onEnable() {
        loadConfig0();
        PacketEvents.Vulcan_g().Vulcan_Z();
        VulcanAPI$Factory.setApi(new VulcanSpigotAPI());
        Vulcan_ez.INSTANCE.Vulcan_Y(this);
    }
    
    public void onDisable() {
        PacketEvents.Vulcan_g().Vulcan_L();
        Vulcan_ez.INSTANCE.Vulcan_t(this);
    }
    
    static {
        a = Vulcan_a.a(6808007575028622843L, 6533477997748577302L, MethodHandles.lookup().lookupClass()).a(16135713265625L);
        final long n = VulcanPlugin.a ^ 0x575B80F57EE4L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        b = a(instance.doFinal("\u00e2\"y\u0014;)\u009c\u0083o\u008f\u00d6\u00e6\u008f#\u00f4p\u009fI\u00d2\u00d4\u00f7½4i".getBytes("ISO-8859-1"))).intern();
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
