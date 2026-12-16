// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1;

import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import net.minecraft.server.v1_12_R1.ChatMessage;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.v1_12_R1.WorldServer;
import net.minecraft.server.v1_12_R1.PacketPlayOutNamedSoundEffect;
import net.minecraft.server.v1_12_R1.SoundCategory;
import net.minecraft.server.v1_12_R1.SoundEffects;
import net.minecraft.server.v1_12_R1.PacketPlayOutSpawnEntityWeather;
import net.minecraft.server.v1_12_R1.EntityLightning;
import org.bukkit.Material;
import de.Keyle.MyPet.api.util.inventory.material.MaterialHolder;
import net.minecraft.server.v1_12_R1.PacketPlayOutCollect;
import net.minecraft.server.v1_12_R1.EntityItem;
import net.minecraft.server.v1_12_R1.ItemSign;
import net.minecraft.server.v1_12_R1.ItemCarrotStick;
import net.minecraft.server.v1_12_R1.ItemClock;
import net.minecraft.server.v1_12_R1.ItemCompass;
import net.minecraft.server.v1_12_R1.ItemFishingRod;
import net.minecraft.server.v1_12_R1.ItemBow;
import net.minecraft.server.v1_12_R1.ItemPickaxe;
import net.minecraft.server.v1_12_R1.ItemHoe;
import net.minecraft.server.v1_12_R1.ItemSpade;
import net.minecraft.server.v1_12_R1.ItemAxe;
import net.minecraft.server.v1_12_R1.ItemSword;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import net.minecraft.server.v1_12_R1.EntityHuman;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Zombie;
import net.minecraft.server.v1_12_R1.ChatMessageType;
import de.Keyle.MyPet.api.Util;
import net.minecraft.server.v1_12_R1.PacketPlayOutChat;
import net.minecraft.server.v1_12_R1.IChatBaseComponent;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import net.minecraft.server.v1_12_R1.NBTTagList;
import net.minecraft.server.v1_12_R1.PathfinderGoalVillagerFarm;
import net.minecraft.server.v1_12_R1.PathfinderGoal;
import net.minecraft.server.v1_12_R1.PathfinderGoalPlay;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.MerchantRecipeList;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_12_R1.EntityVillager;
import org.bukkit.entity.Villager;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.server.v1_12_R1.NBTBase;
import de.Keyle.MyPet.compat.v1_12_R1.util.inventory.ItemStackNBTConverter;
import net.minecraft.server.v1_12_R1.NBTTagCompound;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Entity;
import net.minecraft.server.v1_12_R1.Block;
import net.minecraft.server.v1_12_R1.IBlockAccess;
import net.minecraft.server.v1_12_R1.BlockPosition;
import org.bukkit.craftbukkit.v1_12_R1.util.CraftMagicNumbers;
import net.minecraft.server.v1_12_R1.MathHelper;
import org.bukkit.craftbukkit.v1_12_R1.util.UnsafeList;
import java.util.List;
import net.minecraft.server.v1_12_R1.World;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.EntityLiving;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import java.util.Iterator;
import net.minecraft.server.v1_12_R1.Packet;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_12_R1.PacketPlayOutWorldParticles;
import org.apache.commons.lang.Validate;
import net.minecraft.server.v1_12_R1.EnumParticle;
import org.bukkit.Location;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_12_R1")
public class PlatformHelper extends de.Keyle.MyPet.api.PlatformHelper
{
    @Override
    public void playParticleEffect(final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        EnumParticle effect;
        try {
            effect = EnumParticle.valueOf(effectName);
        }
        catch (final IllegalArgumentException e) {
            effect = EnumParticle.a(effectName);
        }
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
    public void playParticleEffect(final Player player, final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, final int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        EnumParticle effect;
        try {
            effect = EnumParticle.valueOf(effectName);
        }
        catch (final IllegalArgumentException e) {
            effect = EnumParticle.a(effectName);
        }
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        final int[] intData = (data != null) ? data.get() : new int[0];
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(effect, false, (float)location.getX(), (float)location.getY(), (float)location.getZ(), offsetX, offsetY, offsetZ, speed, count, intData);
        if (MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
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
        final int maxX = (int)Math.ceil(axisalignedbb.d);
        final int minY = MathHelper.floor(axisalignedbb.b);
        final int maxY = (int)Math.ceil(axisalignedbb.e);
        final int minZ = MathHelper.floor(axisalignedbb.c);
        final int maxZ = (int)Math.ceil(axisalignedbb.f);
        for (int x = minX; x <= maxX; ++x) {
            for (int z = minZ; z <= maxZ; ++z) {
                if (world.isChunkLoaded(x >> 4, z >> 4)) {
                    for (int y = minY - 1; y <= maxY; ++y) {
                        final Block block = CraftMagicNumbers.getBlock(world.getBlockAt(x, y, z));
                        if (block != null && block.getBlockData().getMaterial().isSolid()) {
                            final BlockPosition bp = new BlockPosition(x, y, z);
                            final AxisAlignedBB res = block.getBlockData().d((IBlockAccess)((CraftWorld)world).getHandle(), bp);
                            if (res != null && res != Block.k) {
                                final AxisAlignedBB axisalignedbb2 = res.a(bp);
                                if (axisalignedbb.c(axisalignedbb2)) {
                                    unsafeList.add((Object)axisalignedbb2);
                                }
                            }
                        }
                    }
                }
            }
        }
        return (List)unsafeList;
    }
    
    @Override
    public String getPlayerLanguage(final Player player) {
        final String locale = player.getLocale();
        if (locale == null || locale.equals("")) {
            return "en_us";
        }
        return locale;
    }
    
    @Override
    public TagCompound entityToTag(final Entity bukkitEntity) {
        final net.minecraft.server.v1_12_R1.Entity entity = ((CraftEntity)bukkitEntity).getHandle();
        final NBTTagCompound vanillaNBT = new NBTTagCompound();
        entity.save(vanillaNBT);
        return (TagCompound)ItemStackNBTConverter.vanillaCompoundToCompound((NBTBase)vanillaNBT);
    }
    
    @Override
    public void applyTagToEntity(final TagCompound tag, final Entity bukkitEntity) {
        final net.minecraft.server.v1_12_R1.Entity entity = ((CraftEntity)bukkitEntity).getHandle();
        final NBTTagCompound vanillaNBT = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(tag);
        if (bukkitEntity instanceof Villager) {
            final EntityVillager villager = (EntityVillager)entity;
            villager.setProfession(vanillaNBT.getInt("Profession"));
            villager.riches = vanillaNBT.getInt("Riches");
            ReflectionUtil.setFieldValue("bK", villager, vanillaNBT.getInt("Career"));
            ReflectionUtil.setFieldValue("bL", villager, vanillaNBT.getInt("CareerLevel"));
            ReflectionUtil.setFieldValue("bH", villager, vanillaNBT.getBoolean("Willing"));
            if (vanillaNBT.hasKeyOfType("Offers", 10)) {
                final NBTTagCompound nbttaglist = vanillaNBT.getCompound("Offers");
                ReflectionUtil.setFieldValue("trades", villager, new MerchantRecipeList(nbttaglist));
            }
            final NBTTagList invTag = vanillaNBT.getList("Inventory", 10);
            for (int i = 0; i < invTag.size(); ++i) {
                final ItemStack itemstack = new ItemStack(invTag.get(i));
                villager.inventory.a(itemstack);
            }
            villager.m(true);
            if (villager.isBaby()) {
                villager.goalSelector.a(8, (PathfinderGoal)new PathfinderGoalPlay(villager, 0.32));
            }
            else if (villager.getProfession() == 0) {
                villager.goalSelector.a(6, (PathfinderGoal)new PathfinderGoalVillagerFarm(villager, 0.6));
            }
        }
    }
    
    @Override
    public TagCompound itemStackToCompund(final org.bukkit.inventory.ItemStack itemStack) {
        return ItemStackNBTConverter.itemStackToCompound(itemStack);
    }
    
    @Override
    public org.bukkit.inventory.ItemStack compundToItemStack(final TagCompound compound) {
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
            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutChat(cbc, ChatMessageType.GAME_INFO));
        }
    }
    
    @Override
    public void addZombieTargetGoal(final Zombie zombie) {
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
    public boolean isEquipment(final org.bukkit.inventory.ItemStack itemStack) {
        final ItemStack itemstack = CraftItemStack.asNMSCopy(itemStack);
        final int slot = EntityInsentient.d(itemstack).c();
        return slot != 0 || itemstack.getItem() instanceof ItemSword || itemstack.getItem() instanceof ItemAxe || itemstack.getItem() instanceof ItemSpade || itemstack.getItem() instanceof ItemHoe || itemstack.getItem() instanceof ItemPickaxe || itemstack.getItem() instanceof ItemBow || itemstack.getItem() instanceof ItemFishingRod || itemstack.getItem() instanceof ItemCompass || itemstack.getItem() instanceof ItemClock || itemstack.getItem() instanceof ItemCarrotStick || itemstack.getItem() instanceof ItemSign;
    }
    
    @Override
    public String getVanillaName(final org.bukkit.inventory.ItemStack bukkitItemStack) {
        final ItemStack itemStack = CraftItemStack.asNMSCopy(bukkitItemStack);
        return itemStack.getItem().a(itemStack) + ".name";
    }
    
    @Override
    public void doPickupAnimation(final Entity entity, final Entity target) {
        int count = 1;
        if (target instanceof EntityItem) {
            count = ((EntityItem)target).getItemStack().getCount();
        }
        for (final Entity p : target.getNearbyEntities(10.0, 10.0, 10.0)) {
            if (p instanceof Player) {
                ((CraftPlayer)p).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutCollect(target.getEntityId(), entity.getEntityId(), count));
            }
        }
    }
    
    @Override
    public Entity getEntity(final int id, final org.bukkit.World world) {
        final net.minecraft.server.v1_12_R1.Entity e = ((CraftWorld)world).getHandle().getEntity(id);
        return (Entity)((e != null) ? e.getBukkitEntity() : null);
    }
    
    public org.bukkit.inventory.ItemStack asBukkitItemStack(final ItemStack itemStack) {
        return CraftItemStack.asBukkitCopy(itemStack);
    }
    
    public ItemStack asNmsItemStack(final org.bukkit.inventory.ItemStack itemStack) {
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
        world.getServer().getServer().getPlayerList().sendPacketNearby((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.dimension, (Packet)new PacketPlayOutSpawnEntityWeather((net.minecraft.server.v1_12_R1.Entity)lightning));
        world.getServer().getServer().getPlayerList().sendPacketNearby((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.dimension, (Packet)new PacketPlayOutNamedSoundEffect(SoundEffects.dK, SoundCategory.WEATHER, loc.getX(), loc.getY(), loc.getZ(), distance, 1.0f));
    }
    
    @Override
    public String getLastDamageSource(final LivingEntity e) {
        final EntityLiving el = ((CraftLivingEntity)e).getHandle();
        if (el.ce() == null) {
            return null;
        }
        return ((ChatMessage)el.ce().getLocalizedDeathMessage(el)).i();
    }
    
    @Override
    public String itemstackToString(final org.bukkit.inventory.ItemStack itemStack) {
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
}
