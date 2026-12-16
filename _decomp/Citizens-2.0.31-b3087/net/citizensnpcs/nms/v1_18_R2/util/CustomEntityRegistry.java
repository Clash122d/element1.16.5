// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.world.entity.projectile.EntityFishingHook;
import net.minecraft.world.entity.monster.EntityPigZombie;
import net.minecraft.world.entity.monster.EntityZombieVillager;
import net.minecraft.world.entity.animal.horse.EntityHorseZombie;
import net.minecraft.world.entity.monster.EntityZombie;
import net.minecraft.world.entity.monster.EntityZoglin;
import net.minecraft.world.entity.animal.EntityWolf;
import net.minecraft.world.entity.projectile.EntityWitherSkull;
import net.minecraft.world.entity.monster.EntitySkeletonWither;
import net.minecraft.world.entity.boss.wither.EntityWither;
import net.minecraft.world.entity.monster.EntityWitch;
import net.minecraft.world.entity.npc.EntityVillagerTrader;
import net.minecraft.world.entity.monster.EntityVindicator;
import net.minecraft.world.entity.npc.EntityVillager;
import net.minecraft.world.entity.monster.EntityVex;
import net.minecraft.world.entity.animal.EntityTurtle;
import net.minecraft.world.entity.animal.EntityTropicalFish;
import net.minecraft.world.entity.animal.horse.EntityLlamaTrader;
import net.minecraft.world.entity.projectile.EntityThrownTrident;
import net.minecraft.world.entity.projectile.EntityPotion;
import net.minecraft.world.entity.projectile.EntityThrownExpBottle;
import net.minecraft.world.entity.projectile.EntityEnderPearl;
import net.minecraft.world.entity.projectile.EntityEgg;
import net.minecraft.world.entity.monster.EntityStrider;
import net.minecraft.world.entity.monster.EntitySkeletonStray;
import net.minecraft.world.entity.animal.EntitySquid;
import net.minecraft.world.entity.monster.EntitySpider;
import net.minecraft.world.entity.projectile.EntitySpectralArrow;
import net.minecraft.world.entity.projectile.EntitySnowball;
import net.minecraft.world.entity.animal.EntitySnowman;
import net.minecraft.world.entity.projectile.EntitySmallFireball;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.entity.animal.horse.EntityHorseSkeleton;
import net.minecraft.world.entity.monster.EntitySkeleton;
import net.minecraft.world.entity.monster.EntitySilverfish;
import net.minecraft.world.entity.projectile.EntityShulkerBullet;
import net.minecraft.world.entity.monster.EntityShulker;
import net.minecraft.world.entity.animal.EntitySheep;
import net.minecraft.world.entity.animal.EntitySalmon;
import net.minecraft.world.entity.monster.EntityRavager;
import net.minecraft.world.entity.animal.EntityRabbit;
import net.minecraft.world.entity.animal.EntityPufferFish;
import net.minecraft.world.entity.item.EntityTNTPrimed;
import net.minecraft.world.entity.animal.EntityPolarBear;
import net.minecraft.world.entity.monster.EntityPillager;
import net.minecraft.world.entity.monster.piglin.EntityPiglinBrute;
import net.minecraft.world.entity.monster.piglin.EntityPiglin;
import net.minecraft.world.entity.animal.EntityPig;
import net.minecraft.world.entity.monster.EntityPhantom;
import net.minecraft.world.entity.animal.EntityParrot;
import net.minecraft.world.entity.animal.EntityPanda;
import net.minecraft.world.entity.decoration.EntityPainting;
import net.minecraft.world.entity.animal.EntityOcelot;
import net.minecraft.world.entity.animal.EntityMushroomCow;
import net.minecraft.world.entity.animal.horse.EntityHorseMule;
import net.minecraft.world.entity.vehicle.EntityMinecartTNT;
import net.minecraft.world.entity.vehicle.EntityMinecartMobSpawner;
import net.minecraft.world.entity.vehicle.EntityMinecartHopper;
import net.minecraft.world.entity.vehicle.EntityMinecartFurnace;
import net.minecraft.world.entity.vehicle.EntityMinecartCommandBlock;
import net.minecraft.world.entity.vehicle.EntityMinecartChest;
import net.minecraft.world.entity.vehicle.EntityMinecartRideable;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.entity.monster.EntityMagmaCube;
import net.minecraft.world.entity.projectile.EntityLlamaSpit;
import net.minecraft.world.entity.animal.horse.EntityLlama;
import net.minecraft.world.entity.EntityLightning;
import net.minecraft.world.entity.decoration.EntityLeash;
import net.minecraft.world.entity.projectile.EntityLargeFireball;
import net.minecraft.world.entity.decoration.EntityItemFrame;
import net.minecraft.world.entity.item.EntityItem;
import net.minecraft.world.entity.animal.EntityIronGolem;
import net.minecraft.world.entity.monster.EntityIllagerIllusioner;
import net.minecraft.world.entity.monster.EntityZombieHusk;
import net.minecraft.world.entity.animal.horse.EntityHorse;
import net.minecraft.world.entity.monster.hoglin.EntityHoglin;
import net.minecraft.world.entity.monster.EntityGuardian;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.GlowSquid;
import net.minecraft.world.entity.decoration.GlowItemFrame;
import net.minecraft.world.entity.monster.EntityGiantZombie;
import net.minecraft.world.entity.monster.EntityGhast;
import net.minecraft.world.entity.animal.EntityFox;
import net.minecraft.world.entity.projectile.EntityFireworks;
import net.minecraft.world.entity.item.EntityFallingBlock;
import net.minecraft.world.entity.projectile.EntityEnderSignal;
import net.minecraft.world.entity.EntityExperienceOrb;
import net.minecraft.world.entity.projectile.EntityEvokerFangs;
import net.minecraft.world.entity.monster.EntityEvoker;
import net.minecraft.world.entity.monster.EntityEndermite;
import net.minecraft.world.entity.monster.EntityEnderman;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderDragon;
import net.minecraft.world.entity.boss.enderdragon.EntityEnderCrystal;
import net.minecraft.world.entity.monster.EntityGuardianElder;
import net.minecraft.world.entity.monster.EntityDrowned;
import net.minecraft.world.entity.projectile.EntityDragonFireball;
import net.minecraft.world.entity.animal.horse.EntityHorseDonkey;
import net.minecraft.world.entity.animal.EntityDolphin;
import net.minecraft.world.entity.monster.EntityCreeper;
import net.minecraft.world.entity.animal.EntityCow;
import net.minecraft.world.entity.animal.EntityCod;
import net.minecraft.world.entity.animal.EntityChicken;
import net.minecraft.world.entity.monster.EntityCaveSpider;
import net.minecraft.world.entity.animal.EntityCat;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.projectile.EntityTippedArrow;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.EntityAreaEffectCloud;
import com.mojang.serialization.Lifecycle;
import net.minecraft.core.IRegistry;
import net.citizensnpcs.util.NMS;
import java.util.function.Function;
import net.minecraft.core.RegistryMaterials;
import java.util.Iterator;
import java.util.stream.Stream;
import net.minecraft.tags.TagKey;
import java.util.Random;
import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.ResourceKey;
import com.google.common.collect.Maps;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.MethodHandle;
import java.util.Map;
import net.minecraft.resources.MinecraftKey;
import com.google.common.collect.BiMap;
import net.minecraft.world.entity.EntityTypes;
import java.util.function.Supplier;
import net.minecraft.core.RegistryBlocks;

public class CustomEntityRegistry extends RegistryBlocks implements Supplier<RegistryBlocks<EntityTypes<?>>>
{
    private final BiMap<MinecraftKey, EntityTypes> entities;
    private final BiMap<EntityTypes, MinecraftKey> entityClasses;
    private final Map<EntityTypes, Integer> entityIds;
    private final RegistryBlocks<EntityTypes<?>> wrapped;
    private static final MethodHandle IREGISTRY_CUSTOM_HOLDER_PROVDER;
    private static final MethodHandle IREGISTRY_LIFECYCLE;
    private static final MethodHandle IREGISTRY_RESOURCE_KEY;
    private static final BiMap<EntityTypes, Class<?>> minecraftClassMap;
    
    public CustomEntityRegistry(final RegistryBlocks<EntityTypes<?>> original) throws Throwable {
        super(original.a().b(), CustomEntityRegistry.IREGISTRY_RESOURCE_KEY.invoke((RegistryBlocks)original), CustomEntityRegistry.IREGISTRY_LIFECYCLE.invoke((RegistryBlocks)original), CustomEntityRegistry.IREGISTRY_CUSTOM_HOLDER_PROVDER.invoke((RegistryBlocks)original));
        this.entities = (BiMap<MinecraftKey, EntityTypes>)HashBiMap.create();
        this.entityClasses = (BiMap<EntityTypes, MinecraftKey>)this.entities.inverse();
        this.entityIds = Maps.newHashMap();
        this.wrapped = original;
    }
    
    public Object a(final int var0) {
        return this.wrapped.a(var0);
    }
    
    public Object b(final int var0) {
        return this.wrapped.b(var0);
    }
    
    public boolean d(final ResourceKey var0) {
        return this.wrapped.d(var0);
    }
    
    public boolean c(final MinecraftKey var0) {
        return this.wrapped.c(var0);
    }
    
    public Set<Object> e() {
        return this.wrapped.e();
    }
    
    public EntityTypes findType(final Class<?> search) {
        return (EntityTypes)CustomEntityRegistry.minecraftClassMap.inverse().get((Object)search);
    }
    
    public RegistryBlocks<EntityTypes<?>> get() {
        return this.wrapped;
    }
    
    public EntityTypes get(final ResourceKey key) {
        return (EntityTypes)this.wrapped.a(key);
    }
    
    public EntityTypes get(final MinecraftKey key) {
        if (this.entities.containsKey((Object)key)) {
            return (EntityTypes)this.entities.get((Object)key);
        }
        return (EntityTypes)this.wrapped.a(key);
    }
    
    public Optional c(final int var0) {
        return this.wrapped.c(var0);
    }
    
    public Optional b(final ResourceKey var0) {
        return this.wrapped.b(var0);
    }
    
    public int a(final Object key) {
        if (this.entityIds.containsKey(key)) {
            return this.entityIds.get(key);
        }
        return this.wrapped.a((Object)key);
    }
    
    public MinecraftKey b(final Object value) {
        if (this.entityClasses.containsKey(value)) {
            return (MinecraftKey)this.entityClasses.get(value);
        }
        return this.wrapped.b((Object)value);
    }
    
    public Optional e(final ResourceKey var0) {
        return this.wrapped.e(var0);
    }
    
    public Optional b(final MinecraftKey var0) {
        if (this.entities.containsKey((Object)var0)) {
            return Optional.of(this.entities.get((Object)var0));
        }
        return this.wrapped.b(var0);
    }
    
    public EntityTypes getOrThrow(final ResourceKey key) {
        return (EntityTypes)this.wrapped.f(key);
    }
    
    public Optional a(final Random paramRandom) {
        return this.wrapped.a(paramRandom);
    }
    
    public Optional c(final Object var0) {
        return this.wrapped.c((Object)var0);
    }
    
    public Optional c(final TagKey var0) {
        return this.wrapped.c(var0);
    }
    
    public Stream h() {
        return this.wrapped.h();
    }
    
    public Stream g() {
        return this.wrapped.g();
    }
    
    public Iterator<Object> iterator() {
        return this.wrapped.iterator();
    }
    
    public Set<Object> d() {
        return this.wrapped.d();
    }
    
    public void put(final int entityId, final MinecraftKey key, final EntityTypes entityClass) {
        this.entities.put((Object)key, (Object)entityClass);
        this.entityIds.put(entityClass, entityId);
    }
    
    public int b() {
        return this.wrapped.b();
    }
    
    static {
        IREGISTRY_CUSTOM_HOLDER_PROVDER = NMS.getFirstGetter(RegistryMaterials.class, Function.class);
        IREGISTRY_LIFECYCLE = NMS.getFirstGetter(IRegistry.class, Lifecycle.class);
        IREGISTRY_RESOURCE_KEY = NMS.getGetter(IRegistry.class, "bE");
        (minecraftClassMap = (BiMap)HashBiMap.create()).put((Object)EntityTypes.b, (Object)EntityAreaEffectCloud.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.c, (Object)EntityArmorStand.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.d, (Object)EntityTippedArrow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.e, (Object)Axolotl.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.f, (Object)EntityBat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.g, (Object)EntityBee.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.h, (Object)EntityBlaze.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.i, (Object)EntityBoat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.j, (Object)EntityCat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.k, (Object)EntityCaveSpider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.l, (Object)EntityChicken.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.m, (Object)EntityCod.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.n, (Object)EntityCow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.o, (Object)EntityCreeper.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.p, (Object)EntityDolphin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.q, (Object)EntityHorseDonkey.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.r, (Object)EntityDragonFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.s, (Object)EntityDrowned.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.t, (Object)EntityGuardianElder.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.u, (Object)EntityEnderCrystal.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.v, (Object)EntityEnderDragon.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.w, (Object)EntityEnderman.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.x, (Object)EntityEndermite.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.y, (Object)EntityEvoker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.z, (Object)EntityEvokerFangs.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.A, (Object)EntityExperienceOrb.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.B, (Object)EntityEnderSignal.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.C, (Object)EntityFallingBlock.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.D, (Object)EntityFireworks.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.E, (Object)EntityFox.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.F, (Object)EntityGhast.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.G, (Object)EntityGiantZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.H, (Object)GlowItemFrame.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.I, (Object)GlowSquid.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.J, (Object)Goat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.K, (Object)EntityGuardian.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.L, (Object)EntityHoglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.M, (Object)EntityHorse.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.N, (Object)EntityZombieHusk.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.O, (Object)EntityIllagerIllusioner.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.P, (Object)EntityIronGolem.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.Q, (Object)EntityItem.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.R, (Object)EntityItemFrame.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.S, (Object)EntityLargeFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.T, (Object)EntityLeash.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.U, (Object)EntityLightning.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.V, (Object)EntityLlama.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.W, (Object)EntityLlamaSpit.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.X, (Object)EntityMagmaCube.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.Y, (Object)Marker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.Z, (Object)EntityMinecartRideable.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aa, (Object)EntityMinecartChest.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ab, (Object)EntityMinecartCommandBlock.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ac, (Object)EntityMinecartFurnace.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ad, (Object)EntityMinecartHopper.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ae, (Object)EntityMinecartMobSpawner.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.af, (Object)EntityMinecartTNT.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ag, (Object)EntityHorseMule.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ah, (Object)EntityMushroomCow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ai, (Object)EntityOcelot.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aj, (Object)EntityPainting.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ak, (Object)EntityPanda.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.al, (Object)EntityParrot.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.am, (Object)EntityPhantom.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.an, (Object)EntityPig.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ao, (Object)EntityPiglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ap, (Object)EntityPiglinBrute.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aq, (Object)EntityPillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ar, (Object)EntityPolarBear.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.as, (Object)EntityTNTPrimed.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.at, (Object)EntityPufferFish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.au, (Object)EntityRabbit.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.av, (Object)EntityRavager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aw, (Object)EntitySalmon.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ax, (Object)EntitySheep.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ay, (Object)EntityShulker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.az, (Object)EntityShulkerBullet.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aA, (Object)EntitySilverfish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aB, (Object)EntitySkeleton.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aC, (Object)EntityHorseSkeleton.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aD, (Object)EntitySlime.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aE, (Object)EntitySmallFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aF, (Object)EntitySnowman.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aG, (Object)EntitySnowball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aH, (Object)EntitySpectralArrow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aI, (Object)EntitySpider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aJ, (Object)EntitySquid.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aK, (Object)EntitySkeletonStray.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aL, (Object)EntityStrider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aM, (Object)EntityEgg.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aN, (Object)EntityEnderPearl.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aO, (Object)EntityThrownExpBottle.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aP, (Object)EntityPotion.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aQ, (Object)EntityThrownTrident.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aR, (Object)EntityLlamaTrader.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aS, (Object)EntityTropicalFish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aT, (Object)EntityTurtle.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aU, (Object)EntityVex.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aV, (Object)EntityVillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aW, (Object)EntityVindicator.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aX, (Object)EntityVillagerTrader.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aY, (Object)EntityWitch.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aZ, (Object)EntityWither.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ba, (Object)EntitySkeletonWither.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bb, (Object)EntityWitherSkull.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bc, (Object)EntityWolf.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bd, (Object)EntityZoglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.be, (Object)EntityZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bf, (Object)EntityHorseZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bg, (Object)EntityZombieVillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bh, (Object)EntityPigZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bj, (Object)EntityFishingHook.class);
    }
}
