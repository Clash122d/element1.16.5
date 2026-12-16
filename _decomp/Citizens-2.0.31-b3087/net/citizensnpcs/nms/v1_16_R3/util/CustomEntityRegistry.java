// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.minecraft.server.v1_16_R3.EntityPigZombie;
import net.minecraft.server.v1_16_R3.EntityZombieVillager;
import net.minecraft.server.v1_16_R3.EntityHorseZombie;
import net.minecraft.server.v1_16_R3.EntityZombie;
import net.minecraft.server.v1_16_R3.EntityZoglin;
import net.minecraft.server.v1_16_R3.EntityWolf;
import net.minecraft.server.v1_16_R3.EntityWitherSkull;
import net.minecraft.server.v1_16_R3.EntitySkeletonWither;
import net.minecraft.server.v1_16_R3.EntityWither;
import net.minecraft.server.v1_16_R3.EntityWitch;
import net.minecraft.server.v1_16_R3.EntityVillagerTrader;
import net.minecraft.server.v1_16_R3.EntityVindicator;
import net.minecraft.server.v1_16_R3.EntityVillager;
import net.minecraft.server.v1_16_R3.EntityVex;
import net.minecraft.server.v1_16_R3.EntityTurtle;
import net.minecraft.server.v1_16_R3.EntityTropicalFish;
import net.minecraft.server.v1_16_R3.EntityLlamaTrader;
import net.minecraft.server.v1_16_R3.EntityThrownTrident;
import net.minecraft.server.v1_16_R3.EntityPotion;
import net.minecraft.server.v1_16_R3.EntityThrownExpBottle;
import net.minecraft.server.v1_16_R3.EntityEnderPearl;
import net.minecraft.server.v1_16_R3.EntityEgg;
import net.minecraft.server.v1_16_R3.EntityStrider;
import net.minecraft.server.v1_16_R3.EntitySkeletonStray;
import net.minecraft.server.v1_16_R3.EntitySquid;
import net.minecraft.server.v1_16_R3.EntitySpider;
import net.minecraft.server.v1_16_R3.EntitySpectralArrow;
import net.minecraft.server.v1_16_R3.EntitySnowball;
import net.minecraft.server.v1_16_R3.EntitySnowman;
import net.minecraft.server.v1_16_R3.EntitySmallFireball;
import net.minecraft.server.v1_16_R3.EntitySlime;
import net.minecraft.server.v1_16_R3.EntityHorseSkeleton;
import net.minecraft.server.v1_16_R3.EntitySkeleton;
import net.minecraft.server.v1_16_R3.EntitySilverfish;
import net.minecraft.server.v1_16_R3.EntityShulkerBullet;
import net.minecraft.server.v1_16_R3.EntityShulker;
import net.minecraft.server.v1_16_R3.EntitySheep;
import net.minecraft.server.v1_16_R3.EntitySalmon;
import net.minecraft.server.v1_16_R3.EntityRavager;
import net.minecraft.server.v1_16_R3.EntityRabbit;
import net.minecraft.server.v1_16_R3.EntityPufferFish;
import net.minecraft.server.v1_16_R3.EntityTNTPrimed;
import net.minecraft.server.v1_16_R3.EntityPolarBear;
import net.minecraft.server.v1_16_R3.EntityPillager;
import net.minecraft.server.v1_16_R3.EntityPiglinBrute;
import net.minecraft.server.v1_16_R3.EntityPiglin;
import net.minecraft.server.v1_16_R3.EntityPig;
import net.minecraft.server.v1_16_R3.EntityPhantom;
import net.minecraft.server.v1_16_R3.EntityParrot;
import net.minecraft.server.v1_16_R3.EntityPanda;
import net.minecraft.server.v1_16_R3.EntityPainting;
import net.minecraft.server.v1_16_R3.EntityOcelot;
import net.minecraft.server.v1_16_R3.EntityMushroomCow;
import net.minecraft.server.v1_16_R3.EntityHorseMule;
import net.minecraft.server.v1_16_R3.EntityMinecartTNT;
import net.minecraft.server.v1_16_R3.EntityMinecartMobSpawner;
import net.minecraft.server.v1_16_R3.EntityMinecartHopper;
import net.minecraft.server.v1_16_R3.EntityMinecartFurnace;
import net.minecraft.server.v1_16_R3.EntityMinecartCommandBlock;
import net.minecraft.server.v1_16_R3.EntityMinecartChest;
import net.minecraft.server.v1_16_R3.EntityMinecartRideable;
import net.minecraft.server.v1_16_R3.EntityMagmaCube;
import net.minecraft.server.v1_16_R3.EntityLlamaSpit;
import net.minecraft.server.v1_16_R3.EntityLlama;
import net.minecraft.server.v1_16_R3.EntityLightning;
import net.minecraft.server.v1_16_R3.EntityLeash;
import net.minecraft.server.v1_16_R3.EntityLargeFireball;
import net.minecraft.server.v1_16_R3.EntityItemFrame;
import net.minecraft.server.v1_16_R3.EntityItem;
import net.minecraft.server.v1_16_R3.EntityIronGolem;
import net.minecraft.server.v1_16_R3.EntityIllagerIllusioner;
import net.minecraft.server.v1_16_R3.EntityZombieHusk;
import net.minecraft.server.v1_16_R3.EntityHorse;
import net.minecraft.server.v1_16_R3.EntityHoglin;
import net.minecraft.server.v1_16_R3.EntityGuardian;
import net.minecraft.server.v1_16_R3.EntityGiantZombie;
import net.minecraft.server.v1_16_R3.EntityGhast;
import net.minecraft.server.v1_16_R3.EntityFox;
import net.minecraft.server.v1_16_R3.EntityFireworks;
import net.minecraft.server.v1_16_R3.EntityFallingBlock;
import net.minecraft.server.v1_16_R3.EntityEnderSignal;
import net.minecraft.server.v1_16_R3.EntityExperienceOrb;
import net.minecraft.server.v1_16_R3.EntityEvokerFangs;
import net.minecraft.server.v1_16_R3.EntityEvoker;
import net.minecraft.server.v1_16_R3.EntityEndermite;
import net.minecraft.server.v1_16_R3.EntityEnderman;
import net.minecraft.server.v1_16_R3.EntityEnderDragon;
import net.minecraft.server.v1_16_R3.EntityEnderCrystal;
import net.minecraft.server.v1_16_R3.EntityGuardianElder;
import net.minecraft.server.v1_16_R3.EntityDrowned;
import net.minecraft.server.v1_16_R3.EntityDragonFireball;
import net.minecraft.server.v1_16_R3.EntityHorseDonkey;
import net.minecraft.server.v1_16_R3.EntityDolphin;
import net.minecraft.server.v1_16_R3.EntityCreeper;
import net.minecraft.server.v1_16_R3.EntityCow;
import net.minecraft.server.v1_16_R3.EntityCod;
import net.minecraft.server.v1_16_R3.EntityChicken;
import net.minecraft.server.v1_16_R3.EntityCaveSpider;
import net.minecraft.server.v1_16_R3.EntityCat;
import net.minecraft.server.v1_16_R3.EntityBoat;
import net.minecraft.server.v1_16_R3.EntityBlaze;
import net.minecraft.server.v1_16_R3.EntityBee;
import net.minecraft.server.v1_16_R3.EntityBat;
import net.minecraft.server.v1_16_R3.EntityTippedArrow;
import net.minecraft.server.v1_16_R3.EntityArmorStand;
import net.minecraft.server.v1_16_R3.EntityAreaEffectCloud;
import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_16_R3.IRegistry;
import java.util.Set;
import java.util.Iterator;
import java.util.Optional;
import net.minecraft.server.v1_16_R3.ResourceKey;
import java.util.Random;
import com.google.common.collect.Maps;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.MethodHandle;
import java.util.Map;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import com.google.common.collect.BiMap;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.util.function.Supplier;
import net.minecraft.server.v1_16_R3.RegistryBlocks;

public class CustomEntityRegistry extends RegistryBlocks implements Supplier<RegistryBlocks<EntityTypes<?>>>
{
    private final BiMap<MinecraftKey, EntityTypes> entities;
    private final BiMap<EntityTypes, MinecraftKey> entityClasses;
    private final Map<EntityTypes, Integer> entityIds;
    private final RegistryBlocks<EntityTypes<?>> wrapped;
    private static final MethodHandle IREGISTRY_LIFECYCLE;
    private static final MethodHandle IREGISTRY_RESOURCE_KEY;
    private static final BiMap<EntityTypes, Class<?>> minecraftClassMap;
    
    public CustomEntityRegistry(final RegistryBlocks<EntityTypes<?>> original) throws Throwable {
        super(original.a().getNamespace(), CustomEntityRegistry.IREGISTRY_RESOURCE_KEY.invoke((RegistryBlocks)original), CustomEntityRegistry.IREGISTRY_LIFECYCLE.invoke((RegistryBlocks)original));
        this.entities = (BiMap<MinecraftKey, EntityTypes>)HashBiMap.create();
        this.entityClasses = (BiMap<EntityTypes, MinecraftKey>)this.entities.inverse();
        this.entityIds = Maps.newHashMap();
        this.wrapped = original;
    }
    
    public int a(final Object key) {
        if (this.entityIds.containsKey(key)) {
            return this.entityIds.get(key);
        }
        return this.wrapped.a((Object)key);
    }
    
    public Object a(final Random paramRandom) {
        return this.wrapped.a(paramRandom);
    }
    
    public Object a(final ResourceKey key) {
        return this.wrapped.a(key);
    }
    
    public Optional c(final Object key) {
        return this.wrapped.c((Object)key);
    }
    
    public Object d(final ResourceKey key) {
        return this.wrapped.d(key);
    }
    
    public EntityTypes findType(final Class<?> search) {
        return (EntityTypes)CustomEntityRegistry.minecraftClassMap.inverse().get((Object)search);
    }
    
    public Object fromId(final int var0) {
        return this.wrapped.fromId(var0);
    }
    
    public RegistryBlocks<EntityTypes<?>> get() {
        return this.wrapped;
    }
    
    public EntityTypes get(final MinecraftKey key) {
        if (this.entities.containsKey((Object)key)) {
            return (EntityTypes)this.entities.get((Object)key);
        }
        return (EntityTypes)this.wrapped.get(key);
    }
    
    public MinecraftKey getKey(final Object value) {
        if (this.entityClasses.containsKey(value)) {
            return (MinecraftKey)this.entityClasses.get(value);
        }
        return this.wrapped.getKey((Object)value);
    }
    
    public Optional getOptional(final MinecraftKey var0) {
        if (this.entities.containsKey((Object)var0)) {
            return Optional.of(this.entities.get((Object)var0));
        }
        return this.wrapped.getOptional(var0);
    }
    
    public Iterator<Object> iterator() {
        return this.wrapped.iterator();
    }
    
    public Set<Object> keySet() {
        return this.wrapped.keySet();
    }
    
    public void put(final int entityId, final MinecraftKey key, final EntityTypes entityClass) {
        this.entities.put((Object)key, (Object)entityClass);
        this.entityIds.put(entityClass, entityId);
    }
    
    static {
        IREGISTRY_LIFECYCLE = NMS.getGetter(IRegistry.class, "bf");
        IREGISTRY_RESOURCE_KEY = NMS.getGetter(IRegistry.class, "b");
        (minecraftClassMap = (BiMap)HashBiMap.create()).put((Object)EntityTypes.AREA_EFFECT_CLOUD, (Object)EntityAreaEffectCloud.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ARMOR_STAND, (Object)EntityArmorStand.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ARROW, (Object)EntityTippedArrow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.BAT, (Object)EntityBat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.BEE, (Object)EntityBee.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.BLAZE, (Object)EntityBlaze.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.BOAT, (Object)EntityBoat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.CAT, (Object)EntityCat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.CAVE_SPIDER, (Object)EntityCaveSpider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.CHICKEN, (Object)EntityChicken.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.COD, (Object)EntityCod.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.COW, (Object)EntityCow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.CREEPER, (Object)EntityCreeper.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.DOLPHIN, (Object)EntityDolphin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.DONKEY, (Object)EntityHorseDonkey.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.DRAGON_FIREBALL, (Object)EntityDragonFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.DROWNED, (Object)EntityDrowned.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ELDER_GUARDIAN, (Object)EntityGuardianElder.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.END_CRYSTAL, (Object)EntityEnderCrystal.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ENDER_DRAGON, (Object)EntityEnderDragon.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ENDERMAN, (Object)EntityEnderman.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ENDERMITE, (Object)EntityEndermite.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.EVOKER, (Object)EntityEvoker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.EVOKER_FANGS, (Object)EntityEvokerFangs.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.EXPERIENCE_ORB, (Object)EntityExperienceOrb.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.EYE_OF_ENDER, (Object)EntityEnderSignal.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.FALLING_BLOCK, (Object)EntityFallingBlock.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.FIREWORK_ROCKET, (Object)EntityFireworks.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.FOX, (Object)EntityFox.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.GHAST, (Object)EntityGhast.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.GIANT, (Object)EntityGiantZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.GUARDIAN, (Object)EntityGuardian.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.HOGLIN, (Object)EntityHoglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.HORSE, (Object)EntityHorse.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.HUSK, (Object)EntityZombieHusk.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ILLUSIONER, (Object)EntityIllagerIllusioner.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.IRON_GOLEM, (Object)EntityIronGolem.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ITEM, (Object)EntityItem.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ITEM_FRAME, (Object)EntityItemFrame.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.FIREBALL, (Object)EntityLargeFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.LEASH_KNOT, (Object)EntityLeash.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.LIGHTNING_BOLT, (Object)EntityLightning.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.LLAMA, (Object)EntityLlama.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.LLAMA_SPIT, (Object)EntityLlamaSpit.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.MAGMA_CUBE, (Object)EntityMagmaCube.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.MINECART, (Object)EntityMinecartRideable.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.CHEST_MINECART, (Object)EntityMinecartChest.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.COMMAND_BLOCK_MINECART, (Object)EntityMinecartCommandBlock.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.FURNACE_MINECART, (Object)EntityMinecartFurnace.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.HOPPER_MINECART, (Object)EntityMinecartHopper.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SPAWNER_MINECART, (Object)EntityMinecartMobSpawner.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.TNT_MINECART, (Object)EntityMinecartTNT.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.MULE, (Object)EntityHorseMule.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.MOOSHROOM, (Object)EntityMushroomCow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.OCELOT, (Object)EntityOcelot.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PAINTING, (Object)EntityPainting.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PANDA, (Object)EntityPanda.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PARROT, (Object)EntityParrot.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PHANTOM, (Object)EntityPhantom.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PIG, (Object)EntityPig.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PIGLIN, (Object)EntityPiglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PIGLIN_BRUTE, (Object)EntityPiglinBrute.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PILLAGER, (Object)EntityPillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.POLAR_BEAR, (Object)EntityPolarBear.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.TNT, (Object)EntityTNTPrimed.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.PUFFERFISH, (Object)EntityPufferFish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.RABBIT, (Object)EntityRabbit.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.RAVAGER, (Object)EntityRavager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SALMON, (Object)EntitySalmon.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SHEEP, (Object)EntitySheep.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SHULKER, (Object)EntityShulker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SHULKER_BULLET, (Object)EntityShulkerBullet.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SILVERFISH, (Object)EntitySilverfish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SKELETON, (Object)EntitySkeleton.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SKELETON_HORSE, (Object)EntityHorseSkeleton.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SLIME, (Object)EntitySlime.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SMALL_FIREBALL, (Object)EntitySmallFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SNOW_GOLEM, (Object)EntitySnowman.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SNOWBALL, (Object)EntitySnowball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SPECTRAL_ARROW, (Object)EntitySpectralArrow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SPIDER, (Object)EntitySpider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.SQUID, (Object)EntitySquid.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.STRAY, (Object)EntitySkeletonStray.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.STRIDER, (Object)EntityStrider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.EGG, (Object)EntityEgg.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ENDER_PEARL, (Object)EntityEnderPearl.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.EXPERIENCE_BOTTLE, (Object)EntityThrownExpBottle.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.POTION, (Object)EntityPotion.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.TRIDENT, (Object)EntityThrownTrident.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.TRADER_LLAMA, (Object)EntityLlamaTrader.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.TROPICAL_FISH, (Object)EntityTropicalFish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.TURTLE, (Object)EntityTurtle.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.VEX, (Object)EntityVex.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.VILLAGER, (Object)EntityVillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.VINDICATOR, (Object)EntityVindicator.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.WANDERING_TRADER, (Object)EntityVillagerTrader.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.WITCH, (Object)EntityWitch.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.WITHER, (Object)EntityWither.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.WITHER_SKELETON, (Object)EntitySkeletonWither.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.WITHER_SKULL, (Object)EntityWitherSkull.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.WOLF, (Object)EntityWolf.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ZOGLIN, (Object)EntityZoglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ZOMBIE, (Object)EntityZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ZOMBIE_HORSE, (Object)EntityHorseZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ZOMBIE_VILLAGER, (Object)EntityZombieVillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ZOMBIFIED_PIGLIN, (Object)EntityPigZombie.class);
    }
}
