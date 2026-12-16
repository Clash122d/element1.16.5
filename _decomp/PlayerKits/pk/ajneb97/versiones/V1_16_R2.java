// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.versiones;

import net.minecraft.server.v1_16_R2.NBTBase;
import net.minecraft.server.v1_16_R2.MojangsonParser;
import java.util.Collection;
import java.util.Set;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.bukkit.attribute.Attribute;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.attribute.AttributeModifier;
import net.minecraft.server.v1_16_R2.NBTTagList;
import org.bukkit.configuration.file.FileConfiguration;
import net.minecraft.server.v1_16_R2.NBTTagCompound;
import org.bukkit.craftbukkit.v1_16_R2.inventory.CraftItemStack;
import java.lang.reflect.Method;
import org.bukkit.inventory.meta.ItemMeta;
import java.lang.reflect.InvocationTargetException;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemStack;
import pk.ajneb97.api.PlayerKitsAPI;

public class V1_16_R2
{
    private String sepChar;
    
    public V1_16_R2() {
        this.sepChar = PlayerKitsAPI.getNBTSeparationCharacter();
    }
    
    public ItemStack setSkullSinID(final ItemStack item, final String textura) {
        if (textura.isEmpty()) {
            return item;
        }
        final SkullMeta skullMeta = (SkullMeta)item.getItemMeta();
        final GameProfile profile = new GameProfile(UUID.randomUUID(), (String)null);
        profile.getProperties().put((Object)"textures", (Object)new Property("textures", textura));
        try {
            final Method mtd = skullMeta.getClass().getDeclaredMethod("setProfile", GameProfile.class);
            mtd.setAccessible(true);
            mtd.invoke(skullMeta, profile);
        }
        catch (final IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
            ex.printStackTrace();
        }
        item.setItemMeta((ItemMeta)skullMeta);
        return item;
    }
    
    public ItemStack setUnbreakable(ItemStack item) {
        final net.minecraft.server.v1_16_R2.ItemStack stack = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound tag = stack.hasTag() ? stack.getTag() : new NBTTagCompound();
        tag.setByte("Unbreakable", (byte)1);
        stack.setTag(tag);
        item = CraftItemStack.asBukkitCopy(stack);
        return item;
    }
    
    public boolean getUnbreakable(final ItemStack item) {
        final net.minecraft.server.v1_16_R2.ItemStack stack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tag = new NBTTagCompound();
        tag = stack.getTag();
        return tag.getBoolean("Unbreakable");
    }
    
    public ItemStack setSkull(final ItemStack crafteos, final String path, final FileConfiguration config) {
        final String pathTextura = String.valueOf(path) + ".skull-texture";
        if (config.contains(pathTextura)) {
            final String textura = config.getString(pathTextura);
            if (textura.isEmpty()) {
                return crafteos;
            }
            final SkullMeta skullMeta = (SkullMeta)crafteos.getItemMeta();
            final GameProfile profile = new GameProfile(UUID.randomUUID(), (String)null);
            profile.getProperties().put((Object)"textures", (Object)new Property("textures", textura));
            try {
                final Method mtd = skullMeta.getClass().getDeclaredMethod("setProfile", GameProfile.class);
                mtd.setAccessible(true);
                mtd.invoke(skullMeta, profile);
            }
            catch (final IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
                ex.printStackTrace();
            }
            crafteos.setItemMeta((ItemMeta)skullMeta);
        }
        return crafteos;
    }
    
    public void guardarSkull(final ItemStack item, final String path, final FileConfiguration config, final String nombreJugador) {
        final net.minecraft.server.v1_16_R2.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound cabezaTag = cabeza.getTag();
        if (cabeza.hasTag() && cabezaTag.hasKey("SkullOwner")) {
            final NBTTagCompound skullOwner = cabezaTag.getCompound("SkullOwner");
            if (skullOwner.hasKey("Properties")) {
                final NBTTagCompound propiedades = skullOwner.getCompound("Properties");
                if (propiedades.hasKey("textures")) {
                    final NBTTagList texturas = propiedades.getList("textures", 10);
                    config.set(String.valueOf(path) + ".skull-texture", (Object)texturas.getCompound(0).getString("Value"));
                }
            }
            if (skullOwner.hasKey("Name")) {
                if (skullOwner.getString("Name").equals("%player%")) {
                    config.set(String.valueOf(path) + ".skull-owner", (Object)nombreJugador);
                }
                else {
                    config.set(String.valueOf(path) + ".skull-owner", (Object)skullOwner.getString("Name"));
                }
            }
            if (skullOwner.hasKey("Id")) {
                config.set(String.valueOf(path) + ".skull-id", (Object)skullOwner.getString("Id"));
            }
        }
    }
    
    public void guardarSkullDisplay(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_16_R2.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound cabezaTag = cabeza.getTag();
        if (cabeza.hasTag() && cabezaTag.hasKey("SkullOwner")) {
            final NBTTagCompound skullOwner = cabezaTag.getCompound("SkullOwner");
            String skullmeta = "";
            if (skullOwner.hasKey("Id")) {
                skullmeta = skullOwner.getString("Id");
            }
            if (skullOwner.hasKey("Properties")) {
                final NBTTagCompound propiedades = skullOwner.getCompound("Properties");
                if (propiedades.hasKey("textures")) {
                    final NBTTagList texturas = propiedades.getList("textures", 10);
                    skullmeta = String.valueOf(skullmeta) + ";" + texturas.getCompound(0).getString("Value");
                }
            }
            if (skullmeta.contains(";")) {
                config.set(String.valueOf(path) + ".display_item_skulldata", (Object)skullmeta);
            }
        }
    }
    
    public ItemStack setAttributes(final ItemStack item, String path, final FileConfiguration config) {
        path = String.valueOf(path) + ".attributes";
        final ItemMeta meta = item.getItemMeta();
        if (config.contains(path)) {
            for (final String attribute : config.getConfigurationSection(path).getKeys(false)) {
                final List<String> modifiers = config.getStringList(String.valueOf(path) + "." + attribute + ".modifiers");
                for (final String linea : modifiers) {
                    final String[] sep = linea.split(";");
                    final String m = sep[0];
                    final double amount = Double.valueOf(sep[1]);
                    final AttributeModifier.Operation op = AttributeModifier.Operation.valueOf(sep[2]);
                    final UUID uuid = UUID.fromString(sep[3]);
                    AttributeModifier modifier = null;
                    if (sep.length >= 5) {
                        final EquipmentSlot slot = EquipmentSlot.valueOf(sep[4]);
                        modifier = new AttributeModifier(uuid, m, amount, op, slot);
                    }
                    else {
                        modifier = new AttributeModifier(uuid, m, amount, op);
                    }
                    meta.addAttributeModifier(Attribute.valueOf(attribute), modifier);
                }
            }
            item.setItemMeta(meta);
        }
        return item;
    }
    
    public void guardarAttributes(final ItemStack item, final String path, final FileConfiguration config) {
        final ItemMeta meta = item.getItemMeta();
        if (meta != null && meta.hasAttributeModifiers()) {
            final Multimap<Attribute, AttributeModifier> atributos = (Multimap<Attribute, AttributeModifier>)meta.getAttributeModifiers();
            final Set<Attribute> set = atributos.keySet();
            for (final Attribute a : set) {
                final Collection<AttributeModifier> listaModifiers = atributos.get((Object)a);
                final List<String> lista = new ArrayList<String>();
                for (final AttributeModifier m : listaModifiers) {
                    String linea = String.valueOf(m.getName()) + ";" + m.getAmount() + ";" + m.getOperation().name() + ";" + m.getUniqueId().toString();
                    if (m.getSlot() != null) {
                        linea = String.valueOf(linea) + ";" + m.getSlot().name();
                    }
                    lista.add(linea);
                }
                config.set(String.valueOf(path) + ".attributes." + a.name() + ".modifiers", (Object)lista);
            }
        }
    }
    
    public void guardarNBT(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_16_R2.ItemStack itemModificado = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound itemTag = itemModificado.getTag();
        if (itemModificado.hasTag()) {
            final Set<String> tags = itemTag.getKeys();
            final List<String> listaNBT = new ArrayList<String>();
            for (final String t : tags) {
                if (!t.equals("ench") && !t.equals("HideFlags") && !t.equals("display") && !t.equals("SkullOwner") && !t.equals("AttributeModifiers") && !t.equals("Enchantments") && !t.equals("Damage") && !t.equals("CustomModelData") && !t.equals("Potion") && !t.equals("StoredEnchantments") && !t.equals("CustomPotionColor") && !t.equals("CustomPotionEffects") && !t.equals("Fireworks") && !t.equals("Explosion") && !t.equals("pages") && !t.equals("title") && !t.equals("author") && !t.equals("resolved") && !t.equals("generation")) {
                    if (itemTag.hasKeyOfType(t, 1)) {
                        listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getBoolean(t) + this.sepChar + "boolean");
                    }
                    else if (itemTag.hasKeyOfType(t, 3)) {
                        listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getInt(t) + this.sepChar + "int");
                    }
                    else if (itemTag.hasKeyOfType(t, 6)) {
                        listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getDouble(t) + this.sepChar + "double");
                    }
                    else if (itemTag.hasKeyOfType(t, 10)) {
                        listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getCompound(t) + this.sepChar + "compound");
                    }
                    else if (itemTag.hasKeyOfType(t, 8)) {
                        listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getString(t));
                    }
                    else {
                        listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.get(t));
                    }
                }
            }
            if (!listaNBT.isEmpty()) {
                config.set(String.valueOf(path) + ".nbt", (Object)listaNBT);
            }
        }
    }
    
    public ItemStack setNBT(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_16_R2.ItemStack nuevoItem = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound tag = nuevoItem.hasTag() ? nuevoItem.getTag() : new NBTTagCompound();
        final List<String> listaNBT = config.getStringList(String.valueOf(path) + ".nbt");
        for (int i = 0; i < listaNBT.size(); ++i) {
            final String nbt = listaNBT.get(i);
            final String[] sep = nbt.split("\\" + this.sepChar);
            final String id = sep[0];
            final String type = sep[sep.length - 1];
            if (type.equals("boolean")) {
                tag.setBoolean(sep[0], (boolean)Boolean.valueOf(sep[1]));
            }
            else if (type.equals("double")) {
                tag.setDouble(sep[0], (double)Double.valueOf(sep[1]));
            }
            else if (type.equals("int")) {
                tag.setInt(sep[0], (int)Integer.valueOf(sep[1]));
            }
            else if (type.equals("compound")) {
                try {
                    final String finalNBT = nbt.replace(String.valueOf(id) + this.sepChar, "").replace(String.valueOf(this.sepChar) + "compound", "");
                    final NBTTagCompound tagNew = MojangsonParser.parse(finalNBT);
                    tag.set(sep[0], (NBTBase)tagNew);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            else {
                tag.setString(sep[0], nbt.replace(String.valueOf(id) + this.sepChar, ""));
            }
        }
        nuevoItem.setTag(tag);
        return CraftItemStack.asBukkitCopy(nuevoItem);
    }
}
