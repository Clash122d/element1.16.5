// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.BossBar;

import java.util.Collection;
import java.util.ArrayList;
import net.Zrips.CMILib.Locale.Snd;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Time.CMITimeManager;
import java.util.Random;
import net.Zrips.CMILib.CMILib;
import java.util.List;
import net.Zrips.CMILib.Version.Schedulers.CMITask;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;

public class BossBarInfo
{
    private Player player;
    private Double percentage;
    private Double adjustPerc;
    private Integer keepFor;
    private Integer auto;
    private BossBar bar;
    private BarColor startingColor;
    private BarStyle style;
    private CMITask autoScheduler;
    private CMITask hideSheduler;
    private String nameOfBar;
    private String titleOfBar;
    private boolean withPlaceholder;
    private List<String> cmds;
    private boolean global;
    private boolean makeVisible;
    private long started;
    private boolean translateColors;
    
    public BossBarInfo clone(final Player player) {
        final BossBarInfo barInfo = new BossBarInfo(player, this.nameOfBar);
        barInfo.percentage = this.percentage;
        barInfo.adjustPerc = this.adjustPerc;
        barInfo.keepFor = this.keepFor;
        barInfo.auto = this.auto;
        barInfo.bar = this.bar;
        barInfo.startingColor = this.startingColor;
        barInfo.style = this.style;
        barInfo.nameOfBar = this.nameOfBar;
        barInfo.translateColors = this.translateColors;
        barInfo.titleOfBar = this.titleOfBar;
        barInfo.withPlaceholder = CMILib.getInstance().getPlaceholderAPIManager().containsPlaceHolder(this.titleOfBar);
        barInfo.cmds = this.cmds;
        barInfo.global = this.global;
        return barInfo;
    }
    
    public BossBarInfo(final String nameOfBar) {
        this(null, nameOfBar, null);
    }
    
    public BossBarInfo(final Player player, final String nameOfBar) {
        this(player, nameOfBar, null);
    }
    
    public BossBarInfo(final Player player, final String nameOfBar, final BossBar bar) {
        this.percentage = null;
        this.adjustPerc = null;
        this.keepFor = 60;
        this.auto = null;
        this.startingColor = null;
        this.style = null;
        this.autoScheduler = null;
        this.hideSheduler = null;
        this.titleOfBar = "";
        this.withPlaceholder = false;
        this.cmds = null;
        this.global = false;
        this.makeVisible = false;
        this.started = 0L;
        this.translateColors = true;
        this.player = player;
        this.nameOfBar = nameOfBar;
        this.bar = bar;
        this.started = System.currentTimeMillis();
    }
    
    public void setHideScheduler(final CMITask cmiTask) {
        this.cancelHideScheduler();
        this.hideSheduler = cmiTask;
    }
    
    public synchronized void cancelAutoScheduler() {
        if (this.autoScheduler != null) {
            this.autoScheduler.cancel();
            this.autoScheduler = null;
        }
    }
    
    public synchronized void cancelHideScheduler() {
        if (this.hideSheduler != null) {
            this.hideSheduler.cancel();
            this.hideSheduler = null;
        }
    }
    
    public void remove() {
        this.cancelAutoScheduler();
        this.cancelHideScheduler();
        if (this.bar != null) {
            this.bar.setVisible(false);
        }
        if (this.player != null) {
            CMILib.getInstance().getBossBarManager().removeBossBar(this.player, this);
        }
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public BossBar getBar() {
        return this.bar;
    }
    
    public Double getPercentage() {
        if (this.percentage == null) {
            this.percentage = 0.0;
        }
        return (this.percentage < 0.0) ? 0.0 : ((this.percentage > 1.0) ? 1.0 : this.percentage);
    }
    
    public void setPercentage(double max, double current) {
        if (max == 0.0) {
            max = 1.0;
        }
        current = current * 100.0 / max / 100.0;
        this.setPercentage(current);
    }
    
    public void setPercentage(Double percentage) {
        if (percentage != null) {
            if (percentage < 0.0) {
                percentage = 0.0;
            }
            if (percentage > 1.0) {
                percentage = 1.0;
            }
            if (Double.isNaN(percentage) || Double.isInfinite(percentage)) {
                if (this.adjustPerc != null && this.adjustPerc > 0.0) {
                    percentage = 0.0;
                }
                else {
                    percentage = 1.0;
                }
            }
        }
        this.percentage = percentage;
    }
    
    public String getNameOfBar() {
        if (this.nameOfBar == null) {
            this.nameOfBar = "CmiBossbar" + new Random().nextInt(Integer.MAX_VALUE);
        }
        return this.nameOfBar;
    }
    
    public void setNameOfBar(final String nameOfBar) {
        this.nameOfBar = nameOfBar;
    }
    
    public Integer getKeepFor() {
        return (this.keepFor == null) ? 30 : this.keepFor;
    }
    
    public void setKeepForTicks(final Integer keepFor) {
        if (keepFor != null) {
            this.keepFor = keepFor;
        }
    }
    
    public String getTitleOfBarClean() {
        return (this.titleOfBar == null) ? "" : this.titleOfBar;
    }
    
    public String getTitleOfBar() {
        if (this.titleOfBar == null || !this.titleOfBar.contains("[autoTimeLeft]")) {
            return (this.titleOfBar == null) ? "" : this.titleOfBar;
        }
        if (this.percentage != null && this.adjustPerc != null && this.auto != null) {
            return this.titleOfBar.replace("[autoTimeLeft]", CMITimeManager.to24hourShort(this.getLeftDuration(), false));
        }
        return this.titleOfBar.replace("[autoTimeLeft]", CMITimeManager.to24hourShort(0L, false));
    }
    
    public String getTitleOfBar(final Player player) {
        String t = this.getTitleOfBar();
        if (this.isWithPlaceholder()) {
            t = CMILib.getInstance().getPlaceholderAPIManager().updatePlaceHolders(player, t);
        }
        return (t == null) ? "" : (this.isTranslateColors() ? CMIChatColor.colorize(t) : t);
    }
    
    public long getLeftDuration() {
        Long mili = 0L;
        if (this.percentage != null && this.adjustPerc != null && this.auto != null) {
            final double leftTicks = this.percentage / ((this.adjustPerc < 0.0) ? (-this.adjustPerc) : ((double)this.adjustPerc));
            final Long totalTicks = (long)(leftTicks * ((this.auto < 0) ? (-this.auto) : ((int)this.auto)));
            mili = totalTicks * 50L;
            if (this.getAdjustPerc() < 0.0) {
                mili += 1000L;
            }
        }
        return mili;
    }
    
    public void setTitleOfBar(final String titleOfBar) {
        if (titleOfBar == null || titleOfBar.isEmpty()) {
            this.titleOfBar = null;
        }
        else {
            this.titleOfBar = titleOfBar;
        }
        this.withPlaceholder = CMILib.getInstance().getPlaceholderAPIManager().containsPlaceHolder(titleOfBar);
    }
    
    public void setBar(final BossBar bar) {
        this.bar = bar;
    }
    
    public BarColor getColor() {
        return this.startingColor;
    }
    
    public void setColor(final BarColor startingColor) {
        this.startingColor = startingColor;
    }
    
    public Double getAdjustPerc() {
        return this.adjustPerc;
    }
    
    public void setAdjustPerc(final Double adjustPerc) {
        this.adjustPerc = adjustPerc;
    }
    
    public BarStyle getStyle() {
        return this.style;
    }
    
    public void setStyle(final BarStyle style) {
        this.style = style;
    }
    
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    public CMITask getHideScheduler() {
        return this.hideSheduler;
    }
    
    public Integer getAuto() {
        return (this.auto == null) ? 20 : this.auto;
    }
    
    public void setAuto(final Integer auto) {
        this.cancelAutoScheduler();
        this.auto = auto;
    }
    
    public CMITask getAutoId() {
        return this.autoScheduler;
    }
    
    public void setAutoId(final CMITask cmiTask) {
        this.autoScheduler = cmiTask;
    }
    
    public List<String> getCommands() {
        return this.cmds;
    }
    
    public List<String> getCommands(final Player player) {
        final Snd snd = new Snd();
        snd.setSender(player);
        snd.setTarget(player);
        return CMILib.getInstance().getLM().updateSnd(snd, new ArrayList<String>(this.cmds));
    }
    
    public void setCmds(final List<String> cmds) {
        this.cmds = cmds;
    }
    
    public boolean stillRunning() {
        return (this.getPercentage() < 1.0 && this.getAdjustPerc() != null && this.getAdjustPerc() > 0.0) || (this.getPercentage() > 0.0 && this.getAdjustPerc() != null && this.getAdjustPerc() < 0.0) || ((this.getPercentage() > 0.0 || this.getAdjustPerc() == null || this.getAdjustPerc() >= 0.0) && (this.getPercentage() < 0.0 || this.getAdjustPerc() == null || this.getAdjustPerc() <= 0.0) && ((this.getAdjustPerc() == null && this.getKeepFor() > 0 && this.getStarted() > 0L && System.currentTimeMillis() < this.getStarted() + this.getKeepFor() * 50L) || (this.getAdjustPerc() == null && this.getKeepFor() < 0) || (this.getPercentage() != null && this.getPercentage() <= 0.0 && this.getAdjustPerc() != null && this.getAdjustPerc() < 0.0) || (this.getPercentage() != null && this.getPercentage() >= 1.0 && this.getAdjustPerc() != null && this.getAdjustPerc() > 0.0)));
    }
    
    public boolean isGlobal() {
        return this.global;
    }
    
    public void setGlobal(final boolean global) {
        this.global = global;
    }
    
    public boolean isMakeVisible() {
        return this.makeVisible;
    }
    
    public void setMakeVisible(final boolean makeVisible) {
        this.makeVisible = makeVisible;
    }
    
    public long getStarted() {
        return this.started;
    }
    
    public void setStarted(final long started) {
        this.started = started;
    }
    
    public void setSeconds(final int time) {
        final double change = 100.0 / (time * 20.0) / 100.0;
        this.setAdjustPerc(change);
        if (time < 0) {
            this.setPercentage(1.0);
        }
        else {
            this.setPercentage(0.0);
        }
        this.setAuto(1);
    }
    
    public boolean isWithPlaceholder() {
        return this.withPlaceholder;
    }
    
    public boolean isTranslateColors() {
        return this.translateColors;
    }
    
    public void setTranslateColors(final boolean translateColors) {
        this.translateColors = translateColors;
    }
    
    public void updateCycle() {
    }
}
