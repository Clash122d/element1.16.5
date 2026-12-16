// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.util.report;

import java.util.Iterator;
import java.util.Collection;
import org.bukkit.plugin.ServicesManager;
import org.bukkit.Bukkit;
import com.sk89q.worldedit.util.report.DataReport;

public class ServicesReport extends DataReport
{
    public ServicesReport() {
        super("Services");
        final ServicesManager manager = Bukkit.getServer().getServicesManager();
        final Collection<Class<?>> services = manager.getKnownServices();
        for (final Class<?> service : services) {
            final Object provider = manager.load((Class)service);
            if (provider != null) {
                this.append(service.getName(), provider);
            }
        }
    }
}
