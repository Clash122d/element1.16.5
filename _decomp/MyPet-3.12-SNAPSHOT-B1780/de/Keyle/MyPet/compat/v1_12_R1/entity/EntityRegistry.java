// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_12_R1.entity;

import java.util.HashMap;
import java.lang.invoke.MethodHandle;
import net.minecraft.server.v1_12_R1.EntityTypes;
import java.util.Arrays;
import java.util.Iterator;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.lang.reflect.Constructor;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.World;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyZombieVillager;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyZombieHorse;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyZombie;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyVindicator;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyVillager;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyVex;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyWolf;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyWitherSkeleton;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyWither;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyWitch;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyStray;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySquid;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySpider;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySnowman;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySlime;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySkeletonHorse;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySkeleton;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySilverfish;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMySheep;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyRabbit;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyPolarBear;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyPigZombie;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyPig;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyParrot;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyOcelot;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyMule;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyMooshroom;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyMagmaCube;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyLlama;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyIronGolem;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyIllusioner;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyHusk;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyHorse;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyGuardian;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyGiant;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyGhast;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyEvoker;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyEndermite;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyEnderman;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyEnderDragon;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyElderGuardian;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyDonkey;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyCreeper;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyCow;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyChicken;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyCaveSpider;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyBlaze;
import de.Keyle.MyPet.compat.v1_12_R1.entity.types.EntityMyBat;
import net.minecraft.server.v1_12_R1.RegistryID;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_12_R1.Entity;
import net.minecraft.server.v1_12_R1.MinecraftKey;
import net.minecraft.server.v1_12_R1.RegistryMaterials;
import java.lang.reflect.Field;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Map;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_12_R1")
public class EntityRegistry extends de.Keyle.MyPet.api.entity.EntityRegistry
{
    protected static Map<MyPetType, Class<? extends EntityMyPet>> entityClasses;
    Field RegistryMaterials_a;
    Field RegistryID_b;
    Field RegistryID_c;
    Field RegistryID_d;
    private RegistryMaterials<MinecraftKey, Class<? extends Entity>> custReg;
    
    public EntityRegistry() {
        this.RegistryMaterials_a = ReflectionUtil.getField(RegistryMaterials.class, "a");
        this.RegistryID_b = ReflectionUtil.getField(RegistryID.class, "b");
        this.RegistryID_c = ReflectionUtil.getField(RegistryID.class, "c");
        this.RegistryID_d = ReflectionUtil.getField(RegistryID.class, "d");
        this.custReg = null;
        EntityRegistry.entityClasses.put(MyPetType.Bat, EntityMyBat.class);
        EntityRegistry.entityClasses.put(MyPetType.Blaze, EntityMyBlaze.class);
        EntityRegistry.entityClasses.put(MyPetType.CaveSpider, EntityMyCaveSpider.class);
        EntityRegistry.entityClasses.put(MyPetType.Chicken, EntityMyChicken.class);
        EntityRegistry.entityClasses.put(MyPetType.Cow, EntityMyCow.class);
        EntityRegistry.entityClasses.put(MyPetType.Creeper, EntityMyCreeper.class);
        EntityRegistry.entityClasses.put(MyPetType.Donkey, EntityMyDonkey.class);
        EntityRegistry.entityClasses.put(MyPetType.ElderGuardian, EntityMyElderGuardian.class);
        EntityRegistry.entityClasses.put(MyPetType.EnderDragon, EntityMyEnderDragon.class);
        EntityRegistry.entityClasses.put(MyPetType.Enderman, EntityMyEnderman.class);
        EntityRegistry.entityClasses.put(MyPetType.Endermite, EntityMyEndermite.class);
        EntityRegistry.entityClasses.put(MyPetType.Evoker, EntityMyEvoker.class);
        EntityRegistry.entityClasses.put(MyPetType.Ghast, EntityMyGhast.class);
        EntityRegistry.entityClasses.put(MyPetType.Giant, EntityMyGiant.class);
        EntityRegistry.entityClasses.put(MyPetType.Guardian, EntityMyGuardian.class);
        EntityRegistry.entityClasses.put(MyPetType.Horse, EntityMyHorse.class);
        EntityRegistry.entityClasses.put(MyPetType.Husk, EntityMyHusk.class);
        EntityRegistry.entityClasses.put(MyPetType.Illusioner, EntityMyIllusioner.class);
        EntityRegistry.entityClasses.put(MyPetType.IronGolem, EntityMyIronGolem.class);
        EntityRegistry.entityClasses.put(MyPetType.Llama, EntityMyLlama.class);
        EntityRegistry.entityClasses.put(MyPetType.MagmaCube, EntityMyMagmaCube.class);
        EntityRegistry.entityClasses.put(MyPetType.Mooshroom, EntityMyMooshroom.class);
        EntityRegistry.entityClasses.put(MyPetType.Mule, EntityMyMule.class);
        EntityRegistry.entityClasses.put(MyPetType.Ocelot, EntityMyOcelot.class);
        EntityRegistry.entityClasses.put(MyPetType.Parrot, EntityMyParrot.class);
        EntityRegistry.entityClasses.put(MyPetType.Pig, EntityMyPig.class);
        EntityRegistry.entityClasses.put(MyPetType.PigZombie, EntityMyPigZombie.class);
        EntityRegistry.entityClasses.put(MyPetType.PolarBear, EntityMyPolarBear.class);
        EntityRegistry.entityClasses.put(MyPetType.Rabbit, EntityMyRabbit.class);
        EntityRegistry.entityClasses.put(MyPetType.Sheep, EntityMySheep.class);
        EntityRegistry.entityClasses.put(MyPetType.Silverfish, EntityMySilverfish.class);
        EntityRegistry.entityClasses.put(MyPetType.Skeleton, EntityMySkeleton.class);
        EntityRegistry.entityClasses.put(MyPetType.SkeletonHorse, EntityMySkeletonHorse.class);
        EntityRegistry.entityClasses.put(MyPetType.Slime, EntityMySlime.class);
        EntityRegistry.entityClasses.put(MyPetType.Snowman, EntityMySnowman.class);
        EntityRegistry.entityClasses.put(MyPetType.Spider, EntityMySpider.class);
        EntityRegistry.entityClasses.put(MyPetType.Squid, EntityMySquid.class);
        EntityRegistry.entityClasses.put(MyPetType.Stray, EntityMyStray.class);
        EntityRegistry.entityClasses.put(MyPetType.Witch, EntityMyWitch.class);
        EntityRegistry.entityClasses.put(MyPetType.Wither, EntityMyWither.class);
        EntityRegistry.entityClasses.put(MyPetType.WitherSkeleton, EntityMyWitherSkeleton.class);
        EntityRegistry.entityClasses.put(MyPetType.Wolf, EntityMyWolf.class);
        EntityRegistry.entityClasses.put(MyPetType.Vex, EntityMyVex.class);
        EntityRegistry.entityClasses.put(MyPetType.Villager, EntityMyVillager.class);
        EntityRegistry.entityClasses.put(MyPetType.Vindicator, EntityMyVindicator.class);
        EntityRegistry.entityClasses.put(MyPetType.Zombie, EntityMyZombie.class);
        EntityRegistry.entityClasses.put(MyPetType.ZombieHorse, EntityMyZombieHorse.class);
        EntityRegistry.entityClasses.put(MyPetType.ZombieVillager, EntityMyZombieVillager.class);
    }
    
    @Override
    public MyPetMinecraftEntity createMinecraftEntity(final MyPet pet, final World bukkitWorld) {
        EntityMyPet petEntity = null;
        final Class<? extends MyPetMinecraftEntity> entityClass = EntityRegistry.entityClasses.get(pet.getPetType());
        final net.minecraft.server.v1_12_R1.World world = (net.minecraft.server.v1_12_R1.World)((CraftWorld)bukkitWorld).getHandle();
        try {
            final Constructor<?> ctor = entityClass.getConstructor(net.minecraft.server.v1_12_R1.World.class, MyPet.class);
            final Object obj = ctor.newInstance(world, pet);
            if (obj instanceof EntityMyPet) {
                petEntity = (EntityMyPet)obj;
            }
        }
        catch (final Exception e) {
            MyPetApi.getLogger().info(ChatColor.RED + Util.getClassName(entityClass) + "(" + pet.getPetType() + ") is no valid MyPet(Entity)!");
            e.printStackTrace();
        }
        return petEntity;
    }
    
    @Override
    public boolean spawnMinecraftEntity(final MyPetMinecraftEntity entity, final World bukkitWorld) {
        if (entity != null) {
            final net.minecraft.server.v1_12_R1.World world = (net.minecraft.server.v1_12_R1.World)((CraftWorld)bukkitWorld).getHandle();
            return world.addEntity((Entity)entity, CreatureSpawnEvent.SpawnReason.CUSTOM);
        }
        return false;
    }
    
    @Override
    public void registerEntityTypes() {
        final RegistryMaterials registry = this.getRegistry();
        final Object[] backup = this.backupRegistryID(registry);
        for (final MyPetType type : EntityRegistry.entityClasses.keySet()) {
            try {
                registry.a((int)type.getTypeID(), (Object)null, (Object)EntityRegistry.entityClasses.get(type));
            }
            catch (final NullPointerException ex) {}
        }
        this.restoreRegistryID(registry, backup);
    }
    
    protected Object[] backupRegistryID(final RegistryMaterials registry) {
        final RegistryID a = (RegistryID)ReflectionUtil.getFieldValue(this.RegistryMaterials_a, registry);
        final Object[] d = (Object[])ReflectionUtil.getFieldValue(this.RegistryID_d, a);
        return Arrays.copyOf(d, d.length);
    }
    
    protected void restoreRegistryID(final RegistryMaterials registry, final Object[] backup) {
        final RegistryID a = (RegistryID)ReflectionUtil.getFieldValue(this.RegistryMaterials_a, registry);
        final Object[] d = (Object[])ReflectionUtil.getFieldValue(this.RegistryID_d, a);
        if (d != null) {
            for (int i = 0; i < backup.length; ++i) {
                if (backup[i] != null) {
                    d[i] = backup[i];
                }
            }
        }
    }
    
    protected RegistryMaterials getRegistry() {
        RegistryMaterials entityRegistry = EntityTypes.b;
        final MethodHandle ENTITY_REGISTRY_SETTER = ReflectionUtil.createStaticFinalSetter(EntityTypes.class, "b");
        if (this.custReg != null) {
            try {
                ENTITY_REGISTRY_SETTER.invoke(entityRegistry);
            }
            catch (final Throwable t) {}
        }
        if (entityRegistry.getClass() != RegistryMaterials.class) {
            entityRegistry = this.getCustomRegistry(entityRegistry);
        }
        if (this.custReg != null) {
            try {
                ENTITY_REGISTRY_SETTER.invoke((RegistryMaterials)this.custReg);
            }
            catch (final Throwable t2) {}
            this.custReg = null;
        }
        return entityRegistry;
    }
    
    public RegistryMaterials getCustomRegistry(final RegistryMaterials registryMaterials) {
        MyPetApi.getLogger().info("Custom entity registry found: " + registryMaterials.getClass().getName());
        if (this.custReg == null) {
            this.custReg = (RegistryMaterials<MinecraftKey, Class<? extends Entity>>)registryMaterials;
        }
        for (final Field field : registryMaterials.getClass().getDeclaredFields()) {
            if (field.getType() == RegistryMaterials.class) {
                field.setAccessible(true);
                try {
                    RegistryMaterials reg = (RegistryMaterials)field.get(registryMaterials);
                    if (reg.getClass() != RegistryMaterials.class) {
                        reg = this.getCustomRegistry(reg);
                    }
                    return reg;
                }
                catch (final IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return registryMaterials;
    }
    
    @Override
    public void unregisterEntityTypes() {
        final RegistryMaterials registry = this.getRegistry();
        final RegistryID registryID = (RegistryID)ReflectionUtil.getFieldValue(this.RegistryMaterials_a, registry);
        final Object[] entityClasses = (Object[])ReflectionUtil.getFieldValue(this.RegistryID_b, registryID);
        final int[] entityIDs = (int[])ReflectionUtil.getFieldValue(this.RegistryID_c, registryID);
        if (entityClasses != null && entityIDs != null) {
            for (int i = 0; i < entityClasses.length; ++i) {
                if (entityClasses[i] != null && EntityMyPet.class.isAssignableFrom((Class<?>)entityClasses[i])) {
                    entityClasses[i] = null;
                    entityIDs[i] = 0;
                }
            }
        }
    }
    
    static {
        EntityRegistry.entityClasses = new HashMap<MyPetType, Class<? extends EntityMyPet>>();
    }
}
