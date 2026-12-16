// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.api;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Set;
import java.lang.reflect.Constructor;
import me.frep.vulcan.spigot.check.manager.CheckManager;
import me.frep.vulcan.spigot.Vulcan__j;
import java.util.Map;
import java.util.Iterator;
import me.frep.vulcan.spigot.check.AbstractCheck;
import me.frep.vulcan.api.check.Check;
import me.frep.vulcan.spigot.Vulcan_sT;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.Vulcan_Qn;
import me.frep.vulcan.spigot.Vulcan_eS;
import me.frep.vulcan.spigot.Vulcan_ez;
import me.frep.vulcan.api.data.IPlayerData;
import org.bukkit.entity.Player;
import me.frep.vulcan.api.VulcanAPI;

public class VulcanSpigotAPI implements VulcanAPI
{
    private static final long a;
    
    @Override
    public IPlayerData getPlayerData(final Player player) {
        return Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
    }
    
    @Override
    public int getPing(final Player player) {
        final long n = VulcanSpigotAPI.a ^ 0x76FEDB974045L ^ 0x29EB1C742A8CL;
        return Vulcan_eS.Vulcan_L(new Object[] { (int)(n >>> 32), (int)(byte)(n << 32 >>> 56), (int)(n << 40 >>> 40), player });
    }
    
    @Override
    public void executeBanWave() {
        Vulcan_Qn.Vulcan_M(new Object[0]);
    }
    
    @Override
    public boolean isFrozen(final Player player) {
        return ((Vulcan_eR)this.getPlayerData(player)).Vulcan_p(new Object[0]).Vulcan_yf(new Object[0]);
    }
    
    @Override
    public double getKurtosis(final Player player) {
        return ((Vulcan_eR)this.getPlayerData(player)).Vulcan_C(new Object[0]).Vulcan_k(new Object[0]);
    }
    
    @Override
    public void setFrozen(final Player player, final boolean b) {
        final Vulcan_eR vulcan_eR = (Vulcan_eR)this.getPlayerData(player);
        try {
            if (vulcan_eR == null) {
                return;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        vulcan_eR.Vulcan_p(new Object[0]).Vulcan_Rv(new Object[] { b });
    }
    
    @Override
    public int getSensitivity(final Player player) {
        return ((Vulcan_eR)this.getPlayerData(player)).Vulcan_j(new Object[0]).Vulcan_v(new Object[0]);
    }
    
    @Override
    public double getCps(final Player player) {
        return ((Vulcan_eR)this.getPlayerData(player)).Vulcan_C(new Object[0]).Vulcan_a(new Object[0]);
    }
    
    @Override
    public int getTransactionPing(final Player player) {
        return (int)((Vulcan_eR)this.getPlayerData(player)).Vulcan_l(new Object[0]).Vulcan_H(new Object[0]);
    }
    
    @Override
    public int getTotalViolations(final Player player) {
        return this.getPlayerData(player).getTotalViolations();
    }
    
    @Override
    public int getCombatViolations(final Player player) {
        return this.getPlayerData(player).getCombatViolations();
    }
    
    @Override
    public int getMovementViolations(final Player player) {
        return this.getPlayerData(player).getMovementViolations();
    }
    
    @Override
    public int getPlayerViolations(final Player player) {
        return this.getPlayerData(player).getPlayerViolations();
    }
    
    @Override
    public double getTps() {
        return Vulcan_sT.Vulcan_i(new Object[] { VulcanSpigotAPI.a ^ 0x371D43C4AC94L ^ 0x5AB03B101E88L });
    }
    
    @Override
    public int getTicks() {
        return Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]);
    }
    
    @Override
    public int getJoinTicks(final Player player) {
        return this.getPlayerData(player).getJoinTicks();
    }
    
    @Override
    public String getVulcanVersion() {
        return Vulcan_ez.INSTANCE.Vulcan_p().getDescription().getVersion();
    }
    
    @Override
    public Check getCheck(final Player player, final String anObject, final char c) {
        final Vulcan_eR vulcan_x = Vulcan_ez.INSTANCE.Vulcan_J().Vulcan_x(new Object[] { player });
        try {
            if (vulcan_x == null) {
                return null;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        for (final AbstractCheck abstractCheck : vulcan_x.Vulcan_x(new Object[0])) {
            try {
                if (!abstractCheck.getName().equals(anObject)) {
                    continue;
                }
                final AbstractCheck abstractCheck2 = abstractCheck;
                final char c2 = abstractCheck2.getType();
                final String s = Character.toString(c2);
                final char c3 = c;
                final String s2 = Character.toString(c3);
                final boolean b = s.equals(s2);
                if (b) {
                    return abstractCheck;
                }
                continue;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            try {
                final AbstractCheck abstractCheck2 = abstractCheck;
                final char c2 = abstractCheck2.getType();
                final String s = Character.toString(c2);
                final char c3 = c;
                final String s2 = Character.toString(c3);
                final boolean b = s.equals(s2);
                if (b) {
                    return abstractCheck;
                }
                continue;
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        return null;
    }
    
    @Override
    public Map getCheckData() {
        return Vulcan__j.Vulcan_MP;
    }
    
    @Override
    public boolean hasAlertsEnabled(final Player player) {
        return Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_C(new Object[0]).contains(player);
    }
    
    @Override
    public boolean isCheckEnabled(final String anotherString) {
        for (final Constructor constructor : CheckManager.Vulcan_v) {
            try {
                if (constructor.getClass().getSimpleName().equalsIgnoreCase(anotherString)) {
                    return true;
                }
                continue;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
        }
        return false;
    }
    
    @Override
    public String getServerVersion() {
        return Vulcan_sT.Vulcan_f(new Object[0]).toString();
    }
    
    @Override
    public Set getChecks() {
        return Vulcan__j.Vulcan_rl.keySet();
    }
    
    @Override
    public Map getEnabledChecks() {
        return Vulcan__j.Vulcan_rl;
    }
    
    @Override
    public Map getMaxViolations() {
        return Vulcan__j.Vulcan_rA;
    }
    
    @Override
    public Map getAlertIntervals() {
        return Vulcan__j.Vulcan_yt;
    }
    
    @Override
    public Map getMinimumViolationsToNotify() {
        return Vulcan__j.Vulcan_C;
    }
    
    @Override
    public Map getPunishmentCommands() {
        return Vulcan__j.Vulcan_iM;
    }
    
    @Override
    public Map getPunishableChecks() {
        return Vulcan__j.Vulcan_r0;
    }
    
    @Override
    public Map getBroadcastPunishments() {
        return Vulcan__j.Vulcan_Mo;
    }
    
    @Override
    public Map getMaximumPings() {
        return Vulcan__j.Vulcan_qm;
    }
    
    @Override
    public Map getMinimumTps() {
        return Vulcan__j.Vulcan_m;
    }
    
    @Override
    public Map getMaxBuffers() {
        return Vulcan__j.Vulcan_rF;
    }
    
    @Override
    public Map getBufferDecays() {
        return Vulcan__j.Vulcan_q4;
    }
    
    @Override
    public Map getBufferMultiples() {
        return Vulcan__j.Vulcan_qn;
    }
    
    @Override
    public Map getHotbarShuffle() {
        return Vulcan__j.Vulcan_Ms;
    }
    
    @Override
    public Map getHotbarShuffleMinimums() {
        return Vulcan__j.Vulcan_c;
    }
    
    @Override
    public Map getHotbarShuffleIntervals() {
        return Vulcan__j.Vulcan_rS;
    }
    
    @Override
    public Map getRandomRotation() {
        return Vulcan__j.Vulcan_yy;
    }
    
    @Override
    public Map getRandomRotationMinimums() {
        return Vulcan__j.Vulcan_iW;
    }
    
    @Override
    public Map getRandomRotationIntervals() {
        return Vulcan__j.Vulcan_q7;
    }
    
    @Override
    public List getChecks(final Player player) {
        return (List)((Vulcan_eR)this.getPlayerData(player)).Vulcan_x(new Object[0]).stream().map(VulcanSpigotAPI::lambda$getChecks$0).collect(Collectors.toList());
    }
    
    @Override
    public String getClientVersion(final Player player) {
        return Vulcan_eS.Vulcan_v(new Object[] { player, VulcanSpigotAPI.a ^ 0x5AF52FC3D42EL ^ 0x1B2315025CE1L });
    }
    
    @Override
    public void toggleAlerts(final Player player) {
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_Q(new Object[] { player, VulcanSpigotAPI.a ^ 0x10E992FC977L ^ 0x5629879A149FL });
    }
    
    @Override
    public void toggleVerbose(final Player player) {
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_K(new Object[] { player, VulcanSpigotAPI.a ^ 0x2473EC27356CL ^ 0x55428267C692L });
    }
    
    @Override
    public void flag(final Player player, final String s, final String s2, final String s3) {
        final long n = VulcanSpigotAPI.a ^ 0x16412A5E1150L ^ 0x79A80F18B4C0L;
        Vulcan_ez.INSTANCE.Vulcan_L().Vulcan_L(new Object[] { (int)(char)(n >>> 48), (int)(n << 16 >>> 32), (int)(char)(n << 48 >>> 48), player, s, s2, s3 });
    }
    
    private static Check lambda$getChecks$0(final AbstractCheck abstractCheck) {
        return abstractCheck;
    }
    
    static {
        a = Vulcan_a.a(-4439311019889083097L, -8298610068061690493L, MethodHandles.lookup().lookupClass()).a(158642668506990L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
