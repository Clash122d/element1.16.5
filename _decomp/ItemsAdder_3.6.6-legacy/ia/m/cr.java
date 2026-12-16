// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;

public class cr
{
    final Player oM;
    final BossBar oN;
    long oO;
    
    public cr(final Player om, final String s, final BarColor barColor, final BarStyle barStyle) {
        this.oM = om;
        (this.oN = Bukkit.createBossBar(s, barColor, barStyle, new BarFlag[0])).addPlayer(om);
        this.oN.setVisible(false);
    }
    
    public void cw() {
        this.oN.setVisible(true);
        this.oO = System.currentTimeMillis();
    }
    
    public void cv() {
        this.oN.setVisible(false);
    }
    
    public void eQ() {
        rA.a(() -> {
            if (System.currentTimeMillis() - this.oO > 2500L) {
                this.cv();
            }
        }, 60L);
    }
    
    public void aA(final String title) {
        this.oN.setTitle(title);
    }
    
    public void eR() {
        this.oN.removePlayer(this.oM);
    }
}
