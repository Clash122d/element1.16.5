// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import me.jet315.stacker.MobStacker;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import java.util.HashSet;
import java.util.UUID;
import java.util.Set;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.LeashEntityHook;

@PluginHookName(value = "MobStacker", classPath = "me.jet315.stacker.MobStacker")
public class MobStackerAHook implements LeashEntityHook
{
    protected Set<UUID> killedStackedMobs;
    
    public MobStackerAHook() {
        this.killedStackedMobs = new HashSet<UUID>();
    }
    
    @Override
    public boolean onEnable() {
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void on(final EntityDeathEvent event) {
        if (this.killedStackedMobs.remove(event.getEntity().getUniqueId())) {
            event.setDroppedExp(0);
            event.getDrops().clear();
        }
    }
    
    @Override
    public boolean prepare(final LivingEntity leashedEntity) {
        MobStacker.getInstance().getStackEntity().attemptUnstackOne(leashedEntity);
        this.killedStackedMobs.add(leashedEntity.getUniqueId());
        if (MobStacker.getInstance().getMobStackerConfig().stackOnlySpawnerMobs) {
            MobStacker.getInstance().getEntityStacker().getValidEntity().remove(leashedEntity);
        }
        return true;
    }
}
