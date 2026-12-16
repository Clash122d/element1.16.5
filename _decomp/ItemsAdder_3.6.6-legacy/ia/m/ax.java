// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.bukkit.World;
import java.util.List;

public abstract class aX extends K implements Cloneable
{
    final aS kR;
    final int kS;
    int kT;
    int kU;
    int kV;
    int kW;
    boolean kX;
    public boolean kY;
    boolean kZ;
    final boolean la;
    final boolean lb;
    final boolean lc;
    final boolean ld;
    private boolean le;
    private List<World> lf;
    private List<World> lg;
    String lh;
    
    public aX(final String s, final String s2, final aS kr, final int n, final int ks, final boolean b, final boolean lb, final boolean lc, final boolean ld, final List<String> list) {
        super(s, s2);
        this.kR = kr;
        this.kT = n;
        this.kS = ks;
        this.la = b;
        this.lb = lb;
        this.lc = lc;
        this.ld = ld;
        this.kV = 0;
        this.kW = 0;
        this.kU = n;
        if (!(this.le = (list.contains("*") || list.size() == 0))) {
            this.lf = new ArrayList<World>();
            this.lg = new ArrayList<World>();
            for (final World world : Bukkit.getWorlds()) {
                for (final String anObject : list) {
                    if (anObject.endsWith("*")) {
                        final String substring = anObject.substring(0, anObject.length() - 1);
                        if (substring.startsWith("!")) {
                            if (!world.getName().startsWith(substring.substring(1))) {
                                continue;
                            }
                            this.lg.add(world);
                        }
                        else {
                            if (!world.getName().startsWith(substring)) {
                                continue;
                            }
                            this.lf.add(world);
                        }
                    }
                    else if (anObject.startsWith("!")) {
                        if (!world.getName().equals(anObject.substring(1))) {
                            continue;
                        }
                        this.lg.add(world);
                    }
                    else {
                        if (!world.getName().equals(anObject)) {
                            continue;
                        }
                        this.lf.add(world);
                    }
                }
            }
        }
        this.setVisible(this.kY = b);
    }
    
    public aX dt() {
        try {
            return (aX)super.clone();
        }
        catch (final CloneNotSupportedException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    public boolean isVisible() {
        return this.kX;
    }
    
    public boolean d(final World world) {
        return this.le || (!this.lg.contains(world) && (this.lf.contains(world) || (this.lf.isEmpty() && !this.lg.contains(world))));
    }
    
    public void setVisible(final boolean kx) {
        this.kX = kx;
        if (kx) {
            this.kY = true;
        }
    }
    
    public boolean du() {
        return this.kZ;
    }
    
    public void t(final boolean kz) {
        this.kZ = kz;
    }
    
    public void i(final int kt) {
        this.kT = kt;
    }
    
    public int dv() {
        return this.kU;
    }
    
    public int dw() {
        return this.kT;
    }
    
    public aS dx() {
        return this.kR;
    }
    
    public boolean dy() {
        return this.la;
    }
    
    public boolean dz() {
        return this.lb;
    }
    
    public boolean dA() {
        return this.lc;
    }
    
    public boolean dB() {
        return this.ld;
    }
    
    public int dq() {
        return this.kS * this.kR.getWidth();
    }
    
    public abstract String dr();
    
    public abstract String ds();
    
    public int dC() {
        return this.kV;
    }
    
    public void j(final int kw) {
        this.kW = kw;
    }
    
    public boolean I(final Player player) {
        return this.kZ && this.kX && player.getGameMode() != GameMode.SPECTATOR && (this.lb || player.getGameMode() != GameMode.CREATIVE) && (this.lc || player.getRemainingAir() >= player.getMaximumAir()) && (this.ld || !player.isInsideVehicle());
    }
}
