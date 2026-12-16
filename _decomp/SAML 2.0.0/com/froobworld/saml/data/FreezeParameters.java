// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.data;

import java.util.HashSet;
import com.froobworld.saml.group.entity.EntityGroup;
import org.bukkit.entity.LivingEntity;
import java.util.function.Predicate;
import org.bukkit.World;
import java.util.Set;

public class FreezeParameters
{
    private boolean doAsync;
    private boolean doCleanup;
    private long maximumOperationTime;
    private double currentTps;
    private double expectedTps;
    private Set<World> worlds;
    private Predicate<LivingEntity> ignorePredicate;
    private Set<EntityGroup> includeFreezeGroups;
    private Set<EntityGroup> excludeFreezeGroups;
    private Set<EntityGroup> includeNerfGroups;
    private Set<EntityGroup> excludeNerfGroups;
    private long minimumFreezeTime;
    
    private FreezeParameters(final boolean doAsync, final boolean doCleanup, final long maximumOperationTime, final double currentTps, final double expectedTps, final Set<World> worlds, final Predicate<LivingEntity> ignorePredicate, final Set<EntityGroup> includeFreezeGroups, final Set<EntityGroup> excludeFreezeGroups, final Set<EntityGroup> includeNerfGroups, final Set<EntityGroup> excludeNerfGroups, final long minimumFreezeTime) {
        this.doAsync = doAsync;
        this.doCleanup = doCleanup;
        this.maximumOperationTime = maximumOperationTime;
        this.currentTps = currentTps;
        this.expectedTps = expectedTps;
        this.worlds = worlds;
        this.ignorePredicate = ignorePredicate;
        this.includeFreezeGroups = includeFreezeGroups;
        this.excludeFreezeGroups = excludeFreezeGroups;
        this.includeNerfGroups = includeNerfGroups;
        this.excludeNerfGroups = excludeNerfGroups;
        this.minimumFreezeTime = minimumFreezeTime;
    }
    
    public boolean doAsync() {
        return this.doAsync;
    }
    
    public boolean doCleanup() {
        return this.doCleanup;
    }
    
    public long getMaximumOperationTime() {
        return this.maximumOperationTime;
    }
    
    public double getCurrentTps() {
        return this.currentTps;
    }
    
    public double getExpectedTps() {
        return this.expectedTps;
    }
    
    public Set<World> getWorlds() {
        return this.worlds;
    }
    
    public Predicate<LivingEntity> getIgnorePredicate() {
        return this.ignorePredicate;
    }
    
    public Set<EntityGroup> getIncludeFreezeGroups() {
        return this.includeFreezeGroups;
    }
    
    public Set<EntityGroup> getExcludeFreezeGroups() {
        return this.excludeFreezeGroups;
    }
    
    public Set<EntityGroup> getIncludeNerfGroups() {
        return this.includeNerfGroups;
    }
    
    public Set<EntityGroup> getExcludeNerfGroups() {
        return this.excludeNerfGroups;
    }
    
    public long getMinimumFreezeTime() {
        return this.minimumFreezeTime;
    }
    
    public static class Builder
    {
        private boolean doAsync;
        private boolean doCleanup;
        private long maximumOperationTime;
        private double currentTps;
        private double expectedTps;
        private Set<World> worlds;
        private Predicate<LivingEntity> ignorePredicate;
        private Set<EntityGroup> includeFreezeGroups;
        private Set<EntityGroup> excludeFreezeGroups;
        private Set<EntityGroup> includeNerfGroups;
        private Set<EntityGroup> excludeNerfGroups;
        private long minimumFreezeTime;
        
        public Builder() {
            this.doAsync = true;
            this.doCleanup = false;
            this.maximumOperationTime = 0L;
            this.currentTps = 20.0;
            this.expectedTps = 20.0;
            this.worlds = new HashSet<World>();
            this.ignorePredicate = (e -> false);
            this.includeFreezeGroups = new HashSet<EntityGroup>();
            this.excludeFreezeGroups = new HashSet<EntityGroup>();
            this.includeNerfGroups = new HashSet<EntityGroup>();
            this.excludeNerfGroups = new HashSet<EntityGroup>();
            this.minimumFreezeTime = 0L;
        }
        
        public Builder setDoAsync(final boolean doAsync) {
            this.doAsync = doAsync;
            return this;
        }
        
        public Builder setDoCleanup(final boolean doCleanup) {
            this.doCleanup = doCleanup;
            return this;
        }
        
        public Builder setMaximumOperationTime(final long maximumOperationTime) {
            this.maximumOperationTime = maximumOperationTime;
            return this;
        }
        
        public Builder setCurrentTps(final double currentTps) {
            this.currentTps = currentTps;
            return this;
        }
        
        public Builder setExpectedTps(final double expectedTps) {
            this.expectedTps = expectedTps;
            return this;
        }
        
        public Builder addWorld(final World world) {
            this.worlds.add(world);
            return this;
        }
        
        public Builder addIgnorePredicate(final Predicate<LivingEntity> ignorePredicate) {
            this.ignorePredicate = this.ignorePredicate.or(ignorePredicate);
            return this;
        }
        
        public Builder includeFreezeGroup(final EntityGroup group) {
            this.includeFreezeGroups.add(group);
            return this;
        }
        
        public Builder excludeFreezeGroup(final EntityGroup group) {
            this.excludeFreezeGroups.add(group);
            return this;
        }
        
        public Builder includeNerfGroup(final EntityGroup group) {
            this.includeNerfGroups.add(group);
            return this;
        }
        
        public Builder excludeNerfGroup(final EntityGroup group) {
            this.excludeNerfGroups.add(group);
            return this;
        }
        
        public Builder setMinimumFreezeTime(final long minimumFreezeTime) {
            this.minimumFreezeTime = minimumFreezeTime;
            return this;
        }
        
        public FreezeParameters build() {
            return new FreezeParameters(this.doAsync, this.doCleanup, this.maximumOperationTime, this.currentTps, this.expectedTps, this.worlds, this.ignorePredicate, this.includeFreezeGroups, this.excludeFreezeGroups, this.includeNerfGroups, this.excludeNerfGroups, this.minimumFreezeTime, null);
        }
    }
}
