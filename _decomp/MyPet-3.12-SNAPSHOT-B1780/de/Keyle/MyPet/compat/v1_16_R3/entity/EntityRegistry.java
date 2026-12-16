// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3.entity;

import java.lang.reflect.Method;
import net.minecraft.server.v1_16_R3.RegistryMaterials;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.lang.invoke.MethodHandle;
import net.minecraft.server.v1_16_R3.Entity;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.lang.reflect.Constructor;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.World;
import de.Keyle.MyPet.api.entity.MyPet;
import net.minecraft.server.v1_16_R3.EntitySize;
import net.minecraft.server.v1_16_R3.EntityLiving;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_16_R3.IRegistry;
import net.minecraft.server.v1_16_R3.EnumCreatureType;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import java.util.HashMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.server.v1_16_R3.RegistryBlocks;
import net.minecraft.server.v1_16_R3.EntityTypes;
import java.util.Map;
import de.Keyle.MyPet.api.entity.MyPetType;
import com.google.common.collect.BiMap;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_16_R3")
public class EntityRegistry extends de.Keyle.MyPet.api.entity.EntityRegistry
{
    BiMap<MyPetType, Class<? extends EntityMyPet>> entityClasses;
    Map<MyPetType, EntityTypes> entityTypes;
    private RegistryBlocks<EntityTypes> custReg;
    
    public EntityRegistry() {
        this.entityClasses = (BiMap<MyPetType, Class<? extends EntityMyPet>>)HashBiMap.create();
        this.entityTypes = new HashMap<MyPetType, EntityTypes>();
        this.custReg = null;
    }
    
    protected void registerEntityType(final MyPetType petType, final String key, final RegistryBlocks<EntityTypes<?>> entityRegistry) {
        final EntitySize size = ((EntityTypes)entityRegistry.get(new MinecraftKey(key.toLowerCase()))).l();
        this.entityTypes.put(petType, (EntityTypes)IRegistry.a((IRegistry)entityRegistry, "mypet_" + key.toLowerCase(), (Object)EntityTypes.Builder.a(EnumCreatureType.CREATURE).b().a().a(size.width, size.height).a(key)));
        registerDefaultAttributes((EntityTypes<? extends EntityLiving>)this.entityTypes.get(petType), (EntityTypes<? extends EntityLiving>)ReflectionUtil.getFieldValue(EntityTypes.class, null, ("" + petType.getTypeID()).toUpperCase()));
        this.overwriteEntityID(this.entityTypes.get(petType), this.getEntityTypeId(petType, entityRegistry), entityRegistry);
    }
    
    public static void registerDefaultAttributes(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        try {
            MyAttributeDefaults.registerCustomEntityTypes(customType, rootType);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    protected void registerEntity(final MyPetType type, final RegistryBlocks<EntityTypes<?>> entityRegistry) {
        final Class<? extends EntityMyPet> entityClass = ReflectionUtil.getClass("de.Keyle.MyPet.compat.v1_16_R3.entity.types.EntityMy" + type.name());
        this.entityClasses.forcePut((Object)type, (Object)entityClass);
        final String key = type.getTypeID().toString();
        this.registerEntityType(type, key, entityRegistry);
    }
    
    public MyPetType getMyPetType(final Class<? extends EntityMyPet> clazz) {
        return (MyPetType)this.entityClasses.inverse().get((Object)clazz);
    }
    
    @Override
    public MyPetMinecraftEntity createMinecraftEntity(final MyPet pet, final World bukkitWorld) {
        EntityMyPet petEntity = null;
        final Class<? extends MyPetMinecraftEntity> entityClass = (Class<? extends MyPetMinecraftEntity>)this.entityClasses.get((Object)pet.getPetType());
        final net.minecraft.server.v1_16_R3.World world = (net.minecraft.server.v1_16_R3.World)((CraftWorld)bukkitWorld).getHandle();
        try {
            final Constructor<?> ctor = entityClass.getConstructor(net.minecraft.server.v1_16_R3.World.class, MyPet.class);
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
            final net.minecraft.server.v1_16_R3.World world = (net.minecraft.server.v1_16_R3.World)((CraftWorld)bukkitWorld).getHandle();
            return world.addEntity((Entity)entity, CreatureSpawnEvent.SpawnReason.CUSTOM);
        }
        return false;
    }
    
    @Override
    public void registerEntityTypes() {
        final RegistryBlocks<EntityTypes<?>> entityRegistry = this.getRegistry(IRegistry.ENTITY_TYPE);
        final MethodHandle ENTITY_REGISTRY_SETTER = ReflectionUtil.createStaticFinalSetter(IRegistry.class, "ENTITY_TYPE");
        if (this.custReg != null) {
            try {
                ENTITY_REGISTRY_SETTER.invoke((RegistryBlocks)entityRegistry);
            }
            catch (final Throwable t) {}
        }
        for (final MyPetType type : MyPetType.all()) {
            this.registerEntity(type, entityRegistry);
        }
        if (this.custReg != null) {
            try {
                ENTITY_REGISTRY_SETTER.invoke((RegistryBlocks)this.custReg);
            }
            catch (final Throwable t2) {}
            this.custReg = null;
        }
    }
    
    public <T> T getEntityType(final MyPetType petType) {
        return (T)this.entityTypes.get(petType);
    }
    
    @Override
    public void unregisterEntityTypes() {
    }
    
    public RegistryBlocks<EntityTypes<?>> getRegistry(final RegistryBlocks registryMaterials) {
        if (!registryMaterials.getClass().getName().equals(RegistryBlocks.class.getName())) {
            MyPetApi.getLogger().info("Custom entity registry found: " + registryMaterials.getClass().getName());
            if (this.custReg == null) {
                this.custReg = (RegistryBlocks<EntityTypes>)registryMaterials;
            }
            for (final Field field : registryMaterials.getClass().getDeclaredFields()) {
                if (field.getType() == RegistryBlocks.class) {
                    field.setAccessible(true);
                    try {
                        RegistryBlocks<EntityTypes<?>> reg = (RegistryBlocks<EntityTypes<?>>)field.get(registryMaterials);
                        if (!reg.getClass().getName().equals(RegistryBlocks.class.getName())) {
                            reg = this.getRegistry(reg);
                        }
                        return reg;
                    }
                    catch (final IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return (RegistryBlocks<EntityTypes<?>>)registryMaterials;
    }
    
    protected void overwriteEntityID(final EntityTypes types, final int id, final RegistryBlocks<EntityTypes<?>> entityRegistry) {
        try {
            final Field bgF = RegistryMaterials.class.getDeclaredField("bg");
            bgF.setAccessible(true);
            final Object map = bgF.get(entityRegistry);
            final Class<?> clazz = map.getClass();
            final Method mapPut = clazz.getDeclaredMethod("put", Object.class, Integer.TYPE);
            mapPut.setAccessible(true);
            mapPut.invoke(map, types, id);
        }
        catch (final ReflectiveOperationException ex) {
            ex.printStackTrace();
        }
    }
    
    protected int getEntityTypeId(final MyPetType type, final RegistryBlocks<EntityTypes<?>> entityRegistry) {
        final EntityTypes<?> types = (EntityTypes<?>)entityRegistry.get(new MinecraftKey(type.getTypeID().toString()));
        return entityRegistry.a((Object)types);
    }
}
