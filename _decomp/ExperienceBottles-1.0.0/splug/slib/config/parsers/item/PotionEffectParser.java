// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.item;

import lombok.Generated;
import org.bukkit.potion.PotionEffectType;
import java.util.Iterator;
import java.util.HashSet;
import org.bukkit.potion.PotionEffect;
import java.util.Set;
import java.util.logging.Logger;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class PotionEffectParser
{
    @NonNull
    public static Set<PotionEffect> parse(@NonNull final ConfigurationSection itemSection, final Logger logger) {
        if (itemSection == null) {
            throw new NullPointerException("itemSection is marked non-null but is null");
        }
        final ConfigurationSection potionsSection = itemSection.getConfigurationSection("potion-effects");
        if (potionsSection == null) {
            logger.warning("§f[§6Config§f] [§6PotionEffectParser§f] §c\u041d\u0435\u0443\u0434\u0430\u0447\u043d\u0430\u044f \u043e\u0431\u0440\u0430\u0431\u043e\u0442\u043a\u0430 \u0441\u0435\u043a\u0446\u0438\u0438 \u043a\u043e\u043d\u0444\u0438\u0433\u0430 \u0441 \u044d\u0444\u0444\u0435\u043a\u0442\u0430\u043c\u0438 §6potion-effects §f| \u041f\u0440\u0438\u0447\u0438\u043d\u0430: \u0441\u0435\u043a\u0446\u0438\u044f \u043e\u0442\u0441\u0443\u0442\u0441\u0442\u0432\u0443\u0435\u0442 | \u043f\u0443\u0442\u044c: %s".formatted(itemSection.getCurrentPath()));
            return Set.of();
        }
        return handleSection(potionsSection, logger);
    }
    
    private static Set<PotionEffect> handleSection(final ConfigurationSection potionsSection, final Logger logger) {
        final Set<PotionEffect> potionEffects = new HashSet<PotionEffect>();
        for (final String potionTypeName : potionsSection.getKeys(false)) {
            final ConfigurationSection potionSection = potionsSection.getConfigurationSection(potionTypeName);
            if (potionSection == null) {
                continue;
            }
            final PotionEffect potionEffect = handlePotion(potionSection, logger);
            if (potionEffect == null) {
                continue;
            }
            potionEffects.add(potionEffect);
        }
        return potionEffects;
    }
    
    private static PotionEffect handlePotion(final ConfigurationSection potionSection, final Logger logger) {
        final PotionEffectType potionEffectType = PotionEffectType.getByName(potionSection.getName());
        if (potionEffectType == null) {
            logger.warning("§f[§6Config§f] [§6PotionEffectParser§f] §c\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 \u0442\u0438\u043f \u044d\u0444\u0444\u0435\u043a\u0442\u0430 §6%s §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0442\u0438\u043f \u044d\u0444\u0444\u0435\u043a\u0442\u0430 \u0438\u0437 org.bukkit.potion.PotionEffectType | \u043f\u0443\u0442\u044c: %s".formatted(potionSection.getName(), potionSection.getCurrentPath()));
            return null;
        }
        final int duration = potionSection.getInt("duration") * 20;
        if (duration == 0) {
            logger.warning("§f[§6Config§f] [§6PotionEffectParser§f] §c\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u044d\u0444\u0444\u0435\u043a\u0442\u0430 §6%s §c\u0440\u0430\u0432\u043d\u0430 §b0 §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0431\u043e\u043b\u044c\u0448\u0435 §b0 §f| \u043f\u0443\u0442\u044c: %s".formatted(potionSection.getName(), potionSection.getCurrentPath()));
            return null;
        }
        final int amplifier = potionSection.getInt("amplifier");
        if (amplifier == 0) {
            logger.warning("§f[§6Config§f] [§6PotionEffectParser§f] §c\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u044d\u0444\u0444\u0435\u043a\u0442\u0430 §6%s §c\u0440\u0430\u0432\u0435\u043d §b0 §f| \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0431\u043e\u043b\u044c\u0448\u0435 §b0 §f| \u043f\u0443\u0442\u044c: %s".formatted(potionSection.getName(), potionSection.getCurrentPath()));
            return null;
        }
        final boolean ambient = potionSection.getBoolean("ambient", true);
        final boolean particles = potionSection.getBoolean("particles", true);
        return new PotionEffect(potionEffectType, duration, amplifier - 1, ambient, particles);
    }
    
    @Generated
    private PotionEffectParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "PotionEffectParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof PotionEffectParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
