// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.updatechecker;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import io.github.repooper.packetevents.utils.version.PEVersion;
import io.github.repooper.packetevents.PacketEvents;
import me.frep.vulcan.spigot.check.AbstractCheck;

public class UpdateChecker
{
    private final UpdaterCheck lowLevelUpdateChecker;
    private static final long a;
    
    public UpdateChecker() {
        final long n = UpdateChecker.a ^ 0x3234774DDEB2L;
        final int vulcan_u = UpdateChecker$UpdateCheckerStatus.Vulcan_u();
        this.lowLevelUpdateChecker = new UpdaterCheck();
        int n2 = vulcan_u;
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                UpdateChecker$UpdateCheckerStatus.Vulcan_I(++n2);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public String Vulcan_L(final Object[] array) {
        return this.lowLevelUpdateChecker.Vulcan_I(new Object[0]);
    }
    
    public UpdateChecker$UpdateCheckerStatus Vulcan_s(final Object[] array) {
        final long n2;
        final long n = n2 = (UpdateChecker.a ^ (long)array[0]);
        final long l = n2 ^ 0x7E7FD27330ABL;
        final long i = n2 ^ 0x226C42996D9BL;
        final int vulcan_u = UpdateChecker$UpdateCheckerStatus.Vulcan_u();
        final PEVersion vulcan_Q = PacketEvents.Vulcan_g().Vulcan_Q();
        final String vulcan_L = this.Vulcan_L(new Object[0]);
        final int n3 = vulcan_u;
        try {
            if (vulcan_L == null) {
                return UpdateChecker$UpdateCheckerStatus.FAILED;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        final PEVersion peVersion = new PEVersion(this.Vulcan_L(new Object[0]));
        Label_0302: {
            Label_0239: {
                boolean vulcan_Z = false;
                Label_0218: {
                    int n4 = 0;
                    Label_0135: {
                        boolean b;
                        try {
                            final boolean b2;
                            b = (vulcan_Z = (b2 = vulcan_Q.Vulcan_q(new Object[] { i, peVersion })));
                            n4 = n3;
                            if (n < 0L) {
                                break Label_0218;
                            }
                            if (n4 == 0) {
                                break Label_0218;
                            }
                            if (b) {
                                break Label_0135;
                            }
                            break Label_0135;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                        try {
                            if (b) {
                                this.Vulcan_m(new Object[] { "There is an update available for the PacketEvents API! Your build: (" + vulcan_Q + ") | Latest released build: (" + peVersion + ")" });
                                return UpdateChecker$UpdateCheckerStatus.OUTDATED;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    boolean b2 = vulcan_Z = vulcan_Q.Vulcan_Z(new Object[] { peVersion, l });
                    try {
                        if (n < 0L) {
                            break Label_0302;
                        }
                        if (n4 == 0) {
                            break Label_0302;
                        }
                        if (vulcan_Z) {
                            break Label_0239;
                        }
                        break Label_0239;
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    if (vulcan_Z) {
                        this.Vulcan_m(new Object[] { "You are on a dev or pre released build of PacketEvents. Your build: (" + vulcan_Q + ") | Latest released build: (" + peVersion + ")" });
                        return UpdateChecker$UpdateCheckerStatus.PRE_RELEASE;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
            }
            boolean b2 = vulcan_Q.equals(peVersion);
            try {
                if (b2) {
                    this.Vulcan_m(new Object[] { "You are on the latest released version of PacketEvents. (" + peVersion + ")" });
                    return UpdateChecker$UpdateCheckerStatus.UP_TO_DATE;
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
        this.Vulcan_t(new Object[] { "Something went wrong while checking for an update. Your build: (" + vulcan_Q + ") | Latest released build: (" + peVersion + ")" });
        final UpdateChecker$UpdateCheckerStatus failed = UpdateChecker$UpdateCheckerStatus.FAILED;
        final int n5 = n3;
        if (n > 0L) {
            if (n5 != 0) {
                return failed;
            }
            AbstractCheck.Vulcan_K();
        }
        int n6 = n5;
        AbstractCheck.Vulcan_y(++n6);
        return failed;
    }
    
    private void Vulcan_m(final Object[] array) {
        Bukkit.getLogger().info("[packetevents] " + (String)array[0]);
    }
    
    private void Vulcan_t(final Object[] array) {
        Bukkit.getLogger().warning(ChatColor.DARK_RED + "[packetevents] " + (String)array[0]);
    }
    
    static {
        a = Vulcan_a.a(-6538222999958758486L, -2065957702102967035L, MethodHandles.lookup().lookupClass()).a(171210237121379L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
