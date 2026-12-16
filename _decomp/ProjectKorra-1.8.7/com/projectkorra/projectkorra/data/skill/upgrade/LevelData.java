// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.data.skill.upgrade;

import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import com.projectkorra.projectkorra.data.skill.SkillType;

record LevelData(@JsonProperty("skill-type") SkillType skillType, @JsonProperty("max-level") int maxLevel, Map<Integer, LevelCost> upgrades) {
    public LevelCost levelCost(final int level) {
        return this.upgrades.getOrDefault(Math.min(level, this.maxLevel()), new LevelCost(level, 0, 0));
    }
    
    @JsonProperty("skill-type")
    public SkillType skillType() {
        return this.skillType;
    }
    
    @JsonProperty("max-level")
    public int maxLevel() {
        return this.maxLevel;
    }
}
