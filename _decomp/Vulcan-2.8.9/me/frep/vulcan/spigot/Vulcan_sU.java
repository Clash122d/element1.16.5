// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.lang.invoke.MethodHandles;
import com.gmail.nossr50.events.skills.abilities.McMMOPlayerAbilityDeactivateEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import com.gmail.nossr50.datatypes.skills.SuperAbilityType;
import com.gmail.nossr50.events.skills.abilities.McMMOPlayerAbilityActivateEvent;
import org.bukkit.event.Listener;

public class Vulcan_sU implements Listener
{
    private static int Vulcan_Y;
    private static final long a;
    
    @EventHandler
    public void Vulcan_y(final McMMOPlayerAbilityActivateEvent mcMMOPlayerAbilityActivateEvent) {
        final long n = Vulcan_sU.a ^ 0x658CFB04CBA6L;
        final int vulcan_s = Vulcan_s();
        final Player player = mcMMOPlayerAbilityActivateEvent.getPlayer();
        int n2 = vulcan_s;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Label_0095: {
            Label_0063: {
                try {
                    if (vulcan_x == null) {
                        break Label_0095;
                    }
                    final McMMOPlayerAbilityActivateEvent mcMMOPlayerAbilityActivateEvent2 = mcMMOPlayerAbilityActivateEvent;
                    final SuperAbilityType superAbilityType = mcMMOPlayerAbilityActivateEvent2.getAbility();
                    final SuperAbilityType superAbilityType2 = SuperAbilityType.BERSERK;
                    if (superAbilityType != superAbilityType2) {
                        break Label_0063;
                    }
                    break Label_0063;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final McMMOPlayerAbilityActivateEvent mcMMOPlayerAbilityActivateEvent2 = mcMMOPlayerAbilityActivateEvent;
                    final SuperAbilityType superAbilityType = mcMMOPlayerAbilityActivateEvent2.getAbility();
                    final SuperAbilityType superAbilityType2 = SuperAbilityType.BERSERK;
                    if (superAbilityType != superAbilityType2) {
                        break Label_0095;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_x.Vulcan_F(new Object[0]).Vulcan_I(new Object[] { true });
            try {
                if (AbstractCheck.Vulcan_U() == 0) {
                    Vulcan_A(++n2);
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    @EventHandler
    public void Vulcan_d(final McMMOPlayerAbilityDeactivateEvent mcMMOPlayerAbilityDeactivateEvent) {
        final long n = Vulcan_sU.a ^ 0x7C459AAD1424L;
        final int vulcan_d = Vulcan_d();
        final Player player = mcMMOPlayerAbilityDeactivateEvent.getPlayer();
        final int n2 = vulcan_d;
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        Label_0095: {
            Label_0063: {
                try {
                    if (vulcan_x == null) {
                        break Label_0095;
                    }
                    final McMMOPlayerAbilityDeactivateEvent mcMMOPlayerAbilityDeactivateEvent2 = mcMMOPlayerAbilityDeactivateEvent;
                    final SuperAbilityType superAbilityType = mcMMOPlayerAbilityDeactivateEvent2.getAbility();
                    final SuperAbilityType superAbilityType2 = SuperAbilityType.BERSERK;
                    if (superAbilityType != superAbilityType2) {
                        break Label_0063;
                    }
                    break Label_0063;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final McMMOPlayerAbilityDeactivateEvent mcMMOPlayerAbilityDeactivateEvent2 = mcMMOPlayerAbilityDeactivateEvent;
                    final SuperAbilityType superAbilityType = mcMMOPlayerAbilityDeactivateEvent2.getAbility();
                    final SuperAbilityType superAbilityType2 = SuperAbilityType.BERSERK;
                    if (superAbilityType != superAbilityType2) {
                        break Label_0095;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            vulcan_x.Vulcan_F(new Object[0]).Vulcan_I(new Object[] { false });
        }
        if (n2 == 0) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public static void Vulcan_A(final int vulcan_Y) {
        Vulcan_sU.Vulcan_Y = vulcan_Y;
    }
    
    public static int Vulcan_d() {
        return Vulcan_sU.Vulcan_Y;
    }
    
    public static int Vulcan_s() {
        final int vulcan_d = Vulcan_d();
        try {
            if (vulcan_d == 0) {
                return 10;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        a = Vulcan_a.a(-4185900161917388098L, 1764222834476765094L, MethodHandles.lookup().lookupClass()).a(23860357567215L);
        if (Vulcan_d() == 0) {
            Vulcan_A(75);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
