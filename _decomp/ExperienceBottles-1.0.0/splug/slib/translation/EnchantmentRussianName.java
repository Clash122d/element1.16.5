// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.translation;

import lombok.Generated;
import splug.slib.utils.strings.StringsSimilarity;
import lombok.NonNull;
import org.bukkit.enchantments.Enchantment;

public enum EnchantmentRussianName
{
    PROTECTION_ENVIRONMENTAL(Enchantment.PROTECTION_ENVIRONMENTAL, "\u0417\u0430\u0449\u0438\u0442\u0430"), 
    PROTECTION_FIRE(Enchantment.PROTECTION_FIRE, "\u041e\u0433\u043d\u0435\u0443\u043f\u043e\u0440\u043d\u043e\u0441\u0442\u044c"), 
    PROTECTION_FALL(Enchantment.PROTECTION_FALL, "\u041d\u0435\u0432\u0435\u0441\u043e\u043c\u043e\u0441\u0442\u044c"), 
    PROTECTION_EXPLOSIONS(Enchantment.PROTECTION_EXPLOSIONS, "\u0412\u0437\u0440\u044b\u0432\u043e\u0443\u0441\u0442\u043e\u0439\u0447\u0438\u0432\u043e\u0441\u0442\u044c"), 
    PROTECTION_PROJECTILE(Enchantment.PROTECTION_PROJECTILE, "\u0417\u0430\u0449\u0438\u0442\u0430 \u043e\u0442 \u0441\u043d\u0430\u0440\u044f\u0434\u043e\u0432"), 
    OXYGEN(Enchantment.OXYGEN, "\u041f\u043e\u0434\u0432\u043e\u0434\u043d\u043e\u0435 \u0434\u044b\u0445\u0430\u043d\u0438\u0435"), 
    WATER_WORKER(Enchantment.WATER_WORKER, "\u041f\u043e\u0434\u0432\u043e\u0434\u043d\u0438\u043a"), 
    THORNS(Enchantment.THORNS, "\u0428\u0438\u043f\u044b"), 
    DEPTH_STRIDER(Enchantment.DEPTH_STRIDER, "\u041f\u043e\u0434\u0432\u043e\u0434\u043d\u0430\u044f \u0445\u043e\u0434\u044c\u0431\u0430"), 
    FROST_WALKER(Enchantment.FROST_WALKER, "\u041b\u0435\u0434\u043e\u0445\u043e\u0434"), 
    BINDING_CURSE(Enchantment.BINDING_CURSE, "\u041f\u0440\u043e\u043a\u043b\u044f\u0442\u0438\u0435 \u043d\u0435\u0441\u044a\u0451\u043c\u043d\u043e\u0441\u0442\u0438"), 
    DAMAGE_ALL(Enchantment.DAMAGE_ALL, "\u041e\u0441\u0442\u0440\u043e\u0442\u0430"), 
    DAMAGE_UNDEAD(Enchantment.DAMAGE_UNDEAD, "\u041d\u0435\u0431\u0435\u0441\u043d\u0430\u044f \u043a\u0430\u0440\u0430"), 
    DAMAGE_ARTHROPODS(Enchantment.DAMAGE_ARTHROPODS, "\u0411\u0438\u0447 \u0447\u043b\u0435\u043d\u0438\u0441\u0442\u043e\u043d\u043e\u0433\u0438\u0445"), 
    KNOCKBACK(Enchantment.KNOCKBACK, "\u041e\u0442\u0434\u0430\u0447\u0430"), 
    FIRE_ASPECT(Enchantment.FIRE_ASPECT, "\u0417\u0430\u0433\u043e\u0432\u043e\u0440 \u041e\u0433\u043d\u044f"), 
    LOOT_BONUS_MOBS(Enchantment.LOOT_BONUS_MOBS, "\u0414\u043e\u0431\u044b\u0447\u0430"), 
    SWEEPING_EDGE(Enchantment.SWEEPING_EDGE, "\u0420\u0430\u0437\u044f\u0449\u0438\u0439 \u043a\u043b\u0438\u043d\u043e\u043a"), 
    DIG_SPEED(Enchantment.DIG_SPEED, "\u042d\u0444\u0444\u0435\u043a\u0442\u0438\u0432\u043d\u043e\u0441\u0442\u044c"), 
    SILK_TOUCH(Enchantment.SILK_TOUCH, "\u0428\u0451\u043b\u043a\u043e\u0432\u043e\u0435 \u043a\u0430\u0441\u0430\u043d\u0438\u0435"), 
    DURABILITY(Enchantment.DURABILITY, "\u041f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u044c"), 
    LOOT_BONUS_BLOCKS(Enchantment.LOOT_BONUS_BLOCKS, "\u0423\u0434\u0430\u0447\u0430"), 
    ARROW_DAMAGE(Enchantment.ARROW_DAMAGE, "\u0421\u0438\u043b\u0430"), 
    ARROW_KNOCKBACK(Enchantment.ARROW_KNOCKBACK, "\u041e\u0442\u043a\u0438\u0434\u044b\u0432\u0430\u043d\u0438\u0435"), 
    ARROW_FIRE(Enchantment.ARROW_FIRE, "\u0412\u043e\u0441\u043f\u043b\u0430\u043c\u0435\u043d\u0435\u043d\u0438\u0435"), 
    ARROW_INFINITE(Enchantment.ARROW_INFINITE, "\u0411\u0435\u0441\u043a\u043e\u043d\u0435\u0447\u043d\u043e\u0441\u0442\u044c"), 
    LUCK(Enchantment.LUCK, "\u0412\u0435\u0437\u0443\u0447\u0438\u0439 \u0420\u044b\u0431\u0430\u043a"), 
    LURE(Enchantment.LURE, "\u041f\u0440\u0438\u043c\u0430\u043d\u043a\u0430"), 
    LOYALTY(Enchantment.LOYALTY, "\u0412\u0435\u0440\u043d\u043e\u0441\u0442\u044c"), 
    IMPALING(Enchantment.IMPALING, "\u041f\u0440\u043e\u043d\u0437\u0430\u0442\u0435\u043b\u044c"), 
    RIPTIDE(Enchantment.RIPTIDE, "\u0422\u044f\u0433\u0443\u043d"), 
    CHANNELING(Enchantment.CHANNELING, "\u0413\u0440\u043e\u043c\u043e\u0432\u0435\u0440\u0436\u0435\u0446"), 
    MULTISHOT(Enchantment.MULTISHOT, "\u0422\u0440\u043e\u0439\u043d\u043e\u0439 \u0432\u044b\u0441\u0442\u0440\u0435\u043b"), 
    QUICK_CHARGE(Enchantment.QUICK_CHARGE, "\u0411\u044b\u0441\u0442\u0440\u0430\u044f \u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430"), 
    PIERCING(Enchantment.PIERCING, "\u041f\u0440\u043e\u043d\u0437\u0430\u044e\u0449\u0430\u044f \u0441\u0442\u0440\u0435\u043b\u0430"), 
    MENDING(Enchantment.MENDING, "\u041f\u043e\u0447\u0438\u043d\u043a\u0430"), 
    VANISHING_CURSE(Enchantment.VANISHING_CURSE, "\u041f\u0440\u043e\u043a\u043b\u044f\u0442\u0438\u0435 \u0443\u0442\u0440\u0430\u0442\u044b"), 
    SOUL_SPEED(Enchantment.SOUL_SPEED, "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0414\u0443\u0448\u0438");
    
    private final Enchantment enchantment;
    private final String russianName;
    
    private EnchantmentRussianName(final Enchantment enchantment, final String russianName) {
        if (enchantment == null) {
            throw new NullPointerException("enchantment is marked non-null but is null");
        }
        if (russianName == null) {
            throw new NullPointerException("russianName is marked non-null but is null");
        }
        this.enchantment = enchantment;
        this.russianName = russianName;
    }
    
    @NonNull
    public static EnchantmentRussianName mostSimilar(final String similar) {
        final char[] charsToCheck = similar.toCharArray();
        double similarPercent = 0.0;
        EnchantmentRussianName target = EnchantmentRussianName.PROTECTION_ENVIRONMENTAL;
        for (final EnchantmentRussianName value : values()) {
            final double percent = StringsSimilarity.calculate(charsToCheck, value.russianName.toCharArray());
            if (percent > similarPercent) {
                target = value;
                similarPercent = percent;
            }
        }
        return target;
    }
    
    @NonNull
    public static String getByEnchantment(@NonNull final Enchantment enchantment) {
        if (enchantment == null) {
            throw new NullPointerException("enchantment is marked non-null but is null");
        }
        for (final EnchantmentRussianName value : values()) {
            if (value.getEnchantment().equals((Object)enchantment)) {
                return value.getRussianName();
            }
        }
        return "\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u043e\u0435 \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u0435";
    }
    
    @Generated
    public Enchantment getEnchantment() {
        return this.enchantment;
    }
    
    @Generated
    public String getRussianName() {
        return this.russianName;
    }
}
