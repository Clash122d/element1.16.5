// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_16_R3;

import de.Keyle.MyPet.api.util.ReflectionUtil;
import net.minecraft.server.v1_16_R3.EnumHand;
import net.minecraft.server.v1_16_R3.EntityLiving;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.compat.v1_16_R3.services.RepositoryMyPetConverterService;
import de.Keyle.MyPet.compat.v1_16_R3.services.EntityConverterService;
import de.Keyle.MyPet.api.util.service.ServiceContainer;
import de.Keyle.MyPet.compat.v1_16_R3.services.EggIconService;
import de.Keyle.MyPet.MyPetApi;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.Compat;
import org.bukkit.event.Listener;

@Compat("v1_16_R3")
public class CompatManager extends de.Keyle.MyPet.api.util.CompatManager implements Listener
{
    public static Method ENTITY_LIVING_broadcastItemBreak;
    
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
    
    static {
        CompatManager.ENTITY_LIVING_broadcastItemBreak = ReflectionUtil.getMethod(EntityLiving.class, "d", EnumHand.class);
    }
}
