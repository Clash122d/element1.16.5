// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.data.skill;

import lombok.Generated;
import java.util.concurrent.CompletableFuture;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.bukkit.entity.Player;

public class SkillUpgrades
{
    private static final SkillUpgrades empty;
    private final Player player;
    private final Map<String, Integer> upgrades;
    
    public boolean isEmpty() {
        return this.player == null;
    }
    
    public int getSkillLevel(final String skill) {
        return this.upgrades.getOrDefault(skill, 0);
    }
    
    public void setSkillLevel(final String skill, final int level) {
        if (this.isEmpty()) {
            return;
        }
        this.upgrades.put(skill, level);
    }
    
    public List<String> getSkills() {
        if (this.isEmpty()) {
            return Collections.emptyList();
        }
        return new ArrayList<String>(this.upgrades.keySet());
    }
    
    public void save(final String skill) {
        if (this.isEmpty()) {
            return;
        }
        CompletableFuture.runAsync(() -> ProjectKorra.getSkillUpgradeSqlService().updateSkillUpgrade(this.player, skill, this.getSkillLevel(skill)));
    }
    
    public void save() {
        if (this.isEmpty()) {
            return;
        }
        CompletableFuture.runAsync(() -> ProjectKorra.getSkillUpgradeSqlService().updateSkillUpgrades(this.player, this));
    }
    
    @Generated
    public SkillUpgrades(final Player player, final Map<String, Integer> upgrades) {
        this.player = player;
        this.upgrades = upgrades;
    }
    
    @Generated
    public static SkillUpgrades getEmpty() {
        return SkillUpgrades.empty;
    }
    
    static {
        empty = new SkillUpgrades(null, Collections.emptyMap());
    }
}
