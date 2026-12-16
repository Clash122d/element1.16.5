// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.config;

import lombok.Generated;
import org.bukkit.potion.PotionEffectType;
import ru.elementcraft.commons.__libraries__.xyz.xenondevs.particle.ParticleEffect;
import org.bukkit.potion.PotionEffect;
import java.util.List;
import java.util.Map;
import ru.cwcode.tkach.config.annotation.Description;
import org.bukkit.Material;
import java.util.Set;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class Properties extends ReloadableYmlConfig
{
    @Description({ "\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b, \u043a\u043e\u0442\u043e\u0440\u044b\u0435 auto_smelt \u0438\u0433\u043d\u043e\u0440\u0438\u0440\u0443\u0435\u0442" })
    Set<Material> autoSmeltIgnore;
    @Description({ "\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u044b, \u0434\u043b\u044f \u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 auto_plant, \u0438 \u0447\u0442\u043e \u0441\u0430\u0434\u0438\u0442\u0441\u044f \u0441 \u0441\u0435\u043c\u044f (WHEAT_SEEDS -> WHEAT)" })
    Map<Material, Material> autoPlantingSeeds;
    @Description({ "\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u043f\u0430\u0440\u0430\u043b\u0438\u0447\u0430" })
    List<PotionEffect> paralysisEffects;
    @Description({ "\u0428\u0430\u043d\u0441 \u043f\u0430\u0440\u0430\u043b\u0438\u0447\u0430" })
    double paralysisEffectsChance;
    @Description({ "\u0428\u0430\u043d\u0441 \u0434\u043e\u043f\u043e\u043b\u043d\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0433\u043e \u0443\u0440\u043e\u043d\u0430 \u0431\u0440\u043e\u043d\u0435 \u043f\u0440\u0438 \u043a\u043e\u0440\u0440\u043e\u0437\u0438\u0438" })
    double corrosionExtraArmorDamageChance;
    @Description({ "\u0428\u0430\u043d\u0441 \u0441\u0440\u0430\u0431\u0430\u0442\u044b\u0432\u0430\u043d\u0438\u044f extra_unbreaking" })
    double extraUnbreakingChance;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u0443\u0440\u043e\u043d\u0430 extra_damage_in_water" })
    double extraDamageInWaterModifier;
    @Description({ "\u0428\u0430\u043d\u0441 \u0441\u0440\u0430\u0431\u0430\u0442\u044b\u0432\u0430\u043d\u0438\u044f save_armor" })
    double saveArmorChance;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u043f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u0438 \u043f\u0440\u0438 \u0440\u0430\u0431\u043e\u0442\u0435 drill" })
    double drillUnbreakingModifier;
    @Description({ "\u0421\u043a\u043e\u043b\u044c\u043a\u043e \u0442\u0440\u0435\u0431\u0443\u0435\u0442\u0441\u044f \u0443\u0440\u043e\u0432\u043d\u0435\u0439 \u0434\u043b\u044f \u0441\u043b\u0438\u044f\u043d\u0438\u044f \u0437\u0430\u0447\u0430\u0440\u043e\u0432\u0430\u043d\u0438\u0439 \u0441\u0432\u0435\u0440\u0445 \u043f\u0440\u0435\u0434\u0435\u043b\u0430" })
    int mergeEnchantLevel;
    @Description({ "\u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u044b\u0439 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u0432 \u043d\u0430\u043a\u043e\u0432\u0430\u043b\u044c\u043d\u0435" })
    int maxConsumableLevel;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u0443\u0440\u043e\u043d\u0430 \u0437\u0430 \u0443\u0440\u043e\u0432\u0435\u043d\u044c magic_power" })
    double magicPowerDamageModifierPerLevel;
    @Description({ "\u0428\u0430\u043d\u0441 critical_damage" })
    double criticalDamageChance;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u0443\u0440\u043e\u043d\u0430 critical_damage" })
    double criticalDamageModifier;
    @Description({ "\u0428\u0430\u043d\u0441 armor_crash" })
    double armorCrashChance;
    @Description({ "\u0428\u0430\u043d\u0441 protection_chance" })
    double protectionChanceEnchantmentChance;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u0441\u0440\u0435\u0437\u0430\u043d\u0438\u044f \u0443\u0440\u043e\u043d\u0430 protection_chance" })
    double protectionChanceEnchantmentModifier;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u0437\u0430\u0449\u0438\u0442\u044b \u0437\u0430 \u0443\u0440\u043e\u0432\u0435\u043d\u044c magic_protection" })
    double magicProtectionPerLevelModifier;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u041a\u0414 fast_casting" })
    double fastCastingReloadModifierPerLevel;
    @Description({ "\u041c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 experience_bonus \u0437\u0430 \u0443\u0440\u043e\u0432\u0435\u043d\u044c" })
    double experienceBonusModifierPerLevel;
    @Description({ "\u0428\u0430\u043d\u0441 \u0441\u0440\u0430\u0431\u0430\u0442\u044b\u0432\u0430\u043d\u0438\u044f auto_planting \u0437\u0430 \u0443\u0440\u043e\u0432\u0435\u043d\u044c" })
    double autoPlantingChancePerLevel;
    @Description({ "\u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u0430\u044f \u0440\u0430\u0437\u043d\u0438\u0446\u0430 \u0432 \u043f\u043b\u043e\u0442\u043d\u043e\u0441\u0442\u0438 \u0431\u043b\u043e\u043a\u043e\u0432 drill" })
    double drillMaxHardnessDifferent;
    @Description({ "\u0428\u0430\u0433 \u0432 \u0447\u0430\u0441\u0442\u0438\u0447\u043a\u0430\u0445 \u043f\u043e X \u0432 drill" })
    double drillParticleStepX;
    @Description({ "\u0428\u0430\u0433 \u0432 \u0447\u0430\u0441\u0442\u0438\u0447\u043a\u0430\u0445 \u043f\u043e Y \u0432 drill" })
    double drillParticleStepY;
    @Description({ "\u0428\u0430\u0433 \u0432 \u0447\u0430\u0441\u0442\u0438\u0447\u043a\u0430\u0445 \u043f\u043e Z \u0432 drill" })
    double drillParticleStepZ;
    @Description({ "\u0428\u0430\u043d\u0441 \u0447\u0430\u0441\u0442\u0438\u0447\u043a\u0438 \u0432 drill" })
    double drillParticleChance;
    @Description({ "\u0422\u0438\u043f \u0447\u0430\u0441\u0442\u0438\u0447\u043a\u0438 \u0432 drill" })
    ParticleEffect drillParticleType;
    @Description({ "\u0428\u0430\u043d\u0441 freezer" })
    double freezerChance;
    @Description({ "\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c freezer" })
    int freezerDurationTicks;
    @Description({ "\u0421\u0438\u043b\u0430 freezer" })
    int freezerAmplifier;
    @Description({ "\u0428\u0430\u043d\u0441 laggy_ender_pearl" })
    double laggyEnderPearlChance;
    @Description({ "\u0428\u0430\u043d\u0441 speed_caster" })
    double speedCasterChance;
    @Description({ "\u0428\u0430\u043d\u0441 self_healer" })
    double selfHealerChance;
    @Description({ "\u0428\u0430\u043d\u0441 experience_eater" })
    double experienceEaterExperienceMultiplier;
    @Description({ "\u042d\u0444\u0444\u0435\u043a\u0442\u044b self_healer" })
    List<PotionEffect> selfHealerEffects;
    
    public Properties() {
        this.autoSmeltIgnore = Set.of();
        this.autoPlantingSeeds = Map.of(Material.POTATO, Material.POTATOES, Material.WHEAT_SEEDS, Material.WHEAT);
        this.paralysisEffects = List.of(new PotionEffect(PotionEffectType.SLOW, 40, 2));
        this.paralysisEffectsChance = 0.02;
        this.corrosionExtraArmorDamageChance = 0.15;
        this.extraUnbreakingChance = 0.1;
        this.extraDamageInWaterModifier = 1.2;
        this.saveArmorChance = 0.5;
        this.drillUnbreakingModifier = 0.3;
        this.mergeEnchantLevel = 30;
        this.maxConsumableLevel = 30;
        this.magicPowerDamageModifierPerLevel = 0.05;
        this.criticalDamageChance = 0.2;
        this.criticalDamageModifier = 0.2;
        this.armorCrashChance = 0.25;
        this.protectionChanceEnchantmentChance = 0.05;
        this.protectionChanceEnchantmentModifier = 0.2;
        this.magicProtectionPerLevelModifier = 0.05;
        this.fastCastingReloadModifierPerLevel = 0.05;
        this.experienceBonusModifierPerLevel = 0.1;
        this.autoPlantingChancePerLevel = 0.25;
        this.drillMaxHardnessDifferent = 30.0;
        this.drillParticleStepX = 0.2;
        this.drillParticleStepY = 0.2;
        this.drillParticleStepZ = 0.2;
        this.drillParticleChance = 0.5;
        this.drillParticleType = ParticleEffect.VILLAGER_HAPPY;
        this.freezerChance = 0.02;
        this.freezerDurationTicks = 100;
        this.freezerAmplifier = 2;
        this.laggyEnderPearlChance = 0.5;
        this.speedCasterChance = 0.05;
        this.selfHealerChance = 0.02;
        this.experienceEaterExperienceMultiplier = 0.5;
        this.selfHealerEffects = List.of(new PotionEffect(PotionEffectType.REGENERATION, 40, 1));
    }
    
    @Generated
    public Set<Material> getAutoSmeltIgnore() {
        return this.autoSmeltIgnore;
    }
    
    @Generated
    public Map<Material, Material> getAutoPlantingSeeds() {
        return this.autoPlantingSeeds;
    }
    
    @Generated
    public List<PotionEffect> getParalysisEffects() {
        return this.paralysisEffects;
    }
    
    @Generated
    public double getParalysisEffectsChance() {
        return this.paralysisEffectsChance;
    }
    
    @Generated
    public double getCorrosionExtraArmorDamageChance() {
        return this.corrosionExtraArmorDamageChance;
    }
    
    @Generated
    public double getExtraUnbreakingChance() {
        return this.extraUnbreakingChance;
    }
    
    @Generated
    public double getExtraDamageInWaterModifier() {
        return this.extraDamageInWaterModifier;
    }
    
    @Generated
    public double getSaveArmorChance() {
        return this.saveArmorChance;
    }
    
    @Generated
    public double getDrillUnbreakingModifier() {
        return this.drillUnbreakingModifier;
    }
    
    @Generated
    public int getMergeEnchantLevel() {
        return this.mergeEnchantLevel;
    }
    
    @Generated
    public int getMaxConsumableLevel() {
        return this.maxConsumableLevel;
    }
    
    @Generated
    public double getMagicPowerDamageModifierPerLevel() {
        return this.magicPowerDamageModifierPerLevel;
    }
    
    @Generated
    public double getCriticalDamageChance() {
        return this.criticalDamageChance;
    }
    
    @Generated
    public double getCriticalDamageModifier() {
        return this.criticalDamageModifier;
    }
    
    @Generated
    public double getArmorCrashChance() {
        return this.armorCrashChance;
    }
    
    @Generated
    public double getProtectionChanceEnchantmentChance() {
        return this.protectionChanceEnchantmentChance;
    }
    
    @Generated
    public double getProtectionChanceEnchantmentModifier() {
        return this.protectionChanceEnchantmentModifier;
    }
    
    @Generated
    public double getMagicProtectionPerLevelModifier() {
        return this.magicProtectionPerLevelModifier;
    }
    
    @Generated
    public double getFastCastingReloadModifierPerLevel() {
        return this.fastCastingReloadModifierPerLevel;
    }
    
    @Generated
    public double getExperienceBonusModifierPerLevel() {
        return this.experienceBonusModifierPerLevel;
    }
    
    @Generated
    public double getAutoPlantingChancePerLevel() {
        return this.autoPlantingChancePerLevel;
    }
    
    @Generated
    public double getDrillMaxHardnessDifferent() {
        return this.drillMaxHardnessDifferent;
    }
    
    @Generated
    public double getDrillParticleStepX() {
        return this.drillParticleStepX;
    }
    
    @Generated
    public double getDrillParticleStepY() {
        return this.drillParticleStepY;
    }
    
    @Generated
    public double getDrillParticleStepZ() {
        return this.drillParticleStepZ;
    }
    
    @Generated
    public double getDrillParticleChance() {
        return this.drillParticleChance;
    }
    
    @Generated
    public ParticleEffect getDrillParticleType() {
        return this.drillParticleType;
    }
    
    @Generated
    public double getFreezerChance() {
        return this.freezerChance;
    }
    
    @Generated
    public int getFreezerDurationTicks() {
        return this.freezerDurationTicks;
    }
    
    @Generated
    public int getFreezerAmplifier() {
        return this.freezerAmplifier;
    }
    
    @Generated
    public double getLaggyEnderPearlChance() {
        return this.laggyEnderPearlChance;
    }
    
    @Generated
    public double getSpeedCasterChance() {
        return this.speedCasterChance;
    }
    
    @Generated
    public double getSelfHealerChance() {
        return this.selfHealerChance;
    }
    
    @Generated
    public double getExperienceEaterExperienceMultiplier() {
        return this.experienceEaterExperienceMultiplier;
    }
    
    @Generated
    public List<PotionEffect> getSelfHealerEffects() {
        return this.selfHealerEffects;
    }
}
