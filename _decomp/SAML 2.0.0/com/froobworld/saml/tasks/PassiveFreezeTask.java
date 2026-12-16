// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import com.froobworld.saml.utils.ParameterisedEntityFreezer;
import org.bukkit.event.Event;
import com.froobworld.saml.events.SamlPreMobFreezeEvent;
import com.froobworld.saml.data.FreezeReason;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.froobworld.saml.Saml;

public class PassiveFreezeTask implements Runnable
{
    private Saml saml;
    
    public PassiveFreezeTask(final Saml saml) {
        this.saml = saml;
        this.run();
    }
    
    @Override
    public void run() {
        final long ticksPerOperation = this.saml.getSamlConfig().getLong("ticks-per-passive-freeze-task");
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.saml, (Runnable)this, (ticksPerOperation <= 0L) ? 1200L : ticksPerOperation);
        final boolean enablePassiveFreezeTask = this.saml.getSamlConfig().getBoolean("enable-passive-freeze-task");
        if (enablePassiveFreezeTask) {
            final SamlPreMobFreezeEvent preMobFreezeEvent = new SamlPreMobFreezeEvent(FreezeReason.PASSIVE);
            Bukkit.getPluginManager().callEvent((Event)preMobFreezeEvent);
            if (!preMobFreezeEvent.isCancelled()) {
                ParameterisedEntityFreezer.freezeToParameters(this.saml, preMobFreezeEvent.getCurrentFreezeParameters(), FreezeReason.PASSIVE);
            }
        }
    }
}
