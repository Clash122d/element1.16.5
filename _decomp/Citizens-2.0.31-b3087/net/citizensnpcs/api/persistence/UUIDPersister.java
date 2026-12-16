// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.persistence;

import net.citizensnpcs.api.util.DataKey;
import java.util.UUID;

public class UUIDPersister implements Persister<UUID>
{
    @Override
    public UUID create(final DataKey root) {
        try {
            return UUID.fromString(root.getString(""));
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    @Override
    public void save(final UUID instance, final DataKey root) {
        root.setString("", instance.toString());
    }
}
