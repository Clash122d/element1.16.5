// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config;

import lombok.Generated;
import org.bukkit.World;
import java.util.HashMap;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Map;
import java.util.Set;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class GeneralConfig extends YmlConfig implements Reloadable
{
    private static GeneralConfig instance;
    @JsonProperty("server-id")
    private UUID serverId;
    @JsonProperty("skill-upgrade-system-is-enabled")
    private boolean skillUpgradeSystemIsEnabled;
    @JsonProperty("second-hotbar-system-is-enabled")
    private boolean secondHotbarSystemIsEnabled;
    @JsonProperty("cooldown-system-is-enabled")
    private boolean cooldownSystemIsEnabled;
    @JsonProperty("game-worlds")
    private final Set<String> gameWorlds;
    @JsonProperty("magic-damage-increase-per-strength-level")
    private Map<Integer, Double> magicDamageIncreasePerStrengthLevel;
    
    public static GeneralConfig getInstance() {
        if (GeneralConfig.instance == null) {
            load();
        }
        return GeneralConfig.instance;
    }
    
    private static void load() {
        GeneralConfig.instance = (GeneralConfig)ProjectKorra.getYmlConfigManager().load("config/general", (Class)GeneralConfig.class);
    }
    
    private GeneralConfig() {
        this.serverId = UUID.randomUUID();
        this.skillUpgradeSystemIsEnabled = true;
        this.secondHotbarSystemIsEnabled = true;
        this.cooldownSystemIsEnabled = true;
        this.gameWorlds = Set.of("pvp", "world", "world_nether", "world_the_end");
        this.magicDamageIncreasePerStrengthLevel = new HashMap<Integer, Double>((Map<? extends Integer, ? extends Double>)Map.of(0, 1.2, 1, 1.4, 2, 1.6, 3, 1.8));
    }
    
    public boolean isGameWorld(final World world) {
        final String worldName = world.getName();
        return this.getGameWorlds().contains(worldName);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public UUID getServerId() {
        return this.serverId;
    }
    
    @Generated
    public boolean isSkillUpgradeSystemIsEnabled() {
        return this.skillUpgradeSystemIsEnabled;
    }
    
    @Generated
    public boolean isSecondHotbarSystemIsEnabled() {
        return this.secondHotbarSystemIsEnabled;
    }
    
    @Generated
    public boolean isCooldownSystemIsEnabled() {
        return this.cooldownSystemIsEnabled;
    }
    
    @Generated
    public Set<String> getGameWorlds() {
        return this.gameWorlds;
    }
    
    @Generated
    public Map<Integer, Double> getMagicDamageIncreasePerStrengthLevel() {
        return this.magicDamageIncreasePerStrengthLevel;
    }
}
