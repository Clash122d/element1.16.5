// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config;

import lombok.Generated;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.data.SoundData;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class JoinRewardConfig extends YmlConfig implements Reloadable
{
    private static JoinRewardConfig instance;
    @JsonProperty("give-reward-on-join")
    private boolean giveRewardOnJoin;
    @JsonProperty("gem-reward-amount")
    private int gemRewardAmount;
    @JsonProperty("message-reward")
    private Message messageReward;
    @JsonProperty("sound-reward")
    private SoundData soundReward;
    
    public static JoinRewardConfig getInstance() {
        if (JoinRewardConfig.instance == null) {
            load();
        }
        return JoinRewardConfig.instance;
    }
    
    private static void load() {
        JoinRewardConfig.instance = (JoinRewardConfig)ProjectKorra.getYmlConfigManager().load("config/join-reward", (Class)JoinRewardConfig.class);
    }
    
    private JoinRewardConfig() {
        this.giveRewardOnJoin = true;
        this.gemRewardAmount = 10;
        this.messageReward = new Message("<red>\u0422\u0435\u0431\u0435 \u043d\u0430\u0447\u0438\u0441\u043b\u0435\u043d\u043e 10 \u0433\u0435\u043c\u043e\u0432");
        this.soundReward = new SoundData(Sound.ENTITY_PLAYER_LEVELUP.key().asString());
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public boolean isGiveRewardOnJoin() {
        return this.giveRewardOnJoin;
    }
    
    @Generated
    public int getGemRewardAmount() {
        return this.gemRewardAmount;
    }
    
    @Generated
    public Message getMessageReward() {
        return this.messageReward;
    }
    
    @Generated
    public SoundData getSoundReward() {
        return this.soundReward;
    }
}
