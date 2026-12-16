// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import java.util.function.Supplier;

public class EntityID
{
    private final Supplier<Integer> numericIDGenerator;
    @Nullable
    private Integer numericID;
    @Nullable
    private UUID uuid;
    
    public EntityID(final Supplier<Integer> numericIDGenerator) {
        this.numericIDGenerator = numericIDGenerator;
    }
    
    public int getNumericID() {
        if (this.numericID == null) {
            this.numericID = this.numericIDGenerator.get();
        }
        return this.numericID;
    }
    
    public UUID getUUID() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID();
        }
        return this.uuid;
    }
    
    public boolean hasInitializedNumericID() {
        return this.numericID != null;
    }
}
