// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.tasks;

import java.util.Iterator;
import com.froobworld.saml.utils.EntityNerfer;
import org.bukkit.entity.LivingEntity;
import org.bukkit.World;
import org.bukkit.Bukkit;
import com.froobworld.saml.Saml;

public class UnnerfOnShutdownTask implements Runnable
{
    private Saml saml;
    
    public UnnerfOnShutdownTask(final Saml saml) {
        this.saml = saml;
    }
    
    @Override
    public void run() {
        for (final World world : Bukkit.getWorlds()) {
            for (final LivingEntity entity : world.getLivingEntities()) {
                EntityNerfer.unnerf(this.saml, entity);
            }
        }
    }
}
