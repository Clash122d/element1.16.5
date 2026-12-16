// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import org.bukkit.entity.EntityType;
import java.util.UUID;
import net.citizensnpcs.api.util.Messaging;
import java.util.Iterator;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.util.Storage;

public class SimpleNPCDataStore implements NPCDataStore
{
    private final Storage root;
    private static final String LOAD_NAME_NOT_FOUND = "citizens.notifications.npc-name-not-found";
    private static final String LOAD_UNKNOWN_NPC_TYPE = "citizens.notifications.unknown-npc-type";
    
    protected SimpleNPCDataStore(final Storage saves) {
        this.root = saves;
    }
    
    @Override
    public void clearData(final NPC npc) {
        this.root.getKey("npc").removeKey(Integer.toString(npc.getId()));
    }
    
    @Override
    public int createUniqueNPCId(final NPCRegistry registry) {
        final DataKey key = this.root.getKey("");
        int newId = key.getInt("last-created-npc-id", -1);
        if (newId == -1 || registry.getById(newId + 1) != null) {
            int maxId = Integer.MIN_VALUE;
            for (final NPC npc : registry) {
                if (npc.getId() > maxId) {
                    maxId = npc.getId();
                }
            }
            newId = ((maxId == Integer.MIN_VALUE) ? 0 : (maxId + 1));
        }
        else {
            ++newId;
        }
        key.setInt("last-created-npc-id", newId);
        return newId;
    }
    
    @Override
    public void loadInto(final NPCRegistry registry) {
        for (final DataKey key : this.root.getKey("npc").getIntegerSubKeys()) {
            final int id = Integer.parseInt(key.name());
            if (!key.keyExists("name")) {
                Messaging.logTr("citizens.notifications.npc-name-not-found", id);
            }
            else {
                final String unparsedEntityType = key.getString("traits.type", "PLAYER");
                final EntityType type = matchEntityType(unparsedEntityType);
                if (type == null) {
                    Messaging.logTr("citizens.notifications.unknown-npc-type", unparsedEntityType);
                }
                else {
                    final NPC npc = registry.createNPC(type, key.getString("uuid", "").isEmpty() ? UUID.randomUUID() : UUID.fromString(key.getString("uuid")), id, key.getString("name"));
                    npc.load(key);
                }
            }
        }
    }
    
    @Override
    public void reloadFromSource() {
        this.root.load();
    }
    
    @Override
    public void saveToDisk() {
        new Thread(() -> this.root.save()).start();
    }
    
    @Override
    public void saveToDiskImmediate() {
        this.root.save();
    }
    
    @Override
    public void store(final NPC npc) {
        npc.save(this.root.getKey("npc." + npc.getId()));
    }
    
    @Override
    public void storeAll(final NPCRegistry registry) {
        for (final NPC npc : registry) {
            this.store(npc);
        }
    }
    
    public static NPCDataStore create(final Storage storage) {
        return new SimpleNPCDataStore(storage);
    }
    
    private static EntityType matchEntityType(final String toMatch) {
        EntityType type;
        try {
            type = EntityType.valueOf(toMatch);
        }
        catch (final IllegalArgumentException ex) {
            type = EntityType.fromName(toMatch);
        }
        if (type != null) {
            return type;
        }
        return matchEnum(EntityType.values(), toMatch);
    }
    
    private static <T extends Enum<?>> T matchEnum(final T[] values, final String toMatch) {
        T type = null;
        for (final T check : values) {
            final String name = check.name();
            if (name.matches(toMatch) || name.equalsIgnoreCase(toMatch) || name.replace("_", "").equalsIgnoreCase(toMatch) || name.replace('_', '-').equalsIgnoreCase(toMatch) || name.replace('_', ' ').equalsIgnoreCase(toMatch) || name.startsWith(toMatch)) {
                type = check;
                break;
            }
        }
        return type;
    }
}
