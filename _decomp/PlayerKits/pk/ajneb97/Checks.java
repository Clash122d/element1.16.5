// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97;

import pk.ajneb97.otros.MensajesUtils;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.command.CommandSender;

public class Checks
{
    public static boolean checkTodo(final PlayerKits plugin, final CommandSender jugador) {
        final FileConfiguration config = plugin.getConfig();
        final String nombre = config.getString("Messages.prefix");
        final String mensaje = String.valueOf(nombre) + config.getString("Messages.materialNameError");
        if (config.contains("Config.Inventory")) {
            for (final String key : config.getConfigurationSection("Config.Inventory").getKeys(false)) {
                if (!comprobarMaterial(config.getString("Config.Inventory." + key + ".id"), jugador, mensaje)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static boolean comprobarMaterial(final String key, final CommandSender jugador, final String mensaje) {
        try {
            if (key.contains(":")) {
                final String[] idsplit = key.split(":");
                final String stringDataValue = idsplit[1];
                final short DataValue = Short.valueOf(stringDataValue);
                final Material mat = Material.getMaterial(idsplit[0].toUpperCase());
                final ItemStack itemStack = new ItemStack(mat, 1, DataValue);
            }
            else {
                final ItemStack itemStack2 = new ItemStack(Material.getMaterial(key), 1);
            }
            return true;
        }
        catch (final Exception e) {
            jugador.sendMessage(MensajesUtils.getMensajeColor(mensaje.replace("%material%", key)));
            return false;
        }
    }
    
    public static void modificarPath(final FileConfiguration config, final String path, final String idNueva) {
        if (config.contains(path)) {
            config.set(path, (Object)idNueva);
        }
    }
}
