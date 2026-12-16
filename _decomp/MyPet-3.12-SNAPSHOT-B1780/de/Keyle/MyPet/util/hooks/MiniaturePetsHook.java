// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import com.kirelcodes.miniaturepets.api.APIUtils;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.LeashHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;

@PluginHookName("MiniaturePets")
public class MiniaturePetsHook implements PlayerVersusEntityHook, LeashHook
{
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            return !APIUtils.isPet(defender);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    @Override
    public boolean canLeash(final Player attacker, final Entity defender) {
        try {
            return !APIUtils.isPet(defender);
        }
        catch (final Throwable t) {
            return true;
        }
    }
}
