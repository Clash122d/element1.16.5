// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import com.palmergames.bukkit.towny.utils.CombatUtil;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.MyPetApi;
import com.palmergames.bukkit.towny.Towny;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;

@PluginHookName("Towny")
public class TownyHook implements PlayerVersusEntityHook, PlayerVersusPlayerHook
{
    Towny towny;
    
    @Override
    public boolean onEnable() {
        this.towny = MyPetApi.getPluginHookManager().getPluginInstance(Towny.class).get();
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            if (CombatUtil.preventDamageCall(this.towny, (Entity)attacker, defender)) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        return this.canHurt(attacker, (Entity)defender);
    }
}
