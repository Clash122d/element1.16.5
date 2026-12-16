// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import org.bukkit.GameMode;
import me.frep.vulcan.spigot.Vulcan_sT;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'Z', complexType = "Spectate", description = "Invalid Spectate Packets.")
public class BadPacketsZ extends AbstractCheck
{
    private static String Vulcan_T;
    
    public BadPacketsZ(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x3071D205CD03L;
        final long i = n ^ 0x726617A1F240L;
        final String vulcan_m = Vulcan_m();
        boolean b2 = false;
        Label_0076: {
            boolean b;
            try {
                b = (b2 = vulcan_QF.Vulcan_z(new Object[] { i }));
                if (vulcan_m != null) {
                    break Label_0076;
                }
                if (b) {
                    break Label_0076;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (!b) {
                    return;
                }
                b2 = Vulcan_sT.Vulcan_g(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (b2) {
            return;
        }
        boolean b3 = false;
        Label_0174: {
            Label_0162: {
                GameMode gameMode2 = null;
                GameMode gameMode4 = null;
                Label_0134: {
                    GameMode gameMode;
                    GameMode gameMode3;
                    try {
                        gameMode = (gameMode2 = this.Vulcan_B.Vulcan_h(new Object[0]).getGameMode());
                        gameMode3 = (gameMode4 = GameMode.SPECTATOR);
                        if (longValue < 0L || vulcan_m != null) {
                            break Label_0162;
                        }
                        if (gameMode != gameMode3) {
                            break Label_0134;
                        }
                        break Label_0162;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (gameMode == gameMode3) {
                            break Label_0162;
                        }
                        gameMode2 = this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_L(new Object[0]);
                        gameMode4 = GameMode.SPECTATOR;
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    if (gameMode2 != gameMode4) {
                        b3 = true;
                        break Label_0174;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            b3 = false;
        }
        final boolean b4 = b3;
        try {
            if (longValue >= 0L) {
                if (b4) {
                    this.Vulcan_x(new Object[] { l });
                }
            }
        }
        catch (final RuntimeException ex6) {
            throw a(ex6);
        }
    }
    
    public static void Vulcan_T(final String vulcan_T) {
        BadPacketsZ.Vulcan_T = vulcan_T;
    }
    
    public static String Vulcan_m() {
        return BadPacketsZ.Vulcan_T;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_m() != null) {
            Vulcan_T("tRa1nc");
        }
    }
}
