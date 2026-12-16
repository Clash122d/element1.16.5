// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.otros;

import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;

public class MensajesUtils
{
    public static String getMensajeColor(String texto) {
        if (Bukkit.getVersion().contains("1.16") || Bukkit.getVersion().contains("1.17") || Bukkit.getVersion().contains("1.18") || Bukkit.getVersion().contains("1.19")) {
            final Pattern pattern = Pattern.compile("#[a-fA-F0-9]{6}");
            for (Matcher match = pattern.matcher(texto); match.find(); match = pattern.matcher(texto)) {
                final String color = texto.substring(match.start(), match.end());
                texto = texto.replace(color, new StringBuilder().append(ChatColor.of(color)).toString());
            }
        }
        texto = ChatColor.translateAlternateColorCodes('&', texto);
        return texto;
    }
}
