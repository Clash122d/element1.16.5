// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import com.froobworld.saml.events.SamlPreMobFreezeEvent;
import com.froobworld.saml.data.FreezeReason;
import com.froobworld.saml.utils.ParameterisedEntityFreezer;
import org.bukkit.event.Event;
import com.froobworld.saml.events.SamlPreMobUnfreezeEvent;
import com.froobworld.saml.data.UnfreezeReason;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.froobworld.saml.Saml;

public class TpsFreezeTask implements Runnable
{
    private Saml saml;
    
    public TpsFreezeTask(final Saml saml) {
        this.saml = saml;
        Bukkit.getScheduler().runTask((Plugin)saml, (Runnable)this);
    }
    
    @Override
    public void run() {
        final long ticksPerOperation = this.saml.getSamlConfig().getLong("ticks-per-tps-freeze-task");
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)this.saml, (Runnable)this, (ticksPerOperation <= 0L) ? 1200L : ticksPerOperation);
        final boolean enableTpsFreezeTask = this.saml.getSamlConfig().getBoolean("enable-tps-freeze-task");
        final double currentTps = this.saml.getTpsSupplier().getTps();
        final double currentTpsStandardDeviation = this.saml.getTpsSupplier().getTpsStandardDeviation();
        final double unfreezingThresholdTps = this.saml.getSamlConfig().getDouble("tps-unfreezing-threshold");
        final double freezingThresholdTps = this.saml.getSamlConfig().getDouble("tps-freezing-threshold");
        final double unfreezingConfidenceTpsRange = this.saml.getSamlConfig().getDouble("tps-unfreeze-confidence-range");
        if (currentTps - unfreezingConfidenceTpsRange * currentTpsStandardDeviation >= unfreezingThresholdTps) {
            final SamlPreMobUnfreezeEvent samlPreMobUnfreezeEvent = new SamlPreMobUnfreezeEvent(UnfreezeReason.TPS);
            Bukkit.getPluginManager().callEvent((Event)samlPreMobUnfreezeEvent);
            if (!samlPreMobUnfreezeEvent.isCancelled()) {
                ParameterisedEntityFreezer.unfreezeToParameters(this.saml, samlPreMobUnfreezeEvent.getCurrentUnfreezeParameters(), UnfreezeReason.TPS);
            }
        }
        else if (enableTpsFreezeTask && currentTps < freezingThresholdTps) {
            final SamlPreMobFreezeEvent samlPreMobFreezeEvent = new SamlPreMobFreezeEvent(FreezeReason.TPS);
            samlPreMobFreezeEvent.getFreezeParametersBuilder().setCurrentTps(currentTps);
            samlPreMobFreezeEvent.getFreezeParametersBuilder().setExpectedTps(freezingThresholdTps);
            Bukkit.getPluginManager().callEvent((Event)samlPreMobFreezeEvent);
            if (!samlPreMobFreezeEvent.isCancelled()) {
                ParameterisedEntityFreezer.freezeToParameters(this.saml, samlPreMobFreezeEvent.getCurrentFreezeParameters(), FreezeReason.TPS);
            }
        }
    }
}
