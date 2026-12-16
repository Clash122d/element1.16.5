// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_8_R3.entity;

import java.lang.reflect.Field;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_8_R3.EntityTypes;
import java.util.Iterator;
import net.minecraft.server.v1_8_R3.Entity;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.lang.reflect.Constructor;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.World;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyZombie;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyVillager;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyWolf;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyWither;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyWitch;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySquid;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySpider;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySnowman;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySlime;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySkeleton;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySilverfish;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMySheep;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyRabbit;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyPigZombie;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyPig;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyOcelot;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyMooshroom;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyMagmaCube;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyIronGolem;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyHorse;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyGuardian;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyGiant;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyGhast;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyEndermite;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyEnderman;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyEnderDragon;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyCreeper;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyCow;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyChicken;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyCaveSpider;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyBlaze;
import de.Keyle.MyPet.compat.v1_8_R3.entity.types.EntityMyBat;
import java.util.HashMap;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Map;

public class EntityRegistry extends de.Keyle.MyPet.api.entity.EntityRegistry
{
    protected Map<MyPetType, Class<? extends MyPetMinecraftEntity>> entityClasses;
    
    public EntityRegistry() {
        (this.entityClasses = new HashMap<MyPetType, Class<? extends MyPetMinecraftEntity>>()).put(MyPetType.Bat, EntityMyBat.class);
        this.entityClasses.put(MyPetType.Blaze, EntityMyBlaze.class);
        this.entityClasses.put(MyPetType.CaveSpider, EntityMyCaveSpider.class);
        this.entityClasses.put(MyPetType.Chicken, EntityMyChicken.class);
        this.entityClasses.put(MyPetType.Cow, EntityMyCow.class);
        this.entityClasses.put(MyPetType.Creeper, EntityMyCreeper.class);
        this.entityClasses.put(MyPetType.EnderDragon, EntityMyEnderDragon.class);
        this.entityClasses.put(MyPetType.Enderman, EntityMyEnderman.class);
        this.entityClasses.put(MyPetType.Endermite, EntityMyEndermite.class);
        this.entityClasses.put(MyPetType.Ghast, EntityMyGhast.class);
        this.entityClasses.put(MyPetType.Giant, EntityMyGiant.class);
        this.entityClasses.put(MyPetType.Guardian, EntityMyGuardian.class);
        this.entityClasses.put(MyPetType.Horse, EntityMyHorse.class);
        this.entityClasses.put(MyPetType.IronGolem, EntityMyIronGolem.class);
        this.entityClasses.put(MyPetType.MagmaCube, EntityMyMagmaCube.class);
        this.entityClasses.put(MyPetType.Mooshroom, EntityMyMooshroom.class);
        this.entityClasses.put(MyPetType.Ocelot, EntityMyOcelot.class);
        this.entityClasses.put(MyPetType.Pig, EntityMyPig.class);
        this.entityClasses.put(MyPetType.PigZombie, EntityMyPigZombie.class);
        this.entityClasses.put(MyPetType.Rabbit, EntityMyRabbit.class);
        this.entityClasses.put(MyPetType.Sheep, EntityMySheep.class);
        this.entityClasses.put(MyPetType.Silverfish, EntityMySilverfish.class);
        this.entityClasses.put(MyPetType.Skeleton, EntityMySkeleton.class);
        this.entityClasses.put(MyPetType.Slime, EntityMySlime.class);
        this.entityClasses.put(MyPetType.Snowman, EntityMySnowman.class);
        this.entityClasses.put(MyPetType.Spider, EntityMySpider.class);
        this.entityClasses.put(MyPetType.Squid, EntityMySquid.class);
        this.entityClasses.put(MyPetType.Witch, EntityMyWitch.class);
        this.entityClasses.put(MyPetType.Wither, EntityMyWither.class);
        this.entityClasses.put(MyPetType.Wolf, EntityMyWolf.class);
        this.entityClasses.put(MyPetType.Villager, EntityMyVillager.class);
        this.entityClasses.put(MyPetType.Zombie, EntityMyZombie.class);
    }
    
    @Override
    public MyPetMinecraftEntity createMinecraftEntity(final MyPet pet, final World bukkitWorld) {
        EntityMyPet petEntity = null;
        final Class<? extends MyPetMinecraftEntity> entityClass = this.entityClasses.get(pet.getPetType());
        final net.minecraft.server.v1_8_R3.World world = (net.minecraft.server.v1_8_R3.World)((CraftWorld)bukkitWorld).getHandle();
        try {
            final Constructor<?> ctor = entityClass.getConstructor(net.minecraft.server.v1_8_R3.World.class, MyPet.class);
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
            final net.minecraft.server.v1_8_R3.World world = (net.minecraft.server.v1_8_R3.World)((CraftWorld)bukkitWorld).getHandle();
            return world.addEntity((Entity)entity, CreatureSpawnEvent.SpawnReason.CUSTOM);
        }
        return false;
    }
    
    @Override
    public void registerEntityTypes() {
        for (final MyPetType type : this.entityClasses.keySet()) {
            this.registerEntityType(type, this.entityClasses.get(type));
        }
    }
    
    public void registerEntityType(final MyPetType type, final Class<? extends MyPetMinecraftEntity> entityClass) {
        try {
            final Field EntityTypes_d = ReflectionUtil.getField(EntityTypes.class, "d");
            final Field EntityTypes_f = ReflectionUtil.getField(EntityTypes.class, "f");
            final Map<Class, String> d = (Map<Class, String>)EntityTypes_d.get(EntityTypes_d);
            final Map<Class, Integer> f = (Map<Class, Integer>)EntityTypes_f.get(EntityTypes_f);
            final Iterator cIterator = d.keySet().iterator();
            while (cIterator.hasNext()) {
                final Class clazz = cIterator.next();
                if (clazz.getCanonicalName().equals(entityClass.getCanonicalName())) {
                    cIterator.remove();
                }
            }
            final Iterator eIterator = f.keySet().iterator();
            while (eIterator.hasNext()) {
                final Class clazz2 = eIterator.next();
                if (clazz2.getCanonicalName().equals(entityClass.getCanonicalName())) {
                    eIterator.remove();
                }
            }
            f.put(entityClass, type.getTypeID());
        }
        catch (final Exception e) {
            MyPetApi.getLogger().warning("Error while registering " + entityClass.getCanonicalName());
        }
    }
    
    @Override
    public void unregisterEntityTypes() {
        try {
            final Field EntityTypes_d = ReflectionUtil.getField(EntityTypes.class, "d");
            final Field EntityTypes_f = ReflectionUtil.getField(EntityTypes.class, "f");
            final Map<Class, String> d = (Map<Class, String>)EntityTypes_d.get(EntityTypes_d);
            final Map<Class, Integer> f = (Map<Class, Integer>)EntityTypes_f.get(EntityTypes_f);
            final Iterator dIterator = d.keySet().iterator();
            while (dIterator.hasNext()) {
                final Class clazz = dIterator.next();
                if (clazz.getCanonicalName().startsWith("de.Keyle.MyPet")) {
                    dIterator.remove();
                }
            }
            final Iterator fIterator = f.keySet().iterator();
            while (fIterator.hasNext()) {
                final Class clazz2 = fIterator.next();
                if (clazz2.getCanonicalName().startsWith("de.Keyle.MyPet")) {
                    fIterator.remove();
                }
            }
        }
        catch (final Exception e) {
            MyPetApi.getLogger().warning("Error while unregistering MyPet entities");
        }
    }
}
