// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R2.entity;

import net.minecraft.core.DefaultedMappedRegistry;
import java.util.Iterator;
import java.lang.reflect.Method;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import org.bukkit.entity.EntityType;
import org.bukkit.NamespacedKey;
import com.google.common.collect.ImmutableMap;
import org.bukkit.Registry;
import java.util.IdentityHashMap;
import net.minecraft.core.RegistryMaterials;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.lang.reflect.Constructor;
import de.Keyle.MyPet.api.Util;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.craftbukkit.v1_21_R2.CraftWorld;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.World;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.core.IRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EnumCreatureType;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.core.Holder;
import java.util.HashMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.core.RegistryBlocks;
import net.minecraft.world.entity.EntityTypes;
import java.util.Map;
import de.Keyle.MyPet.api.entity.MyPetType;
import com.google.common.collect.BiMap;
import de.Keyle.MyPet.api.util.Compat;

@Compat("v1_21_R2")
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
        final EntitySize size = ((EntityTypes)entityRegistry.c(MinecraftKey.c(key.toLowerCase())).get().a()).n();
        EntityTypes leType;
        if (!entityRegistry.d(MinecraftKey.c("mypet_" + key.toLowerCase()))) {
            leType = (EntityTypes)IRegistry.a((IRegistry)entityRegistry, "mypet_" + key.toLowerCase(), (Object)EntityTypes.Builder.a(EnumCreatureType.b).b().a().a(size.a(), size.b()).a(ResourceKey.a(Registries.z, MinecraftKey.a(key))));
        }
        else {
            leType = (EntityTypes)entityRegistry.c(MinecraftKey.c("mypet_" + key.toLowerCase())).get().a();
        }
        this.entityTypes.put(petType, leType);
        final EntityTypes<? extends EntityLiving> types = (EntityTypes<? extends EntityLiving>)entityRegistry.c(MinecraftKey.c(key)).get().a();
        registerDefaultAttributes((EntityTypes<? extends EntityLiving>)this.entityTypes.get(petType), types);
        this.overwriteEntityID(this.entityTypes.get(petType), this.getEntityTypeId(petType, entityRegistry), entityRegistry);
    }
    
    public static void registerDefaultAttributes(final EntityTypes<? extends EntityLiving> customType, final EntityTypes<? extends EntityLiving> rootType) {
        try {
            MyAttributeDefaults.registerCustomEntityType(customType, rootType);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
    
    protected void registerEntity(final MyPetType type, final RegistryBlocks<EntityTypes<?>> entityRegistry) {
        final Class<? extends EntityMyPet> entityClass = ReflectionUtil.getClass("de.Keyle.MyPet.compat.v1_21_R2.entity.types.EntityMy" + type.name());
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
        final net.minecraft.world.level.World world = (net.minecraft.world.level.World)((CraftWorld)bukkitWorld).getHandle();
        try {
            final Constructor<?> ctor = entityClass.getConstructor(net.minecraft.world.level.World.class, MyPet.class);
            final Object obj = ctor.newInstance(world, pet);
            if (obj instanceof final EntityMyPet entityMyPet) {
                petEntity = entityMyPet;
            }
        }
        catch (final Exception e) {
            MyPetApi.getLogger().info(String.valueOf(ChatColor.RED) + Util.getClassName(entityClass) + "(" + String.valueOf(pet.getPetType()) + ") is no valid MyPet(Entity)!");
            e.printStackTrace();
        }
        return petEntity;
    }
    
    @Override
    public boolean spawnMinecraftEntity(final MyPetMinecraftEntity entity, final World bukkitWorld) {
        if (entity != null) {
            final net.minecraft.world.level.World world = (net.minecraft.world.level.World)((CraftWorld)bukkitWorld).getHandle();
            return world.addFreshEntity((Entity)entity, CreatureSpawnEvent.SpawnReason.CUSTOM);
        }
        return false;
    }
    
    @Override
    public void registerEntityTypes() {
        final RegistryBlocks<EntityTypes<?>> entityRegistry = this.getRegistry(BuiltInRegistries.f);
        final Field frozenDoBe = ReflectionUtil.getField(RegistryMaterials.class, "l");
        final Field intrusiveHolderCacheField = ReflectionUtil.getField(RegistryMaterials.class, "m");
        final Field allTagsField = ReflectionUtil.getField(RegistryMaterials.class, "k");
        final MethodHandle ENTITY_REGISTRY_SETTER = ReflectionUtil.createStaticFinalSetter(BuiltInRegistries.class, "f");
        final Object allTagsSaved = ReflectionUtil.getFieldValue(allTagsField, entityRegistry);
        if (this.custReg != null) {
            try {
                ENTITY_REGISTRY_SETTER.invoke((RegistryBlocks)entityRegistry);
            }
            catch (final Throwable t) {}
        }
        final Class TagSetClass = RegistryMaterials.class.getDeclaredClasses()[0];
        final Method unboundMethod = ReflectionUtil.getMethod(TagSetClass, "a", (Class<?>[])new Class[0]);
        ReflectionUtil.setFinalFieldValue(frozenDoBe, entityRegistry, false);
        ReflectionUtil.setFinalFieldValue(intrusiveHolderCacheField, entityRegistry, new IdentityHashMap());
        try {
            ReflectionUtil.setFinalFieldValue(allTagsField, entityRegistry, unboundMethod.invoke(entityRegistry, new Object[0]));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final Registry<EntityType> bukkitRegistry = (Registry<EntityType>)Registry.ENTITY_TYPE;
        final Field mapField = ReflectionUtil.getField(Registry.SimpleRegistry.class, "map");
        final Map<NamespacedKey, EntityType> bukkitMap = (Map<NamespacedKey, EntityType>)ReflectionUtil.getFieldValue(mapField, bukkitRegistry);
        final ImmutableMap.Builder<NamespacedKey, EntityType> ownMap = (ImmutableMap.Builder<NamespacedKey, EntityType>)ImmutableMap.builder();
        ownMap.putAll((Map)bukkitMap);
        for (MyPetType type : MyPetType.all()) {
            this.registerEntity(type, entityRegistry);
            ownMap.put((Object)NamespacedKey.fromString("mypet_" + type.getTypeID().toString()), (Object)EntityType.BLOCK_DISPLAY);
        }
        ReflectionUtil.setFieldValue(mapField, bukkitRegistry, ownMap.build());
        entityRegistry.n();
        ReflectionUtil.setFieldValue(allTagsField, entityRegistry, allTagsSaved);
        final Method refreshMethod = ReflectionUtil.getMethod(RegistryMaterials.class, "u", (Class<?>[])new Class[0]);
        try {
            refreshMethod.invoke(entityRegistry, new Object[0]);
        }
        catch (final Exception e2) {
            e2.printStackTrace();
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
    
    public RegistryBlocks<EntityTypes<?>> getRegistry(final RegistryBlocks dMappedRegistry) {
        if (!dMappedRegistry.getClass().getName().equals(DefaultedMappedRegistry.class.getName())) {
            MyPetApi.getLogger().info("Custom entity registry found: " + dMappedRegistry.getClass().getName());
            if (this.custReg == null) {
                this.custReg = (RegistryBlocks<EntityTypes>)dMappedRegistry;
            }
            for (final Field field : dMappedRegistry.getClass().getDeclaredFields()) {
                if (field.getType() == DefaultedMappedRegistry.class || field.getType() == RegistryMaterials.class) {
                    field.setAccessible(true);
                    try {
                        RegistryBlocks<EntityTypes<?>> reg = (RegistryBlocks<EntityTypes<?>>)field.get(dMappedRegistry);
                        if (!reg.getClass().getName().equals(DefaultedMappedRegistry.class.getName())) {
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
        return (RegistryBlocks<EntityTypes<?>>)dMappedRegistry;
    }
    
    protected void overwriteEntityID(final EntityTypes types, final int id, final RegistryBlocks<EntityTypes<?>> entityRegistry) {
        try {
            final Field bgF = RegistryMaterials.class.getDeclaredField("d");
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
        final EntityTypes<?> types = (EntityTypes<?>)entityRegistry.c(MinecraftKey.c(type.getTypeID().toString())).get().a();
        return entityRegistry.a((Object)types);
    }
}
