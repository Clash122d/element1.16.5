// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import lombok.Generated;

public class CanBendQuery
{
    private boolean ignoreBinds;
    private boolean ignoreCooldowns;
    private boolean ignoreRegion;
    private boolean ignoreGamemode;
    private boolean ignoreChiBlocked;
    private boolean ignoreParalyze;
    private boolean ignoreMetalClips;
    private boolean ignoreBloodBent;
    
    @Generated
    CanBendQuery(final boolean ignoreBinds, final boolean ignoreCooldowns, final boolean ignoreRegion, final boolean ignoreGamemode, final boolean ignoreChiBlocked, final boolean ignoreParalyze, final boolean ignoreMetalClips, final boolean ignoreBloodBent) {
        this.ignoreBinds = ignoreBinds;
        this.ignoreCooldowns = ignoreCooldowns;
        this.ignoreRegion = ignoreRegion;
        this.ignoreGamemode = ignoreGamemode;
        this.ignoreChiBlocked = ignoreChiBlocked;
        this.ignoreParalyze = ignoreParalyze;
        this.ignoreMetalClips = ignoreMetalClips;
        this.ignoreBloodBent = ignoreBloodBent;
    }
    
    @Generated
    public static CanBendQueryBuilder builder() {
        return new CanBendQueryBuilder();
    }
    
    @Generated
    public boolean isIgnoreBinds() {
        return this.ignoreBinds;
    }
    
    @Generated
    public boolean isIgnoreCooldowns() {
        return this.ignoreCooldowns;
    }
    
    @Generated
    public boolean isIgnoreRegion() {
        return this.ignoreRegion;
    }
    
    @Generated
    public boolean isIgnoreGamemode() {
        return this.ignoreGamemode;
    }
    
    @Generated
    public boolean isIgnoreChiBlocked() {
        return this.ignoreChiBlocked;
    }
    
    @Generated
    public boolean isIgnoreParalyze() {
        return this.ignoreParalyze;
    }
    
    @Generated
    public boolean isIgnoreMetalClips() {
        return this.ignoreMetalClips;
    }
    
    @Generated
    public boolean isIgnoreBloodBent() {
        return this.ignoreBloodBent;
    }
    
    @Generated
    public static class CanBendQueryBuilder
    {
        @Generated
        private boolean ignoreBinds;
        @Generated
        private boolean ignoreCooldowns;
        @Generated
        private boolean ignoreRegion;
        @Generated
        private boolean ignoreGamemode;
        @Generated
        private boolean ignoreChiBlocked;
        @Generated
        private boolean ignoreParalyze;
        @Generated
        private boolean ignoreMetalClips;
        @Generated
        private boolean ignoreBloodBent;
        
        @Generated
        CanBendQueryBuilder() {
        }
        
        @Generated
        public CanBendQueryBuilder ignoreBinds(final boolean ignoreBinds) {
            this.ignoreBinds = ignoreBinds;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreCooldowns(final boolean ignoreCooldowns) {
            this.ignoreCooldowns = ignoreCooldowns;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreRegion(final boolean ignoreRegion) {
            this.ignoreRegion = ignoreRegion;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreGamemode(final boolean ignoreGamemode) {
            this.ignoreGamemode = ignoreGamemode;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreChiBlocked(final boolean ignoreChiBlocked) {
            this.ignoreChiBlocked = ignoreChiBlocked;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreParalyze(final boolean ignoreParalyze) {
            this.ignoreParalyze = ignoreParalyze;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreMetalClips(final boolean ignoreMetalClips) {
            this.ignoreMetalClips = ignoreMetalClips;
            return this;
        }
        
        @Generated
        public CanBendQueryBuilder ignoreBloodBent(final boolean ignoreBloodBent) {
            this.ignoreBloodBent = ignoreBloodBent;
            return this;
        }
        
        @Generated
        public CanBendQuery build() {
            return new CanBendQuery(this.ignoreBinds, this.ignoreCooldowns, this.ignoreRegion, this.ignoreGamemode, this.ignoreChiBlocked, this.ignoreParalyze, this.ignoreMetalClips, this.ignoreBloodBent);
        }
        
        @Generated
        @Override
        public String toString() {
            return "CanBendQuery.CanBendQueryBuilder(ignoreBinds=" + this.ignoreBinds + ", ignoreCooldowns=" + this.ignoreCooldowns + ", ignoreRegion=" + this.ignoreRegion + ", ignoreGamemode=" + this.ignoreGamemode + ", ignoreChiBlocked=" + this.ignoreChiBlocked + ", ignoreParalyze=" + this.ignoreParalyze + ", ignoreMetalClips=" + this.ignoreMetalClips + ", ignoreBloodBent=" + this.ignoreBloodBent;
        }
    }
}
