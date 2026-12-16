// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings;

import java.util.logging.Level;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;

public enum ClassWrapper
{
    CRAFT_ITEMSTACK(PackageWrapper.CRAFTBUKKIT, "inventory.CraftItemStack", (MinecraftVersion)null, (MinecraftVersion)null), 
    CRAFT_METAITEM(PackageWrapper.CRAFTBUKKIT, "inventory.CraftMetaItem", (MinecraftVersion)null, (MinecraftVersion)null), 
    CRAFT_ENTITY(PackageWrapper.CRAFTBUKKIT, "entity.CraftEntity", (MinecraftVersion)null, (MinecraftVersion)null), 
    CRAFT_WORLD(PackageWrapper.CRAFTBUKKIT, "CraftWorld", (MinecraftVersion)null, (MinecraftVersion)null), 
    CRAFT_PERSISTENTDATACONTAINER(PackageWrapper.CRAFTBUKKIT, "persistence.CraftPersistentDataContainer", MinecraftVersion.MC1_14_R1, (MinecraftVersion)null), 
    NMS_NBTBASE(PackageWrapper.NMS, "NBTBase", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.Tag"), 
    NMS_NBTTAGSTRING(PackageWrapper.NMS, "NBTTagString", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.StringTag"), 
    NMS_NBTTAGINT(PackageWrapper.NMS, "NBTTagInt", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.IntTag"), 
    NMS_NBTTAGINTARRAY(PackageWrapper.NMS, "NBTTagIntArray", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.IntArrayTag"), 
    NMS_NBTTAGFLOAT(PackageWrapper.NMS, "NBTTagFloat", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.FloatTag"), 
    NMS_NBTTAGDOUBLE(PackageWrapper.NMS, "NBTTagDouble", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.DoubleTag"), 
    NMS_NBTTAGLONG(PackageWrapper.NMS, "NBTTagLong", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.LongTag"), 
    NMS_ITEMSTACK(PackageWrapper.NMS, "ItemStack", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.world.item", "net.minecraft.world.item.ItemStack"), 
    NMS_NBTTAGCOMPOUND(PackageWrapper.NMS, "NBTTagCompound", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.CompoundTag"), 
    NMS_NBTTAGLIST(PackageWrapper.NMS, "NBTTagList", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.ListTag"), 
    NMS_NBTCOMPRESSEDSTREAMTOOLS(PackageWrapper.NMS, "NBTCompressedStreamTools", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.NbtIo"), 
    NMS_MOJANGSONPARSER(PackageWrapper.NMS, "MojangsonParser", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.TagParser"), 
    NMS_TILEENTITY(PackageWrapper.NMS, "TileEntity", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.world.level.block.entity", "net.minecraft.world.level.block.entity.BlockEntity"), 
    NMS_BLOCKPOSITION(PackageWrapper.NMS, "BlockPosition", MinecraftVersion.MC1_8_R3, (MinecraftVersion)null, "net.minecraft.core", "net.minecraft.core.BlockPos"), 
    NMS_WORLDSERVER(PackageWrapper.NMS, "WorldServer", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.server.level", "net.minecraft.server.level.ServerLevel"), 
    NMS_MINECRAFTSERVER(PackageWrapper.NMS, "MinecraftServer", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.server", "net.minecraft.server.MinecraftServer"), 
    NMS_WORLD(PackageWrapper.NMS, "World", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.world.level", "net.minecraft.world.level.Level"), 
    NMS_ENTITY(PackageWrapper.NMS, "Entity", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.world.entity", "net.minecraft.world.entity.Entity"), 
    NMS_ENTITYTYPES(PackageWrapper.NMS, "EntityTypes", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.world.entity", "net.minecraft.world.entity.EntityType"), 
    NMS_REGISTRYSIMPLE(PackageWrapper.NMS, "RegistrySimple", MinecraftVersion.MC1_11_R1, MinecraftVersion.MC1_12_R1), 
    NMS_REGISTRYMATERIALS(PackageWrapper.NMS, "RegistryMaterials", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.core", "net.minecraft.core.MappedRegistry"), 
    NMS_IREGISTRY(PackageWrapper.NMS, "IRegistry", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.core", "net.minecraft.core.Registry"), 
    NMS_MINECRAFTKEY(PackageWrapper.NMS, "MinecraftKey", MinecraftVersion.MC1_8_R3, (MinecraftVersion)null, "net.minecraft.resources", "net.minecraft.resources.ResourceKey"), 
    NMS_GAMEPROFILESERIALIZER(PackageWrapper.NMS, "GameProfileSerializer", (MinecraftVersion)null, (MinecraftVersion)null, "net.minecraft.nbt", "net.minecraft.nbt.NbtUtils"), 
    NMS_IBLOCKDATA(PackageWrapper.NMS, "IBlockData", MinecraftVersion.MC1_8_R3, (MinecraftVersion)null, "net.minecraft.world.level.block.state", "net.minecraft.world.level.block.state.BlockState"), 
    GAMEPROFILE(PackageWrapper.NONE, "com.mojang.authlib.GameProfile", MinecraftVersion.MC1_8_R3, (MinecraftVersion)null);
    
    private Class<?> clazz;
    private boolean enabled;
    private final String mojangName;
    
    private ClassWrapper(final PackageWrapper packageId, final String clazzName, final MinecraftVersion from, final MinecraftVersion to) {
        this(packageId, clazzName, from, to, null, null);
    }
    
    private ClassWrapper(final PackageWrapper packageId, String clazzName, final MinecraftVersion from, final MinecraftVersion to, final String mojangMap, final String mojangName) {
        this.enabled = false;
        this.mojangName = mojangName;
        if (from != null && MinecraftVersion.getVersion().getVersionId() < from.getVersionId()) {
            return;
        }
        if (to != null && MinecraftVersion.getVersion().getVersionId() > to.getVersionId()) {
            return;
        }
        this.enabled = true;
        try {
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_17_R1) && mojangMap != null) {
                this.clazz = Class.forName(mojangMap + "." + clazzName);
            }
            else if (packageId == PackageWrapper.NONE) {
                this.clazz = Class.forName(clazzName);
            }
            else if (MinecraftVersion.isForgePresent() && MinecraftVersion.getVersion() == MinecraftVersion.MC1_7_R4 && Forge1710Mappings.getClassMappings().get(this.name()) != null) {
                this.clazz = Class.forName(clazzName = Forge1710Mappings.getClassMappings().get(this.name()));
            }
            else {
                final String version = MinecraftVersion.getVersion().getPackageName();
                this.clazz = Class.forName(packageId.getUri() + "." + version + "." + clazzName);
            }
        }
        catch (final Throwable ex) {
            MinecraftVersion.getLogger().log(Level.WARNING, "[NBTAPI] Error while trying to resolve the class '" + clazzName + "'!", ex);
        }
    }
    
    public Class<?> getClazz() {
        return this.clazz;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public String getMojangName() {
        return this.mojangName;
    }
}
