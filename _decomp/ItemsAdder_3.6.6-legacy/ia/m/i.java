// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.ChatColor;
import java.util.Map;
import java.util.LinkedHashMap;

public class I
{
    LinkedHashMap<String, rT> bZ;
    rT ca;
    
    public I() {
        this.bZ = new LinkedHashMap<String, rT>();
    }
    
    public void d(final String key, final boolean b) {
        if (b && this.bZ.size() > 0) {
            this.L();
        }
        this.ca = new rT();
        this.bZ.put(key, this.ca);
    }
    
    public void L() {
        this.ca.fT();
    }
    
    public void D(final String s) {
        this.d(s, true);
    }
    
    public void E(final String key) {
        this.bZ.get(key).fT();
    }
    
    public rT F(final String key) {
        return this.bZ.get(key);
    }
    
    public void M() {
        if (R.cy) {
            new LinkedHashMap(this.bZ).forEach((s, rt) -> {
                rt.pE();
                final long n;
                String s2 = null;
                if (n > 100L) {
                    s2 = ChatColor.GOLD.toString();
                }
                if (n > 150L) {
                    s2 = ChatColor.YELLOW.toString();
                }
                if (n > 200L) {
                    s2 = ChatColor.DARK_RED.toString();
                }
                if (n > 250L) {
                    s2 = ChatColor.RED.toString();
                }
                ru.dT(s + " took " + s2 + n + "ms");
            });
        }
    }
    
    public void clear() {
        this.bZ.clear();
    }
}
