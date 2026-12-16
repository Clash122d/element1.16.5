// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.block.Biome;
import org.bukkit.World;
import org.bukkit.Bukkit;
import dev.lone.itemsadder.Main;
import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.HashSet;

public class gJ extends gD
{
    public final int zS;
    public final HashSet<Material> zT;
    
    public gJ(final eJ ej, final int n, final int n2, final int n3, final int zs, final double n4) {
        super(ej, n, n2, n3, n4);
        this.zS = zs;
        this.zT = new HashSet<Material>();
    }
    
    public void u(final Material e) {
        this.zT.add(e);
    }
    
    public boolean aP(final Block block) {
        return this.zT.size() == 0 || this.zT.contains(block.getType());
    }
    
    @Deprecated
    public static void f(final rd rd) {
        final G k = G.k();
        final String cm = rd.cM("info.namespace");
        final List<String> ci = rd.cI("worlds_populators");
        if (ci != null) {
            for (String s : ci) {
                final ConfigurationSection cy = rd.cY("worlds_populators." + s);
                if (!cy.getBoolean("enabled", true)) {
                    if (!Main.Aw.cP("debug.worlds-populators.log-loading-disabled")) {
                        continue;
                    }
                    ru.dT("    Ignored disabled world populator: " + s + ", namespace: " + cm);
                }
                else {
                    int n = 0;
                    for (World world : Bukkit.getWorlds()) {
                        boolean b = false;
                        if (cy.getStringList("worlds").contains(world.getName())) {
                            b = true;
                        }
                        else {
                            for (final String s2 : cy.getStringList("worlds")) {
                                if (!s2.endsWith("*")) {
                                    continue;
                                }
                                if (world.getName().startsWith(s2.substring(0, s2.length() - 1))) {
                                    b = true;
                                    break;
                                }
                            }
                        }
                        if (b) {
                            ++n;
                            gI e = null;
                            for (final gI gi : k.bK) {
                                if (gi.zk == world) {
                                    e = gi;
                                }
                            }
                            if (e == null) {
                                e = new gI(world);
                                k.bK.add(e);
                            }
                            final eJ r = k.r(cy.getString("block"));
                            if (r == null) {
                                ru.dU("&cWorld populator &6" + s + " &cfailed to load. Unknown block &6" + cy.getString("block") + "&c. &6File: " + rd.oV());
                            }
                            else {
                                final gJ a = e.a(s, r, cy.getInt("vein_blocks", cy.getInt("amount")), cy.getInt("max_height"), cy.getInt("min_height"), cy.getInt("chunk_veins", cy.getInt("iterations")), cy.getDouble("chunk_chance", (double)cy.getInt("chance")));
                                if (a == null) {
                                    continue;
                                }
                                if (cy.contains("replaceable_blocks")) {
                                    for (final String s3 : cy.getStringList("replaceable_blocks")) {
                                        if (rm.dP(s3)) {
                                            a.u(Material.valueOf(s3.toUpperCase()));
                                        }
                                    }
                                }
                                if (!cy.contains("biomes")) {
                                    continue;
                                }
                                for (final String s4 : cy.getStringList("biomes")) {
                                    if (rR.el(s4.toUpperCase())) {
                                        a.a(Biome.valueOf(s4.toUpperCase()));
                                    }
                                }
                            }
                        }
                    }
                    if (n != 0 || !Main.Aw.a("debug.worlds-populators.log-loading-no-world", true)) {
                        continue;
                    }
                    final List stringList = cy.getStringList("worlds");
                    if (stringList.size() > 1) {
                        ru.dU("&cWorld populator &6" + s + " &cfailed to load. No world matched. Maybe wrong names or they don't exists. &6File: " + rd.oV());
                    }
                    else {
                        ru.dU("&cWorld populator &6" + s + " &cfailed to load. No world matched &6" + (String)stringList.get(0) + "&c. Maybe wrong name or it doesn't exists. &6File: " + rd.oV());
                    }
                }
            }
        }
        else if (Main.Aw.cP("debug.worlds-populators.log-loading-no-populators")) {
            ru.dT(ChatColor.YELLOW + "    No worlds_populators found in file " + rd.oU());
        }
    }
    
    public static void iT() {
        for (gI gi : G.k().bK) {
            gi.register();
            if (Main.Aw.cP("debug.worlds-populators.log-loading")) {
                ru.dT(ChatColor.AQUA + "Registered worlds_populator for world '" + gi.zk.getName());
            }
        }
    }
}
