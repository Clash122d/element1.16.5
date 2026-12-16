// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item;

import com.saicone.rtag.util.EasyLookup;
import org.jetbrains.annotations.ApiStatus;
import java.util.Iterator;
import java.util.Optional;
import com.saicone.rtag.data.ComponentType;
import java.util.Map;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import com.saicone.rtag.data.DataComponent;
import org.bukkit.inventory.ItemStack;
import com.saicone.rtag.Rtag;
import com.saicone.rtag.util.ServerInstance;
import java.lang.invoke.MethodHandle;

public class ItemObject
{
    private static final Class<?> MC_ITEM;
    private static final Class<?> CRAFT_ITEM;
    private static final Object CUSTOM_DATA;
    private static final Object ITEM_REGISTRY;
    private static final MethodHandle newItem;
    private static final MethodHandle newCustomData;
    private static final MethodHandle newMinecraftKey;
    private static final MethodHandle save;
    private static final MethodHandle apply;
    private static final MethodHandle copy;
    private static final MethodHandle getItem;
    private static final MethodHandle getTag;
    private static final MethodHandle setItem;
    private static final MethodHandle setTag;
    private static final MethodHandle setCount;
    private static final MethodHandle newCraftItem;
    private static final MethodHandle getHandleField;
    private static final MethodHandle setHandleField;
    private static final MethodHandle getCraftStack;
    private static final MethodHandle asBukkitCopy;
    private static final MethodHandle asCraftMirror;
    private static final MethodHandle asNMSCopy;
    
    ItemObject() {
    }
    
    public static Object newItem(final Object compound) {
        try {
            if (ServerInstance.Release.COMPONENT) {
                return ItemObject.newItem.invoke(Rtag.getMinecraftRegistry(), compound).orElse(null);
            }
            return ItemObject.newItem.invoke(compound);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static ItemStack newCraftItem(final ItemStack item) {
        try {
            return ItemObject.newCraftItem.invoke(item);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot create CraftItemStack using ItemStack object", t);
        }
    }
    
    public static boolean isMinecraftItem(final Object object) {
        return ItemObject.MC_ITEM.isInstance(object);
    }
    
    public static boolean isCraftItem(final Object object) {
        return ItemObject.CRAFT_ITEM.isInstance(object);
    }
    
    public static boolean hasCustomData(final Object item) {
        if (ServerInstance.Release.COMPONENT) {
            return DataComponent.Holder.has(item, ItemObject.CUSTOM_DATA);
        }
        try {
            return ItemObject.getTag.invoke(item) != null;
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot get tag from Minecraft ItemStack", t);
        }
    }
    
    public static Object save(final Object item) {
        if (item == null) {
            return TagCompound.newTag();
        }
        try {
            if (ServerInstance.Release.COMPONENT) {
                return ItemObject.save.invoke(item, Rtag.getMinecraftRegistry());
            }
            return ItemObject.save.invoke(item, TagCompound.newTag());
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static void load(final Object item, final Object compound) {
        if (ServerInstance.Release.COMPONENT) {
            final Object id = TagCompound.get(compound, "id");
            if (id != null) {
                try {
                    final Object loadedItem = ItemObject.getItem.invoke(ItemObject.ITEM_REGISTRY, ItemObject.newMinecraftKey.invoke(TagBase.getValue(id)));
                    if (loadedItem != null) {
                        ItemObject.setItem.invoke(item, loadedItem);
                    }
                }
                catch (final Throwable t) {
                    throw new RuntimeException("Cannot set item id", t);
                }
            }
            final Object count = TagCompound.get(compound, "count");
            if (count != null) {
                try {
                    ItemObject.setCount.invoke(item, Integer.parseInt(String.valueOf(TagBase.getValue(count))));
                }
                catch (final Throwable t2) {
                    throw new RuntimeException("Cannot set item count", t2);
                }
            }
            final Object components = TagCompound.get(compound, "components");
            if (components != null) {
                final DataComponent.Builder<Optional<?>> builder = DataComponent.Patch.builder();
                for (final Map.Entry<String, Object> entry : TagCompound.getValue(components).entrySet()) {
                    final Object type = ComponentType.of(entry.getKey());
                    if (type != null) {
                        ComponentType.parseNbt(entry.getKey(), entry.getValue()).ifPresent(component -> builder.set(type, Optional.of(component)));
                    }
                }
                apply(item, builder.build());
            }
        }
        else {
            apply(item, compound);
        }
    }
    
    public static void loadHandle(final ItemStack item, final Object handle) {
        final ItemStack mirror = asCraftMirror(handle);
        if (mirror != null) {
            item.setType(mirror.getType());
            item.setAmount(mirror.getAmount());
            if (ServerInstance.Release.LEGACY) {
                item.setDurability(mirror.getDurability());
            }
            item.setItemMeta(mirror.getItemMeta());
        }
    }
    
    public static void apply(final Object item, final Object component) {
        try {
            ItemObject.apply.invoke(item, component);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object copy(final Object item) {
        if (ServerInstance.Release.COMPONENT) {
            try {
                return ItemObject.copy.invoke(item);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot copy the provided Minecraft ItemStack", t);
            }
        }
        return newItem(save(item));
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static Object[] getComponentPath(final Object... path) throws IndexOutOfBoundsException {
        return ItemData.getComponentPath(0, 0, path);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static Object[] getComponentPath(final int srcPos, final int destPos, final Object... src) throws IndexOutOfBoundsException {
        return ItemData.getComponentPath(srcPos, destPos, src);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static Object[] getTagPath(final Object... path) throws IndexOutOfBoundsException {
        return ItemData.getTagPath(1, 0, path);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static Object[] getTagPath(final int srcPos, final int destPos, final Object... src) throws IndexOutOfBoundsException {
        return ItemData.getTagPath(srcPos, destPos, src);
    }
    
    public static ItemStack getCraftStack(final ItemStack item) {
        if (ItemObject.getCraftStack != null) {
            try {
                return ItemObject.getCraftStack.invoke(item);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get CraftItemStack from ItemStack object", t);
            }
        }
        if (ItemObject.CRAFT_ITEM.isInstance(item)) {
            return item;
        }
        return null;
    }
    
    public static Object getHandle(final ItemStack item) {
        if (ItemObject.CRAFT_ITEM.isInstance(item)) {
            return getUncheckedHandle(item);
        }
        return asNMSCopy(item);
    }
    
    public static Object getUncheckedHandle(final ItemStack item) {
        try {
            return ItemObject.getHandleField.invoke(item);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public static Object getCustomDataTag(final Object item) {
        if (ServerInstance.Release.COMPONENT) {
            final Object customData = DataComponent.Holder.get(item, ItemObject.CUSTOM_DATA);
            if (customData == null) {
                return null;
            }
            try {
                return ItemObject.getTag.invoke(customData);
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot get tag from custom data component", t);
            }
        }
        try {
            return ItemObject.getTag.invoke(item);
        }
        catch (final Throwable t2) {
            throw new RuntimeException("Cannot get tag from Minecraft ItemStack", t2);
        }
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static Object getTag(final Object item) {
        return getCustomDataTag(item);
    }
    
    public static void setHandle(final ItemStack item, final Object handle) {
        if (ItemObject.CRAFT_ITEM.isInstance(item)) {
            try {
                ItemObject.setHandleField.invoke(item, handle);
                return;
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot set handle into CraftItemStack", t);
            }
        }
        final ItemStack copy = asBukkitCopy(handle);
        if (copy != null) {
            item.setType(copy.getType());
            item.setAmount(copy.getAmount());
            if (ServerInstance.Release.LEGACY) {
                item.setDurability(copy.getDurability());
            }
            item.setItemMeta(copy.getItemMeta());
        }
    }
    
    public static void setCustomDataTag(final Object item, final Object tag) {
        if (ServerInstance.Release.COMPONENT) {
            try {
                if (tag == null || TagCompound.getValue(tag).isEmpty()) {
                    DataComponent.MapPatch.remove(DataComponent.Holder.getComponents(item), ItemObject.CUSTOM_DATA);
                }
                else {
                    DataComponent.MapPatch.set(DataComponent.Holder.getComponents(item), ItemObject.CUSTOM_DATA, ItemObject.newCustomData.invoke(tag));
                }
                return;
            }
            catch (final Throwable t) {
                throw new RuntimeException("Cannot set custom data tag to Minecraft ItemStack", t);
            }
        }
        try {
            ItemObject.setTag.invoke(item, tag);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot set tag to Minecraft ItemStack", t);
        }
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
    public static void setTag(final Object item, final Object tag) {
        setCustomDataTag(item, tag);
    }
    
    public static ItemStack asBukkitCopy(final Object item) {
        try {
            return ItemObject.asBukkitCopy.invoke(item);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot convert Minecraft ItemStack into Bukkit ItemStack", t);
        }
    }
    
    public static ItemStack asCraftMirror(final Object item) {
        try {
            return ItemObject.asCraftMirror.invoke(item);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot convert Minecraft ItemStack into Bukkit ItemStack", t);
        }
    }
    
    public static Object asNMSCopy(final ItemStack item) {
        try {
            return ItemObject.asNMSCopy.invoke(item);
        }
        catch (final Throwable t) {
            throw new RuntimeException("Cannot convert Bukkit ItemStack into Minecraft ItemStack", t);
        }
    }
    
    static {
        MC_ITEM = EasyLookup.classById("ItemStack");
        CRAFT_ITEM = EasyLookup.classById("CraftItemStack");
        Object const$customData = null;
        Object const$item = null;
        MethodHandle new$ItemStack = null;
        MethodHandle new$CustomData = null;
        MethodHandle new$MinecraftKey = null;
        MethodHandle new$CraftItemStack = null;
        MethodHandle get$handle = null;
        MethodHandle set$handle = null;
        MethodHandle method$save = null;
        MethodHandle method$apply = null;
        MethodHandle method$copy = null;
        MethodHandle method$getItem = null;
        MethodHandle method$getTag = null;
        MethodHandle method$setItem = null;
        MethodHandle method$setTag = null;
        MethodHandle method$setCount = null;
        MethodHandle method$getCraftStack = null;
        MethodHandle method$asBukkitCopy = null;
        MethodHandle method$asNMSCopy = null;
        MethodHandle method$asCraftMirror = null;
        try {
            String registry$item = "h";
            String key$parse = "a";
            String createStack = "createStack";
            String save2 = "save";
            String apply2 = "c";
            String copy2 = "s";
            String getItem2 = "a";
            String getTag2 = "getTag";
            String setItem2 = "q";
            String setTag2 = "setTag";
            String setCount2 = "e";
            if (ServerInstance.Type.MOJANG_MAPPED) {
                registry$item = "ITEM";
                key$parse = "parse";
                getItem2 = "get";
                setItem2 = "item";
                if (ServerInstance.Release.COMPONENT) {
                    createStack = "parse";
                    save2 = "saveOptional";
                    apply2 = "applyComponentsAndValidate";
                    copy2 = "copy";
                    getTag2 = "tag";
                    setCount2 = "setCount";
                }
                else {
                    createStack = "of";
                    apply2 = "load";
                }
            }
            else if (ServerInstance.MAJOR_VERSION >= 11) {
                if (ServerInstance.Release.COMPONENT) {
                    apply2 = "a";
                    if (ServerInstance.MAJOR_VERSION >= 21) {
                        registry$item = "g";
                        if (ServerInstance.VERSION >= 21.02f) {
                            copy2 = "v";
                            setItem2 = "o";
                        }
                    }
                }
                else {
                    apply2 = "load";
                }
                if (ServerInstance.MAJOR_VERSION >= 13) {
                    createStack = "a";
                    if (ServerInstance.MAJOR_VERSION >= 18) {
                        save2 = "b";
                        setTag2 = "c";
                        if (ServerInstance.Release.COMPONENT) {
                            getTag2 = ((ServerInstance.DATA_VERSION >= 3839) ? "f" : "e");
                        }
                        else if (ServerInstance.MAJOR_VERSION >= 20) {
                            getTag2 = "v";
                        }
                        else if (ServerInstance.MAJOR_VERSION >= 19) {
                            getTag2 = "u";
                        }
                        else {
                            getTag2 = ((ServerInstance.RELEASE_VERSION >= 2) ? "t" : "s");
                        }
                    }
                }
            }
            if (ServerInstance.Release.COMPONENT) {
                EasyLookup.addNMSClass("core.RegistryBlocks", "DefaultedRegistry");
                const$customData = ComponentType.of("minecraft:custom_data");
                const$item = EasyLookup.classById("BuiltInRegistries").getDeclaredField(registry$item).get(null);
                EasyLookup.addNMSClass("world.item.component.CustomData");
                new$ItemStack = EasyLookup.staticMethod(ItemObject.MC_ITEM, createStack, Optional.class, "HolderLookup.Provider", "NBTBase");
                new$CustomData = EasyLookup.constructor("CustomData", "NBTTagCompound");
                if (ServerInstance.MAJOR_VERSION >= 21) {
                    new$MinecraftKey = EasyLookup.staticMethod("MinecraftKey", key$parse, "MinecraftKey", String.class);
                }
                else {
                    new$MinecraftKey = EasyLookup.constructor("MinecraftKey", String.class);
                }
                method$save = EasyLookup.method(ItemObject.MC_ITEM, save2, "NBTBase", "HolderLookup.Provider");
                method$apply = EasyLookup.method(ItemObject.MC_ITEM, apply2, Void.TYPE, "DataComponentPatch");
                method$copy = EasyLookup.method(ItemObject.MC_ITEM, copy2, ItemObject.MC_ITEM, new Object[0]);
                method$getItem = EasyLookup.method("RegistryBlocks", getItem2, Object.class, "MinecraftKey");
                method$getTag = EasyLookup.unreflectGetter("CustomData", getTag2);
                method$setItem = EasyLookup.unreflectSetter(ItemObject.MC_ITEM, setItem2);
                method$setCount = EasyLookup.method(ItemObject.MC_ITEM, setCount2, Void.TYPE, Integer.TYPE);
            }
            else {
                if (ServerInstance.MAJOR_VERSION >= 13 || ServerInstance.MAJOR_VERSION <= 10) {
                    new$ItemStack = EasyLookup.staticMethod(ItemObject.MC_ITEM, createStack, "ItemStack", "NBTTagCompound");
                }
                else {
                    new$ItemStack = EasyLookup.constructor(ItemObject.MC_ITEM, "NBTTagCompound");
                }
                method$save = EasyLookup.method(ItemObject.MC_ITEM, save2, "NBTTagCompound", "NBTTagCompound");
                method$apply = EasyLookup.method(ItemObject.MC_ITEM, apply2, Void.TYPE, "NBTTagCompound");
                method$getTag = EasyLookup.method(ItemObject.MC_ITEM, getTag2, "NBTTagCompound", new Object[0]);
                method$setTag = EasyLookup.method(ItemObject.MC_ITEM, setTag2, Void.TYPE, "NBTTagCompound");
            }
            new$CraftItemStack = EasyLookup.constructor(ItemObject.CRAFT_ITEM, ItemStack.class);
            get$handle = EasyLookup.getter(ItemObject.CRAFT_ITEM, "handle", ItemObject.MC_ITEM);
            set$handle = EasyLookup.setter(ItemObject.CRAFT_ITEM, "handle", ItemObject.MC_ITEM);
            if (ServerInstance.Platform.PAPER && ServerInstance.MAJOR_VERSION >= 21) {
                method$getCraftStack = EasyLookup.method(ItemObject.CRAFT_ITEM, "getCraftStack", ItemObject.CRAFT_ITEM, ItemStack.class);
            }
            method$asBukkitCopy = EasyLookup.staticMethod(ItemObject.CRAFT_ITEM, "asBukkitCopy", ItemStack.class, "ItemStack");
            method$asCraftMirror = EasyLookup.staticMethod(ItemObject.CRAFT_ITEM, "asCraftMirror", ItemObject.CRAFT_ITEM, "ItemStack");
            method$asNMSCopy = EasyLookup.staticMethod(ItemObject.CRAFT_ITEM, "asNMSCopy", "ItemStack", ItemStack.class);
        }
        catch (final NoSuchMethodException | IllegalAccessException | NoSuchFieldException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        CUSTOM_DATA = const$customData;
        ITEM_REGISTRY = const$item;
        newItem = new$ItemStack;
        newCustomData = new$CustomData;
        newMinecraftKey = new$MinecraftKey;
        save = method$save;
        apply = method$apply;
        copy = method$copy;
        getItem = method$getItem;
        getTag = method$getTag;
        setItem = method$setItem;
        setTag = method$setTag;
        setCount = method$setCount;
        newCraftItem = new$CraftItemStack;
        getHandleField = get$handle;
        setHandleField = set$handle;
        getCraftStack = method$getCraftStack;
        asBukkitCopy = method$asBukkitCopy;
        asCraftMirror = method$asCraftMirror;
        asNMSCopy = method$asNMSCopy;
    }
}
