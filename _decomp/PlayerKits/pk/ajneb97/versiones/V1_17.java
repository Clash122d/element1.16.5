// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.versiones;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.MojangsonParser;
import java.util.Collection;
import java.util.Set;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.bukkit.attribute.Attribute;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.attribute.AttributeModifier;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import org.bukkit.configuration.file.FileConfiguration;
import java.lang.reflect.Method;
import org.bukkit.inventory.meta.ItemMeta;
import java.lang.reflect.InvocationTargetException;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.ItemStack;
import pk.ajneb97.api.PlayerKitsAPI;

public class V1_17
{
    private String sepChar;
    
    public V1_17() {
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
    
    public ItemStack setUnbreakable(final ItemStack item) {
        if (item.hasItemMeta()) {
            final ItemMeta meta = item.getItemMeta();
            meta.setUnbreakable(true);
            item.setItemMeta(meta);
        }
        return item;
    }
    
    public boolean getUnbreakable(final ItemStack item) {
        if (item.hasItemMeta()) {
            final ItemMeta meta = item.getItemMeta();
            return meta.isUnbreakable();
        }
        return false;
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
        final net.minecraft.world.item.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
        try {
            final NBTTagCompound cabezaTag = (NBTTagCompound)cabeza.getClass().getMethod("getTag", (Class<?>[])new Class[0]).invoke(cabeza, new Object[0]);
            if ((boolean)cabeza.getClass().getMethod("hasTag", (Class<?>[])new Class[0]).invoke(cabeza, new Object[0]) && (boolean)cabezaTag.getClass().getMethod("hasKey", String.class).invoke(cabezaTag, "SkullOwner")) {
                final NBTTagCompound skullOwner = (NBTTagCompound)cabezaTag.getClass().getMethod("getCompound", String.class).invoke(cabezaTag, "SkullOwner");
                if (skullOwner.getClass().getMethod("hasKey", String.class).invoke(skullOwner, "Properties")) {
                    final NBTTagCompound propiedades = (NBTTagCompound)skullOwner.getClass().getMethod("getCompound", String.class).invoke(skullOwner, "Properties");
                    if (propiedades.getClass().getMethod("hasKey", String.class).invoke(propiedades, "textures")) {
                        final NBTTagList texturas = (NBTTagList)propiedades.getClass().getMethod("getList", String.class, Integer.TYPE).invoke(propiedades, "textures", 10);
                        final NBTTagCompound compound = (NBTTagCompound)texturas.getClass().getMethod("getCompound", Integer.TYPE).invoke(texturas, 0);
                        config.set(String.valueOf(path) + ".skull-texture", (Object)compound.getClass().getMethod("getString", String.class).invoke(compound, "Value"));
                    }
                }
                if (skullOwner.getClass().getMethod("hasKey", String.class).invoke(skullOwner, "Name")) {
                    final String name = (String)skullOwner.getClass().getMethod("getString", String.class).invoke(skullOwner, "Name");
                    if (name.equals("%player%")) {
                        config.set(String.valueOf(path) + ".skull-owner", (Object)nombreJugador);
                    }
                    else {
                        config.set(String.valueOf(path) + ".skull-owner", (Object)skullOwner.getClass().getMethod("getString", String.class).invoke(skullOwner, "Name"));
                    }
                }
                if (skullOwner.getClass().getMethod("hasKey", String.class).invoke(skullOwner, "Id")) {
                    config.set(String.valueOf(path) + ".skull-id", (Object)skullOwner.getClass().getMethod("getString", String.class).invoke(skullOwner, "Id"));
                }
            }
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
        }
    }
    
    public void guardarSkullDisplay(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.world.item.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
        try {
            final NBTTagCompound cabezaTag = (NBTTagCompound)cabeza.getClass().getMethod("getTag", (Class<?>[])new Class[0]).invoke(cabeza, new Object[0]);
            if ((boolean)cabeza.getClass().getMethod("hasTag", (Class<?>[])new Class[0]).invoke(cabeza, new Object[0]) && (boolean)cabezaTag.getClass().getMethod("hasKey", String.class).invoke(cabezaTag, "SkullOwner")) {
                final NBTTagCompound skullOwner = (NBTTagCompound)cabezaTag.getClass().getMethod("getCompound", String.class).invoke(cabezaTag, "SkullOwner");
                String skullmeta = "";
                if (skullOwner.getClass().getMethod("hasKey", String.class).invoke(skullOwner, "Id")) {
                    skullmeta = (String)skullOwner.getClass().getMethod("getString", String.class).invoke(skullOwner, "Id");
                }
                if (skullOwner.getClass().getMethod("hasKey", String.class).invoke(skullOwner, "Properties")) {
                    final NBTTagCompound propiedades = (NBTTagCompound)skullOwner.getClass().getMethod("getCompound", String.class).invoke(skullOwner, "Properties");
                    if (propiedades.getClass().getMethod("hasKey", String.class).invoke(propiedades, "textures")) {
                        final NBTTagList texturas = (NBTTagList)propiedades.getClass().getMethod("getList", String.class, Integer.TYPE).invoke(propiedades, "textures", 10);
                        final NBTTagCompound compound = (NBTTagCompound)texturas.getClass().getMethod("getCompound", Integer.TYPE).invoke(texturas, 0);
                        skullmeta = String.valueOf(skullmeta) + ";" + (String)compound.getClass().getMethod("getString", String.class).invoke(compound, "Value");
                    }
                }
                if (skullmeta.contains(";")) {
                    config.set(String.valueOf(path) + ".display_item_skulldata", (Object)skullmeta);
                }
            }
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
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
        final net.minecraft.world.item.ItemStack itemModificado = CraftItemStack.asNMSCopy(item);
        try {
            final NBTTagCompound itemTag = (NBTTagCompound)itemModificado.getClass().getMethod("getTag", (Class<?>[])new Class[0]).invoke(itemModificado, new Object[0]);
            if (itemModificado.getClass().getMethod("hasTag", (Class<?>[])new Class[0]).invoke(itemModificado, new Object[0])) {
                final Set<String> tags = (Set<String>)itemTag.getClass().getMethod("getKeys", (Class<?>[])new Class[0]).invoke(itemTag, new Object[0]);
                final List<String> listaNBT = new ArrayList<String>();
                for (final String t : tags) {
                    if (!t.equals("ench") && !t.equals("HideFlags") && !t.equals("display") && !t.equals("SkullOwner") && !t.equals("AttributeModifiers") && !t.equals("Enchantments") && !t.equals("Damage") && !t.equals("CustomModelData") && !t.equals("Potion") && !t.equals("StoredEnchantments") && !t.equals("CustomPotionColor") && !t.equals("CustomPotionEffects") && !t.equals("Fireworks") && !t.equals("Explosion") && !t.equals("pages") && !t.equals("title") && !t.equals("author") && !t.equals("resolved") && !t.equals("generation")) {
                        if (itemTag.getClass().getMethod("hasKeyOfType", String.class, Integer.TYPE).invoke(itemTag, t, 1)) {
                            listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getClass().getMethod("getBoolean", String.class).invoke(itemTag, t) + this.sepChar + "boolean");
                        }
                        else if (itemTag.getClass().getMethod("hasKeyOfType", String.class, Integer.TYPE).invoke(itemTag, t, 3)) {
                            listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getClass().getMethod("getInt", String.class).invoke(itemTag, t) + this.sepChar + "int");
                        }
                        else if (itemTag.getClass().getMethod("hasKeyOfType", String.class, Integer.TYPE).invoke(itemTag, t, 6)) {
                            listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getClass().getMethod("getDouble", String.class).invoke(itemTag, t) + this.sepChar + "double");
                        }
                        else if (itemTag.getClass().getMethod("hasKeyOfType", String.class, Integer.TYPE).invoke(itemTag, t, 10)) {
                            listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getClass().getMethod("getCompound", String.class).invoke(itemTag, t) + this.sepChar + "compound");
                        }
                        else if (itemTag.getClass().getMethod("hasKeyOfType", String.class, Integer.TYPE).invoke(itemTag, t, 8)) {
                            listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getClass().getMethod("getString", String.class).invoke(itemTag, t));
                        }
                        else {
                            listaNBT.add(String.valueOf(t) + this.sepChar + itemTag.getClass().getMethod("get", String.class).invoke(itemTag, t));
                        }
                    }
                }
                if (!listaNBT.isEmpty()) {
                    config.set(String.valueOf(path) + ".nbt", (Object)listaNBT);
                }
            }
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
        }
    }
    
    public ItemStack setNBT(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.world.item.ItemStack nuevoItem = CraftItemStack.asNMSCopy(item);
        try {
            final boolean hasTag = (boolean)nuevoItem.getClass().getMethod("hasTag", (Class<?>[])new Class[0]).invoke(nuevoItem, new Object[0]);
            final NBTTagCompound getTag = (NBTTagCompound)nuevoItem.getClass().getMethod("getTag", (Class<?>[])new Class[0]).invoke(nuevoItem, new Object[0]);
            final NBTTagCompound tag = hasTag ? getTag : new NBTTagCompound();
            final List<String> listaNBT = config.getStringList(String.valueOf(path) + ".nbt");
            for (int i = 0; i < listaNBT.size(); ++i) {
                final String nbt = listaNBT.get(i);
                final String[] sep = nbt.split("\\" + this.sepChar);
                final String id = sep[0];
                final String type = sep[sep.length - 1];
                if (type.equals("boolean")) {
                    tag.getClass().getMethod("setBoolean", String.class, Boolean.TYPE).invoke(tag, sep[0], Boolean.valueOf(sep[1]));
                }
                else if (type.equals("double")) {
                    tag.getClass().getMethod("setDouble", String.class, Double.TYPE).invoke(tag, sep[0], Double.valueOf(sep[1]));
                }
                else if (type.equals("int")) {
                    tag.getClass().getMethod("setInt", String.class, Integer.TYPE).invoke(tag, sep[0], Integer.valueOf(sep[1]));
                }
                else if (type.equals("compound")) {
                    try {
                        final String finalNBT = nbt.replace(String.valueOf(id) + this.sepChar, "").replace(String.valueOf(this.sepChar) + "compound", "");
                        final NBTTagCompound tagNew = (NBTTagCompound)MojangsonParser.class.getMethod("parse", String.class).invoke(null, finalNBT);
                        tag.getClass().getMethod("set", String.class, NBTBase.class).invoke(tag, sep[0], tagNew);
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
                else {
                    tag.getClass().getMethod("setString", String.class, String.class).invoke(tag, sep[0], nbt.replace(String.valueOf(id) + this.sepChar, ""));
                }
            }
            nuevoItem.getClass().getMethod("setTag", NBTTagCompound.class).invoke(nuevoItem, tag);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e2) {
            e2.printStackTrace();
        }
        return CraftItemStack.asBukkitCopy(nuevoItem);
    }
}
