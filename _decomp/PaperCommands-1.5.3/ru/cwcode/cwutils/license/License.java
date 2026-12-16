// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.license;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import java.security.PrivateKey;
import java.security.Key;
import javax.crypto.Cipher;
import java.security.spec.KeySpec;
import java.security.KeyFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

public class License
{
    public static String hardcodedKey;
    
    public static boolean check(final String key) {
        try {
            return HardwareUtils.checkHwid(decrypt(key, License.hardcodedKey));
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static String decrypt(final String message, final String keyString) throws Exception {
        final byte[] encryptedMessage = Base64.getDecoder().decode(message);
        final byte[] decodedKeyBytes = Base64.getDecoder().decode(keyString);
        final PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decodedKeyBytes);
        final KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        final PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
        final Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(2, privateKey);
        final byte[] decryptedMessage = cipher.doFinal(encryptedMessage);
        return new String(decryptedMessage);
    }
    
    public boolean ifNotValid(final String key, final JavaPlugin plugin) {
        if (check(key)) {
            plugin.getLogger().info("\u001b[32m\u041a\u043b\u044e\u0447 \u043b\u0438\u0446\u0435\u043d\u0437\u0438\u0438 \u043f\u0440\u043e\u0432\u0435\u0440\u0435\u043d");
            return false;
        }
        plugin.getLogger().warning("\u001b[31m\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043f\u0440\u043e\u0432\u0435\u0440\u0438\u0442\u044c \u043b\u0438\u0446\u0435\u043d\u0437\u0438\u044e. \u041c\u043e\u0436\u0435\u0442\u0435 \u043f\u0440\u0438\u043e\u0431\u0440\u0435\u0441\u0442\u0438 \u0435\u0451 \u0442\u0443\u0442: https://vk.com/cwcode.");
        plugin.getLogger().warning("\u001b[31m\u0412\u0430\u0448 HWID: " + HardwareUtils.getHwidString());
        plugin.getLogger().warning("\u001b[31m\u041f\u0440\u0435\u0434\u043e\u0441\u0442\u0430\u0432\u044c\u0442\u0435 \u0435\u0433\u043e \u043f\u0440\u0438 \u043f\u043e\u043a\u0443\u043f\u043a\u0435");
        Bukkit.getPluginManager().disablePlugin((Plugin)plugin);
        return true;
    }
    
    static {
        License.hardcodedKey = "MIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQC0uTgsOw7eVrHjLsr6kSTSu/GzSbsW3paH0ujZp0VncbXUEv/Vk7UiszckhPaqT5WjNcxzRqp/HoP+6MS4ZKq3jT38XO//PlcMED14vudZql+mZrUHFxD3RqNH5G+p52C3xzJ5eyR/pnIxHgYDHGMmUZuYdLFt5ySljhFm5xDd7mPF/7r6Ht+mSeOn82PgQoLfeT8XmijVXInF6pFFTM+1F8Jwo2siJc2S3er0jhpYQl3VHvMfrdmMzrCKOaagX046dD48dDKybHkGAa3nOFPGg2dzox9poXYdzeqgxeN9f7wsSJ1e/E0Q87OA5whO3/dL7c7gOBwG1bEjo/FAjR0fAgMBAAECggEAKYtYi+ZppRfl3bVAiPg7sEvvJIli/j9d+Ew2Je6raDu+Eknp0NWbMqZjGzyLnZwc6H9yB9/rSryfmEY3DrJpgjdwU+ajbxgMF6RWFT9BXJ3rTgvXOpGFX2q4F0s+lh6v359ljYKO4d9H6d2egTGR41moPJQ6w2p6xKoTewXMHVAQFPx8C1CXo7uipByWdodcFH0idyZslC8B3AsKb2/04BiYSdsEweMw7+5ZGiQkt+P1x2q9l1O4CyCZkKCOSqeOWYe4nsha4eUMZAeSZ2HkECw0IZLcdR3pUAnNyloFzDYi7zoR+aPVCqE8maYVknVhS/WHsTFuvcugPCCSXmw4eQKBgQDqJYYTlV+OTFV8Neu0chThXS9vDt4xyU/ySO4L6bvPsWHd1DlTXONdvOVQTFW2kHfONKnDHwEmVdX+bKmIAMm3CXR9/P5dwuBSueoulV2+IA/KEKPDgErd7oBn0M5EJJp38ixJgfZO6lXQQnDpnI8akBkrdfLsLSVWTnjDuyVO+QKBgQDFl0FzZmbbFAsDw2/hvjuWno0491x/Wa2EpraOCF+Fa+RPVUDVTl02IsWvhieahWYOZIZmlvwVIu0pwW2B4Zx0mg3COjoeESsRGQne2idmYnOkw+WspJ958pHZXo3iYOicjmBPnsQrXCWTvPnGFq7ESvPeMDJGgYRpapqL5+aa1wKBgQCV8qXkkLp7NKNiQl3KV2zLzpN7+feNxrBuJwpbkrn2DlDwcOKtYkUxWLE6NUiG/AndgphdHtPrqvi6UPhY4rhLgcCalpSHky95ixpP7tPz2DCEZRebMePAMOcGlRAjT5WkzvBRuur0Ktn93y7UTLDQgAu+a3DAk0Df/q0UHBuOcQKBgQDBUAhS1N7Qe72DAxRU8X7vD1PvZeLzHVOsMkbskriRmksWarwxdKexLTfnUAMzJEwCzMrJV/Js42zQq1Nt/MLLOWU4nyr4+6b85VhI1XoyqyOlEZuE2tLDxlR3LBD4aANsF8eWXihim5aQAhUEfnChzwrkWJb3cAOR9yAYvNtapQKBgQCJCh1OU+dqO/VNdRt4p0W8sUp4ksqML4rqIDcaP2T0lB+5YvPrqwBgf/+r1/aiwMNP3O3KT+sgdh4idgzp6X8LGNe1OpXlTd3/St4Frz1oPnHnez/9f7FE7DVSqT1EDBN68c0l3lAgppPAFq6AgnlVwLSuGd3TJT1QgT43n238+w==";
    }
}
