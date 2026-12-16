// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.entity.Entity;
import com.kiwifisher.mobstacker.utils.StackUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.MyPetApi;
import com.kiwifisher.mobstacker.MobStacker;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.LeashEntityHook;

@PluginHookName(value = "MobStacker", classPath = "com.kiwifisher.mobstacker.MobStacker")
public class MobStackerBHook implements LeashEntityHook
{
    MobStacker plugin;
    
    @Override
    public boolean onEnable() {
        this.plugin = (MobStacker)MyPetApi.getPluginHookManager().getPluginInstance("StackMob").get();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @Override
    public boolean prepare(final LivingEntity leashedEntity) {
        if (!StackUtils.hasRequiredData((Entity)leashedEntity)) {
            return true;
        }
        if (StackUtils.getStackSize(leashedEntity) <= 1) {
            return true;
        }
        final LivingEntity peeledEntity = this.plugin.getStackUtils().peelOffStack(leashedEntity, false);
        peeledEntity.remove();
        return false;
    }
}
