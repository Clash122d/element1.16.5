// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3;

import net.minecraft.core.HolderLookup;
import net.minecraft.commands.arguments.ArgumentParticle;
import org.bukkit.craftbukkit.v1_21_R3.CraftRegistry;
import java.util.Collections;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import org.bukkit.GameRule;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftLivingEntity;
import org.bukkit.entity.LivingEntity;
import net.minecraft.server.level.WorldServer;
import net.minecraft.network.protocol.game.PacketPlayOutNamedSoundEffect;
import net.minecraft.sounds.SoundCategory;
import net.minecraft.sounds.SoundEffects;
import net.minecraft.network.protocol.game.PacketPlayOutSpawnEntity;
import net.minecraft.world.entity.EntityLightning;
import net.minecraft.world.entity.EntityTypes;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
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
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.entity.player.EntityHuman;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.entity.Zombie;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.api.ChatMessageType;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.npc.EntityVillager;
import org.bukkit.entity.Villager;
import de.Keyle.MyPet.util.nbt.TagBase;
import net.minecraft.nbt.NBTBase;
import de.Keyle.MyPet.compat.v1_21_R3.util.inventory.ItemStackNBTConverter;
import java.lang.reflect.InvocationTargetException;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.nbt.NBTTagCompound;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftEntity;
import de.Keyle.MyPet.util.nbt.TagCompound;
import org.bukkit.entity.Entity;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.ChunkProviderServer;
import net.minecraft.util.MathHelper;
import org.bukkit.craftbukkit.v1_21_R3.util.UnsafeList;
import java.util.List;
import net.minecraft.world.level.World;
import org.bukkit.craftbukkit.v1_21_R3.CraftWorld;
import net.minecraft.world.phys.AxisAlignedBB;
import de.Keyle.MyPet.compat.v1_21_R3.entity.EntityMyAquaticPet;
import net.minecraft.world.entity.EntityLiving;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import java.util.Iterator;
import net.minecraft.network.protocol.Packet;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftPlayer;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import net.minecraft.network.protocol.game.PacketPlayOutWorldParticles;
import net.minecraft.core.particles.ParticleType;
import com.mojang.brigadier.StringReader;
import net.minecraft.core.particles.ParticleParam;
import org.apache.commons.lang.Validate;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.Particle;
import org.bukkit.Location;
import net.minecraft.core.IRegistryCustom;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_21_R3")
public class PlatformHelper extends de.Keyle.MyPet.api.PlatformHelper
{
    private static final Method CHAT_MESSAGE_k;
    private static final StackWalker leWalker;
    public static final Field dragonPartsField;
    private static final IRegistryCustom REGISTRY_ACCESS;
    private static Method readParticleMethod;
    
    @Override
    public void playParticleEffect(final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        final Particle<?> effect = (Particle<?>)BuiltInRegistries.i.c(MinecraftKey.c(effectName)).get().a();
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        ParticleParam particle = null;
        if (effect.c().codec() != null && data != null) {
            try {
                final String nbt_string = this.parseNBTForEffect(effectName);
                particle = (ParticleParam)PlatformHelper.readParticleMethod.invoke(null, new StringReader("{" + nbt_string + ":\"" + data.get().toString() + "\"}"), effect, PlatformHelper.REGISTRY_ACCESS);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (effect instanceof ParticleType) {
            particle = (ParticleParam)effect;
        }
        if (particle == null) {
            return;
        }
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(particle, false, false, (double)(float)location.getX(), (double)(float)location.getY(), (double)(float)location.getZ(), offsetX, offsetY, offsetZ, speed, count);
        radius *= radius;
        for (final Player player : location.getWorld().getPlayers()) {
            if ((int)MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
                ((CraftPlayer)player).getHandle().f.b((Packet)packet);
            }
        }
    }
    
    @Override
    public void playParticleEffect(final Player player, final Location location, final String effectName, final float offsetX, final float offsetY, final float offsetZ, final float speed, final int count, final int radius, final de.Keyle.MyPet.api.compat.Compat<Object> data) {
        final Particle<?> effect = (Particle<?>)BuiltInRegistries.i.c(MinecraftKey.c(effectName)).get().a();
        Validate.notNull((Object)location, "Location cannot be null");
        Validate.notNull((Object)effect, "Effect cannot be null");
        Validate.notNull((Object)location.getWorld(), "World cannot be null");
        ParticleParam particle = null;
        if (effect.c().codec() != null && data != null) {
            try {
                final String nbt_string = this.parseNBTForEffect(effectName);
                particle = (ParticleParam)PlatformHelper.readParticleMethod.invoke(null, new StringReader("{" + nbt_string + ":\"" + data.get().toString() + "\"}"), effect, PlatformHelper.REGISTRY_ACCESS);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (effect instanceof ParticleType) {
            particle = (ParticleParam)effect;
        }
        if (particle == null) {
            return;
        }
        final PacketPlayOutWorldParticles packet = new PacketPlayOutWorldParticles(particle, false, false, (double)(float)location.getX(), (double)(float)location.getY(), (double)(float)location.getZ(), offsetX, offsetY, offsetZ, speed, count);
        if (MyPetApi.getPlatformHelper().distanceSquared(player.getLocation(), location) <= radius) {
            ((CraftPlayer)player).getHandle().f.b((Packet)packet);
        }
    }
    
    @Override
    public boolean canSpawn(final Location loc, final MyPetMinecraftEntity entity) {
        return this.canSpawn(loc, ((EntityLiving)entity).cR(), entity instanceof EntityMyAquaticPet);
    }
    
    public Boolean canSpawn(final Location loc, final AxisAlignedBB bb, final boolean canSpawnUnderwater) {
        final World mcWorld = (World)((CraftWorld)loc.getWorld()).getHandle();
        if (canSpawnUnderwater) {
            return this.getBlockBBsInBB(mcWorld, bb).isEmpty();
        }
        return this.getBlockBBsInBB(mcWorld, bb).isEmpty() && !mcWorld.d(bb);
    }
    
    public List getBlockBBsInBB(final World world, final AxisAlignedBB axisalignedbb) {
        final UnsafeList unsafeList = new UnsafeList();
        final int minX = MathHelper.a(axisalignedbb.a);
        final int maxX = (int)Math.ceil(axisalignedbb.d);
        final int minY = MathHelper.a(axisalignedbb.b);
        final int maxY = (int)Math.ceil(axisalignedbb.e);
        final int minZ = MathHelper.a(axisalignedbb.c);
        final int maxZ = (int)Math.ceil(axisalignedbb.f);
        for (int x = minX; x <= maxX; ++x) {
            for (int z = minZ; z <= maxZ; ++z) {
                if (((ChunkProviderServer)world.S()).b(x >> 4, z >> 4)) {
                    for (int y = minY - 1; y <= maxY; ++y) {
                        final BlockPosition bp = new BlockPosition(x, y, z);
                        final IBlockData blockData = world.a_(bp);
                        if (blockData != null && blockData.e()) {
                            final VoxelShape vec3d = blockData.g((IBlockAccess)world, bp);
                            final boolean isEmpty = vec3d.c();
                            if (!isEmpty) {
                                for (final AxisAlignedBB bb : vec3d.e()) {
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
            entityLiving.b(vanillaNBT);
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
                villager.a(vanillaNBT);
            }
            else if (bukkitEntity instanceof EntityVillagerTrader) {
                final EntityVillagerTrader villager2 = (EntityVillagerTrader)entity;
                villager2.b(vanillaNBT);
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
            return player.getPlayer().getUniqueId().equals(entityHuman.cG());
        }
        return false;
    }
    
    @Override
    public boolean isEquipment(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack itemstack = CraftItemStack.asNMSCopy(itemStack);
        final Equippable equipable = (Equippable)itemstack.a(DataComponents.D);
        final EnumItemSlot slotRaw = (equipable != null) ? equipable.a() : EnumItemSlot.a;
        final int slot = slotRaw.d();
        return slot != 0 || itemstack.h() instanceof ItemSword || itemstack.h() instanceof ItemAxe || itemstack.h() instanceof ItemSpade || itemstack.h() instanceof ItemHoe || itemstack.h() instanceof ItemPickaxe || itemstack.h() instanceof ItemBow || itemstack.h() instanceof ItemShield || itemstack.h() instanceof ItemTrident || itemstack.h() instanceof ItemFishingRod || itemstack.h() instanceof ItemCompass || itemstack.h() instanceof ItemCarrotStick || itemstack.h() instanceof ItemSign || itemstack.h() instanceof ItemCrossbow;
    }
    
    @Override
    public String getVanillaName(final ItemStack bukkitItemStack) {
        final net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(bukkitItemStack);
        return itemStack.h().l();
    }
    
    @Override
    public void doPickupAnimation(final Entity entity, final Entity target) {
        int count = 1;
        if (target instanceof final EntityItem entityItem) {
            count = entityItem.l().M();
        }
        for (final Entity p : target.getNearbyEntities(10.0, 10.0, 10.0)) {
            if (p instanceof Player) {
                ((CraftPlayer)p).getHandle().f.b((Packet)new PacketPlayOutCollect(target.getEntityId(), entity.getEntityId(), count));
            }
        }
    }
    
    @Override
    public Entity getEntity(final int id, final org.bukkit.World world) {
        net.minecraft.world.entity.Entity e = (net.minecraft.world.entity.Entity)((CraftWorld)world).getHandle().H().a(id);
        if (e == null) {
            final Int2ObjectMap dragonParts = (Int2ObjectMap)ReflectionUtil.getFieldValue(PlatformHelper.dragonPartsField, ((CraftWorld)world).getHandle());
            e = (net.minecraft.world.entity.Entity)dragonParts.get(id);
        }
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
        final EntityLightning lightning = new EntityLightning(EntityTypes.aw, (World)world);
        lightning.a(true);
        lightning.b(loc.getX(), loc.getY(), loc.getZ(), 0.0f, 0.0f);
        world.getCraftServer().getServer().bs().a((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.ai(), (Packet)new PacketPlayOutSpawnEntity((net.minecraft.world.entity.Entity)lightning, 0, lightning.aQ()));
        world.getCraftServer().getServer().bs().a((EntityHuman)null, loc.getX(), loc.getY(), loc.getZ(), (double)distance, world.ai(), (Packet)new PacketPlayOutNamedSoundEffect(Holder.a((Object)SoundEffects.ou), SoundCategory.d, loc.getX(), loc.getY(), loc.getZ(), distance, 1.0f, 1L));
    }
    
    @Override
    public String getLastDamageSource(final LivingEntity e) {
        final EntityLiving el = ((CraftLivingEntity)e).getHandle();
        if (el.eF() == null) {
            return null;
        }
        return ((TranslatableContents)el.eF().a(el).b()).b();
    }
    
    @Override
    public String itemstackToString(final ItemStack itemStack) {
        final net.minecraft.world.item.ItemStack stack = CraftItemStack.asNMSCopy(itemStack);
        return ". " + ItemStackNBTConverter.itemStackToVanillaCompound(stack).toString();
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
    
    private String parseNBTForEffect(final String effectName) {
        return switch (effectName) {
            case "item" -> "item";
            case "block",  "block_marker",  "falling_dust",  
                 "dust_pillar" -> "block_state";
            case "entity_effect" -> "color";
            default -> "";
        };
    }
    
    static {
        CHAT_MESSAGE_k = ReflectionUtil.getMethod(TranslatableContents.class, "k", (Class<?>[])new Class[0]);
        leWalker = StackWalker.getInstance(Collections.singleton(StackWalker.Option.RETAIN_CLASS_REFERENCE), 4);
        dragonPartsField = ReflectionUtil.getField(WorldServer.class, "ad");
        REGISTRY_ACCESS = CraftRegistry.getMinecraftRegistry();
        PlatformHelper.readParticleMethod = ReflectionUtil.getMethod(ArgumentParticle.class, "a", StringReader.class, Particle.class, HolderLookup.a.class);
    }
}
