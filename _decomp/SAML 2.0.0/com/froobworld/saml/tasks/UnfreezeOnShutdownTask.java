// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import java.util.Iterator;
import java.util.List;
import org.bukkit.event.Event;
import com.froobworld.saml.events.SamlMobUnfreezeEvent;
import com.froobworld.saml.data.UnfreezeReason;
import java.util.function.Predicate;
import com.froobworld.saml.utils.EntityFreezer;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import com.froobworld.saml.Saml;

public class UnfreezeOnShutdownTask implements Runnable
{
    private Saml saml;
    
    public UnfreezeOnShutdownTask(final Saml saml) {
        this.saml = saml;
    }
    
    @Override
    public void run() {
        if (this.saml.getSamlConfig().getBoolean("unfreeze-on-shutdown")) {
            final List<LivingEntity> unfrozenMobs = new ArrayList<LivingEntity>();
            for (final World world : Bukkit.getWorlds()) {
                for (final LivingEntity entity : world.getLivingEntities()) {
                    if (this.saml.getSamlConfig().getBoolean("only-unfreeze-tagged")) {
                        if (!EntityFreezer.isSamlFrozen(this.saml, entity)) {
                            continue;
                        }
                    }
                    else if (!EntityFreezer.isFrozen(entity)) {
                        continue;
                    }
                    if (this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)entity::hasMetadata)) {
                        continue;
                    }
                    EntityFreezer.unfreezeEntity(this.saml, entity);
                    unfrozenMobs.add(entity);
                }
            }
            if (!unfrozenMobs.isEmpty()) {
                final SamlMobUnfreezeEvent mobUnfreezeEvent = new SamlMobUnfreezeEvent(unfrozenMobs, UnfreezeReason.SHUTDOWN);
                Bukkit.getPluginManager().callEvent((Event)mobUnfreezeEvent);
            }
        }
    }
}
