// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.manager;

import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.PlayerInventory;
import java.io.IOException;
import org.bukkit.GameMode;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import java.io.OutputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.settings.UserData;
import org.bukkit.entity.Player;

public class InventoryManager
{
    private final Player p;
    private final UserData cm;
    private final CreativeManager plugin;
    
    public InventoryManager(final Player p, final CreativeManager instance) {
        this.p = p;
        this.plugin = instance;
        this.cm = new UserData(p, this.plugin);
    }
    
    public static String itemStackArrayToBase64(final ItemStack[] items) throws IllegalStateException {
        try {
            final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            final BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream((OutputStream)outputStream);
            dataOutput.writeInt(items.length);
            for (final ItemStack item : items) {
                dataOutput.writeObject((Object)item);
            }
            dataOutput.close();
            return Base64Coder.encodeLines(outputStream.toByteArray());
        }
        catch (final Exception e) {
            throw new IllegalStateException("Unable to save item stacks.", e);
        }
    }
    
    public boolean hasContent() {
        return this.cm.getKeys(false).size() != 0;
    }
    
    public void loadInventory(final GameMode gm) {
        if (CreativeManager.getSettings().getBoolean("stop-inventory-save")) {
            return;
        }
        final String gm_name = gm.name();
        if (this.cm.contains(gm_name + ".content") && this.cm.isString(gm_name + ".content") && this.cm.contains(gm_name + ".armor") && this.cm.isString(gm_name + ".armor")) {
            try {
                this.p.getInventory().setContents(this.itemStackArrayFromBase64(this.cm.getString(gm_name + ".content")));
                this.p.getInventory().setArmorContents(this.itemStackArrayFromBase64(this.cm.getString(gm_name + ".armor")));
            }
            catch (final IOException e) {
                this.plugin.getLogger().severe(e.getMessage());
            }
            if (this.plugin.getConfig().getBoolean("log")) {
                this.plugin.getLogger().info("Load inventory of user " + this.p.getName() + " in file " + this.p.getUniqueId() + ".yml for gamemode " + gm_name);
            }
        }
        else {
            this.p.getInventory().clear();
            if (this.plugin.getConfig().getBoolean("log")) {
                this.plugin.getLogger().info("Clear inventory for " + this.p.getName() + " (" + this.p.getUniqueId() + ") because no saved inventory found for gamemode " + gm_name);
            }
        }
    }
    
    public void saveInventory(final GameMode gm) {
        if (CreativeManager.getSettings().getBoolean("stop-inventory-save")) {
            return;
        }
        final String gm_name = gm.name();
        final String[] encoded = this.playerInventoryToBase64(this.p.getInventory());
        this.cm.set(gm_name + ".content", encoded[0]);
        this.cm.set(gm_name + ".armor", encoded[1]);
        if (this.cm.contains(gm_name + ".content") && this.cm.isString(gm_name + ".content") && this.cm.contains(gm_name + ".armor") && this.cm.isString(gm_name + ".armor")) {
            this.cm.save();
            if (this.plugin.getConfig().getBoolean("log")) {
                this.plugin.getLogger().info("Save inventory of user " + this.p.getName() + " in file " + this.p.getUniqueId() + ".yml for gamemode " + gm_name);
            }
        }
    }
    
    private String[] playerInventoryToBase64(final PlayerInventory playerInventory) throws IllegalStateException {
        final String content = this.toBase64((Inventory)playerInventory);
        final String armor = itemStackArrayToBase64(playerInventory.getArmorContents());
        return new String[] { content, armor };
    }
    
    private String toBase64(final Inventory inventory) throws IllegalStateException {
        try {
            final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            final BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream((OutputStream)outputStream);
            dataOutput.writeInt(inventory.getSize());
            for (int i = 0; i < inventory.getSize(); ++i) {
                dataOutput.writeObject((Object)inventory.getItem(i));
            }
            dataOutput.close();
            return Base64Coder.encodeLines(outputStream.toByteArray());
        }
        catch (final Exception e) {
            throw new IllegalStateException("Unable to save item stacks.", e);
        }
    }
    
    private ItemStack[] itemStackArrayFromBase64(final String data) throws IOException {
        try {
            final ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(data));
            final BukkitObjectInputStream dataInput = new BukkitObjectInputStream((InputStream)inputStream);
            final ItemStack[] items = new ItemStack[dataInput.readInt()];
            for (int i = 0; i < items.length; ++i) {
                items[i] = (ItemStack)dataInput.readObject();
            }
            dataInput.close();
            return items;
        }
        catch (final ClassNotFoundException e) {
            throw new IOException("Unable to decode class type.", e);
        }
    }
}
