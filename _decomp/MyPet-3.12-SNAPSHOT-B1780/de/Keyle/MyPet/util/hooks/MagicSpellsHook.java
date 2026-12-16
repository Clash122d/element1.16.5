// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.event.EventHandler;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import com.nisovin.magicspells.events.SpellTargetEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import com.nisovin.magicspells.events.SpellEvent;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("MagicSpells")
public class MagicSpellsHook implements PluginHook
{
    Method getCasterMethod;
    
    @Override
    public boolean onEnable() {
        this.getCasterMethod = ReflectionUtil.getMethod(SpellEvent.class, "getCaster", (Class<?>[])new Class[0]);
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
        return true;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler
    public void onPlayerExpGain(final SpellTargetEvent event) {
        if (event.getTarget() instanceof MyPetBukkitEntity) {
            try {
                final LivingEntity caster = (LivingEntity)this.getCasterMethod.invoke(event, new Object[0]);
                if (((MyPetBukkitEntity)event.getTarget()).getOwner().equals(caster)) {
                    event.setCancelled(true);
                }
                else if (!MyPetApi.getHookHelper().canHurt((Player)caster, ((MyPetBukkitEntity)event.getTarget()).getOwner().getPlayer())) {
                    event.setCancelled(true);
                }
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
    }
}
