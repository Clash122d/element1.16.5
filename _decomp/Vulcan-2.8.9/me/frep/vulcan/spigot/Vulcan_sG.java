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
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;

public class Vulcan_sG
{
    private final File Vulcan_j;
    private final FileConfiguration Vulcan_y;
    private static int[] Vulcan_w;
    private static final long a;
    private static final String b;
    
    public Vulcan_sG(final String str) {
        final long n = Vulcan_sG.a ^ 0x5DEE652003A4L;
        final int[] vulcan_H = Vulcan_H();
        this.Vulcan_j = new File(Vulcan_ez.INSTANCE.Vulcan_p().getDataFolder() + File.separator, str + Vulcan_sG.b);
        this.Vulcan_y = (FileConfiguration)YamlConfiguration.loadConfiguration(this.Vulcan_j);
        if (vulcan_H == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public FileConfiguration Vulcan_E(final Object[] array) {
        return this.Vulcan_y;
    }
    
    public void Vulcan_h(final Object[] array) {
        try {
            this.Vulcan_E(new Object[0]).save(this.Vulcan_j);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static void Vulcan_r(final int[] vulcan_w) {
        Vulcan_sG.Vulcan_w = vulcan_w;
    }
    
    public static int[] Vulcan_H() {
        return Vulcan_sG.Vulcan_w;
    }
    
    static {
        a = Vulcan_a.a(-6979178962335792143L, 3077648851022585561L, MethodHandles.lookup().lookupClass()).a(116242657358530L);
        final int[] array = new int[3];
        final long n = Vulcan_sG.a ^ 0x419621B585E6L;
        Vulcan_r(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        b = a(instance.doFinal("\u00c1U\u00ef\u00f2E§$\u00dd".getBytes("ISO-8859-1"))).intern();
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
