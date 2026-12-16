// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import java.lang.reflect.InvocationTargetException;
import io.github.gonalez.znpcs.user.ZUser;
import io.github.gonalez.znpcs.cache.TypeCache;
import io.github.gonalez.znpcs.UnexpectedCallException;
import java.lang.reflect.Method;
import java.util.Optional;
import io.github.gonalez.znpcs.utility.Utils;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.util.Arrays;
import org.bukkit.entity.EntityType;
import java.lang.reflect.Constructor;

public enum NPCType
{
    PLAYER(CacheRegistry.ENTITY_PLAYER_CLASS, 0.0, new String[0]), 
    ARMOR_STAND(CacheRegistry.ENTITY_ARMOR_STAND_CLASS, 0.0, new String[] { "setSmall", "setArms" }), 
    CREEPER(CacheRegistry.ENTITY_CREEPER_CLASS, -0.15, new String[] { "setPowered" }), 
    BAT(CacheRegistry.ENTITY_BAT_CLASS, -0.5, new String[] { "setAwake" }), 
    BLAZE(CacheRegistry.ENTITY_BLAZE_CLASS, 0.0, new String[0]), 
    CAVE_SPIDER(CacheRegistry.ENTITY_CAVE_SPIDER_CLASS, -1.0, new String[0]), 
    COW(CacheRegistry.ENTITY_COW_CLASS, -0.25, new String[] { "setAge" }), 
    CHICKEN(CacheRegistry.ENTITY_CHICKEN_CLASS, -1.0, new String[] { "setAge" }), 
    ENDER_DRAGON(CacheRegistry.ENTITY_ENDER_DRAGON_CLASS, 1.5, new String[0]), 
    ENDERMAN(CacheRegistry.ENTITY_ENDERMAN_CLASS, 0.7, new String[0]), 
    ENDERMITE(CacheRegistry.ENTITY_ENDERMITE_CLASS, -1.5, new String[0]), 
    GHAST(CacheRegistry.ENTITY_GHAST_CLASS, 3.0, new String[0]), 
    IRON_GOLEM(CacheRegistry.ENTITY_IRON_GOLEM_CLASS, 0.75, new String[0]), 
    GIANT(CacheRegistry.ENTITY_GIANT_ZOMBIE_CLASS, 11.0, new String[0]), 
    GUARDIAN(CacheRegistry.ENTITY_GUARDIAN_CLASS, -0.7, new String[0]), 
    HORSE(CacheRegistry.ENTITY_HORSE_CLASS, 0.0, new String[] { "setStyle", "setAge", "setColor", "setVariant" }), 
    LLAMA(CacheRegistry.ENTITY_LLAMA_CLASS, 0.0, new String[] { "setAge" }), 
    MAGMA_CUBE(CacheRegistry.ENTITY_MAGMA_CUBE_CLASS, -1.25, new String[] { "setSize" }), 
    MUSHROOM_COW(CacheRegistry.ENTITY_MUSHROOM_COW_CLASS, -0.25, new String[] { "setAge" }), 
    OCELOT(CacheRegistry.ENTITY_OCELOT_CLASS, -1.0, new String[] { "setCatType", "setAge" }), 
    PARROT(CacheRegistry.ENTITY_PARROT_CLASS, -1.5, new String[] { "setVariant" }), 
    PIG(CacheRegistry.ENTITY_PIG_CLASS, -1.0, new String[] { "setAge" }), 
    PANDA(CacheRegistry.ENTITY_PANDA_CLASS, -0.6, new String[] { "setAge", "setMainGene", "setHiddenGene" }), 
    RABBIT(CacheRegistry.ENTITY_RABBIT_CLASS, -1.0, new String[] { "setRabbitType" }), 
    POLAR_BEAR(CacheRegistry.ENTITY_POLAR_BEAR_CLASS, -0.5, new String[0]), 
    SHEEP(CacheRegistry.ENTITY_SHEEP_CLASS, -0.5, new String[] { "setAge", "setSheared", "setColor" }), 
    SILVERFISH(CacheRegistry.ENTITY_SILVERFISH_CLASS, -1.5, new String[0]), 
    SNOWMAN(CacheRegistry.ENTITY_SNOWMAN_CLASS, 0.0, new String[] { "setHasPumpkin", "setDerp" }), 
    SKELETON(CacheRegistry.ENTITY_SKELETON_CLASS, 0.0, new String[0]), 
    SHULKER(CacheRegistry.ENTITY_SHULKER_CLASS, 0.0, new String[0]), 
    SLIME(CacheRegistry.ENTITY_SLIME_CLASS, -1.25, new String[] { "setSize" }), 
    SPIDER(CacheRegistry.ENTITY_SPIDER_CLASS, -1.0, new String[0]), 
    SQUID(CacheRegistry.ENTITY_SQUID_CLASS, -1.0, new String[0]), 
    VILLAGER(CacheRegistry.ENTITY_VILLAGER_CLASS, 0.0, new String[] { "setProfession", "setVillagerType", "setAge" }), 
    WITCH(CacheRegistry.ENTITY_WITCH_CLASS, 0.5, new String[0]), 
    WITHER(CacheRegistry.ENTITY_WITHER_CLASS, 1.75, new String[0]), 
    ZOMBIE(CacheRegistry.ENTITY_ZOMBIE_CLASS, 0.0, new String[] { "setBaby" }), 
    WOLF(CacheRegistry.ENTITY_WOLF_CLASS, -1.0, new String[] { "setSitting", "setTamed", "setAngry", "setAge", "setCollarColor" }), 
    FOX(CacheRegistry.ENTITY_FOX_CLASS, -1.0, new String[] { "setFoxType", "setSitting", "setSleeping", "setAge", "setCrouching" }), 
    BEE(CacheRegistry.ENTITY_BEE_CLASS, -1.0, new String[] { "setAnger", "setHasNectar", "setHasStung" }), 
    TURTLE(CacheRegistry.ENTITY_TURTLE, -1.0, new String[0]), 
    WARDEN(CacheRegistry.ENTITY_WARDEN, 1.0, new String[0]), 
    AXOLOTL(CacheRegistry.ENTITY_AXOLOTL_CLASS, -1.0, new String[] { "setVariant", "setAge" }), 
    GOAT(CacheRegistry.ENTITY_GOAT_CLASS, -0.5, new String[] { "setScreamingGoat", "setAge" });
    
    private static final String EMPTY_STRING = "";
    private final double holoHeight;
    private final CustomizationLoader customizationLoader;
    private final Constructor<?> constructor;
    private EntityType bukkitEntityType;
    private Object nmsEntityType;
    
    private NPCType(final Class<?> entityClass, final String newName, final double holoHeight, final String[] methods) {
        this.holoHeight = holoHeight;
        this.customizationLoader = ((entityClass == null) ? null : new CustomizationLoader(this.bukkitEntityType = EntityType.valueOf((newName.length() > 0) ? newName : this.name()), Arrays.asList(methods)));
        if (entityClass == null || entityClass.isAssignableFrom(CacheRegistry.ENTITY_PLAYER_CLASS)) {
            this.constructor = null;
            return;
        }
        try {
            if (Utils.versionNewer(14)) {
                this.nmsEntityType = ((Optional)CacheRegistry.ENTITY_TYPES_A_METHOD.load().invoke(null, this.bukkitEntityType.getKey().getKey().toLowerCase())).get();
                this.constructor = entityClass.getConstructor(CacheRegistry.ENTITY_TYPES_CLASS, CacheRegistry.WORLD_CLASS);
            }
            else {
                this.constructor = entityClass.getConstructor(CacheRegistry.WORLD_CLASS);
            }
        }
        catch (final ReflectiveOperationException operationException) {
            throw new UnexpectedCallException(operationException);
        }
    }
    
    private NPCType(final Class<?> entityClass, final double holoHeight, final String[] customization) {
        this(entityClass, "", holoHeight, customization);
    }
    
    public double getHoloHeight() {
        return this.holoHeight;
    }
    
    public Constructor<?> getConstructor() {
        return this.constructor;
    }
    
    public Object getNmsEntityType() {
        return this.nmsEntityType;
    }
    
    public CustomizationLoader getCustomizationLoader() {
        return this.customizationLoader;
    }
    
    public static Object[] arrayToPrimitive(final String[] strings, final Method method) {
        final Class<?>[] methodParameterTypes = method.getParameterTypes();
        final Object[] newArray = new Object[methodParameterTypes.length];
        for (int i = 0; i < methodParameterTypes.length; ++i) {
            final TypeProperty typeProperty = TypeProperty.forType(methodParameterTypes[i]);
            if (typeProperty != null) {
                newArray[i] = typeProperty.getFunction().apply(strings[i]);
            }
            else {
                newArray[i] = TypeCache.ClassCache.find(strings[i], methodParameterTypes[i]);
            }
        }
        return newArray;
    }
    
    public void updateCustomization(final NPC npc, final String name, final String[] values) {
        if (!this.customizationLoader.contains(name)) {
            return;
        }
        try {
            final Method method = this.customizationLoader.getMethods().get(name);
            method.invoke(npc.getBukkitEntity(), arrayToPrimitive(values, method));
            npc.updateMetadata(npc.getViewers());
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new IllegalStateException("can't invoke method: " + name, (Throwable)e);
        }
    }
}
