// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.BossBar;

import net.Zrips.CMILib.Version.Schedulers.CMITask;
import org.bukkit.event.Event;
import net.Zrips.CMILib.commands.CMICommand;
import net.Zrips.CMILib.Container.CommandType;
import org.bukkit.command.CommandSender;
import java.util.List;
import com.Zrips.CMI.CMI;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import net.Zrips.CMILib.Version.Version;
import java.util.Iterator;
import org.bukkit.boss.BossBar;
import java.util.Map;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import net.Zrips.CMILib.CMILib;

public class BossBarManager
{
    CMILib plugin;
    HashMap<String, BossBarInfo> globalBars;
    ConcurrentHashMap<UUID, ConcurrentHashMap<String, BossBarInfo>> barMap;
    
    public BossBarManager(final CMILib plugin) {
        this.globalBars = new HashMap<String, BossBarInfo>();
        this.barMap = new ConcurrentHashMap<UUID, ConcurrentHashMap<String, BossBarInfo>>();
        this.plugin = plugin;
    }
    
    public void addGlobalBar(final BossBarInfo binfo) {
        if (binfo.isGlobal()) {
            final BossBarInfo old = this.globalBars.get(binfo.getNameOfBar().replaceAll("[^a-zA-Z0-9]", ""));
            if (old != null) {
                old.cancelAutoScheduler();
                old.cancelHideScheduler();
            }
            this.globalBars.put(binfo.getNameOfBar().replaceAll("[^a-zA-Z0-9]", ""), binfo);
        }
        this.Show(binfo);
    }
    
    public void removeGlobalBossbar(final BossBarInfo bar) {
        this.removeGlobalBossbar(bar.getNameOfBar());
    }
    
    public void removeGlobalBossbar(final String barName) {
        final BossBarInfo ret = this.globalBars.remove(barName.replaceAll("[^a-zA-Z0-9]", ""));
        if (ret != null) {
            ret.cancelAutoScheduler();
            ret.cancelHideScheduler();
        }
    }
    
    public void updateGlobalBars(final Player player) {
        for (final Map.Entry<String, BossBarInfo> iter : new HashMap(this.globalBars).entrySet()) {
            final BossBarInfo binfo = iter.getValue();
            if (!binfo.stillRunning()) {
                this.globalBars.remove(iter.getKey());
            }
            else {
                final BossBarInfo clone = binfo.clone(player);
                clone.setBar(null);
                this.getBossBarInfo(player).remove(clone.getNameOfBar().toLowerCase());
                this.addBossBar(player, clone);
            }
        }
    }
    
    public synchronized void updateBossBars(final Player player) {
        if (Version.isCurrentLower(Version.v1_9_R1)) {
            return;
        }
        if (player == null) {
            return;
        }
        final HashMap<String, BossBarInfo> temp = new HashMap<String, BossBarInfo>(this.getBossBarInfo(player));
        for (final Map.Entry<String, BossBarInfo> one : temp.entrySet()) {
            this.Show(one.getValue());
        }
    }
    
    public synchronized void Show(final BossBarInfo barInfo) {
        if (Version.isCurrentLower(Version.v1_9_R1)) {
            return;
        }
        barInfo.cancelAutoScheduler();
        barInfo.cancelHideScheduler();
        barInfo.setAutoId(CMIScheduler.get().scheduleSyncRepeatingTask(new Runnable() {
            @Override
            public void run() {
                final Player player = barInfo.getPlayer();
                if (!barInfo.isGlobal() && (player == null || !player.isOnline())) {
                    barInfo.setMakeVisible(true);
                }
                if (barInfo.isGlobal() && player != null && !player.isOnline()) {
                    barInfo.remove();
                    return;
                }
                barInfo.updateCycle();
                BossBar bar = barInfo.getBar();
                final String name = (player == null) ? barInfo.getTitleOfBar() : barInfo.getTitleOfBar(player);
                boolean isNew = true;
                if (bar == null) {
                    BarColor color = barInfo.getColor();
                    if (color == null) {
                        if (player == null) {
                            color = BarColor.GREEN;
                        }
                        else {
                            final ConcurrentHashMap<String, BossBarInfo> info = BossBarManager.this.getBossBarInfo(player);
                            int size = 1;
                            if (info != null) {
                                size = info.size();
                            }
                            switch (size) {
                                case 1: {
                                    color = BarColor.GREEN;
                                    break;
                                }
                                case 2: {
                                    color = BarColor.RED;
                                    break;
                                }
                                case 3: {
                                    color = BarColor.WHITE;
                                    break;
                                }
                                case 4: {
                                    color = BarColor.YELLOW;
                                    break;
                                }
                                case 5: {
                                    color = BarColor.PINK;
                                    break;
                                }
                                case 6: {
                                    color = BarColor.PURPLE;
                                    break;
                                }
                                default: {
                                    color = BarColor.BLUE;
                                    break;
                                }
                            }
                        }
                    }
                    bar = Bukkit.createBossBar(name, color, (barInfo.getStyle() != null) ? barInfo.getStyle() : BarStyle.SEGMENTED_10, new BarFlag[0]);
                    barInfo.setBar(bar);
                }
                else {
                    bar.setTitle(name);
                    if (barInfo.getStyle() != null) {
                        bar.setStyle(barInfo.getStyle());
                    }
                    if (barInfo.getColor() != null) {
                        bar.setColor(barInfo.getColor());
                    }
                    bar.setVisible(true);
                    isNew = false;
                }
                Double percentage = barInfo.getPercentage();
                if (percentage == null) {
                    percentage = 1.0;
                }
                if (barInfo.getAdjustPerc() != null) {
                    Double curP = barInfo.getPercentage();
                    if ((curP != null && curP + barInfo.getAdjustPerc() <= 0.0 && barInfo.getAdjustPerc() < 0.0) || (curP != null && curP + barInfo.getAdjustPerc() >= 1.0 && barInfo.getAdjustPerc() > 0.0)) {
                        if (barInfo.getCommands() != null && barInfo.getHideScheduler() == null) {
                            try {
                                if (barInfo.getAdjustPerc() < 0.0) {
                                    curP = 0.0;
                                }
                                else {
                                    curP = 1.0;
                                }
                                barInfo.setPercentage(curP);
                                bar.setProgress((double)curP);
                                bar.setTitle(name);
                            }
                            catch (final Throwable t) {}
                            CMIScheduler.get().runTask(() -> {
                                final Object val$barInfo = barInfo;
                                if (CMILib.getInstance().isCmiPresent()) {
                                    if (player != null) {
                                        CMI.getInstance().getSpecializedCommandManager().processCmds((List)barInfo.getCommands(player), player);
                                    }
                                    else {
                                        CMI.getInstance().getSpecializedCommandManager().processCmds((List)barInfo.getCommands(null), (CommandSender)Bukkit.getConsoleSender());
                                    }
                                }
                                else if (player != null) {
                                    CMICommand.performCommand(player, barInfo.getCommands(player), CommandType.bossbar);
                                }
                                else {
                                    CMICommand.performCommand((CommandSender)Bukkit.getConsoleSender(), barInfo.getCommands(null), CommandType.bossbar);
                                }
                                return;
                            });
                        }
                        if (barInfo.getHideScheduler() == null) {
                            barInfo.setHideScheduler(CMIScheduler.get().runTaskLater(new Runnable() {
                                @Override
                                public void run() {
                                    final CMIBossBarHideEvent ev = new CMIBossBarHideEvent(barInfo);
                                    Bukkit.getServer().getPluginManager().callEvent((Event)ev);
                                    if (!ev.isCancelled()) {
                                        barInfo.getBar().setVisible(false);
                                        barInfo.cancelAutoScheduler();
                                        BossBarManager.this.removeGlobalBossbar(barInfo);
                                        barInfo.remove();
                                        barInfo.setHideScheduler(null);
                                    }
                                }
                            }, barInfo.getKeepFor()));
                        }
                    }
                    if (curP == null) {
                        if (barInfo.getAdjustPerc() > 0.0) {
                            curP = 0.0;
                        }
                        else {
                            curP = 1.0;
                        }
                    }
                    curP += barInfo.getAdjustPerc();
                    barInfo.setPercentage(curP);
                }
                else {
                    barInfo.setPercentage(percentage);
                }
                try {
                    bar.setProgress((double)barInfo.getPercentage());
                    bar.setTitle(name);
                    if (player != null && player.isOnline()) {
                        BossBarManager.this.getBossBarInfo(player).put(barInfo.getNameOfBar().toLowerCase(), barInfo);
                        if (isNew || (barInfo.isMakeVisible() && BossBarManager.this.getBossBar(player, barInfo.getNameOfBar()) == null)) {
                            bar.addPlayer(player);
                            bar.setVisible(true);
                            barInfo.setMakeVisible(false);
                        }
                        else if (barInfo.isMakeVisible() && BossBarManager.this.getBossBar(player, barInfo.getNameOfBar()) != null) {
                            bar.removePlayer(player);
                            BossBarManager.this.removeGlobalBossbar(barInfo);
                            barInfo.remove();
                        }
                    }
                }
                catch (final NoSuchMethodError e) {
                    e.printStackTrace();
                }
                if (!barInfo.stillRunning() && barInfo.getHideScheduler() == null) {
                    barInfo.setHideScheduler(CMIScheduler.get().runTaskLater(new Runnable() {
                        @Override
                        public void run() {
                            final CMIBossBarHideEvent ev = new CMIBossBarHideEvent(barInfo);
                            Bukkit.getServer().getPluginManager().callEvent((Event)ev);
                            if (!ev.isCancelled()) {
                                barInfo.getBar().setVisible(false);
                                BossBarManager.this.removeGlobalBossbar(barInfo);
                                barInfo.remove();
                                barInfo.setHideScheduler(null);
                            }
                        }
                    }, barInfo.getKeepFor()));
                }
            }
        }, 0L, barInfo.getAuto()));
    }
    
    public void removeBossBar(final Player player, final String name) {
        final BossBarInfo old = this.getBossBar(player, name);
        if (old == null) {
            return;
        }
        this.removeBossBar(player, old);
    }
    
    public void removeBossBar(final Player player, final BossBarInfo bossBar) {
        if (bossBar == null) {
            return;
        }
        if (bossBar.getBar() != null) {
            bossBar.getBar().setVisible(false);
        }
        bossBar.cancelAutoScheduler();
        bossBar.cancelHideScheduler();
        this.getBossBarInfo(player).remove(bossBar.getNameOfBar().toLowerCase());
    }
    
    public void addBossBar(final Player player, final BossBarInfo barInfo) {
        if (player == null || barInfo == null) {
            return;
        }
        if (barInfo.getPlayer() == null) {
            barInfo.setPlayer(player);
        }
        if (!this.getBossBarInfo(player).containsKey(barInfo.getNameOfBar().toLowerCase())) {
            this.getBossBarInfo(player).put(barInfo.getNameOfBar().toLowerCase(), barInfo);
            this.Show(barInfo);
        }
        else {
            final BossBarInfo old = this.getBossBar(player, barInfo.getNameOfBar().toLowerCase());
            if (old != null) {
                old.cancelAutoScheduler();
                old.cancelHideScheduler();
                if (barInfo.getColor() != null) {
                    old.setColor(barInfo.getColor());
                }
                if (barInfo.getKeepFor() != null) {
                    old.setKeepForTicks(barInfo.getKeepFor());
                }
                if (barInfo.getPercentage() != null) {
                    old.setPercentage(barInfo.getPercentage());
                }
                if (barInfo.getPlayer() != null) {
                    old.setPlayer(barInfo.getPlayer());
                }
                if (barInfo.getAdjustPerc() != null) {
                    old.setAdjustPerc(barInfo.getAdjustPerc());
                }
                if (barInfo.getStyle() != null) {
                    old.setStyle(barInfo.getStyle());
                }
                if (!barInfo.getTitleOfBar().isEmpty()) {
                    old.setTitleOfBar(barInfo.getTitleOfBarClean());
                }
                if (barInfo.getBar() != null) {
                    old.setBar(barInfo.getBar());
                }
                if (barInfo.getHideScheduler() != null) {
                    old.setHideScheduler(barInfo.getHideScheduler());
                }
                if (barInfo.getAuto() != null) {
                    old.setAuto(barInfo.getAuto());
                }
                if (barInfo.getCommands() != null) {
                    old.setCmds(barInfo.getCommands());
                }
                old.setStarted(System.currentTimeMillis());
            }
            this.Show(old);
        }
    }
    
    public synchronized BossBarInfo getBossBar(final Player player, final String name) {
        final ConcurrentHashMap<String, BossBarInfo> info = this.getBossBarInfo(player);
        if (info == null) {
            return null;
        }
        return info.get(name.toLowerCase());
    }
    
    public synchronized ConcurrentHashMap<String, BossBarInfo> getBossBarInfo(final Player player) {
        if (player == null) {
            return null;
        }
        ConcurrentHashMap<String, BossBarInfo> got = this.barMap.get(player.getUniqueId());
        if (got == null) {
            got = new ConcurrentHashMap<String, BossBarInfo>();
            this.barMap.put(player.getUniqueId(), got);
        }
        return got;
    }
    
    public synchronized void hideBossBars(final Player player) {
        if (player == null || !player.isOnline()) {
            if (player != null) {
                this.clearBossMaps(player);
            }
            return;
        }
        final ConcurrentHashMap<String, BossBarInfo> info = this.getBossBarInfo(player);
        if (info == null) {
            return;
        }
        for (final Map.Entry<String, BossBarInfo> one : info.entrySet()) {
            try {
                one.getValue().getBar().setVisible(false);
            }
            catch (final NullPointerException ex) {}
        }
    }
    
    public void clearBossMaps(final Player player) {
        final ConcurrentHashMap<String, BossBarInfo> info = this.getBossBarInfo(player);
        if (info == null) {
            return;
        }
        for (final Map.Entry<String, BossBarInfo> one : info.entrySet()) {
            one.getValue().cancelHideScheduler();
        }
        info.clear();
    }
}
