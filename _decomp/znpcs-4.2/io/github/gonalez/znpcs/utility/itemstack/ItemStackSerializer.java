// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility.itemstack;

import org.bukkit.Material;
import com.google.gson.JsonPrimitive;
import java.io.OutputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import java.io.ByteArrayOutputStream;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.InputStream;
import org.bukkit.util.io.BukkitObjectInputStream;
import java.io.ByteArrayInputStream;
import java.util.Base64;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import org.bukkit.inventory.ItemStack;
import com.google.gson.JsonSerializer;

public class ItemStackSerializer implements JsonSerializer<ItemStack>, JsonDeserializer<ItemStack>
{
    private static final ItemStack DEFAULT;
    
    public ItemStack deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        try (final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.getDecoder().decode(json.getAsString()));
             final BukkitObjectInputStream bukkitObjectOutputStream = new BukkitObjectInputStream((InputStream)byteArrayInputStream)) {
            final ItemStack itemStack = (ItemStack)bukkitObjectOutputStream.readObject();
            return itemStack;
        }
        catch (final IOException | ClassNotFoundException e) {
            return ItemStackSerializer.DEFAULT;
        }
    }
    
    public JsonElement serialize(final ItemStack src, final Type typeOfSrc, final JsonSerializationContext context) {
        try (final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
             final BukkitObjectOutputStream bukkitObjectOutputStream = new BukkitObjectOutputStream((OutputStream)byteArrayOutputStream)) {
            bukkitObjectOutputStream.writeObject((Object)src);
            final JsonPrimitive jsonPrimitive = new JsonPrimitive(Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray()));
            return (JsonElement)jsonPrimitive;
        }
        catch (final IOException e) {
            throw new JsonParseException("Cannot serialize itemstack", (Throwable)e);
        }
    }
    
    static {
        DEFAULT = new ItemStack(Material.AIR);
    }
}
