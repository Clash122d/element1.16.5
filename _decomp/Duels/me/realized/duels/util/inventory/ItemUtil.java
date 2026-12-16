// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.inventory;

import java.io.IOException;
import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.bukkit.inventory.ItemStack;

public final class ItemUtil
{
    private ItemUtil() {
    }
    
    public static ItemStack itemFrom64(final String data) {
        try {
            final ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(data));
            try (final BukkitObjectInputStream dataInput = new BukkitObjectInputStream((InputStream)inputStream)) {
                return (ItemStack)dataInput.readObject();
            }
        }
        catch (final ClassNotFoundException | IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
