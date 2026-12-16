// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.data;

import java.util.HashMap;
import java.util.HashSet;
import org.bukkit.entity.LivingEntity;
import java.util.function.Predicate;
import java.util.Map;
import org.bukkit.World;
import java.util.EnumSet;
import java.util.Set;

public class UnfreezeParameters
{
    private boolean includeAllGroups;
    private Set<String> includeGroups;
    private Set<String> excludeGroups;
    private EnumSet<FreezeReason> includeFreezeReasons;
    private EnumSet<FreezeReason> excludeFreezeReasons;
    private Set<World> worlds;
    private long unfreezeLimit;
    private Map<String, Integer> unfreezeWeights;
    private boolean ignoreRemainingTime;
    private Predicate<LivingEntity> ignorePredicate;
    
    private UnfreezeParameters(final boolean includeAllGroups, final Set<String> includeGroups, final Set<String> excludeGroups, final EnumSet<FreezeReason> includeFreezeReasons, final EnumSet<FreezeReason> excludeFreezeReasons, final Set<World> worlds, final long unfreezeLimit, final Map<String, Integer> unfreezeWeights, final boolean ignoreRemainingTime, final Predicate<LivingEntity> ignorePredicate) {
        this.includeAllGroups = includeAllGroups;
        this.includeGroups = includeGroups;
        this.excludeGroups = excludeGroups;
        this.includeFreezeReasons = includeFreezeReasons;
        this.excludeFreezeReasons = excludeFreezeReasons;
        this.worlds = worlds;
        this.unfreezeLimit = unfreezeLimit;
        this.unfreezeWeights = unfreezeWeights;
        this.ignoreRemainingTime = ignoreRemainingTime;
        this.ignorePredicate = ignorePredicate;
    }
    
    public boolean includeAllGroups() {
        return this.includeAllGroups;
    }
    
    public Set<String> getIncludeGroups() {
        return this.includeGroups;
    }
    
    public Set<String> getExcludeGroups() {
        return this.excludeGroups;
    }
    
    public EnumSet<FreezeReason> getIncludeFreezeReasons() {
        return this.includeFreezeReasons;
    }
    
    public EnumSet<FreezeReason> getExcludeFreezeReasons() {
        return this.excludeFreezeReasons;
    }
    
    public Set<World> getWorlds() {
        return this.worlds;
    }
    
    public long getUnfreezeLimit() {
        return this.unfreezeLimit;
    }
    
    public Map<String, Integer> getUnfreezeWeights() {
        return this.unfreezeWeights;
    }
    
    public boolean ignoreRemainingTime() {
        return this.ignoreRemainingTime;
    }
    
    public Predicate<LivingEntity> getIgnorePredicate() {
        return this.ignorePredicate;
    }
    
    public static class Builder
    {
        private boolean includeAllGroups;
        private Set<String> includeGroups;
        private Set<String> excludeGroups;
        private EnumSet<FreezeReason> includeFreezeReasons;
        private EnumSet<FreezeReason> excludeFreezeReasons;
        private Set<World> worlds;
        private long unfreezeLimit;
        private Map<String, Integer> unfreezeWeights;
        private boolean ignoreRemainingTime;
        private Predicate<LivingEntity> ignorePredicate;
        
        public Builder() {
            this.includeAllGroups = true;
            this.includeGroups = new HashSet<String>();
            this.excludeGroups = new HashSet<String>();
            this.includeFreezeReasons = EnumSet.noneOf(FreezeReason.class);
            this.excludeFreezeReasons = EnumSet.noneOf(FreezeReason.class);
            this.worlds = new HashSet<World>();
            this.unfreezeLimit = -1L;
            this.unfreezeWeights = new HashMap<String, Integer>();
            this.ignoreRemainingTime = false;
            this.ignorePredicate = (e -> false);
        }
        
        public Builder includeAllGroups(final boolean includeAllGroups) {
            this.includeAllGroups = includeAllGroups;
            return this;
        }
        
        public Builder includeGroup(final String group) {
            this.includeGroups.add(group);
            return this;
        }
        
        public Builder excludeGroup(final String group) {
            this.excludeGroups.add(group);
            return this;
        }
        
        public Builder includeFreezeReason(final FreezeReason freezeReason) {
            this.includeFreezeReasons.add(freezeReason);
            return this;
        }
        
        public Builder excludeFreezeReason(final FreezeReason freezeReason) {
            this.excludeFreezeReasons.add(freezeReason);
            return this;
        }
        
        public Builder addWorld(final World world) {
            this.worlds.add(world);
            return this;
        }
        
        public Builder setUnfreezeLimit(final long unfreezeLimit) {
            this.unfreezeLimit = unfreezeLimit;
            return this;
        }
        
        public Builder setUnfreezeWeight(final String type, final int weight) {
            this.unfreezeWeights.put(type, weight);
            return this;
        }
        
        public Builder ignoreRemainingTime(final boolean ignoreRemainingTime) {
            this.ignoreRemainingTime = ignoreRemainingTime;
            return this;
        }
        
        public Builder addIgnorePredicate(final Predicate<LivingEntity> ignorePredicate) {
            this.ignorePredicate = this.ignorePredicate.or(ignorePredicate);
            return this;
        }
        
        public UnfreezeParameters build() {
            return new UnfreezeParameters(this.includeAllGroups, this.includeGroups, this.excludeGroups, this.includeFreezeReasons, this.excludeFreezeReasons, this.worlds, this.unfreezeLimit, this.unfreezeWeights, this.ignoreRemainingTime, this.ignorePredicate, null);
        }
    }
}
