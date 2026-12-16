// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import org.bukkit.entity.Entity;
import java.util.List;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.froobworld.saml.events.SamlMobUnfreezeEvent;
import com.froobworld.saml.data.UnfreezeReason;
import java.util.function.Predicate;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import com.froobworld.saml.FrozenChunkCache;
import com.froobworld.saml.Saml;
import org.bukkit.Chunk;
import java.util.function.Consumer;

public class UnfreezeChunkConsumer implements Consumer<Chunk>
{
    private Saml saml;
    private FrozenChunkCache frozenChunkCache;
    
    public UnfreezeChunkConsumer(final Saml saml, final FrozenChunkCache frozenChunkCache) {
        this.saml = saml;
        this.frozenChunkCache = frozenChunkCache;
    }
    
    @Override
    public void accept(final Chunk chunk) {
        if (!chunk.isLoaded()) {
            chunk.load(false);
        }
        final List<LivingEntity> unfrozenMobs = new ArrayList<LivingEntity>();
        for (final Entity entity : chunk.getEntities()) {
            Label_0171: {
                if (entity instanceof LivingEntity) {
                    if (this.saml.getSamlConfig().getBoolean("only-unfreeze-tagged")) {
                        if (!EntityFreezer.isSamlFrozen(this.saml, (LivingEntity)entity)) {
                            break Label_0171;
                        }
                    }
                    else if (!EntityFreezer.isFrozen((LivingEntity)entity)) {
                        break Label_0171;
                    }
                    if (!this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)entity::hasMetadata)) {
                        EntityFreezer.unfreezeEntity(this.saml, (LivingEntity)entity);
                        unfrozenMobs.add((LivingEntity)entity);
                    }
                }
            }
        }
        if (!unfrozenMobs.isEmpty()) {
            final SamlMobUnfreezeEvent mobUnfreezeEvent = new SamlMobUnfreezeEvent(unfrozenMobs, UnfreezeReason.UNFREEZE_CACHED_CHUNK);
            Bukkit.getPluginManager().callEvent((Event)mobUnfreezeEvent);
        }
        this.frozenChunkCache.removeChunk(chunk);
    }
}
