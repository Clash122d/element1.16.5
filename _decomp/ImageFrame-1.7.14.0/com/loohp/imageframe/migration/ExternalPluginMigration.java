// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.migration;

import java.util.UUID;

public interface ExternalPluginMigration
{
    String externalPluginName();
    
    boolean requirePlayer();
    
    default void migrate() {
        if (this.requirePlayer()) {
            throw new IllegalStateException("Player required!");
        }
        this.migrate(null);
    }
    
    void migrate(final UUID p0);
}
