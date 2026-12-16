// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.ArrayList;
import org.bukkit.block.Biome;
import java.util.HashSet;
import java.util.List;

public class fB
{
    protected final List<fm> xh;
    protected final List<fl> xi;
    protected final HashSet<Biome> xj;
    protected final HashSet<String> xk;
    protected boolean xl;
    private boolean xm;
    
    public fB() {
        this.xh = new ArrayList<fm>();
        this.xi = new ArrayList<fl>();
        this.xj = new HashSet<Biome>();
        this.xk = new HashSet<String>();
    }
    
    public boolean hT() {
        return this.xl;
    }
    
    public void L(final boolean xl) {
        this.xl = xl;
    }
    
    public List<fm> hl() {
        return this.xh;
    }
    
    public void c(final fm fm) {
        this.xh.add(fm);
    }
    
    public List<fl> hU() {
        return this.xi;
    }
    
    public void a(final fl fl) {
        this.xi.add(fl);
    }
    
    public void B(final Location location) {
        for (final fm fm : this.xh) {
            if (!fm.hM()) {
                continue;
            }
            rR.a(location, fm.K(true));
            if (this.xl) {
                return;
            }
        }
    }
    
    public void c(final ItemStack itemStack, final Location location) {
        for (final fm fm : this.xh) {
            if (!fm.hM()) {
                continue;
            }
            final ItemStack d = fm.d(itemStack, true);
            if (d.getAmount() <= 0) {
                continue;
            }
            rR.a(location, d);
            if (this.xl) {
                return;
            }
        }
    }
    
    public List<ItemStack> U(final ItemStack itemStack) {
        final ArrayList list = new ArrayList();
        for (final fm fm : this.xh) {
            if (!fm.hM()) {
                continue;
            }
            final ItemStack d = fm.d(itemStack, true);
            if (d.getAmount() <= 0) {
                continue;
            }
            list.add(d);
            if (this.xl) {
                break;
            }
        }
        return list;
    }
    
    public void d(final ItemStack itemStack, final Location location) {
        for (final fl fl : this.xi) {
            if (Math.random() * 100.0 > fl.hI()) {
                continue;
            }
            ((ExperienceOrb)location.getWorld().spawn(location, (Class)ExperienceOrb.class)).setExperience(rL.a(fl.hG(), fl.hH()));
        }
    }
    
    public void a(final Biome e) {
        this.xj.add(e);
    }
    
    public HashSet<Biome> hV() {
        return this.xj;
    }
    
    public boolean aK(final Block block) {
        if (this.xj.size() == 0) {
            return true;
        }
        try {
            return this.xj.contains(block.getBiome());
        }
        catch (final NullPointerException ex) {
            return false;
        }
    }
    
    public boolean d(final Biome o) {
        if (this.xj.size() == 0) {
            return true;
        }
        try {
            return this.xj.contains(o);
        }
        catch (final NullPointerException ex) {
            return false;
        }
    }
    
    public boolean e(final World world) {
        if (this.xk.size() == 0) {
            return true;
        }
        final String name = world.getName();
        if (this.xk.contains(name)) {
            return true;
        }
        if (this.xm) {
            for (final String s : this.xk) {
                if (s.endsWith("*")) {
                    final String substring = s.substring(0, s.length() - 1);
                    if (substring.startsWith("!")) {
                        if (name.startsWith(substring.substring(1))) {
                            return false;
                        }
                        continue;
                    }
                    else {
                        if (name.startsWith(substring)) {
                            return true;
                        }
                        continue;
                    }
                }
            }
        }
        return false;
    }
    
    public void bn(final String e) {
        if (e.endsWith("*")) {
            this.xm = true;
        }
        this.xk.add(e);
    }
}
