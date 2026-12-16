// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.data.skill.upgrade;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;

record UpgradeItem(ItemData item, @JsonProperty("item-if-max-level") ItemData itemIfMaxLevel, @JsonProperty("model-data-if-cant-upgrade") int modelDataIfCantUpgrade) {
    @JsonProperty("item-if-max-level")
    public ItemData itemIfMaxLevel() {
        return this.itemIfMaxLevel;
    }
    
    @JsonProperty("model-data-if-cant-upgrade")
    public int modelDataIfCantUpgrade() {
        return this.modelDataIfCantUpgrade;
    }
}
