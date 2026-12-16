// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.compat.v1_21_R1.services.RepositoryMyPetConverterService;
import de.Keyle.MyPet.compat.v1_21_R1.services.EntityConverterService;
import de.Keyle.MyPet.api.util.service.ServiceContainer;
import de.Keyle.MyPet.compat.v1_21_R1.services.EggIconService;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.Compat;
import org.bukkit.event.Listener;

@Compat("v1_21_R1")
public class CompatManager extends de.Keyle.MyPet.api.util.CompatManager implements Listener
{
    @Override
    public void init() {
        MyPetApi.getServiceManager().registerService(EggIconService.class);
        MyPetApi.getServiceManager().registerService(EntityConverterService.class);
        MyPetApi.getServiceManager().registerService(RepositoryMyPetConverterService.class);
    }
    
    @Override
    public void enable() {
        Bukkit.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
    }
}
