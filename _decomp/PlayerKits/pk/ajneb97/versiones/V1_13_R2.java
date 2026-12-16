// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.versiones;

import net.minecraft.server.v1_13_R2.MojangsonParser;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.v1_13_R2.NBTTagByte;
import net.minecraft.server.v1_13_R2.NBTBase;
import net.minecraft.server.v1_13_R2.NBTTagList;
import net.minecraft.server.v1_13_R2.NBTTagCompound;
import org.bukkit.craftbukkit.v1_13_R2.inventory.CraftItemStack;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import pk.ajneb97.api.PlayerKitsAPI;

public class V1_13_R2
{
    private String sepChar;
    
    public V1_13_R2() {
        this.sepChar = PlayerKitsAPI.getNBTSeparationCharacter();
    }
    
    public void guardarSkullDisplay(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_13_R2.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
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
    
    public ItemStack setSkull(final ItemStack item, final String id, final String textura) {
        final net.minecraft.server.v1_13_R2.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound tag = cabeza.hasTag() ? cabeza.getTag() : new NBTTagCompound();
        final NBTTagCompound skullOwnerCompound = new NBTTagCompound();
        final NBTTagCompound propiedades = new NBTTagCompound();
        final NBTTagList texturas = new NBTTagList();
        final NBTTagCompound texturasObjeto = new NBTTagCompound();
        texturasObjeto.setString("Value", textura);
        texturas.add((NBTBase)texturasObjeto);
        propiedades.set("textures", (NBTBase)texturas);
        skullOwnerCompound.set("Properties", (NBTBase)propiedades);
        skullOwnerCompound.setString("Id", id);
        tag.set("SkullOwner", (NBTBase)skullOwnerCompound);
        cabeza.setTag(tag);
        return CraftItemStack.asBukkitCopy(cabeza);
    }
    
    public ItemStack setUnbreakable(ItemStack item) {
        final net.minecraft.server.v1_13_R2.ItemStack stack = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound tag = stack.hasTag() ? stack.getTag() : new NBTTagCompound();
        tag.set("Unbreakable", (NBTBase)new NBTTagByte((byte)1));
        stack.setTag(tag);
        item = CraftItemStack.asBukkitCopy(stack);
        return item;
    }
    
    public boolean getUnbreakable(final ItemStack item) {
        final net.minecraft.server.v1_13_R2.ItemStack stack = CraftItemStack.asNMSCopy(item);
        NBTTagCompound tag = new NBTTagCompound();
        tag = stack.getTag();
        return tag.getBoolean("Unbreakable");
    }
    
    public ItemStack setSkull(final ItemStack crafteos, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_13_R2.ItemStack cabeza = CraftItemStack.asNMSCopy(crafteos);
        final NBTTagCompound tag = cabeza.hasTag() ? cabeza.getTag() : new NBTTagCompound();
        final NBTTagCompound skullOwnerCompound = new NBTTagCompound();
        final NBTTagCompound propiedades = new NBTTagCompound();
        final NBTTagList texturas = new NBTTagList();
        final NBTTagCompound texturasObjeto = new NBTTagCompound();
        final String pathTextura = String.valueOf(path) + ".skull-texture";
        if (config.contains(pathTextura)) {
            final String textura = config.getString(pathTextura);
            texturasObjeto.setString("Value", textura);
            texturas.add((NBTBase)texturasObjeto);
            propiedades.set("textures", (NBTBase)texturas);
            skullOwnerCompound.set("Properties", (NBTBase)propiedades);
        }
        final String pathId = String.valueOf(path) + ".skull-id";
        if (config.contains(pathId)) {
            final String id = config.getString(pathId);
            skullOwnerCompound.setString("Id", id);
        }
        final String pathOwner = String.valueOf(path) + ".skull-owner";
        if (config.contains(pathOwner)) {
            final String owner = config.getString(pathOwner);
            skullOwnerCompound.setString("Name", owner);
        }
        tag.set("SkullOwner", (NBTBase)skullOwnerCompound);
        cabeza.setTag(tag);
        return CraftItemStack.asBukkitCopy(cabeza);
    }
    
    public void guardarSkull(final ItemStack item, final String path, final FileConfiguration config, final String nombreJugador) {
        final net.minecraft.server.v1_13_R2.ItemStack cabeza = CraftItemStack.asNMSCopy(item);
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
    
    public ItemStack setAttributes(final ItemStack item, String path, final FileConfiguration config) {
        final net.minecraft.server.v1_13_R2.ItemStack nuevoItem = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound tag = nuevoItem.hasTag() ? nuevoItem.getTag() : new NBTTagCompound();
        final NBTTagList attributesList = new NBTTagList();
        path = String.valueOf(path) + ".attributes";
        if (config.contains(path)) {
            final List<String> atributos = config.getStringList(path);
            for (int i = 0; i < atributos.size(); ++i) {
                final NBTTagCompound atributo = new NBTTagCompound();
                final String[] datos = atributos.get(i).split(";");
                final String attributeName = datos[0];
                final String name = datos[1];
                final double amount = Double.valueOf(datos[2]);
                final int operation = Integer.valueOf(datos[3]);
                final int uuidLeast = Integer.valueOf(datos[4]);
                final int uuidMost = Integer.valueOf(datos[5]);
                if (datos.length > 6) {
                    final String slot = datos[6];
                    atributo.setString("Slot", slot);
                }
                atributo.setString("AttributeName", attributeName);
                atributo.setString("Name", name);
                atributo.setDouble("Amount", amount);
                atributo.setInt("Operation", operation);
                atributo.setInt("UUIDLeast", uuidLeast);
                atributo.setInt("UUIDMost", uuidMost);
                attributesList.add((NBTBase)atributo);
            }
        }
        tag.set("AttributeModifiers", (NBTBase)attributesList);
        nuevoItem.setTag(tag);
        return CraftItemStack.asBukkitCopy(nuevoItem);
    }
    
    public void guardarAttributes(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_13_R2.ItemStack itemModificado = CraftItemStack.asNMSCopy(item);
        final NBTTagCompound itemTag = itemModificado.getTag();
        if (itemModificado.hasTag() && itemTag.hasKey("AttributeModifiers")) {
            final NBTTagList atributos = itemTag.getList("AttributeModifiers", 10);
            final List<String> atributosGuardados = new ArrayList<String>();
            for (int i = 0; i < atributos.size(); ++i) {
                final String attributeName = atributos.getCompound(i).getString("AttributeName");
                final String name = atributos.getCompound(i).getString("Name");
                final double amount = atributos.getCompound(i).getDouble("Amount");
                final int operation = atributos.getCompound(i).getInt("Operation");
                final int uuidLeast = atributos.getCompound(i).getInt("UUIDLeast");
                final int uuidMost = atributos.getCompound(i).getInt("UUIDMost");
                final String slot = atributos.getCompound(i).getString("Slot");
                final String juntos = String.valueOf(attributeName) + ";" + name + ";" + amount + ";" + operation + ";" + uuidLeast + ";" + uuidMost + ";" + slot;
                atributosGuardados.add(juntos);
            }
            config.set(String.valueOf(path) + ".attributes", (Object)atributosGuardados);
        }
    }
    
    public void guardarNBT(final ItemStack item, final String path, final FileConfiguration config) {
        final net.minecraft.server.v1_13_R2.ItemStack itemModificado = CraftItemStack.asNMSCopy(item);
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
        final net.minecraft.server.v1_13_R2.ItemStack nuevoItem = CraftItemStack.asNMSCopy(item);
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
