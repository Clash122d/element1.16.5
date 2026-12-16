// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.chiblocking.passive;

import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.ActionBar;
import com.projectkorra.projectkorra.Element;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.airbending.Suffocate;
import com.projectkorra.projectkorra.ability.ChiAbility;
import com.projectkorra.projectkorra.chiblocking.AcrobatStance;
import com.projectkorra.projectkorra.chiblocking.SwiftKick;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.chiblocking.QuickStrike;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;

public class ChiPassive
{
    public static boolean willChiBlock(final Player attacker, final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return false;
        }
        final ChiAbility stance = bPlayer.getStance();
        final QuickStrike quickStrike = CoreAbility.getAbility(player, QuickStrike.class);
        final SwiftKick swiftKick = CoreAbility.getAbility(player, SwiftKick.class);
        double newChance = getChance();
        if (stance != null && stance instanceof AcrobatStance) {
            newChance += ((AcrobatStance)stance).getChiBlockBoost();
        }
        if (quickStrike != null) {
            newChance += quickStrike.getBlockChance();
        }
        else if (swiftKick != null) {
            newChance += swiftKick.getBlockChance();
        }
        return Math.random() <= newChance / 100.0 && !bPlayer.isChiBlocked();
    }
    
    public static void blockChi(final Player player) {
        if (Suffocate.isChannelingSphere(player)) {
            Suffocate.remove(player);
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        bPlayer.blockChi();
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_HURT, 2.0f, 0.0f);
        final long start = System.currentTimeMillis();
        new BukkitRunnable() {
            public void run() {
                ActionBar.sendActionBar(String.valueOf(Element.CHI.getColor()) + "* \u041f\u0430\u0440\u0430\u043b\u0438\u0437\u043e\u0432\u0430\u043d *", player);
                if (System.currentTimeMillis() >= start + ChiPassive.getDuration()) {
                    bPlayer.unblockChi();
                    this.cancel();
                }
            }
        }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
    }
    
    public static double getChance() {
        return ConfigManager.getConfig().getDouble("Abilities.Chi.Passive.BlockChi.Chance");
    }
    
    public static int getDuration() {
        return ConfigManager.getConfig().getInt("Abilities.Chi.Passive.BlockChi.Duration");
    }
    
    public static long getTicks() {
        return getDuration() / 1000 * 20;
    }
}
