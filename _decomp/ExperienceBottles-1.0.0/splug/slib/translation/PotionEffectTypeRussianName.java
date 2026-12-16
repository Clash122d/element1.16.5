// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.translation;

import lombok.Generated;
import lombok.NonNull;
import splug.slib.utils.strings.StringsSimilarity;
import org.jetbrains.annotations.NotNull;
import org.bukkit.potion.PotionEffectType;

public enum PotionEffectTypeRussianName
{
    SPEED(PotionEffectType.SPEED, "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c"), 
    SLOW(PotionEffectType.SLOW, "\u0417\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u0435"), 
    FAST_DIGGING(PotionEffectType.FAST_DIGGING, "\u0421\u043f\u0435\u0448\u043a\u0430"), 
    SLOW_DIGGING(PotionEffectType.SLOW_DIGGING, "\u0423\u0442\u043e\u043c\u043b\u0435\u043d\u0438\u0435"), 
    INCREASE_DAMAGE(PotionEffectType.INCREASE_DAMAGE, "\u0421\u0438\u043b\u0430"), 
    HEAL(PotionEffectType.HEAL, "\u0418\u0441\u0446\u0435\u043b\u0435\u043d\u0438\u0435"), 
    HARM(PotionEffectType.HARM, "\u041c\u043e\u043c\u0435\u043d\u0442\u0430\u043b\u044c\u043d\u044b\u0439 \u0443\u0440\u043e\u043d"), 
    JUMP(PotionEffectType.JUMP, "\u041f\u0440\u044b\u0433\u0443\u0447\u0435\u0441\u0442\u044c"), 
    CONFUSION(PotionEffectType.CONFUSION, "\u0422\u043e\u0448\u043d\u043e\u0442\u0430"), 
    REGENERATION(PotionEffectType.REGENERATION, "\u0420\u0435\u0433\u0435\u043d\u0435\u0440\u0430\u0446\u0438\u044f"), 
    DAMAGE_RESISTANCE(PotionEffectType.DAMAGE_RESISTANCE, "\u0421\u043e\u043f\u0440\u043e\u0442\u0438\u0432\u043b\u0435\u043d\u0438\u0435"), 
    FIRE_RESISTANCE(PotionEffectType.FIRE_RESISTANCE, "\u041e\u0433\u043d\u0435\u0441\u0442\u043e\u0439\u043a\u043e\u0441\u0442\u044c"), 
    WATER_BREATHING(PotionEffectType.WATER_BREATHING, "\u0412\u043e\u0434\u043d\u043e\u0435 \u0434\u044b\u0445\u0430\u043d\u0438\u0435"), 
    INVISIBILITY(PotionEffectType.INVISIBILITY, "\u041d\u0435\u0432\u0438\u0434\u0438\u043c\u043e\u0441\u0442\u044c"), 
    BLINDNESS(PotionEffectType.BLINDNESS, "\u0421\u043b\u0435\u043f\u043e\u0442\u0430"), 
    NIGHT_VISION(PotionEffectType.NIGHT_VISION, "\u041d\u043e\u0447\u043d\u043e\u0435 \u0437\u0440\u0435\u043d\u0438\u0435"), 
    HUNGER(PotionEffectType.HUNGER, "\u0413\u043e\u043b\u043e\u0434"), 
    WEAKNESS(PotionEffectType.WEAKNESS, "\u0421\u043b\u0430\u0431\u043e\u0441\u0442\u044c"), 
    POISON(PotionEffectType.POISON, "\u041e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435"), 
    WITHER(PotionEffectType.WITHER, "\u0418\u0441\u0441\u0443\u0448\u0435\u043d\u0438\u0435"), 
    HEALTH_BOOST(PotionEffectType.HEALTH_BOOST, "\u041f\u0440\u0438\u043b\u0438\u0432 \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u044f"), 
    ABSORPTION(PotionEffectType.ABSORPTION, "\u041f\u043e\u0433\u043b\u043e\u0449\u0435\u043d\u0438\u0435"), 
    SATURATION(PotionEffectType.SATURATION, "\u041d\u0430\u0441\u044b\u0449\u0435\u043d\u043d\u043e\u0441\u0442\u044c"), 
    GLOWING(PotionEffectType.GLOWING, "\u0421\u0432\u0435\u0447\u0435\u043d\u0438\u0435"), 
    LEVITATION(PotionEffectType.LEVITATION, "\u041b\u0435\u0432\u0438\u0442\u0430\u0446\u0438\u044f"), 
    LUCK(PotionEffectType.LUCK, "\u0412\u0435\u0437\u0435\u043d\u0438\u0435"), 
    UNLUCK(PotionEffectType.UNLUCK, "\u041d\u0435\u0432\u0435\u0437\u0435\u043d\u0438\u0435"), 
    SLOW_FALLING(PotionEffectType.SLOW_FALLING, "\u041f\u043b\u0430\u0432\u043d\u043e\u0435 \u043f\u0430\u0434\u0435\u043d\u0438\u0435"), 
    CONDUIT_POWER(PotionEffectType.CONDUIT_POWER, "\u0421\u0438\u043b\u0430 \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a\u0430"), 
    DOLPHINS_GRACE(PotionEffectType.DOLPHINS_GRACE, "\u0413\u0440\u0430\u0446\u0438\u044f \u0434\u0435\u043b\u044c\u0444\u0438\u043d\u0430"), 
    BAD_OMEN(PotionEffectType.BAD_OMEN, "\u0414\u0443\u0440\u043d\u043e\u0435 \u0437\u043d\u0430\u043c\u0435\u043d\u0438\u0435"), 
    HERO_OF_THE_VILLAGE(PotionEffectType.HERO_OF_THE_VILLAGE, "\u0413\u0435\u0440\u043e\u0439 \u0434\u0435\u0440\u0435\u0432\u043d\u0438");
    
    private final PotionEffectType potionEffectType;
    private final String russianName;
    
    private PotionEffectTypeRussianName(final PotionEffectType type, final String russianName) {
        this.potionEffectType = type;
        this.russianName = russianName;
    }
    
    @NonNull
    public static PotionEffectTypeRussianName mostSimilar(final String similar) {
        final char[] charsToCheck = similar.toCharArray();
        double similarPercent = 0.0;
        PotionEffectTypeRussianName target = PotionEffectTypeRussianName.SPEED;
        for (final PotionEffectTypeRussianName value : values()) {
            final double percent = StringsSimilarity.calculate(charsToCheck, value.russianName.toCharArray());
            if (percent > similarPercent) {
                target = value;
                similarPercent = percent;
            }
        }
        return target;
    }
    
    @NonNull
    public static String getByEffectType(@NonNull final PotionEffectType type) {
        if (type == null) {
            throw new NullPointerException("type is marked non-null but is null");
        }
        for (final PotionEffectTypeRussianName value : values()) {
            if (value.getPotionEffectType().equals((Object)type)) {
                return value.getRussianName();
            }
        }
        return "\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 \u044d\u0444\u0444\u0435\u043a\u0442";
    }
    
    @Generated
    public PotionEffectType getPotionEffectType() {
        return this.potionEffectType;
    }
    
    @Generated
    public String getRussianName() {
        return this.russianName;
    }
}
