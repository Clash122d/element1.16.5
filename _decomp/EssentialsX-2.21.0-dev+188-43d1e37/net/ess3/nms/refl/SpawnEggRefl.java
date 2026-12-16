// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.EntityType;

public class SpawnEggRefl
{
    private EntityType type;
    
    public SpawnEggRefl(final EntityType type) {
        this.type = type;
    }
    
    public static SpawnEggRefl fromItemStack(final ItemStack item) throws Exception {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (item.getType() != Material.MONSTER_EGG) {
            throw new IllegalArgumentException("Item is not a monster egg");
        }
        final Class<?> NMSItemStackClass = ReflUtil.getNMSClass("ItemStack");
        final Class<?> craftItemStackClass = ReflUtil.getOBCClass("inventory.CraftItemStack");
        final Method asNMSCopyMethod = ReflUtil.getMethodCached(craftItemStackClass, "asNMSCopy", ItemStack.class);
        final Object stack = asNMSCopyMethod.invoke(null, item);
        final Object tagCompound = ReflUtil.getMethodCached(NMSItemStackClass, "getTag").invoke(stack, new Object[0]);
        if (tagCompound == null) {
            throw new IllegalArgumentException("Item is lacking tag compound");
        }
        final Method tagGetCompound = ReflUtil.getMethodCached(tagCompound.getClass(), "getCompound", String.class);
        final Object entityTag = tagGetCompound.invoke(tagCompound, "EntityTag");
        final Method tagGetString = ReflUtil.getMethodCached(entityTag.getClass(), "getString", String.class);
        String idString = (String)tagGetString.invoke(entityTag, "id");
        if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_11_R1)) {
            idString = idString.split("minecraft:")[1];
        }
        final EntityType type = EntityType.fromName(idString);
        if (type != null) {
            return new SpawnEggRefl(type);
        }
        throw new IllegalArgumentException("Unable to parse type from item");
    }
    
    public EntityType getSpawnedType() {
        return this.type;
    }
    
    public void setSpawnedType(final EntityType type) {
        if (type.isAlive()) {
            this.type = type;
        }
    }
    
    @Override
    public String toString() {
        return "SPAWN EGG{" + this.getSpawnedType() + "}";
    }
    
    public ItemStack toItemStack() throws Exception {
        return this.toItemStack(1);
    }
    
    public ItemStack toItemStack(final int amount) throws Exception {
        final ItemStack item = new ItemStack(Material.MONSTER_EGG, amount);
        final Class<?> craftItemStackClass = ReflUtil.getOBCClass("inventory.CraftItemStack");
        final Method asNMSCopyMethod = ReflUtil.getMethodCached(craftItemStackClass, "asNMSCopy", ItemStack.class);
        final Class<?> NMSItemStackClass = ReflUtil.getNMSClass("ItemStack");
        final Object stack = asNMSCopyMethod.invoke(null, item);
        Object tagCompound = ReflUtil.getMethodCached(NMSItemStackClass, "getTag").invoke(stack, new Object[0]);
        final Class<?> NBTTagCompoundClass = ReflUtil.getNMSClass("NBTTagCompound");
        final Constructor<?> NBTTagCompoundConstructor = ReflUtil.getConstructorCached(NBTTagCompoundClass);
        if (tagCompound == null) {
            tagCompound = NBTTagCompoundConstructor.newInstance(new Object[0]);
        }
        final Object id = NBTTagCompoundConstructor.newInstance(new Object[0]);
        final Method tagSetString = ReflUtil.getMethodCached(NBTTagCompoundClass, "setString", String.class, String.class);
        String idString = this.type.getName();
        if (ReflUtil.getNmsVersionObject().isHigherThanOrEqualTo(ReflUtil.V1_11_R1)) {
            idString = "minecraft:" + idString;
        }
        tagSetString.invoke(id, "id", idString);
        final Method tagSetTag = ReflUtil.getMethodCached(NBTTagCompoundClass, "set", String.class, NBTTagCompoundClass.getSuperclass());
        tagSetTag.invoke(tagCompound, "EntityTag", id);
        final Method stackSetTag = ReflUtil.getMethodCached(NMSItemStackClass, "setTag", NBTTagCompoundClass);
        stackSetTag.invoke(stack, tagCompound);
        final Method asBukkitCopyMethod = ReflUtil.getMethodCached(craftItemStackClass, "asBukkitCopy", NMSItemStackClass);
        return (ItemStack)asBukkitCopyMethod.invoke(null, stack);
    }
}
