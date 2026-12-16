// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import org.bukkit.inventory.ItemStack;
import java.lang.reflect.Field;
import java.lang.invoke.MethodType;
import net.ess3.nms.refl.ReflUtil;
import java.lang.invoke.MethodHandles;
import java.util.Locale;
import org.bukkit.plugin.Plugin;
import java.lang.invoke.MethodHandle;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.PersistentDataProvider;

@ProviderData(description = "Reflection Persistent Data Container Provider")
public class ReflPersistentDataProvider implements PersistentDataProvider
{
    private static final String PDC_ROOT_TAG = "PublicBukkitValues";
    private static final String ROOT_TAG = "tag";
    private final String namespace;
    private final MethodHandle itemHandleGetterHandle;
    private final MethodHandle getTagHandle;
    private final MethodHandle tagSetterHandle;
    private final MethodHandle newCompoundHandle;
    private final MethodHandle getCompoundHandle;
    private final MethodHandle setCompoundHandle;
    private final MethodHandle setStringHandle;
    private final MethodHandle removeHandle;
    private final MethodHandle getStringHandle;
    
    public ReflPersistentDataProvider(final Plugin plugin) {
        this.namespace = plugin.getName().toLowerCase(Locale.ROOT);
        MethodHandle itemHandleGetterHandle = null;
        MethodHandle getTagHandle = null;
        MethodHandle tagSetterHandle = null;
        MethodHandle newCompoundHandle = null;
        MethodHandle getCompoundHandle = null;
        MethodHandle setCompoundHandle = null;
        MethodHandle setStringHandle = null;
        MethodHandle removeHandle = null;
        MethodHandle getStringHandle = null;
        try {
            final MethodHandles.Lookup lookup = MethodHandles.lookup();
            final Field handleGetter = ReflUtil.getOBCClass("inventory.CraftItemStack").getDeclaredField("handle");
            handleGetter.setAccessible(true);
            itemHandleGetterHandle = lookup.unreflectGetter(handleGetter);
            final Field tagSetter = ReflUtil.getNMSClass("ItemStack").getDeclaredField("tag");
            tagSetter.setAccessible(true);
            tagSetterHandle = lookup.unreflectSetter(tagSetter);
            getTagHandle = lookup.findVirtual(ReflUtil.getNMSClass("ItemStack"), "getTag", MethodType.methodType(ReflUtil.getNMSClass("NBTTagCompound")));
            newCompoundHandle = lookup.findConstructor(ReflUtil.getNMSClass("NBTTagCompound"), MethodType.methodType(Void.TYPE));
            getCompoundHandle = lookup.findVirtual(ReflUtil.getNMSClass("NBTTagCompound"), "getCompound", MethodType.methodType(ReflUtil.getNMSClass("NBTTagCompound"), String.class));
            setCompoundHandle = lookup.findVirtual(ReflUtil.getNMSClass("NBTTagCompound"), "set", MethodType.methodType(Void.TYPE, String.class, ReflUtil.getNMSClass("NBTBase")));
            setStringHandle = lookup.findVirtual(ReflUtil.getNMSClass("NBTTagCompound"), "setString", MethodType.methodType(Void.TYPE, String.class, String.class));
            removeHandle = lookup.findVirtual(ReflUtil.getNMSClass("NBTTagCompound"), "remove", MethodType.methodType(Void.TYPE, String.class));
            getStringHandle = lookup.findVirtual(ReflUtil.getNMSClass("NBTTagCompound"), "getString", MethodType.methodType(String.class, String.class));
        }
        catch (final NoSuchFieldException | IllegalAccessException | NoSuchMethodException e) {
            e.printStackTrace();
        }
        this.itemHandleGetterHandle = itemHandleGetterHandle;
        this.getTagHandle = getTagHandle;
        this.tagSetterHandle = tagSetterHandle;
        this.newCompoundHandle = newCompoundHandle;
        this.getCompoundHandle = getCompoundHandle;
        this.setCompoundHandle = setCompoundHandle;
        this.setStringHandle = setStringHandle;
        this.removeHandle = removeHandle;
        this.getStringHandle = getStringHandle;
    }
    
    private String getPersistentString(final ItemStack itemStack, final String key) throws Throwable {
        final Object nmsItem = this.itemHandleGetterHandle.invoke(itemStack);
        final Object itemRootTag = this.getTagHandle.invoke(nmsItem);
        if (itemRootTag == null) {
            return null;
        }
        final Object tagCompound = this.getCompoundHandle.invoke(itemRootTag, "tag");
        final Object publicBukkitValuesCompound = this.getCompoundHandle.invoke(tagCompound, "PublicBukkitValues");
        return this.getStringHandle.invoke(publicBukkitValuesCompound, key);
    }
    
    private void setPersistentString(final ItemStack itemStack, final String key, final String value) throws Throwable {
        final Object nmsItem = this.itemHandleGetterHandle.invoke(itemStack);
        Object itemRootTag = this.getTagHandle.invoke(nmsItem);
        if (itemRootTag == null) {
            itemRootTag = this.newCompoundHandle.invoke();
            this.tagSetterHandle.invoke(nmsItem, itemRootTag);
        }
        final Object tagCompound = this.getCompoundHandle.invoke(itemRootTag, "tag");
        final Object publicBukkitValuesCompound = this.getCompoundHandle.invoke(tagCompound, "PublicBukkitValues");
        if (value == null) {
            this.removeHandle.invoke(publicBukkitValuesCompound, key);
        }
        else {
            this.setStringHandle.invoke(publicBukkitValuesCompound, key, value);
        }
        this.setCompoundHandle.invoke(tagCompound, "PublicBukkitValues", publicBukkitValuesCompound);
        this.setCompoundHandle.invoke(itemRootTag, "tag", tagCompound);
    }
    
    @Override
    public void set(final ItemStack itemStack, final String key, final String value) {
        try {
            this.setPersistentString(itemStack, this.namespace + ":" + key, value);
        }
        catch (final Throwable t) {}
    }
    
    @Override
    public String getString(final ItemStack itemStack, final String key) {
        try {
            return this.getPersistentString(itemStack, this.namespace + ":" + key);
        }
        catch (final Throwable ignored) {
            return null;
        }
    }
    
    @Override
    public void remove(final ItemStack itemStack, final String key) {
        try {
            this.setPersistentString(itemStack, this.namespace + ":" + key, null);
        }
        catch (final Throwable t) {}
    }
}
