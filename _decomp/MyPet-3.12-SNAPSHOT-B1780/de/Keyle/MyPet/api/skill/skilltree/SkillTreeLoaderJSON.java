// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.skilltree;

import java.util.Set;
import de.Keyle.MyPet.api.skill.modifier.UpgradeEnumModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeBooleanModifier;
import de.Keyle.MyPet.api.skill.modifier.UpgradeIntegerModifier;
import java.math.BigDecimal;
import de.Keyle.MyPet.util.gson.JsonPrimitive;
import de.Keyle.MyPet.api.skill.modifier.UpgradeNumberModifier;
import de.Keyle.MyPet.util.gson.Gson;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import de.Keyle.MyPet.api.skill.upgrades.WitherUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.ThornsUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.StompUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.SprintUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.SlowUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.ShieldUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.RideUpgrade;
import de.Keyle.MyPet.api.skill.skills.Ranged;
import de.Keyle.MyPet.api.skill.upgrades.RangedUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.PoisonUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.PickupUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.LightningUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.LifeUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.KnockbackUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.HealUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.FireUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.DamageUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.ControlUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.BehaviorUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.BeaconUpgrade;
import de.Keyle.MyPet.api.skill.upgrades.BackpackUpgrade;
import java.util.regex.Matcher;
import de.Keyle.MyPet.api.skill.skilltree.levelrule.StaticLevelRule;
import de.Keyle.MyPet.api.Util;
import java.util.ArrayList;
import de.Keyle.MyPet.api.skill.skilltree.levelrule.DynamicLevelRule;
import de.Keyle.MyPet.api.skill.Upgrade;
import de.Keyle.MyPet.api.skill.skilltree.levelrule.LevelRule;
import java.util.Iterator;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.util.gson.JsonElement;
import java.util.Collection;
import java.util.HashSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.List;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.util.configuration.Try;
import de.Keyle.MyPet.util.gson.JsonObject;
import java.io.IOException;
import de.Keyle.MyPet.util.gson.JsonSyntaxException;
import de.Keyle.MyPet.api.exceptions.InvalidSkilltreeException;
import de.Keyle.MyPet.MyPetApi;
import java.io.File;
import java.util.regex.Pattern;

public class SkillTreeLoaderJSON
{
    static final Pattern LEVEL_RULE_REGEX;
    
    public static void loadSkilltrees(final File skilltreePath) {
        final File[] skilltreeFiles = skilltreePath.listFiles(pathname -> pathname.getAbsolutePath().endsWith(".st.json"));
        if (skilltreeFiles != null) {
            for (final File skilltreeFile : skilltreeFiles) {
                loadSkilltree(skilltreeFile);
            }
        }
    }
    
    public static void loadSkilltree(final File skilltreeFile) {
        if (skilltreeFile.exists()) {
            try {
                loadSkilltree(loadJsonObject(skilltreeFile));
            }
            catch (final InvalidSkilltreeException | JsonSyntaxException e) {
                MyPetApi.getLogger().warning("Error in " + skilltreeFile.getName() + " -> Skilltree not loaded.");
                MyPetApi.getLogger().warning(e.getMessage());
            }
            catch (final IOException ex) {}
        }
    }
    
    public static void loadSkilltree(final JsonObject skilltreeObject) {
        if (!containsKey(skilltreeObject, "ID")) {
            return;
        }
        final String skilltreeID = get(skilltreeObject, "ID").getAsString();
        if (MyPetApi.getSkilltreeManager().hasSkilltree(skilltreeID)) {
            return;
        }
        final Skilltree skilltree = new Skilltree(skilltreeID);
        Try.tryToLoad("Name", () -> {
            if (containsKey(skilltreeObject, "Name")) {
                skilltree.setDisplayName(get(skilltreeObject, "Name").getAsString());
            }
            return;
        });
        Try.tryToLoad("Permission", () -> {
            if (containsKey(skilltreeObject, "Permission")) {
                final String permission = get(skilltreeObject, "Permission").getAsString();
                final Settings settings = new Settings("Permission");
                settings.load(permission);
                skilltree.addRequirementSettings(settings);
            }
            return;
        });
        Try.tryToLoad("Display", () -> {
            if (containsKey(skilltreeObject, "Display")) {
                skilltree.setDisplayName(get(skilltreeObject, "Display").getAsString());
            }
            return;
        });
        Try.tryToLoad("MaxLevel", () -> {
            if (containsKey(skilltreeObject, "MaxLevel")) {
                skilltree.setMaxLevel(get(skilltreeObject, "MaxLevel").getAsInt());
            }
            return;
        });
        Try.tryToLoad("RequiredLevel", () -> {
            if (containsKey(skilltreeObject, "RequiredLevel")) {
                skilltree.setRequiredLevel(get(skilltreeObject, "RequiredLevel").getAsInt());
            }
            return;
        });
        Try.tryToLoad("Order", () -> {
            if (containsKey(skilltreeObject, "Order")) {
                skilltree.setOrder(get(skilltreeObject, "Order").getAsInt());
            }
            return;
        });
        Try.tryToLoad("Weight", () -> {
            if (containsKey(skilltreeObject, "Weight")) {
                skilltree.setWeight(get(skilltreeObject, "Weight").getAsDouble());
            }
            return;
        });
        Try.tryToLoad("MobTypes", () -> {
            if (containsKey(skilltreeObject, "MobTypes")) {
                final List<MyPetType> availableTypes = Arrays.stream(MyPetType.values()).filter(MyPetType::checkMinecraftVersion).collect((Collector<? super MyPetType, ?, List<MyPetType>>)Collectors.toList());
                final JsonArray mobTypeArray = get(skilltreeObject, "MobTypes").getAsJsonArray();
                final HashSet<MyPetType> mobTypes = new HashSet<MyPetType>();
                if (mobTypeArray.size() == 0) {
                    mobTypes.addAll((Collection<?>)availableTypes);
                }
                else {
                    boolean allNegative = true;
                    mobTypeArray.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final JsonElement o = iterator.next();
                        final String type = o.getAsString();
                        if (!type.startsWith("-")) {
                            allNegative = false;
                            break;
                        }
                    }
                    if (allNegative) {
                        mobTypes.addAll((Collection<?>)availableTypes);
                    }
                    mobTypeArray.forEach(jsonElement -> {
                        String type2 = jsonElement.getAsString();
                        if (type2.equals("*")) {
                            mobTypes.addAll(availableTypes);
                        }
                        else {
                            boolean negative = false;
                            if (type2.startsWith("-")) {
                                type2 = type2.substring(1);
                                negative = true;
                            }
                            final MyPetType mobType = MyPetType.byName(type2, false);
                            if (mobType != null && mobType.checkMinecraftVersion()) {
                                if (negative) {
                                    mobTypes.remove(mobType);
                                }
                                else {
                                    mobTypes.add(mobType);
                                }
                            }
                        }
                        return;
                    });
                }
                skilltree.setMobTypes(mobTypes);
            }
            return;
        });
        Try.tryToLoad("Icon", () -> {
            if (containsKey(skilltreeObject, "Icon")) {
                final JsonObject iconObject = get(skilltreeObject, "Icon").getAsJsonObject();
                final SkilltreeIcon icon = new SkilltreeIcon();
                Try.tryToLoad("Icon.Material", () -> {
                    if (containsKey(iconObject, "Material")) {
                        icon.setMaterial(get(iconObject, "Material").getAsString());
                    }
                    return;
                });
                Try.tryToLoad("Icon.Glowing", () -> {
                    if (containsKey(iconObject, "Glowing")) {
                        icon.setGlowing(get(iconObject, "Glowing").getAsBoolean());
                    }
                    return;
                });
                skilltree.setIcon(icon);
            }
            return;
        });
        Try.tryToLoad("Inheritance", () -> {
            if (containsKey(skilltreeObject, "Inheritance")) {
                final JsonObject inheritanceObject = get(skilltreeObject, "Inheritance").getAsJsonObject();
                if (containsKey(inheritanceObject, "Skilltree")) {
                    skilltree.setInheritedSkilltreeName(get(inheritanceObject, "Skilltree").getAsString());
                }
            }
            return;
        });
        Try.tryToLoad("Description", () -> {
            if (containsKey(skilltreeObject, "Description")) {
                final JsonArray descriptionArray = get(skilltreeObject, "Description").getAsJsonArray();
                descriptionArray.forEach(jsonElement -> skilltree.addDescriptionLine(jsonElement.getAsString()));
            }
            return;
        });
        Try.tryToLoad("Notifications", () -> {
            if (containsKey(skilltreeObject, "Notifications")) {
                final JsonObject notificationsObject = get(skilltreeObject, "Notifications").getAsJsonObject();
                notificationsObject.keySet().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final String levelRuleString = iterator2.next();
                    Try.tryToLoad("Notification." + levelRuleString, () -> {
                        final LevelRule levelRule = loadLevelRule(levelRuleString);
                        final String message = notificationsObject.get(levelRuleString).getAsString();
                        skilltree.addNotification(levelRule, message);
                    });
                }
            }
            return;
        });
        Try.tryToLoad("Requirements", () -> {
            if (containsKey(skilltreeObject, "Requirements")) {
                final JsonArray requirementsArray = get(skilltreeObject, "Requirements").getAsJsonArray();
                requirementsArray.forEach(jsonElement -> {
                    final boolean hasParameter = jsonElement.getAsString().contains(":");
                    final String[] data = jsonElement.getAsString().split(":", 2);
                    final Settings settings2 = new Settings(data[0]);
                    if (hasParameter) {
                        Try.tryToLoad("Requirement." + jsonElement.getAsString(), () -> settings.load(data[1]));
                    }
                    skilltree.addRequirementSettings(settings2);
                });
            }
            return;
        });
        Try.tryToLoad("Skills", () -> {
            if (containsKey(skilltreeObject, "Skills")) {
                final JsonObject skillsObject = get(skilltreeObject, "Skills").getAsJsonObject();
                skillsObject.keySet().iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final String skillName = iterator3.next();
                    final JsonObject skillObject = skillsObject.getAsJsonObject(skillName);
                    Try.tryToLoad("Skills." + skillName + ".Upgrades", () -> {
                        if (containsKey(skillObject, "Upgrades")) {
                            final JsonObject upgradesObject = get(skillObject, "Upgrades").getAsJsonObject();
                            upgradesObject.keySet().iterator();
                            final Iterator iterator4;
                            while (iterator4.hasNext()) {
                                final String levelRuleString2 = iterator4.next();
                                Try.tryToLoad("Skills." + skillName + ".Upgrades." + levelRuleString2, () -> {
                                    final LevelRule levelRule2 = loadLevelRule(levelRuleString);
                                    final JsonObject upgradeObject = upgradesObject.getAsJsonObject(levelRuleString);
                                    Try.tryToLoad("Skills." + skillName + ".Upgrades." + levelRuleString + ".Upgrade", () -> {
                                        final Upgrade upgrade = loadUpgrade(skillName, upgradeObject);
                                        skilltree.addUpgrade(levelRule, upgrade);
                                    });
                                });
                            }
                        }
                    });
                }
            }
            return;
        });
        MyPetApi.getSkilltreeManager().registerSkilltree(skilltree);
    }
    
    private static LevelRule loadLevelRule(final String levelRuleString) {
        LevelRule levelRule;
        if (levelRuleString.contains("%")) {
            int modulo = 1;
            int min = 0;
            int max = 0;
            final Matcher matcher = SkillTreeLoaderJSON.LEVEL_RULE_REGEX.matcher(levelRuleString);
            while (matcher.find()) {
                if (matcher.group(0).startsWith("%")) {
                    modulo = Math.max(1, Integer.parseInt(matcher.group(1)));
                }
                else if (matcher.group(0).startsWith(">")) {
                    min = Integer.parseInt(matcher.group(3));
                }
                else {
                    if (!matcher.group(0).startsWith("<")) {
                        continue;
                    }
                    max = Integer.parseInt(matcher.group(2));
                }
            }
            levelRule = new DynamicLevelRule(modulo, min, max);
        }
        else {
            final String[] levelStrings = levelRuleString.split(",");
            final List<Integer> levels = new ArrayList<Integer>();
            for (final String levelString : levelStrings) {
                if (Util.isInt(levelString.trim())) {
                    levels.add(Integer.parseInt(levelString.trim()));
                }
            }
            levelRule = new StaticLevelRule(levels);
        }
        return levelRule;
    }
    
    private static Upgrade loadUpgrade(final String skillName, final JsonObject upgradeObject) {
        Upgrade upgrade = null;
        final String lowerCase = skillName.toLowerCase();
        switch (lowerCase) {
            case "backpack": {
                upgrade = new BackpackUpgrade().setRowsModifier(parseNumberModifier(get(upgradeObject, "rows"))).setDropOnDeathModifier(parseBooleanModifier(get(upgradeObject, "drop")));
                break;
            }
            case "beacon": {
                final JsonObject buffsObject = (JsonObject)get(upgradeObject, "buffs");
                upgrade = new BeaconUpgrade().setRangeModifier(parseNumberModifier(get(upgradeObject, "range"))).setDurationModifier(parseIntegerModifier(get(upgradeObject, "duration"))).setNumberOfBuffsModifier(parseIntegerModifier(get(upgradeObject, "count"))).setAbsorptionModifier(parseIntegerModifier(get(buffsObject, "absorption"))).setFireResistanceModifier(parseBooleanModifier(get(buffsObject, "fireresistance"))).setHasteModifier(parseIntegerModifier(get(buffsObject, "haste"))).setLuckModifier(parseBooleanModifier(get(buffsObject, "luck"))).setNightVisionModifier(parseBooleanModifier(get(buffsObject, "nightvision"))).setResistanceModifier(parseIntegerModifier(get(buffsObject, "resistance"))).setSpeedModifier(parseIntegerModifier(get(buffsObject, "speed"))).setStrengthModifier(parseIntegerModifier(get(buffsObject, "strength"))).setWaterBreathingModifier(parseBooleanModifier(get(buffsObject, "waterbreathing"))).setRegenerationModifier(parseIntegerModifier(get(buffsObject, "regeneration"))).setInvisibilityModifier(parseBooleanModifier(get(buffsObject, "invisibility"))).setJumpBoostModifier(parseIntegerModifier(get(buffsObject, "jumpboost")));
                break;
            }
            case "behavior": {
                upgrade = new BehaviorUpgrade().setAggroModifier(parseBooleanModifier(get(upgradeObject, "aggro"))).setDuelModifier(parseBooleanModifier(get(upgradeObject, "duel"))).setFarmModifier(parseBooleanModifier(get(upgradeObject, "farm"))).setFriendlyModifier(parseBooleanModifier(get(upgradeObject, "friend"))).setRaidModifier(parseBooleanModifier(get(upgradeObject, "raid")));
                break;
            }
            case "control": {
                upgrade = new ControlUpgrade().setActiveModifier(parseBooleanModifier(get(upgradeObject, "active")));
                break;
            }
            case "damage": {
                upgrade = new DamageUpgrade().setDamageModifier(parseNumberModifier(get(upgradeObject, "damage")));
                break;
            }
            case "fire": {
                upgrade = new FireUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setDurationModifier(parseIntegerModifier(get(upgradeObject, "duration")));
                break;
            }
            case "heal": {
                upgrade = new HealUpgrade().setHealModifier(parseNumberModifier(get(upgradeObject, "health"))).setTimerModifier(parseIntegerModifier(get(upgradeObject, "timer")));
                break;
            }
            case "knockback": {
                upgrade = new KnockbackUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance")));
                break;
            }
            case "life": {
                upgrade = new LifeUpgrade().setLifeModifier(parseNumberModifier(get(upgradeObject, "health")));
                break;
            }
            case "lightning": {
                upgrade = new LightningUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setDamageModifier(parseNumberModifier(get(upgradeObject, "damage")));
                break;
            }
            case "pickup": {
                upgrade = new PickupUpgrade().setRangeModifier(parseNumberModifier(get(upgradeObject, "range"))).setPickupExpModifier(parseBooleanModifier(get(upgradeObject, "exp")));
                break;
            }
            case "poison": {
                upgrade = new PoisonUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setDurationModifier(parseIntegerModifier(get(upgradeObject, "duration")));
                break;
            }
            case "ranged": {
                upgrade = new RangedUpgrade().setDamageModifier(parseNumberModifier(get(upgradeObject, "damage"))).setRateOfFireModifier(parseIntegerModifier(get(upgradeObject, "rate"))).setProjectileModifier(parseEnumModifier(get(upgradeObject, "projectile"), Ranged.Projectile.class));
                break;
            }
            case "ride": {
                upgrade = new RideUpgrade().setActiveModifier(parseBooleanModifier(get(upgradeObject, "active"))).setSpeedIncreaseModifier(parseIntegerModifier(get(upgradeObject, "speed"))).setJumpHeightModifier(parseNumberModifier(get(upgradeObject, "jumpheight"))).setFlyLimitModifier(parseNumberModifier(get(upgradeObject, "flylimit"))).setFlyRegenRateModifier(parseNumberModifier(get(upgradeObject, "flyregenrate"))).setCanFlyModifier(parseBooleanModifier(get(upgradeObject, "canfly")));
                break;
            }
            case "shield": {
                upgrade = new ShieldUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setRedirectedDamageModifier(parseIntegerModifier(get(upgradeObject, "redirect")));
                break;
            }
            case "slow": {
                upgrade = new SlowUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setDurationModifier(parseIntegerModifier(get(upgradeObject, "duration")));
                break;
            }
            case "sprint": {
                upgrade = new SprintUpgrade().setActiveModifier(parseBooleanModifier(get(upgradeObject, "active")));
                break;
            }
            case "stomp": {
                upgrade = new StompUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setDamageModifier(parseNumberModifier(get(upgradeObject, "damage")));
                break;
            }
            case "thorns": {
                upgrade = new ThornsUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setReflectedDamageModifier(parseIntegerModifier(get(upgradeObject, "reflection")));
                break;
            }
            case "wither": {
                upgrade = new WitherUpgrade().setChanceModifier(parseIntegerModifier(get(upgradeObject, "chance"))).setDurationModifier(parseIntegerModifier(get(upgradeObject, "duration")));
                break;
            }
        }
        return upgrade;
    }
    
    private static JsonObject loadJsonObject(final File jsonFile) throws IOException {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(jsonFile), StandardCharsets.UTF_8))) {
            final Gson gson = new Gson();
            return gson.fromJson(reader, JsonObject.class);
        }
    }
    
    private static JsonElement get(final JsonObject o, final String key) {
        if (o != null) {
            for (final String keyObject : o.keySet()) {
                if (keyObject.equalsIgnoreCase(key)) {
                    return o.get(keyObject);
                }
            }
        }
        return null;
    }
    
    private static boolean containsKey(final JsonObject o, final String key) {
        if (o != null) {
            for (final String keyObject : o.keySet()) {
                if (keyObject.equalsIgnoreCase(key)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private static UpgradeNumberModifier parseNumberModifier(final JsonElement modifierObject) {
        if (modifierObject instanceof JsonPrimitive && ((JsonPrimitive)modifierObject).isString()) {
            final String modifierString = modifierObject.getAsString();
            UpgradeNumberModifier.Type type;
            if (modifierString.startsWith("+")) {
                type = UpgradeNumberModifier.Type.Add;
            }
            else {
                if (!modifierString.startsWith("-")) {
                    return null;
                }
                type = UpgradeNumberModifier.Type.Subtract;
            }
            final BigDecimal value = new BigDecimal(modifierString.substring(1));
            return new UpgradeNumberModifier(value, type);
        }
        return null;
    }
    
    private static UpgradeIntegerModifier parseIntegerModifier(final JsonElement modifierObject) {
        if (modifierObject instanceof JsonPrimitive && ((JsonPrimitive)modifierObject).isString()) {
            final String modifierString = modifierObject.getAsString();
            UpgradeNumberModifier.Type type;
            if (modifierString.startsWith("+")) {
                type = UpgradeNumberModifier.Type.Add;
            }
            else {
                if (!modifierString.startsWith("-")) {
                    return null;
                }
                type = UpgradeNumberModifier.Type.Subtract;
            }
            final BigDecimal value = new BigDecimal(modifierString.substring(1));
            return new UpgradeIntegerModifier(value.intValue(), type);
        }
        return null;
    }
    
    private static UpgradeBooleanModifier parseBooleanModifier(final JsonElement modifierObject) {
        if (!(modifierObject instanceof JsonPrimitive) || !((JsonPrimitive)modifierObject).isBoolean()) {
            return null;
        }
        if (modifierObject.getAsBoolean()) {
            return UpgradeBooleanModifier.True;
        }
        return UpgradeBooleanModifier.False;
    }
    
    private static <T extends Enum> UpgradeEnumModifier<T> parseEnumModifier(final JsonElement modifierObject, final Class<T> e) {
        if (modifierObject instanceof JsonPrimitive && ((JsonPrimitive)modifierObject).isString()) {
            final String modifierString = modifierObject.getAsString();
            for (final T c : e.getEnumConstants()) {
                if (c.name().equalsIgnoreCase(modifierString)) {
                    return new UpgradeEnumModifier<T>(c);
                }
            }
        }
        return null;
    }
    
    static {
        LEVEL_RULE_REGEX = Pattern.compile("(?:%(\\d+))|(?:<(\\d+))|(?:>(\\d+))");
    }
}
