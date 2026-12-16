// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import net.minecraft.server.v1_8_R3.ChatMessage;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_8_R3.CraftServer;
import java.util.UUID;
import net.minecraft.server.v1_8_R3.WorldServer;
import net.minecraft.server.v1_8_R3.PacketPlayOutNamedSoundEffect;
import net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityWeather;
import net.minecraft.server.v1_8_R3.EntityLightning;
import org.bukkit.Material;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import net.minecraft.server.v1_8_R3.PacketPlayOutCollect;
import net.minecraft.server.v1_8_R3.ItemSign;
import net.minecraft.server.v1_8_R3.ItemCarrotStick;
import net.minecraft.server.v1_8_R3.Items;
import net.minecraft.server.v1_8_R3.ItemFishingRod;
import net.minecraft.server.v1_8_R3.ItemBow;
import net.minecraft.server.v1_8_R3.ItemPickaxe;
import net.minecraft.server.v1_8_R3.ItemHoe;
import net.minecraft.server.v1_8_R3.ItemSpade;
import net.minecraft.server.v1_8_R3.ItemAxe;
import net.minecraft.server.v1_8_R3.ItemSword;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.minecraft.server.v1_8_R3.EntityHuman;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import net.minecraft.server.v1_8_R3.EntityZombie;
import net.minecraft.server.v1_8_R3.PathfinderGoal;
import net.minecraft.server.v1_8_R3.EntityCreature;
import net.minecraft.server.v1_8_R3.PathfinderGoalMeleeAttack;
import de.Keyle.MyPet.compat.v1_8_R3.entity.EntityMyPet;
import net.minecraft.server.v1_8_R3.PathfinderGoalSelector;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftZombie;
import org.bukkit.entity.Zombie;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_8_R3.PacketPlayOutChat;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.server.v1_8_R3.NBTBase;
import de.Keyle.MyPet.compat.v1_8_R3.util.inventory.ItemStackNBTConverter;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import de.Keyle.MyPet.util.nbt.TagCompound;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.Entity;
import net.minecraft.server.v1_8_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftMagicNumbers;
import net.minecraft.server.v1_8_R3.MathHelper;
import org.bukkit.craftbukkit.v1_8_R3.util.UnsafeList;
import java.util.List;
import net.minecraft.server.v1_8_R3.World;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.EntityLiving;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import java.util.Iterator;
import net.minecraft.server.v1_8_R3.Packet;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_8_R3.PacketPlayOutWorldParticles;
import org.apache.commons.lang.Validate;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_8_R3")
public class PlatformHelper extends de.Keyle.MyPet.api.PlatformHelper
{
    private static Field goalSelectorField;
    
    @Override
    public void playParticleEffect(final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        final EnumParticle effect = EnumParticle.valueOf(effectName);
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        final int[] intData = (data != null) ? data.get() : new int[0];
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(effect, false, (float)location.getX(), (float)location.getY(), (float)location.getZ(), offsetX, offsetY, offsetZ, speed, count, intData);
        radius *= radius;
        for (final Player player : location.getWorld().getPlayers()) {
            if ((int)MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packet);
            }
        }
    }
    
    @Override
    public void playParticleEffect(final Player player, final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        final EnumParticle effect = EnumParticle.valueOf(effectName);
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        final int[] intData = (data != null) ? data.get() : new int[0];
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(effect, false, (float)location.getX(), (float)location.getY(), (float)location.getZ(), offsetX, offsetY, offsetZ, speed, count, intData);
        radius *= radius;
        if ((int)MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packet);
        }
    }
    
    @Override
    public boolean canSpawn(final Location loc, final MyPetMinecraftEntity entity) {
        return this.canSpawn(loc, ((EntityLiving)entity).getBoundingBox());
    }
    
    public Boolean canSpawn(final Location loc, final AxisAlignedBB bb) {
        final World mcWorld = (World)((CraftWorld)loc.getWorld()).getHandle();
        return this.getBlockBBsInBB(loc.getWorld(), bb).isEmpty() && !mcWorld.containsLiquid(bb);
    }
    
    public List getBlockBBsInBB(final org.bukkit.World world, final AxisAlignedBB axisalignedbb) {
        final UnsafeList unsafeList = new UnsafeList();
        final int minX = MathHelper.floor(axisalignedbb.a);
        final int maxX = MathHelper.floor(axisalignedbb.d + 1.0);
        final int minY = MathHelper.floor(axisalignedbb.b);
        final int maxY = MathHelper.floor(axisalignedbb.e + 1.0);
        final int minZ = MathHelper.floor(axisalignedbb.c);
        final int maxZ = MathHelper.floor(axisalignedbb.f + 1.0);
        for (int x = minX; x <= maxX; ++x) {
            for (int z = minZ; z <= maxZ; ++z) {
                if (world.isChunkLoaded(x >> 4, z >> 4)) {
                    for (int y = minY - 1; y <= maxY; ++y) {
                        final Block block = CraftMagicNumbers.getBlock(world.getBlockAt(x, y, z));
                        if (block != null && block.getMaterial().isSolid()) {
                            block.a((World)((CraftWorld)world).getHandle(), new BlockPosition(x, y, z), block.getBlockData(), axisalignedbb, (List)unsafeList, (Entity)null);
                        }
                    }
                }
            }
        }
        return (List)unsafeList;
    }
    
    @Override
    public String getPlayerLanguage(final Player player) {
        if (!(player instanceof CraftPlayer)) {
            return "en_US";
        }
        final EntityPlayer entityPlayer = ((CraftPlayer)player).getHandle();
        try {
            final Field field = entityPlayer.getClass().getDeclaredField("locale");
            final String lang = field.get(entityPlayer).toString();
            if (lang == null) {
                return "en_US";
            }
            return lang;
        }
        catch (final Exception e) {
            return "en_US";
        }
    }
    
    @Override
    public TagCompound entityToTag(final org.bukkit.entity.Entity bukkitEntity) {
        final Entity entity = ((CraftEntity)bukkitEntity).getHandle();
        final NBTTagCompound vanillaNBT = new NBTTagCompound();
        entity.e(vanillaNBT);
        return (TagCompound)ItemStackNBTConverter.vanillaCompoundToCompound((NBTBase)vanillaNBT);
    }
    
    @Override
    public void applyTagToEntity(final TagCompound tag, final org.bukkit.entity.Entity bukkitEntity) {
        final Entity entity = ((CraftEntity)bukkitEntity).getHandle();
        final NBTTagCompound vanillaNBT = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(tag);
        entity.f(vanillaNBT);
    }
    
    @Override
    public TagCompound itemStackToCompund(final ItemStack itemStack) {
        return ItemStackNBTConverter.itemStackToCompound(itemStack);
    }
    
    @Override
    public ItemStack compundToItemStack(final TagCompound compound) {
        return CraftItemStack.asBukkitCopy(ItemStackNBTConverter.compoundToItemStack(compound));
    }
    
    @Override
    public void sendMessageRaw(final Player player, final String message) {
        if (player instanceof CraftPlayer) {
            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutChat(IChatBaseComponent.ChatSerializer.a(message)));
        }
    }
    
    @Override
    public void sendMessageActionBar(final Player player, final String message) {
        if (player instanceof CraftPlayer) {
            final IChatBaseComponent cbc = IChatBaseComponent.ChatSerializer.a("{\"text\": \"" + Util.escapeJsonString(message) + "\"}");
            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutChat(cbc, (byte)2));
        }
    }
    
    @Override
    public void addZombieTargetGoal(final Zombie zombie) {
        final EntityZombie ez = ((CraftZombie)zombie).getHandle();
        if (PlatformHelper.goalSelectorField != null) {
            try {
                final PathfinderGoalSelector pgs = (PathfinderGoalSelector)PlatformHelper.goalSelectorField.get(ez);
                pgs.a(3, (PathfinderGoal)new PathfinderGoalMeleeAttack((EntityCreature)ez, (Class)EntityMyPet.class, 1.0, true));
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public boolean comparePlayerWithEntity(final MyPetPlayer player, final Object obj) {
        if (obj instanceof EntityHuman && player != null && player.getPlayer() != null) {
            final EntityHuman entityHuman = (EntityHuman)obj;
            return player.getPlayer().getUniqueId().equals(entityHuman.getUniqueID());
        }
        return false;
    }
    
    @Override
    public boolean isEquipment(final ItemStack itemStack) {
        final net.minecraft.server.v1_8_R3.ItemStack itemstack = CraftItemStack.asNMSCopy(itemStack);
        final int slot = EntityInsentient.c(itemstack);
        return slot != 0 || itemstack.getItem() instanceof ItemSword || itemstack.getItem() instanceof ItemAxe || itemstack.getItem() instanceof ItemSpade || itemstack.getItem() instanceof ItemHoe || itemstack.getItem() instanceof ItemPickaxe || itemstack.getItem() instanceof ItemBow || itemstack.getItem() instanceof ItemFishingRod || itemstack.getItem() == Items.COMPASS || itemstack.getItem() == Items.CLOCK || itemstack.getItem() instanceof ItemCarrotStick || itemstack.getItem() instanceof ItemSign;
    }
    
    @Override
    public String getVanillaName(final ItemStack bukkitItemStack) {
        final net.minecraft.server.v1_8_R3.ItemStack itemStack = CraftItemStack.asNMSCopy(bukkitItemStack);
        return itemStack.getItem().e_(itemStack) + ".name";
    }
    
    @Override
    public void doPickupAnimation(final org.bukkit.entity.Entity entity, final org.bukkit.entity.Entity target) {
        for (final org.bukkit.entity.Entity p : target.getNearbyEntities(10.0, 10.0, 10.0)) {
            if (p instanceof Player) {
                ((CraftPlayer)p).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutCollect(target.getEntityId(), entity.getEntityId()));
            }
        }
    }
    
    @Override
    public org.bukkit.entity.Entity getEntity(final int id, final org.bukkit.World world) {
        final Entity e = ((CraftWorld)world).getHandle().a(id);
        return (org.bukkit.entity.Entity)((e != null) ? e.getBukkitEntity() : null);
    }
    
    public ItemStack asBukkitItemStack(final net.minecraft.server.v1_8_R3.ItemStack itemStack) {
        return CraftItemStack.asBukkitCopy(itemStack);
    }
    
    public net.minecraft.server.v1_8_R3.ItemStack asNmsItemStack(final ItemStack itemStack) {
        return CraftItemStack.asNMSCopy(itemStack);
    }
    
    public World getWorldNMS(final org.bukkit.World world) {
        return (World)((CraftWorld)world).getHandle();
    }
    
    @Override
    public Material getMaterial(final MaterialHolder materialHolder) {
        Material mat = Material.getMaterial(materialHolder.getLegacyId().getId());
        if (mat == null) {
            mat = Material.matchMaterial(materialHolder.getLegacyName().getName());
        }
        return mat;
    }
    
    @Override
    public void strikeLightning(final Location loc, final float distance) {
        final WorldServer world = ((CraftWorld)loc.getWorld()).getHandle();
        final EntityLightning lightning = new EntityLightning((World)world, loc.getX(), loc.getY(), loc.getZ(), true);
        world.getServer().getServer().getPlayerList().sendPacketNearby((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.dimension, (Packet)new PacketPlayOutSpawnEntityWeather((Entity)lightning));
        world.getServer().getServer().getPlayerList().sendPacketNearby((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.dimension, (Packet)new PacketPlayOutNamedSoundEffect("ambient.weather.thunder", loc.getX(), loc.getY(), loc.getZ(), distance, 1.0f));
    }
    
    @Override
    public org.bukkit.entity.Entity getEntityByUUID(final UUID uuid) {
        final Entity e = ((CraftServer)Bukkit.getServer()).getServer().a(uuid);
        return (org.bukkit.entity.Entity)((e != null) ? e.getBukkitEntity() : null);
    }
    
    @Override
    public String getLastDamageSource(final LivingEntity e) {
        final EntityLiving el = ((CraftLivingEntity)e).getHandle();
        if (!(el.combatTracker.b() instanceof ChatMessage)) {
            return null;
        }
        return ((ChatMessage)el.combatTracker.b()).i();
    }
    
    @Override
    public String itemstackToString(final ItemStack itemStack) {
        final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
        String itemstack = itemDatabase.getByLegacyId(itemStack.getTypeId(), itemStack.getData().getData()).getId();
        if (itemStack.hasItemMeta()) {
            itemstack = itemstack + " " + CraftItemStack.asNMSCopy(itemStack).getTag().toString();
        }
        return itemstack;
    }
    
    @Override
    public boolean gameruleDoDeathMessages(final LivingEntity entity) {
        return Boolean.valueOf(entity.getWorld().getGameRuleValue("showDeathMessages"));
    }
    
    static {
        PlatformHelper.goalSelectorField = ReflectionUtil.getField(EntityInsentient.class, "goalSelector");
    }
}
