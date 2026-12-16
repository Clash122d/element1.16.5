// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience;

import java.util.HashMap;
import org.bukkit.entity.EntityType;
import java.util.Iterator;
import java.util.List;
import de.Keyle.MyPet.api.util.hooks.types.MonsterExperienceHook;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Entity;
import java.util.regex.Pattern;
import java.util.Map;

public class MonsterExperience
{
    public static final Map<String, MonsterExperience> mobExp;
    public static final Map<String, MonsterExperience> CUSTOM_MOB_EXP;
    public static MonsterExperience UNKNOWN;
    public static Pattern PLUGIN_CONFIG_PATTERN;
    private double min;
    private double max;
    private String identifier;
    
    public MonsterExperience(final double min, final double max, final String identifier) {
        if (max >= min) {
            this.max = max;
            this.min = min;
        }
        else if (max <= min) {
            this.max = min;
            this.min = max;
        }
        this.identifier = identifier;
    }
    
    public MonsterExperience(final double exp, final String identifier) {
        this.max = exp;
        this.min = exp;
        this.identifier = identifier;
    }
    
    public double getRandomExp() {
        return (this.max == this.min) ? this.max : ((int)(doubleRandom(this.min, this.max) * 100.0) / 100.0);
    }
    
    public double getMin() {
        return this.min;
    }
    
    public double getMax() {
        return this.max;
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public void setMin(final double min) {
        this.min = min;
        if (min > this.max) {
            this.max = min;
        }
    }
    
    public void setMax(final double max) {
        this.max = max;
        if (max < this.min) {
            this.min = max;
        }
    }
    
    public void setExp(final double exp) {
        this.min = exp;
        this.max = exp;
    }
    
    public static void addCustomExperience(final MonsterExperience experience) {
        MonsterExperience.CUSTOM_MOB_EXP.put(experience.identifier, experience);
    }
    
    private static double doubleRandom(final double low, final double high) {
        return Math.random() * (high - low) + low;
    }
    
    @Override
    public String toString() {
        return this.identifier + "{min=" + this.min + ", max=" + this.max + "}";
    }
    
    public static MonsterExperience getMonsterExperience(final Entity entity) {
        String name = null;
        if (MyPetApi.getCompatUtil().isCompatible("1.8")) {
            name = entity.getCustomName();
        }
        else if (entity instanceof LivingEntity) {
            name = ((LivingEntity)entity).getCustomName();
        }
        final List<MonsterExperienceHook> hooks = MyPetApi.getPluginHookManager().getHooks((Class<? extends MonsterExperienceHook>)MonsterExperienceHook.class);
        for (final MonsterExperienceHook hook : hooks) {
            final MonsterExperience monsterExperience = hook.getMonsterExperience(entity);
            if (monsterExperience != null) {
                return monsterExperience;
            }
        }
        if (name != null && !MonsterExperience.PLUGIN_CONFIG_PATTERN.matcher(name).matches() && MonsterExperience.CUSTOM_MOB_EXP.containsKey(name)) {
            return MonsterExperience.CUSTOM_MOB_EXP.get(name);
        }
        if (MonsterExperience.mobExp.containsKey(entity.getType().name())) {
            return MonsterExperience.mobExp.get(entity.getType().name());
        }
        return MonsterExperience.UNKNOWN;
    }
    
    public static MonsterExperience getMonsterExperience(final EntityType type) {
        if (MonsterExperience.mobExp.containsKey(type.name())) {
            return MonsterExperience.mobExp.get(type.name());
        }
        return MonsterExperience.UNKNOWN;
    }
    
    public static MonsterExperience getMonsterExperience(final String identifier) {
        if (MonsterExperience.CUSTOM_MOB_EXP.containsKey(identifier)) {
            return MonsterExperience.CUSTOM_MOB_EXP.get(identifier);
        }
        if (MonsterExperience.mobExp.containsKey(identifier)) {
            return MonsterExperience.mobExp.get(identifier);
        }
        return MonsterExperience.UNKNOWN;
    }
    
    static {
        mobExp = new HashMap<String, MonsterExperience>();
        CUSTOM_MOB_EXP = new HashMap<String, MonsterExperience>();
        MonsterExperience.UNKNOWN = new MonsterExperience(0.0, "UNKNOWN");
        MonsterExperience.PLUGIN_CONFIG_PATTERN = Pattern.compile("\\[\\w+]=.+");
        MonsterExperience.mobExp.put("SKELETON", new MonsterExperience(5.0, "SKELETON"));
        MonsterExperience.mobExp.put("ZOMBIE", new MonsterExperience(5.0, "ZOMBIE"));
        MonsterExperience.mobExp.put("SPIDER", new MonsterExperience(5.0, "SPIDER"));
        MonsterExperience.mobExp.put("WOLF", new MonsterExperience(1.0, 3.0, "WOLF"));
        MonsterExperience.mobExp.put("CREEPER", new MonsterExperience(5.0, "CREEPER"));
        MonsterExperience.mobExp.put("GHAST", new MonsterExperience(5.0, "GHAST"));
        MonsterExperience.mobExp.put("PIG_ZOMBIE", new MonsterExperience(5.0, "PIG_ZOMBIE"));
        MonsterExperience.mobExp.put("ENDERMAN", new MonsterExperience(5.0, "ENDERMAN"));
        MonsterExperience.mobExp.put("ENDERMITE", new MonsterExperience(3.0, "ENDERMITE"));
        MonsterExperience.mobExp.put("CAVE_SPIDER", new MonsterExperience(5.0, "CAVE_SPIDER"));
        MonsterExperience.mobExp.put("MAGMA_CUBE", new MonsterExperience(1.0, 4.0, "MAGMA_CUBE"));
        MonsterExperience.mobExp.put("SLIME", new MonsterExperience(1.0, 4.0, "SLIME"));
        MonsterExperience.mobExp.put("SILVERFISH", new MonsterExperience(5.0, "SILVERFISH"));
        MonsterExperience.mobExp.put("BLAZE", new MonsterExperience(10.0, "BLAZE"));
        MonsterExperience.mobExp.put("GIANT", new MonsterExperience(25.0, "GIANT"));
        MonsterExperience.mobExp.put("GUARDIAN", new MonsterExperience(10.0, "GUARDIAN"));
        MonsterExperience.mobExp.put("ELDER_GUARDIAN", new MonsterExperience(10.0, "ELDER_GUARDIAN"));
        MonsterExperience.mobExp.put("HORSE", new MonsterExperience(1.0, 3.0, "HORSE"));
        MonsterExperience.mobExp.put("COW", new MonsterExperience(1.0, 3.0, "COW"));
        MonsterExperience.mobExp.put("CAMEL", new MonsterExperience(1.0, 3.0, "CAMEL"));
        MonsterExperience.mobExp.put("SNIFFER", new MonsterExperience(1.0, 3.0, "SNIFFER"));
        MonsterExperience.mobExp.put("PIG", new MonsterExperience(1.0, 3.0, "PIG"));
        MonsterExperience.mobExp.put("CHICKEN", new MonsterExperience(1.0, 3.0, "CHICKEN"));
        MonsterExperience.mobExp.put("SQUID", new MonsterExperience(1.0, 3.0, "SQUID"));
        MonsterExperience.mobExp.put("GLOW_SQUID", new MonsterExperience(1.0, 3.0, "GLOW_SQUID"));
        MonsterExperience.mobExp.put("SHEEP", new MonsterExperience(1.0, 3.0, "SHEEP"));
        MonsterExperience.mobExp.put("GOAT", new MonsterExperience(1.0, 3.0, "GOAT"));
        MonsterExperience.mobExp.put("OCELOT", new MonsterExperience(1.0, 3.0, "OCELOT"));
        MonsterExperience.mobExp.put("MUSHROOM_COW", new MonsterExperience(1.0, 3.0, "MUSHROOM_COW"));
        MonsterExperience.mobExp.put("VILLAGER", new MonsterExperience(0.0, "VILLAGER"));
        MonsterExperience.mobExp.put("SHULKER", new MonsterExperience(5.0, "SHULKER"));
        MonsterExperience.mobExp.put("SNOWMAN", new MonsterExperience(0.0, "SNOWMAN"));
        MonsterExperience.mobExp.put("IRON_GOLEM", new MonsterExperience(0.0, "IRON_GOLEM"));
        MonsterExperience.mobExp.put("ENDER_DRAGON", new MonsterExperience(20000.0, "ENDER_DRAGON"));
        MonsterExperience.mobExp.put("WITCH", new MonsterExperience(10.0, "WITCH"));
        MonsterExperience.mobExp.put("BAT", new MonsterExperience(1.0, "BAT"));
        MonsterExperience.mobExp.put("ENDER_CRYSTAL", new MonsterExperience(10.0, "ENDER_CRYSTAL"));
        MonsterExperience.mobExp.put("WITHER", new MonsterExperience(100.0, "WITHER"));
        MonsterExperience.mobExp.put("RABBIT", new MonsterExperience(1.0, "RABBIT"));
        MonsterExperience.mobExp.put("VINDICATOR", new MonsterExperience(5.0, "VINDICATOR"));
        MonsterExperience.mobExp.put("EVOKER", new MonsterExperience(10.0, "EVOKER"));
        MonsterExperience.mobExp.put("VEX", new MonsterExperience(3.0, "VEX"));
        MonsterExperience.mobExp.put("LLAMA", new MonsterExperience(0.0, "LLAMA"));
        MonsterExperience.mobExp.put("WITHER_SKELETON", new MonsterExperience(5.0, "WITHER_SKELETON"));
        MonsterExperience.mobExp.put("SKELETON_HORSE", new MonsterExperience(1.0, 3.0, "SKELETON_HORSE"));
        MonsterExperience.mobExp.put("ZOMBIE_HORSE", new MonsterExperience(1.0, 3.0, "ZOMBIE_HORSE"));
        MonsterExperience.mobExp.put("DONKEY", new MonsterExperience(1.0, 3.0, "DONKEY"));
        MonsterExperience.mobExp.put("MULE", new MonsterExperience(1.0, 3.0, "MULE"));
        MonsterExperience.mobExp.put("ILLUSIONER", new MonsterExperience(5.0, "ILLUSIONER"));
        MonsterExperience.mobExp.put("ZOMBIE_VILLAGER", new MonsterExperience(5.0, "ZOMBIE_VILLAGER"));
        MonsterExperience.mobExp.put("POLAR_BEAR", new MonsterExperience(1.0, 3.0, "POLAR_BEAR"));
        MonsterExperience.mobExp.put("PARROT", new MonsterExperience(1.0, 3.0, "PARROT"));
        MonsterExperience.mobExp.put("HUSK", new MonsterExperience(5.0, "HUSK"));
        MonsterExperience.mobExp.put("STRAY", new MonsterExperience(5.0, "STRAY"));
        MonsterExperience.mobExp.put("DOLPHIN", new MonsterExperience(0.0, "DOLPHIN"));
        MonsterExperience.mobExp.put("DROWNED", new MonsterExperience(5.0, "DROWNED"));
        MonsterExperience.mobExp.put("PHANTOM", new MonsterExperience(5.0, "PHANTOM"));
        MonsterExperience.mobExp.put("TURTLE", new MonsterExperience(1.0, 3.0, "TURTLE"));
        MonsterExperience.mobExp.put("COD", new MonsterExperience(0.0, "COD"));
        MonsterExperience.mobExp.put("SALMON", new MonsterExperience(0.0, "SALMON"));
        MonsterExperience.mobExp.put("PUFFERFISH", new MonsterExperience(0.0, "PUFFERFISH"));
        MonsterExperience.mobExp.put("TROPICAL_FISH", new MonsterExperience(0.0, "TROPICAL_FISH"));
        MonsterExperience.mobExp.put("CAT", new MonsterExperience(1.0, 3.0, "CAT"));
        MonsterExperience.mobExp.put("FOX", new MonsterExperience(1.0, 2.0, "FOX"));
        MonsterExperience.mobExp.put("PANDA", new MonsterExperience(1.0, 3.0, "PANDA"));
        MonsterExperience.mobExp.put("PILLAGER", new MonsterExperience(5.0, "PILLAGER"));
        MonsterExperience.mobExp.put("RAVAGER", new MonsterExperience(4.0, 5.0, "RAVAGER"));
        MonsterExperience.mobExp.put("TRADER_LLAMA", new MonsterExperience(1.0, 3.0, "TRADER_LLAMA"));
        MonsterExperience.mobExp.put("WANDERING_TRADER", new MonsterExperience(1.0, 2.0, "WANDERING_TRADER"));
        MonsterExperience.mobExp.put("BEE", new MonsterExperience(1.0, 3.0, "BEE"));
        MonsterExperience.mobExp.put("AXOLOTL", new MonsterExperience(1.0, 3.0, "AXOLOTL"));
        MonsterExperience.mobExp.put("ALLAY", new MonsterExperience(1.0, 3.0, "ALLAY"));
        MonsterExperience.mobExp.put("FROG", new MonsterExperience(1.0, 3.0, "FROG"));
        MonsterExperience.mobExp.put("TADPOLE", new MonsterExperience(1.0, 3.0, "TADPOLE"));
        MonsterExperience.mobExp.put("ZOMBIFIED_PIGLIN", new MonsterExperience(5.0, "ZOMBIFIED_PIGLIN"));
        MonsterExperience.mobExp.put("HOGLIN", new MonsterExperience(5.0, "HOGLIN"));
        MonsterExperience.mobExp.put("WARDEN", new MonsterExperience(5.0, "WARDEN"));
        MonsterExperience.mobExp.put("ZOGLIN", new MonsterExperience(5.0, "ZOGLIN"));
        MonsterExperience.mobExp.put("STRIDER", new MonsterExperience(1.0, 2.0, "STRIDER"));
        MonsterExperience.mobExp.put("PIGLIN", new MonsterExperience(1.0, 3.0, "PIGLIN"));
        MonsterExperience.mobExp.put("PIGLIN_BRUTE", new MonsterExperience(20.0, 23.0, "PIGLIN_BRUTE"));
        MonsterExperience.mobExp.put("BOGGED", new MonsterExperience(6.0, 8.0, "BOGGED"));
        MonsterExperience.mobExp.put("BREEZE", new MonsterExperience(10.0, "BREEZE"));
        MonsterExperience.mobExp.put("ARMADILLO", new MonsterExperience(1.0, 3.0, "ARMADILLO"));
    }
}
