// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_17_R1;

import java.util.Collections;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import org.bukkit.GameRule;
import de.Keyle.MyPet.api.util.inventory.material.ItemDatabase;
import net.minecraft.network.chat.ChatMessage;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutNamedSoundEffect;
import net.minecraft.sounds.SoundCategory;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.server.dedicated.DedicatedPlayerList;
import net.minecraft.server.dedicated.DedicatedServer;
import net.minecraft.world.entity.EntityLightning;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.network.protocol.game.PacketPlayOutCollect;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.item.ItemCrossbow;
import net.minecraft.world.item.ItemSign;
import net.minecraft.world.item.ItemCarrotStick;
import net.minecraft.world.item.ItemCompass;
import net.minecraft.world.item.ItemFishingRod;
import net.minecraft.world.item.ItemTrident;
import net.minecraft.world.item.ItemShield;
import net.minecraft.world.item.ItemBow;
import net.minecraft.world.item.ItemPickaxe;
import net.minecraft.world.item.ItemHoe;
import net.minecraft.world.item.ItemSpade;
import net.minecraft.world.item.ItemAxe;
import net.minecraft.world.item.ItemSword;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Zombie;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.api.ChatMessageType;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.npc.EntityVillager;
import org.bukkit.entity.Villager;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.nbt.NBTBase;
import de.Keyle.MyPet.compat.v1_17_R1.util.inventory.ItemStackNBTConverter;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Entity;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.util.MathHelper;
import org.bukkit.craftbukkit.v1_17_R1.util.UnsafeList;
import java.util.List;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_17_R1.CraftWorld;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import java.util.Iterator;
import net.minecraft.core.particles.ParticleParam;
import net.minecraft.network.protocol.Packet;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftPlayer;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.network.protocol.game.PacketPlayOutWorldParticles;
import net.minecraft.core.particles.ParticleType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.StringReader;
import org.apache.commons.lang.Validate;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.IRegistry;
import net.minecraft.core.particles.Particle;
import org.bukkit.Location;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_17_R1")
public class PlatformHelper extends de.Keyle.MyPet.api.PlatformHelper
{
    private static final Method CHAT_MESSAGE_k;
    private static final StackWalker leWalker;
    
    @Override
    public void playParticleEffect(final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        final Particle effect = (Particle)IRegistry.ab.get(new MinecraftKey(effectName));
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        ParticleParam particle = null;
        if (effect.d() != null && data != null) {
            try {
                particle = effect.d().b(effect, new StringReader(" " + data.get().toString()));
            }
            catch (final CommandSyntaxException e) {
                e.printStackTrace();
            }
        }
        else if (effect instanceof ParticleType) {
            particle = (ParticleParam)effect;
        }
        if (particle == null) {
            return;
        }
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(particle, false, (double)(float)location.getX(), (double)(float)location.getY(), (double)(float)location.getZ(), offsetX, offsetY, offsetZ, speed, count);
        radius *= radius;
        for (final Player player : location.getWorld().getPlayers()) {
            if ((int)MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
                ((CraftPlayer)player).getHandle().b.sendPacket((Packet)packet);
            }
        }
    }
    
    @Override
    public void playParticleEffect(final Player player, final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, final int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        final Particle effect = (Particle)IRegistry.ab.get(new MinecraftKey(effectName));
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        ParticleParam particle = null;
        if (effect.d() != null && data != null) {
            try {
                particle = effect.d().b(effect, new StringReader(" " + data.get().toString()));
            }
            catch (final CommandSyntaxException e) {
                e.printStackTrace();
            }
        }
        else if (effect instanceof ParticleType) {
            particle = (ParticleParam)effect;
        }
        if (particle == null) {
            return;
        }
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(particle, false, (double)(float)location.getX(), (double)(float)location.getY(), (double)(float)location.getZ(), offsetX, offsetY, offsetZ, speed, count);
        if (MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
            ((CraftPlayer)player).getHandle().b.sendPacket((Packet)packet);
        }
    }
    
    @Override
    public boolean canSpawn(final Location loc, final MyPetMinecraftEntity entity) {
        return this.canSpawn(loc, ((EntityLiving)entity).getBoundingBox(), ((EntityLiving)entity).dr());
    }
    
    public Boolean canSpawn(final Location loc, final AxisAlignedBB bb, final boolean canSpawnUnderwater) {
        final World mcWorld = (World)((CraftWorld)loc.getWorld()).getHandle();
        if (canSpawnUnderwater) {
            return this.getBlockBBsInBB(mcWorld, bb).isEmpty();
        }
        return this.getBlockBBsInBB(mcWorld, bb).isEmpty() && !mcWorld.containsLiquid(bb);
    }
    
    public List getBlockBBsInBB(final World world, final AxisAlignedBB axisalignedbb) {
        final UnsafeList unsafeList = new UnsafeList();
        final int minX = MathHelper.floor(axisalignedbb.a);
        final int maxX = (int)Math.ceil(axisalignedbb.d);
        final int minY = MathHelper.floor(axisalignedbb.b);
        final int maxY = (int)Math.ceil(axisalignedbb.e);
        final int minZ = MathHelper.floor(axisalignedbb.c);
        final int maxZ = (int)Math.ceil(axisalignedbb.f);
        for (int x = minX; x <= maxX; ++x) {
            for (int z = minZ; z <= maxZ; ++z) {
                if (((ChunkProviderServer)world.getChunkProvider()).isLoaded(x >> 4, z >> 4)) {
                    for (int y = minY - 1; y <= maxY; ++y) {
                        final BlockPosition bp = new BlockPosition(x, y, z);
                        final IBlockData blockData = world.getType(bp);
                        if (blockData != null && blockData.getMaterial().isBuildable()) {
                            final VoxelShape vec3d = blockData.getCollisionShape((IBlockAccess)world, bp);
                            final boolean isEmpty = vec3d.isEmpty();
                            if (!isEmpty) {
                                for (final AxisAlignedBB bb : vec3d.toList()) {
                                    if (bb.a(bp).c(axisalignedbb)) {
                                        unsafeList.add((Object)bb);
                                    }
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
        final net.minecraft.world.entity.Entity entity = ((CraftEntity)bukkitEntity).getHandle();
        final NBTTagCompound vanillaNBT = new NBTTagCompound();
        if (entity instanceof final EntityLiving entityLiving) {
            entityLiving.saveData(vanillaNBT);
        }
        else {
            final Method b = ReflectionUtil.getMethod(entity.getClass(), "b", NBTTagCompound.class);
            try {
                b.invoke(entity, vanillaNBT);
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return (TagCompound)ItemStackNBTConverter.vanillaCompoundToCompound((NBTBase)vanillaNBT);
    }
    
    @Override
    public void applyTagToEntity(final TagCompound tag, final Entity bukkitEntity) {
        final net.minecraft.world.entity.Entity entity = ((CraftEntity)bukkitEntity).getHandle();
        final NBTTagCompound vanillaNBT = (NBTTagCompound)ItemStackNBTConverter.compoundToVanillaCompound(tag);
        if (vanillaNBT != null) {
            if (bukkitEntity instanceof Villager) {
                final EntityVillager villager = (EntityVillager)entity;
                villager.loadData(vanillaNBT);
            }
            else if (bukkitEntity instanceof EntityVillagerTrader) {
                final EntityVillagerTrader villager2 = (EntityVillagerTrader)entity;
                villager2.saveData(vanillaNBT);
            }
        }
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
            player.spigot().sendMessage(ChatMessageType.CHAT, ComponentSerializer.parse(message));
        }
    }
    
    @Override
    public void sendMessageActionBar(final Player player, final String message) {
        if (player instanceof CraftPlayer) {
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, (BaseComponent)new TextComponent(message));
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
    public boolean isEquipment(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack itemstack = CraftItemStack.asNMSCopy(itemStack);
        final int slot = EntityInsentient.getEquipmentSlotForItem(itemstack).getSlotFlag();
        return slot != 0 || itemstack.getItem() instanceof ItemSword || itemstack.getItem() instanceof ItemAxe || itemstack.getItem() instanceof ItemSpade || itemstack.getItem() instanceof ItemHoe || itemstack.getItem() instanceof ItemPickaxe || itemstack.getItem() instanceof ItemBow || itemstack.getItem() instanceof ItemShield || itemstack.getItem() instanceof ItemTrident || itemstack.getItem() instanceof ItemFishingRod || itemstack.getItem() instanceof ItemCompass || itemstack.getItem() instanceof ItemCarrotStick || itemstack.getItem() instanceof ItemSign || itemstack.getItem() instanceof ItemCrossbow;
    }
    
    @Override
    public String getVanillaName(final ItemStack bukkitItemStack) {
        final net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(bukkitItemStack);
        return itemStack.getItem().getName();
    }
    
    @Override
    public void doPickupAnimation(final Entity entity, final Entity target) {
        int count = 1;
        if (target instanceof final EntityItem entityItem) {
            count = entityItem.getItemStack().getCount();
        }
        for (final Entity p : target.getNearbyEntities(10.0, 10.0, 10.0)) {
            if (p instanceof Player) {
                ((CraftPlayer)p).getHandle().b.sendPacket((Packet)new PacketPlayOutCollect(target.getEntityId(), entity.getEntityId(), count));
            }
        }
    }
    
    @Override
    public Entity getEntity(final int id, final org.bukkit.World world) {
        final net.minecraft.world.entity.Entity e = ((CraftWorld)world).getHandle().getEntity(id);
        return (Entity)((e != null) ? e.getBukkitEntity() : null);
    }
    
    public ItemStack asBukkitItemStack(final net.minecraft.world.item.ItemStack itemStack) {
        return CraftItemStack.asBukkitCopy(itemStack);
    }
    
    public net.minecraft.world.item.ItemStack asNmsItemStack(final ItemStack itemStack) {
        return CraftItemStack.asNMSCopy(itemStack);
    }
    
    public World getWorldNMS(final org.bukkit.World world) {
        return (World)((CraftWorld)world).getHandle();
    }
    
    @Override
    public void strikeLightning(final Location loc, final float distance) {
        final WorldServer world = ((CraftWorld)loc.getWorld()).getHandle();
        final EntityLightning lightning = new EntityLightning(EntityTypes.U, (World)world);
        lightning.setEffect(true);
        lightning.setPositionRotation(loc.getX(), loc.getY(), loc.getZ(), 0.0f, 0.0f);
        final DedicatedServer server = world.getCraftServer().getServer();
        final Method getPlayerListReflect = ReflectionUtil.getMethod(DedicatedServer.class, "getPlayerList", (Class<?>[])new Class[0]);
        try {
            final DedicatedPlayerList playerList = (DedicatedPlayerList)getPlayerListReflect.invoke(server, (Object[])null);
            playerList.sendPacketNearby((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.getDimensionKey(), (Packet)new PacketPlayOutSpawnEntity((net.minecraft.world.entity.Entity)lightning));
            playerList.sendPacketNearby((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.getDimensionKey(), (Packet)new PacketPlayOutNamedSoundEffect(SoundEffects.jL, SoundCategory.d, loc.getX(), loc.getY(), loc.getZ(), distance, 1.0f));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public String getLastDamageSource(final LivingEntity e) {
        final EntityLiving el = ((CraftLivingEntity)e).getHandle();
        if (el.dW() == null) {
            return null;
        }
        return ((ChatMessage)el.dW().getLocalizedDeathMessage(el)).getKey();
    }
    
    @Override
    public String itemstackToString(final ItemStack itemStack) {
        final ItemDatabase itemDatabase = MyPetApi.getServiceManager().getService((Class<? extends ItemDatabase>)ItemDatabase.class).get();
        String itemstack = itemDatabase.getByID(itemStack.getType().getKey().getKey()).getId();
        if (itemStack.hasItemMeta()) {
            itemstack = itemstack + " " + CraftItemStack.asNMSCopy(itemStack).getTag().toString();
        }
        return itemstack;
    }
    
    @Override
    public boolean gameruleDoDeathMessages(final LivingEntity entity) {
        return (boolean)entity.getWorld().getGameRuleValue(GameRule.SHOW_DEATH_MESSAGES);
    }
    
    @Override
    public boolean doStackWalking(final Class leClass, final int oldDepth) {
        return PlatformHelper.leWalker.walk(s -> {
            s.limit(oldDepth + 1).map(StackWalker.StackFrame::getDeclaringClass);
            Objects.requireNonNull(leClass);
            final Stream stream;
            return stream.anyMatch(leClass::equals);
        });
    }
    
    static {
        CHAT_MESSAGE_k = ReflectionUtil.getMethod(ChatMessage.class, "k", (Class<?>[])new Class[0]);
        leWalker = StackWalker.getInstance(Collections.singleton(StackWalker.Option.RETAIN_CLASS_REFERENCE), 4);
    }
}
