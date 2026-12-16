// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.data;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.Saml;
import java.util.Set;

public class NerfedEntityData
{
    private FreezeReason freezeReason;
    private long time;
    private Set<String> groups;
    private long minimumNerfTime;
    
    private NerfedEntityData(final FreezeReason freezeReason, final long time, final Set<String> groups, final long minimumNerfTime) {
        this.freezeReason = freezeReason;
        this.time = time;
        this.groups = groups;
        this.minimumNerfTime = minimumNerfTime;
    }
    
    public FreezeReason getFreezeReason() {
        return this.freezeReason;
    }
    
    public long getTimeAtNerf() {
        return this.time;
    }
    
    public Set<String> getGroups() {
        return this.groups;
    }
    
    public long getMinimumNerfTime() {
        return this.minimumNerfTime;
    }
    
    public void setAsNerfedEntityData(final Saml saml, final LivingEntity entity) {
        entity.setMetadata("nerfedEntityData", (MetadataValue)new FixedMetadataValue((Plugin)saml, (Object)this));
    }
    
    public static Optional<NerfedEntityData> getNerfedEntityData(final Saml saml, final LivingEntity entity) {
        final List<MetadataValue> metadataValues = entity.getMetadata("nerfedEntityData");
        if (metadataValues.isEmpty()) {
            return Optional.empty();
        }
        MetadataValue metadataValue = null;
        for (final MetadataValue value : metadataValues) {
            if (saml.equals((Object)value.getOwningPlugin())) {
                metadataValue = value;
            }
        }
        if (metadataValue instanceof FixedMetadataValue && metadataValue.value() instanceof NerfedEntityData) {
            return Optional.ofNullable(metadataValue.value());
        }
        return Optional.empty();
    }
    
    public static void stripOfNerfedEntityData(final Saml saml, final LivingEntity entity) {
        entity.removeMetadata("nerfedEntityData", (Plugin)saml);
    }
    
    public static class Builder
    {
        private FreezeReason freezeReason;
        private long time;
        private Set<String> groups;
        private long minimumNerfTime;
        
        public Builder() {
            this.freezeReason = FreezeReason.DEFAULT;
            this.time = System.currentTimeMillis();
            this.groups = new HashSet<String>();
            this.minimumNerfTime = 0L;
        }
        
        public Builder setFreezeReason(final FreezeReason freezeReason) {
            this.freezeReason = freezeReason;
            return this;
        }
        
        public Builder setTimeNerfed(final long time) {
            this.time = time;
            return this;
        }
        
        public Builder addGroup(final String group) {
            this.groups.add(group);
            return this;
        }
        
        public Builder setMinimumNerfTime(final long minimumNerfTime) {
            this.minimumNerfTime = minimumNerfTime;
            return this;
        }
        
        public NerfedEntityData build() {
            return new NerfedEntityData(this.freezeReason, this.time, this.groups, this.minimumNerfTime, null);
        }
    }
}
