// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons;

import org.bukkit.scoreboard.Objective;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.scoreboard.DisplaySlot;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import java.util.HashMap;
import java.util.HashSet;
import org.bukkit.scoreboard.Scoreboard;
import java.util.Map;
import java.util.UUID;
import java.util.Set;

public class BoardManager
{
    private final ProjectAddons plugin;
    private final Set<UUID> disabled;
    private final Map<UUID, Scoreboard> boards;
    private final String empty;
    private String indicator;
    
    public BoardManager(final ProjectAddons plugin) {
        this.plugin = plugin;
        this.disabled = new HashSet<UUID>();
        this.boards = new HashMap<UUID, Scoreboard>();
        this.empty = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("Properties.BendingBoard.EmptySlot"));
        this.indicator = plugin.getConfig().getString("Properties.BendingBoard.IndicatorMode");
        if (!this.indicator.equalsIgnoreCase("bold") && !this.indicator.equalsIgnoreCase("arrow")) {
            this.indicator = "bold";
        }
        plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)plugin, () -> {
            plugin.getServer().getOnlinePlayers().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Player player = iterator.next();
                this.update(player);
            }
        }, 60L);
    }
    
    public void disable() {
        for (final Player player : this.plugin.getServer().getOnlinePlayers()) {
            player.setScoreboard(this.plugin.getServer().getScoreboardManager().getMainScoreboard());
        }
        this.disabled.clear();
        this.boards.clear();
    }
    
    public void remove(final Player player) {
        if (this.boards.containsKey(player.getUniqueId())) {
            player.setScoreboard(this.plugin.getServer().getScoreboardManager().getMainScoreboard());
            this.boards.remove(player.getUniqueId());
        }
    }
    
    public void update(final Player player) {
        this.update(player, player.getInventory().getHeldItemSlot());
    }
    
    public void update(final Player player, final int newSlot) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (this.disabled.contains(player.getUniqueId())) {
            this.remove(player);
            return;
        }
        if (!player.isOnline() || player.isDead()) {
            this.remove(player);
            return;
        }
        if (bPlayer == null) {
            this.remove(player);
            return;
        }
        if (bPlayer.getElements().isEmpty()) {
            this.remove(player);
            return;
        }
        if (bPlayer.isOnCooldown("MAM_setup")) {
            return;
        }
        if (!this.boards.containsKey(player.getUniqueId())) {
            this.boards.put(player.getUniqueId(), this.plugin.getServer().getScoreboardManager().getNewScoreboard());
        }
        final Scoreboard scoreboard = this.boards.get(player.getUniqueId());
        final Map<Integer, String> scores = new HashMap<Integer, String>();
        Objective bendingboard = scoreboard.getObjective("projectaddons");
        if (bendingboard == null) {
            bendingboard = scoreboard.registerNewObjective(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("Properties.BendingBoard.Title")), "projectaddons");
            bendingboard.setDisplaySlot(DisplaySlot.SIDEBAR);
        }
        for (final String s : scoreboard.getEntries()) {
            scores.put(bendingboard.getScore(s).getScore(), s);
        }
        for (int i = 1; i < 10; ++i) {
            String color = "";
            String prefix = this.indicator.equalsIgnoreCase("arrow") ? String.valueOf(ChatColor.BLACK) : "";
            String format = "";
            String name = this.empty.replace((CharSequence)"%d", "" + i);
            if (newSlot == i - 1) {
                if (this.indicator.equalsIgnoreCase("arrow")) {
                    prefix = String.valueOf(ChatColor.WHITE);
                }
                else {
                    format = String.valueOf(ChatColor.BOLD);
                }
            }
            if (bPlayer.getAbilities().containsKey(i)) {
                final CoreAbility ability = CoreAbility.getAbility((String)bPlayer.getAbilities().get(i));
                if (ability != null) {
                    color = String.valueOf(ability.getElement().getColor());
                    name = ability.getName();
                    if (bPlayer.getStance() != null && ability.getName().equals(bPlayer.getStance().getName())) {
                        format = String.valueOf(ChatColor.UNDERLINE) + format;
                    }
                    if (bPlayer.isOnCooldown((Ability)ability)) {
                        format = String.valueOf(ChatColor.STRIKETHROUGH) + format;
                    }
                }
                else if (MultiAbilityManager.hasMultiAbilityBound(player)) {
                    final MultiAbilityManager.MultiAbilityInfo info = MultiAbilityManager.getMultiAbility(MultiAbilityManager.getBoundMultiAbility(player));
                    if (i - 1 < info.getAbilities().size()) {
                        final MultiAbilityManager.MultiAbilityInfoSub sub = info.getAbilities().get(i - 1);
                        color = String.valueOf(sub.getAbilityColor());
                        name = sub.getName();
                        if (bPlayer.isOnCooldown(sub.getName())) {
                            format = String.valueOf(ChatColor.STRIKETHROUGH) + format;
                        }
                    }
                }
            }
            if (name.length() > 16) {
                name = name.substring(0, 15);
            }
            final String score = "\ufffd" + i + "\ufffdr" + prefix + color + format + name;
            if (!scores.containsKey(-i)) {
                bendingboard.getScore(score).setScore(-i);
            }
            else if (!scores.get(-i).equalsIgnoreCase(score)) {
                scoreboard.resetScores((String)scores.get(-i));
                bendingboard.getScore(score).setScore(-i);
            }
        }
        boolean show = false;
        int tracker;
        for (int j = tracker = -11; j >= -(scores.size() + 5); --j) {
            if (scores.containsKey(j)) {
                scoreboard.resetScores((String)scores.get(j));
            }
        }
        for (final String cooldown : bPlayer.getCooldowns().keySet()) {
            final CoreAbility ability2 = CoreAbility.getAbility(cooldown);
            if (ability2 != null && ability2 instanceof ComboAbility) {
                final String s2 = new StringBuilder().append(ability2.getElement().getColor()).append(ChatColor.STRIKETHROUGH).append(ability2.getName()).toString();
                bendingboard.getScore(s2).setScore(tracker);
                show = true;
                --tracker;
            }
        }
        if (show) {
            if (!scores.containsKey(-10)) {
                bendingboard.getScore("-- Combos --").setScore(-10);
            }
        }
        else {
            scoreboard.resetScores("-- Combos --");
        }
        player.setScoreboard(scoreboard);
    }
    
    public void setDisabled(final Player player, final boolean disabled) {
        if (disabled) {
            this.disabled.add(player.getUniqueId());
            final Scoreboard scoreboard = player.getScoreboard();
            scoreboard.clearSlot(DisplaySlot.SIDEBAR);
            for (final String entry : scoreboard.getEntries()) {
                scoreboard.resetScores(entry);
            }
        }
        else {
            this.disabled.remove(player.getUniqueId());
        }
    }
    
    public boolean toggleDisabled(final Player player) {
        boolean disable = false;
        if (this.disabled.contains(player.getUniqueId())) {
            this.disabled.remove(player.getUniqueId());
        }
        else {
            this.disabled.add(player.getUniqueId());
            disable = true;
        }
        return disable;
    }
}
