// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.data.skill.upgrade;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;

record LevelCost(int level, @JsonProperty("cost-exp-levels") int costExpLevels, @JsonProperty("cost-gems") int costGems) {
    @JsonProperty("cost-exp-levels")
    public int costExpLevels() {
        return this.costExpLevels;
    }
    
    @JsonProperty("cost-gems")
    public int costGems() {
        return this.costGems;
    }
}
