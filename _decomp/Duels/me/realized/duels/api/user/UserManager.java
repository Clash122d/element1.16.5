// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.user;

import java.util.Objects;
import java.util.List;
import me.realized.duels.api.kit.Kit;
import org.bukkit.entity.Player;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public interface UserManager
{
    boolean isLoaded();
    
    @Nullable
    User get(@NotNull final String p0);
    
    @Nullable
    User get(@NotNull final UUID p0);
    
    @Nullable
    User get(@NotNull final Player p0);
    
    @Nullable
    TopEntry getTopWins();
    
    @Nullable
    TopEntry getTopLosses();
    
    @Nullable
    TopEntry getTopRatings();
    
    @Nullable
    TopEntry getTopRatings(@NotNull final Kit p0);
    
    public static class TopEntry
    {
        private final long creation;
        private final String type;
        private final String identifier;
        private final List<TopData> data;
        
        public TopEntry(@NotNull final String type, @NotNull final String identifier, @NotNull final List<TopData> data) {
            Objects.requireNonNull(type, "type");
            Objects.requireNonNull(identifier, "identifier");
            Objects.requireNonNull(data, "data");
            this.creation = System.currentTimeMillis();
            this.type = type;
            this.identifier = identifier;
            this.data = data;
        }
        
        public long getCreation() {
            return this.creation;
        }
        
        public String getType() {
            return this.type;
        }
        
        public String getIdentifier() {
            return this.identifier;
        }
        
        public List<TopData> getData() {
            return this.data;
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final TopEntry topEntry = (TopEntry)other;
            return Objects.equals(this.type, topEntry.type) && Objects.equals(this.identifier, topEntry.identifier) && Objects.equals(this.data, topEntry.data);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.type, this.identifier, this.data);
        }
    }
    
    public static class TopData implements Comparable<TopData>
    {
        private final UUID uuid;
        private final String name;
        private final int value;
        
        public TopData(@NotNull final UUID uuid, @NotNull final String name, final int value) {
            Objects.requireNonNull(uuid, "uuid");
            Objects.requireNonNull(name, "name");
            this.uuid = uuid;
            this.name = name;
            this.value = value;
        }
        
        public UUID getUuid() {
            return this.uuid;
        }
        
        public String getName() {
            return this.name;
        }
        
        public int getValue() {
            return this.value;
        }
        
        @Override
        public int compareTo(@NotNull final TopData data) {
            Objects.requireNonNull(data, "data");
            return Integer.compare(this.value, data.value);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final TopData topData = (TopData)other;
            return this.value == topData.value && Objects.equals(this.uuid, topData.uuid) && Objects.equals(this.name, topData.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.uuid, this.name, this.value);
        }
    }
}
