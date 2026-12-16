// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.util.Set;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.GsonWrapper;
import java.util.UUID;
import java.util.Deque;
import java.util.ArrayDeque;
import org.bukkit.block.BlockState;
import java.util.Map;
import org.bukkit.inventory.meta.ItemMeta;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ObjectCreator;
import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ClassWrapper;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ReflectionMethod;
import org.bukkit.entity.Entity;
import java.lang.reflect.Field;

public class NBTReflectionUtil
{
    private static Field field_unhandledTags;
    
    private NBTReflectionUtil() {
    }
    
    public static Object getNMSEntity(final Entity entity) {
        try {
            return ReflectionMethod.CRAFT_ENTITY_GET_HANDLE.run(ClassWrapper.CRAFT_ENTITY.getClazz().cast(entity), new Object[0]);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting the NMS Entity from a Bukkit Entity!", e);
        }
    }
    
    public static Object readNBT(final InputStream stream) {
        try {
            return ReflectionMethod.NBTFILE_READ.run(null, stream);
        }
        catch (final Exception e) {
            try {
                stream.close();
            }
            catch (final IOException ex) {}
            throw new NbtApiException("Exception while reading a NBT File!", e);
        }
    }
    
    public static Object writeNBT(final Object nbt, final OutputStream stream) {
        try {
            return ReflectionMethod.NBTFILE_WRITE.run(null, nbt, stream);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while writing NBT!", e);
        }
    }
    
    public static void writeApiNBT(final NBTCompound comp, final OutputStream stream) {
        try {
            Object nbttag = comp.getCompound();
            if (nbttag == null) {
                nbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
            }
            if (!valideCompound(comp)) {
                return;
            }
            final Object workingtag = gettoCompount(nbttag, comp);
            ReflectionMethod.NBTFILE_WRITE.run(null, workingtag, stream);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while writing NBT!", e);
        }
    }
    
    public static Object getItemRootNBTTagCompound(final Object nmsitem) {
        try {
            final Object answer = ReflectionMethod.NMSITEM_GETTAG.run(nmsitem, new Object[0]);
            return (answer != null) ? answer : ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting an Itemstack's NBTCompound!", e);
        }
    }
    
    public static Object convertNBTCompoundtoNMSItem(final NBTCompound nbtcompound) {
        try {
            final Object nmsComp = gettoCompount(nbtcompound.getCompound(), nbtcompound);
            if (MinecraftVersion.getVersion().getVersionId() >= MinecraftVersion.MC1_11_R1.getVersionId()) {
                return ObjectCreator.NMS_COMPOUNDFROMITEM.getInstance(nmsComp);
            }
            return ReflectionMethod.NMSITEM_CREATESTACK.run(null, nmsComp);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while converting NBTCompound to NMS ItemStack!", e);
        }
    }
    
    public static NBTContainer convertNMSItemtoNBTCompound(final Object nmsitem) {
        try {
            final Object answer = ReflectionMethod.NMSITEM_SAVE.run(nmsitem, ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]));
            return new NBTContainer(answer);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while converting NMS ItemStack to NBTCompound!", e);
        }
    }
    
    public static Map<String, Object> getUnhandledNBTTags(final ItemMeta meta) {
        try {
            return (Map)NBTReflectionUtil.field_unhandledTags.get(meta);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting unhandled tags from ItemMeta!", e);
        }
    }
    
    public static Object getEntityNBTTagCompound(final Object nmsEntity) {
        try {
            final Object nbt = ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz().newInstance();
            Object answer = ReflectionMethod.NMS_ENTITY_GET_NBT.run(nmsEntity, nbt);
            if (answer == null) {
                answer = nbt;
            }
            return answer;
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting NBTCompound from NMS Entity!", e);
        }
    }
    
    public static Object setEntityNBTTag(final Object nbtTag, final Object nmsEntity) {
        try {
            ReflectionMethod.NMS_ENTITY_SET_NBT.run(nmsEntity, nbtTag);
            return nmsEntity;
        }
        catch (final Exception ex) {
            throw new NbtApiException("Exception while setting the NBTCompound of an Entity", ex);
        }
    }
    
    public static Object getTileEntityNBTTagCompound(final BlockState tile) {
        try {
            final Object cworld = ClassWrapper.CRAFT_WORLD.getClazz().cast(tile.getWorld());
            final Object nmsworld = ReflectionMethod.CRAFT_WORLD_GET_HANDLE.run(cworld, new Object[0]);
            Object o = null;
            if (MinecraftVersion.getVersion() == MinecraftVersion.MC1_7_R4) {
                o = ReflectionMethod.NMS_WORLD_GET_TILEENTITY_1_7_10.run(nmsworld, tile.getX(), tile.getY(), tile.getZ());
            }
            else {
                final Object pos = ObjectCreator.NMS_BLOCKPOSITION.getInstance(tile.getX(), tile.getY(), tile.getZ());
                o = ReflectionMethod.NMS_WORLD_GET_TILEENTITY.run(nmsworld, pos);
            }
            Object answer = null;
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_18_R1)) {
                answer = ReflectionMethod.TILEENTITY_GET_NBT_1181.run(o, new Object[0]);
            }
            else {
                answer = ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz().newInstance();
                ReflectionMethod.TILEENTITY_GET_NBT.run(o, answer);
            }
            if (answer == null) {
                throw new NbtApiException("Unable to get NBTCompound from TileEntity! " + tile + " " + o);
            }
            return answer;
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting NBTCompound from TileEntity!", e);
        }
    }
    
    public static void setTileEntityNBTTagCompound(final BlockState tile, final Object comp) {
        try {
            final Object cworld = ClassWrapper.CRAFT_WORLD.getClazz().cast(tile.getWorld());
            final Object nmsworld = ReflectionMethod.CRAFT_WORLD_GET_HANDLE.run(cworld, new Object[0]);
            Object o = null;
            if (MinecraftVersion.getVersion() == MinecraftVersion.MC1_7_R4) {
                o = ReflectionMethod.NMS_WORLD_GET_TILEENTITY_1_7_10.run(nmsworld, tile.getX(), tile.getY(), tile.getZ());
            }
            else {
                final Object pos = ObjectCreator.NMS_BLOCKPOSITION.getInstance(tile.getX(), tile.getY(), tile.getZ());
                o = ReflectionMethod.NMS_WORLD_GET_TILEENTITY.run(nmsworld, pos);
            }
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
                ReflectionMethod.TILEENTITY_SET_NBT.run(o, comp);
            }
            else if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_16_R1)) {
                final Object blockData = ReflectionMethod.TILEENTITY_GET_BLOCKDATA.run(o, new Object[0]);
                ReflectionMethod.TILEENTITY_SET_NBT_LEGACY1161.run(o, blockData, comp);
            }
            else {
                ReflectionMethod.TILEENTITY_SET_NBT_LEGACY1151.run(o, comp);
            }
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while setting NBTData for a TileEntity!", e);
        }
    }
    
    public static Object getSubNBTTagCompound(final Object compound, final String name) {
        try {
            if (ReflectionMethod.COMPOUND_HAS_KEY.run(compound, name)) {
                return ReflectionMethod.COMPOUND_GET_COMPOUND.run(compound, name);
            }
            throw new NbtApiException("Tried getting invalide compound '" + name + "' from '" + compound + "'!");
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting NBT subcompounds!", e);
        }
    }
    
    public static void addNBTTagCompound(final NBTCompound comp, final String name) {
        if (name == null) {
            remove(comp, name);
            return;
        }
        Object nbttag = comp.getCompound();
        if (nbttag == null) {
            nbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            return;
        }
        final Object workingtag = gettoCompount(nbttag, comp);
        try {
            ReflectionMethod.COMPOUND_SET.run(workingtag, name, ClassWrapper.NMS_NBTTAGCOMPOUND.getClazz().newInstance());
            comp.setCompound(nbttag);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while adding a Compound!", e);
        }
    }
    
    public static Boolean valideCompound(final NBTCompound comp) {
        Object root = comp.getCompound();
        if (root == null) {
            root = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        return gettoCompount(root, comp) != null;
    }
    
    protected static Object gettoCompount(Object nbttag, NBTCompound comp) {
        final Deque<String> structure = new ArrayDeque<String>();
        while (comp.getParent() != null) {
            structure.add(comp.getName());
            comp = comp.getParent();
        }
        while (!structure.isEmpty()) {
            final String target = structure.pollLast();
            nbttag = getSubNBTTagCompound(nbttag, target);
            if (nbttag == null) {
                throw new NbtApiException("Unable to find tag '" + target + "' in " + nbttag);
            }
        }
        return nbttag;
    }
    
    public static void mergeOtherNBTCompound(final NBTCompound comp, final NBTCompound nbtcompoundSrc) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        Object rootnbttagSrc = nbtcompoundSrc.getCompound();
        if (rootnbttagSrc == null) {
            rootnbttagSrc = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(nbtcompoundSrc)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtagSrc = gettoCompount(rootnbttagSrc, nbtcompoundSrc);
        try {
            ReflectionMethod.COMPOUND_MERGE.run(workingtag, workingtagSrc);
            comp.setCompound(rootnbttag);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while merging two NBTCompounds!", e);
        }
    }
    
    public static String getContent(final NBTCompound comp, final String key) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        try {
            return ReflectionMethod.COMPOUND_GET.run(workingtag, key).toString();
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while getting the Content for key '" + key + "'!", e);
        }
    }
    
    public static void set(final NBTCompound comp, final String key, final Object val) {
        if (val == null) {
            remove(comp, key);
            return;
        }
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        try {
            ReflectionMethod.COMPOUND_SET.run(workingtag, key, val);
            comp.setCompound(rootnbttag);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while setting key '" + key + "' to '" + val + "'!", e);
        }
    }
    
    public static <T> NBTList<T> getList(final NBTCompound comp, final String key, final NBTType type, final Class<T> clazz) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            return null;
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        try {
            final Object nbt = ReflectionMethod.COMPOUND_GET_LIST.run(workingtag, key, type.getId());
            if (clazz == String.class) {
                return (NBTList<T>)new NBTStringList(comp, key, type, nbt);
            }
            if (clazz == NBTListCompound.class) {
                return (NBTList<T>)new NBTCompoundList(comp, key, type, nbt);
            }
            if (clazz == Integer.class) {
                return (NBTList<T>)new NBTIntegerList(comp, key, type, nbt);
            }
            if (clazz == Float.class) {
                return (NBTList<T>)new NBTFloatList(comp, key, type, nbt);
            }
            if (clazz == Double.class) {
                return (NBTList<T>)new NBTDoubleList(comp, key, type, nbt);
            }
            if (clazz == Long.class) {
                return (NBTList<T>)new NBTLongList(comp, key, type, nbt);
            }
            if (clazz == int[].class) {
                return (NBTList<T>)new NBTIntArrayList(comp, key, type, nbt);
            }
            if (clazz == UUID.class) {
                return (NBTList<T>)new NBTUUIDList(comp, key, type, nbt);
            }
            return null;
        }
        catch (final Exception ex) {
            throw new NbtApiException("Exception while getting a list with the type '" + type + "'!", ex);
        }
    }
    
    public static NBTType getListType(final NBTCompound comp, final String key) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            return null;
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        try {
            final Object nbt = ReflectionMethod.COMPOUND_GET.run(workingtag, key);
            String fieldname = "type";
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1)) {
                fieldname = "w";
            }
            final Field f = nbt.getClass().getDeclaredField(fieldname);
            f.setAccessible(true);
            return NBTType.valueOf(f.getByte(nbt));
        }
        catch (final Exception ex) {
            throw new NbtApiException("Exception while getting the list type!", ex);
        }
    }
    
    public static Object getEntry(final NBTCompound comp, final String key) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            return null;
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        try {
            final Object nbt = ReflectionMethod.COMPOUND_GET.run(workingtag, key);
            return nbt;
        }
        catch (final Exception ex) {
            throw new NbtApiException("Exception while getting an Entry!", ex);
        }
    }
    
    public static void setObject(final NBTCompound comp, final String key, final Object value) {
        if (!MinecraftVersion.hasGsonSupport()) {
            return;
        }
        try {
            final String json = GsonWrapper.getString(value);
            setData(comp, ReflectionMethod.COMPOUND_SET_STRING, key, json);
        }
        catch (final Exception e) {
            throw new NbtApiException("Exception while setting the Object '" + value + "'!", e);
        }
    }
    
    public static <T> T getObject(final NBTCompound comp, final String key, final Class<T> type) {
        if (!MinecraftVersion.hasGsonSupport()) {
            return null;
        }
        final String json = (String)getData(comp, ReflectionMethod.COMPOUND_GET_STRING, key);
        if (json == null) {
            return null;
        }
        return GsonWrapper.deserializeJson(json, type);
    }
    
    public static void remove(final NBTCompound comp, final String key) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            return;
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        ReflectionMethod.COMPOUND_REMOVE_KEY.run(workingtag, key);
        comp.setCompound(rootnbttag);
    }
    
    public static Set<String> getKeys(final NBTCompound comp) {
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        return (Set)ReflectionMethod.COMPOUND_GET_KEYS.run(workingtag, new Object[0]);
    }
    
    public static void setData(final NBTCompound comp, final ReflectionMethod type, final String key, final Object data) {
        if (data == null) {
            remove(comp, key);
            return;
        }
        Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            rootnbttag = ObjectCreator.NMS_NBTTAGCOMPOUND.getInstance(new Object[0]);
        }
        if (!valideCompound(comp)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        type.run(workingtag, key, data);
        comp.setCompound(rootnbttag);
    }
    
    public static Object getData(final NBTCompound comp, final ReflectionMethod type, final String key) {
        final Object rootnbttag = comp.getCompound();
        if (rootnbttag == null) {
            return null;
        }
        if (!valideCompound(comp)) {
            throw new NbtApiException("The Compound wasn't able to be linked back to the root!");
        }
        final Object workingtag = gettoCompount(rootnbttag, comp);
        return type.run(workingtag, key);
    }
    
    static {
        NBTReflectionUtil.field_unhandledTags = null;
        try {
            (NBTReflectionUtil.field_unhandledTags = ClassWrapper.CRAFT_METAITEM.getClazz().getDeclaredField("unhandledTags")).setAccessible(true);
        }
        catch (final NoSuchFieldException ex) {}
    }
}
