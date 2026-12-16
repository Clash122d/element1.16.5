// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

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
import net.minecraft.world.entity.monster.warden.Warden;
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
import net.minecraft.world.entity.animal.frog.Tadpole;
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
import net.minecraft.world.entity.Interaction;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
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
import net.minecraft.world.entity.animal.frog.Frog;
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
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.EntityCat;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.entity.vehicle.EntityBoat;
import net.minecraft.world.entity.monster.EntityBlaze;
import net.minecraft.world.entity.animal.EntityBee;
import net.minecraft.world.entity.ambient.EntityBat;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.projectile.EntityTippedArrow;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.EntityAreaEffectCloud;
import net.minecraft.world.entity.animal.allay.Allay;
import net.citizensnpcs.util.NMS;
import net.minecraft.core.RegistryMaterials;
import com.mojang.serialization.Lifecycle;
import java.util.Iterator;
import net.minecraft.core.HolderOwner;
import com.mojang.datafixers.util.Pair;
import java.util.stream.Stream;
import net.minecraft.core.HolderSet;
import net.minecraft.util.RandomSource;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.HolderGetter;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.Holder;
import java.util.List;
import net.minecraft.tags.TagKey;
import net.minecraft.core.HolderLookup;
import com.google.common.collect.Maps;
import com.google.common.collect.HashBiMap;
import net.minecraft.core.RegistryBlocks;
import java.lang.invoke.MethodHandle;
import java.util.Map;
import net.minecraft.resources.MinecraftKey;
import com.google.common.collect.BiMap;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.core.DefaultedMappedRegistry;

public class CustomEntityRegistry extends DefaultedMappedRegistry<EntityTypes<?>> implements Supplier<DefaultedMappedRegistry<EntityTypes<?>>>
{
    private final BiMap<MinecraftKey, EntityTypes> entities;
    private final BiMap<EntityTypes, MinecraftKey> entityClasses;
    private final Map<EntityTypes, Integer> entityIds;
    private final DefaultedMappedRegistry<EntityTypes<?>> wrapped;
    private static final MethodHandle IREGISTRY_LIFECYCLE;
    private static final MethodHandle IREGISTRY_RESOURCE_KEY;
    private static final BiMap<EntityTypes, Class<?>> minecraftClassMap;
    
    public CustomEntityRegistry(final RegistryBlocks<EntityTypes<?>> original) throws Throwable {
        super(original.a().b(), CustomEntityRegistry.IREGISTRY_RESOURCE_KEY.invoke((RegistryBlocks)original), CustomEntityRegistry.IREGISTRY_LIFECYCLE.invoke((RegistryBlocks)original), true);
        this.entities = (BiMap<MinecraftKey, EntityTypes>)HashBiMap.create();
        this.entityClasses = (BiMap<EntityTypes, MinecraftKey>)this.entities.inverse();
        this.entityIds = Maps.newHashMap();
        this.wrapped = (DefaultedMappedRegistry<EntityTypes<?>>)original;
    }
    
    public HolderLookup.c<EntityTypes<?>> p() {
        return (HolderLookup.c<EntityTypes<?>>)this.wrapped.p();
    }
    
    public void a(final Map<TagKey<EntityTypes<?>>, List<Holder<EntityTypes<?>>>> map) {
        this.wrapped.a((Map)map);
    }
    
    public EntityTypes byId(final int var0) {
        return (EntityTypes)this.wrapped.a(var0);
    }
    
    public EntityTypes byIdOrThrow(final int var0) {
        return (EntityTypes)this.wrapped.b(var0);
    }
    
    public boolean c(final ResourceKey<EntityTypes<?>> var0) {
        return this.wrapped.c((ResourceKey)var0);
    }
    
    public boolean c(final MinecraftKey var0) {
        return this.wrapped.c(var0);
    }
    
    public HolderGetter<EntityTypes<?>> n() {
        return (HolderGetter<EntityTypes<?>>)this.wrapped.n();
    }
    
    public Set<Map.Entry<ResourceKey<EntityTypes<?>>, EntityTypes<?>>> g() {
        return this.wrapped.g();
    }
    
    public EntityTypes findType(final Class<?> search) {
        return (EntityTypes)CustomEntityRegistry.minecraftClassMap.inverse().get((Object)search);
    }
    
    public DefaultedMappedRegistry<EntityTypes<?>> get() {
        return this.wrapped;
    }
    
    public EntityTypes get(final ResourceKey<EntityTypes<?>> key) {
        return (EntityTypes)this.wrapped.a((ResourceKey)key);
    }
    
    public EntityTypes get(final MinecraftKey key) {
        if (this.entities.containsKey((Object)key)) {
            return (EntityTypes)this.entities.get((Object)key);
        }
        return (EntityTypes)this.wrapped.a(key);
    }
    
    public Optional<Holder.c<EntityTypes<?>>> c(final int var0) {
        return this.wrapped.c(var0);
    }
    
    public Optional<Holder.c<EntityTypes<?>>> b(final ResourceKey<EntityTypes<?>> var0) {
        return this.wrapped.b((ResourceKey)var0);
    }
    
    public int getId(final EntityTypes key) {
        if (this.entityIds.containsKey(key)) {
            return this.entityIds.get(key);
        }
        return this.wrapped.a((Object)key);
    }
    
    public MinecraftKey getKey(final EntityTypes value) {
        if (this.entityClasses.containsKey((Object)value)) {
            return (MinecraftKey)this.entityClasses.get((Object)value);
        }
        return this.wrapped.b((Object)value);
    }
    
    public Optional<EntityTypes<?>> d(final ResourceKey<EntityTypes<?>> var0) {
        return this.wrapped.d((ResourceKey)var0);
    }
    
    public Optional<EntityTypes<?>> b(final MinecraftKey var0) {
        if (this.entities.containsKey((Object)var0)) {
            return Optional.of(this.entities.get((Object)var0));
        }
        return this.wrapped.b(var0);
    }
    
    public Optional<Holder.c<EntityTypes<?>>> a(final RandomSource paramRandom) {
        return this.wrapped.a(paramRandom);
    }
    
    public Optional<ResourceKey<EntityTypes<?>>> getResourceKey(final EntityTypes<?> var0) {
        return this.wrapped.c((Object)var0);
    }
    
    public Optional<HolderSet.Named<EntityTypes<?>>> b(final TagKey<EntityTypes<?>> var0) {
        return this.wrapped.b((TagKey)var0);
    }
    
    public Stream<TagKey<EntityTypes<?>>> j() {
        return this.wrapped.j();
    }
    
    public Stream<Pair<TagKey<EntityTypes<?>>, HolderSet.Named<EntityTypes<?>>>> i() {
        return this.wrapped.i();
    }
    
    public HolderOwner<EntityTypes<?>> o() {
        return (HolderOwner<EntityTypes<?>>)this.wrapped.o();
    }
    
    public Stream<Holder.c<EntityTypes<?>>> h() {
        return this.wrapped.h();
    }
    
    public boolean k() {
        return this.wrapped.k();
    }
    
    public Iterator<EntityTypes<?>> iterator() {
        return this.wrapped.iterator();
    }
    
    public Set<MinecraftKey> e() {
        return this.wrapped.e();
    }
    
    public Lifecycle lifecycle(final EntityTypes type) {
        return this.wrapped.e((Object)type);
    }
    
    public void put(final int entityId, final MinecraftKey key, final EntityTypes entityClass) {
        this.entities.put((Object)key, (Object)entityClass);
        this.entityIds.put(entityClass, entityId);
    }
    
    public Set<ResourceKey<EntityTypes<?>>> f() {
        return this.wrapped.f();
    }
    
    public void m() {
        this.wrapped.m();
    }
    
    public int b() {
        return this.wrapped.b();
    }
    
    static {
        IREGISTRY_LIFECYCLE = NMS.getFirstGetter(RegistryMaterials.class, Lifecycle.class);
        IREGISTRY_RESOURCE_KEY = NMS.getFirstGetter(RegistryMaterials.class, ResourceKey.class);
        (minecraftClassMap = (BiMap)HashBiMap.create()).put((Object)EntityTypes.b, (Object)Allay.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.c, (Object)EntityAreaEffectCloud.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.d, (Object)EntityArmorStand.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.e, (Object)EntityTippedArrow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.f, (Object)Axolotl.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.g, (Object)EntityBat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.h, (Object)EntityBee.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.i, (Object)EntityBlaze.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.k, (Object)EntityBoat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.o, (Object)ChestBoat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.m, (Object)EntityCat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.l, (Object)Camel.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.n, (Object)EntityCaveSpider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.q, (Object)EntityChicken.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.r, (Object)EntityCod.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.t, (Object)EntityCow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.u, (Object)EntityCreeper.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.v, (Object)EntityDolphin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.w, (Object)EntityHorseDonkey.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.x, (Object)EntityDragonFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.y, (Object)EntityDrowned.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.A, (Object)EntityGuardianElder.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.B, (Object)EntityEnderCrystal.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.C, (Object)EntityEnderDragon.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.E, (Object)EntityEnderman.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.F, (Object)EntityEndermite.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.G, (Object)EntityEvoker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.H, (Object)EntityEvokerFangs.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.J, (Object)EntityExperienceOrb.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.K, (Object)EntityEnderSignal.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.L, (Object)EntityFallingBlock.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.M, (Object)EntityFireworks.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.N, (Object)EntityFox.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.O, (Object)Frog.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.Q, (Object)EntityGhast.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.R, (Object)EntityGiantZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.S, (Object)GlowItemFrame.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.T, (Object)GlowSquid.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.U, (Object)Goat.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.V, (Object)EntityGuardian.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.W, (Object)EntityHoglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.Y, (Object)EntityHorse.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.Z, (Object)EntityZombieHusk.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aa, (Object)EntityIllagerIllusioner.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ac, (Object)EntityIronGolem.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ad, (Object)EntityItem.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.af, (Object)EntityItemFrame.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ag, (Object)EntityLargeFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ah, (Object)EntityLeash.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ai, (Object)EntityLightning.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aj, (Object)EntityLlama.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ak, (Object)EntityLlamaSpit.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.al, (Object)EntityMagmaCube.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.am, (Object)Marker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.an, (Object)EntityMinecartRideable.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.p, (Object)EntityMinecartChest.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.s, (Object)EntityMinecartCommandBlock.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.P, (Object)EntityMinecartFurnace.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.X, (Object)EntityMinecartHopper.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aQ, (Object)EntityMinecartMobSpawner.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aZ, (Object)EntityMinecartTNT.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ap, (Object)EntityHorseMule.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ao, (Object)EntityMushroomCow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aq, (Object)EntityOcelot.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ar, (Object)EntityPainting.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.as, (Object)EntityPanda.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.at, (Object)EntityParrot.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.au, (Object)EntityPhantom.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.av, (Object)EntityPig.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aw, (Object)EntityPiglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ax, (Object)EntityPiglinBrute.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ay, (Object)EntityPillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.az, (Object)EntityPolarBear.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aY, (Object)EntityTNTPrimed.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aB, (Object)EntityPufferFish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aC, (Object)EntityRabbit.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aD, (Object)EntityRavager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aE, (Object)EntitySalmon.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aF, (Object)EntitySheep.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aG, (Object)EntityShulker.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aH, (Object)EntityShulkerBullet.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aN, (Object)Sniffer.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.j, (Object)Display.BlockDisplay.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ae, (Object)Display.ItemDisplay.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aX, (Object)Display.TextDisplay.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ab, (Object)Interaction.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aI, (Object)EntitySilverfish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aJ, (Object)EntitySkeleton.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aK, (Object)EntityHorseSkeleton.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aL, (Object)EntitySlime.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aM, (Object)EntitySmallFireball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aO, (Object)EntitySnowman.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aP, (Object)EntitySnowball.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aR, (Object)EntitySpectralArrow.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aS, (Object)EntitySpider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aT, (Object)EntitySquid.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aU, (Object)EntitySkeletonStray.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aV, (Object)EntityStrider.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aW, (Object)Tadpole.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.z, (Object)EntityEgg.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.D, (Object)EntityEnderPearl.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.I, (Object)EntityThrownExpBottle.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.aA, (Object)EntityPotion.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bb, (Object)EntityThrownTrident.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.ba, (Object)EntityLlamaTrader.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bc, (Object)EntityTropicalFish.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bd, (Object)EntityTurtle.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.be, (Object)EntityVex.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bf, (Object)EntityVillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bg, (Object)EntityVindicator.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bh, (Object)EntityVillagerTrader.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bi, (Object)Warden.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bj, (Object)EntityWitch.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bk, (Object)EntityWither.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bl, (Object)EntitySkeletonWither.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bm, (Object)EntityWitherSkull.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bn, (Object)EntityWolf.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bo, (Object)EntityZoglin.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bp, (Object)EntityZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bq, (Object)EntityHorseZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.br, (Object)EntityZombieVillager.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bs, (Object)EntityPigZombie.class);
        CustomEntityRegistry.minecraftClassMap.put((Object)EntityTypes.bu, (Object)EntityFishingHook.class);
    }
}
