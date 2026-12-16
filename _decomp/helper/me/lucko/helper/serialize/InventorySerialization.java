// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.serialize;

import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.inventory.ItemStack;

public final class InventorySerialization
{
    public static byte[] encodeItemStack(final ItemStack item) {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream((OutputStream)outputStream)) {
            dataOutput.writeObject((Object)item);
            return outputStream.toByteArray();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String encodeItemStackToString(final ItemStack item) {
        return Base64Util.encode(encodeItemStack(item));
    }
    
    public static ItemStack decodeItemStack(final byte[] buf) {
        try (final ByteArrayInputStream inputStream = new ByteArrayInputStream(buf);
             final BukkitObjectInputStream dataInput = new BukkitObjectInputStream((InputStream)inputStream)) {
            return (ItemStack)dataInput.readObject();
        }
        catch (final ClassNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static ItemStack decodeItemStack(final String data) {
        return decodeItemStack(Base64Util.decode(data));
    }
    
    public static byte[] encodeItemStacks(final ItemStack[] items) {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream((OutputStream)outputStream)) {
            dataOutput.writeInt(items.length);
            for (final ItemStack item : items) {
                dataOutput.writeObject((Object)item);
            }
            return outputStream.toByteArray();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String encodeItemStacksToString(final ItemStack[] items) {
        return Base64Util.encode(encodeItemStacks(items));
    }
    
    public static ItemStack[] decodeItemStacks(final byte[] buf) {
        try (final ByteArrayInputStream inputStream = new ByteArrayInputStream(buf);
             final BukkitObjectInputStream dataInput = new BukkitObjectInputStream((InputStream)inputStream)) {
            final ItemStack[] items = new ItemStack[dataInput.readInt()];
            for (int i = 0; i < items.length; ++i) {
                items[i] = (ItemStack)dataInput.readObject();
            }
            return items;
        }
        catch (final ClassNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static ItemStack[] decodeItemStacks(final String data) {
        return decodeItemStacks(Base64Util.decode(data));
    }
    
    public static byte[] encodeInventory(final Inventory inventory) {
        try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
             final BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream((OutputStream)outputStream)) {
            dataOutput.writeInt(inventory.getSize());
            for (int i = 0; i < inventory.getSize(); ++i) {
                dataOutput.writeObject((Object)inventory.getItem(i));
            }
            return outputStream.toByteArray();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String encodeInventoryToString(final Inventory inventory) {
        return Base64Util.encode(encodeInventory(inventory));
    }
    
    public static Inventory decodeInventory(final byte[] buf, final String title) {
        try (final ByteArrayInputStream inputStream = new ByteArrayInputStream(buf);
             final BukkitObjectInputStream dataInput = new BukkitObjectInputStream((InputStream)inputStream)) {
            final Inventory inventory = Bukkit.getServer().createInventory((InventoryHolder)null, dataInput.readInt(), title);
            for (int i = 0; i < inventory.getSize(); ++i) {
                inventory.setItem(i, (ItemStack)dataInput.readObject());
            }
            return inventory;
        }
        catch (final ClassNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static Inventory decodeInventory(final String data, final String title) {
        return decodeInventory(Base64Util.decode(data), title);
    }
    
    private InventorySerialization() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
