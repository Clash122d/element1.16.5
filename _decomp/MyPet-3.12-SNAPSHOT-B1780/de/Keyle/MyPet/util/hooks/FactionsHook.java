// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.RegisteredListener;
import org.bukkit.plugin.java.JavaPlugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import de.Keyle.MyPet.api.util.ReflectionUtil;
import java.lang.reflect.Method;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("Factions")
public class FactionsHook implements PlayerVersusPlayerHook
{
    ApiVersion apiVersion;
    Method engineMethod;
    Object engine;
    
    public FactionsHook() {
        this.apiVersion = ApiVersion.V2;
    }
    
    @Override
    public boolean onEnable() {
        try {
            final Class engineClass = ReflectionUtil.getClass("com.massivecraft.factions.engine.EngineMain");
            final Method getMethod = engineClass.getDeclaredMethod("get", (Class[])new Class[0]);
            this.engine = getMethod.invoke(null, new Object[0]);
            (this.engineMethod = engineClass.getDeclaredMethod("canCombatDamageHappen", EntityDamageByEntityEvent.class, Boolean.TYPE)).setAccessible(true);
            this.apiVersion = ApiVersion.V1;
            return true;
        }
        catch (final Throwable t) {
            try {
                final Class engineClass = ReflectionUtil.getClass("com.massivecraft.factions.engine.EngineCombat");
                final Method getMethod = engineClass.getDeclaredMethod("get", (Class[])new Class[0]);
                this.engine = getMethod.invoke(null, new Object[0]);
                (this.engineMethod = engineClass.getDeclaredMethod("canCombatDamageHappen", EntityDamageByEntityEvent.class, Boolean.TYPE)).setAccessible(true);
                this.apiVersion = ApiVersion.V2;
                return true;
            }
            catch (final Throwable t2) {
                try {
                    final Class engineClass = ReflectionUtil.getClass("com.massivecraft.factions.engine.EngineCanCombatHappen");
                    final Method getMethod = engineClass.getDeclaredMethod("get", (Class[])new Class[0]);
                    this.engine = getMethod.invoke(null, new Object[0]);
                    (this.engineMethod = engineClass.getDeclaredMethod("canCombatDamageHappen", EntityDamageByEntityEvent.class, Boolean.TYPE)).setAccessible(true);
                    this.apiVersion = ApiVersion.V3;
                    return true;
                }
                catch (final Throwable t3) {
                    try {
                        for (final RegisteredListener rl : EntityDamageEvent.getHandlerList().getRegisteredListeners()) {
                            final Listener l = rl.getListener();
                            if (l.getClass().getName().equalsIgnoreCase("com.massivecraft.factions.listeners.FactionsEntityListener")) {
                                this.engine = l;
                                (this.engineMethod = l.getClass().getDeclaredMethod("canDamagerHurtDamagee", EntityDamageByEntityEvent.class, Boolean.TYPE)).setAccessible(true);
                                this.apiVersion = ApiVersion.Savage;
                                return true;
                            }
                        }
                    }
                    catch (final Throwable t4) {}
                    MyPetApi.getLogger().warning("Factions was found but no suitable MyPet hook was provided. Please report this to the MyPet developer.");
                    MyPetApi.getLogger().warning("Factions version: " + MyPetApi.getPluginHookManager().getPluginInstance("Factions").get().getDescription().getVersion());
                    return false;
                }
            }
        }
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            final EntityDamageByEntityEvent sub = new EntityDamageByEntityEvent((Entity)attacker, (Entity)defender, EntityDamageEvent.DamageCause.CUSTOM, 0.0);
            switch (this.apiVersion.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3: {
                    return this.engineMethod.invoke(this.engine, sub, false).equals(true);
                }
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    enum ApiVersion
    {
        V1, 
        V2, 
        V3, 
        Savage;
    }
}
