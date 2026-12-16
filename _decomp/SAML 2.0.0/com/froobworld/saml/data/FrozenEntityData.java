// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.data;

import java.util.HashSet;
import java.util.function.Consumer;
import java.util.List;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import java.util.function.Supplier;
import com.froobworld.saml.utils.CompatibilityUtils;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.Saml;
import java.util.Optional;
import java.util.Iterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Set;

public class FrozenEntityData
{
    private FreezeReason freezeReason;
    private long time;
    private Set<String> groups;
    private long minimumFreezeTime;
    
    private FrozenEntityData(final FreezeReason freezeReason, final long time, final Set<String> groups, final long minimumFreezeTime) {
        this.freezeReason = freezeReason;
        this.time = time;
        this.groups = groups;
        this.minimumFreezeTime = minimumFreezeTime;
    }
    
    public FreezeReason getFreezeReason() {
        return this.freezeReason;
    }
    
    public long getTimeAtFreeze() {
        return this.time;
    }
    
    public Set<String> getGroups() {
        return this.groups;
    }
    
    public long getMinimumFreezeTime() {
        return this.minimumFreezeTime;
    }
    
    public JsonObject toJsonObject() {
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("freezeReason", this.freezeReason.name());
        jsonObject.addProperty("time", (Number)this.time);
        final JsonArray groupsArray = new JsonArray();
        for (final String group : this.groups) {
            groupsArray.add(group);
        }
        jsonObject.add("groups", (JsonElement)groupsArray);
        jsonObject.addProperty("minimumFreezeTime", (Number)this.minimumFreezeTime);
        return jsonObject;
    }
    
    public static FrozenEntityData fromJsonObject(final JsonObject jsonObject) {
        final Builder builder = new Builder();
        Optional.ofNullable(jsonObject.get("freezeReason")).ifPresent(e -> builder.setFreezeReason(FreezeReason.valueOfOrDefault(e.getAsString())));
        Optional.ofNullable(jsonObject.get("time")).ifPresent(e -> builder.setTimeFrozen(e.getAsNumber().longValue()));
        Optional.ofNullable(jsonObject.get("groups")).ifPresent(e -> e.getAsJsonArray().forEach(o -> {
            if (!o.isJsonNull()) {
                builder.addGroup(o.getAsString());
            }
        }));
        Optional.ofNullable(jsonObject.get("minimumFreezeTime")).ifPresent(e -> builder.setMinimumFreezeTime(e.getAsNumber().longValue()));
        return builder.build();
    }
    
    public static Optional<FrozenEntityData> getFrozenEntityData(final Saml saml, final LivingEntity entity) {
        if (CompatibilityUtils.PERSISTENT_DATA) {
            return new Supplier<Optional<FrozenEntityData>>() {
                @Override
                public Optional<FrozenEntityData> get() {
                    return Optional.ofNullable(entity.getPersistentDataContainer().get(new NamespacedKey((Plugin)saml, "frozenEntityData"), (PersistentDataType)new FrozenEntityDataType()));
                }
            }.get();
        }
        final List<MetadataValue> metadataValues = entity.getMetadata("frozenEntityData");
        if (metadataValues.isEmpty()) {
            return Optional.empty();
        }
        MetadataValue metadataValue = null;
        for (final MetadataValue value : metadataValues) {
            if (saml.equals((Object)value.getOwningPlugin())) {
                metadataValue = value;
            }
        }
        if (metadataValue instanceof FixedMetadataValue && metadataValue.value() instanceof FrozenEntityData) {
            return Optional.ofNullable(metadataValue.value());
        }
        return Optional.empty();
    }
    
    public void setAsFrozenEntityData(final Saml saml, final LivingEntity entity) {
        if (CompatibilityUtils.PERSISTENT_DATA) {
            final FrozenEntityData thiz = this;
            new Consumer<Void>() {
                @Override
                public void accept(final Void aVoid) {
                    entity.getPersistentDataContainer().set(new NamespacedKey((Plugin)saml, "frozenEntityData"), (PersistentDataType)new FrozenEntityDataType(), (Object)thiz);
                }
            }.accept((Void)null);
        }
        else {
            entity.setMetadata("frozenEntityData", (MetadataValue)new FixedMetadataValue((Plugin)saml, (Object)this));
        }
    }
    
    public static void stripOfFrozenEntityData(final Saml saml, final LivingEntity entity) {
        if (CompatibilityUtils.PERSISTENT_DATA) {
            entity.getPersistentDataContainer().remove(new NamespacedKey((Plugin)saml, "frozenEntityData"));
        }
        else {
            entity.removeMetadata("frozenEntityData", (Plugin)saml);
        }
    }
    
    public static class Builder
    {
        private FreezeReason freezeReason;
        private long time;
        private Set<String> groups;
        private long minimumFreezeTime;
        
        public Builder() {
            this.freezeReason = FreezeReason.DEFAULT;
            this.time = System.currentTimeMillis();
            this.groups = new HashSet<String>();
            this.minimumFreezeTime = 0L;
        }
        
        public Builder setFreezeReason(final FreezeReason freezeReason) {
            this.freezeReason = freezeReason;
            return this;
        }
        
        public Builder setTimeFrozen(final long time) {
            this.time = time;
            return this;
        }
        
        public Builder addGroup(final String group) {
            this.groups.add(group);
            return this;
        }
        
        public Builder setMinimumFreezeTime(final long minimumFreezeTime) {
            this.minimumFreezeTime = minimumFreezeTime;
            return this;
        }
        
        public FrozenEntityData build() {
            return new FrozenEntityData(this.freezeReason, this.time, this.groups, this.minimumFreezeTime, null);
        }
    }
}
