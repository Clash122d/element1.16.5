// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Biome;
import org.bukkit.World;
import org.bukkit.Bukkit;
import dev.lone.itemsadder.Main;

public class gF extends gD
{
    protected gF(final eJ ej, final int n, final int n2, final int n3, final double n4) {
        super(ej, n, n2, n3, n4);
    }
    
    @Deprecated
    public static void f(final rd rd) {
        final G k = G.k();
        final String cm = rd.cM("info.namespace");
        final List<String> ci = rd.cI("surface_decorators");
        if (ci != null) {
            for (String s : ci) {
                final ConfigurationSection cy = rd.cY("surface_decorators." + s);
                if (!cy.getBoolean("enabled", true)) {
                    if (!Main.Aw.cP("debug.surface-decorators.log-loading-disabled")) {
                        continue;
                    }
                    ru.dT("    Ignored disabled surface decorator: " + s + ", namespace: " + cm);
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
                            gE e = null;
                            for (final gE ge : k.bM) {
                                if (ge.zE == world) {
                                    e = ge;
                                }
                            }
                            if (e == null) {
                                e = new gE(world);
                                k.bM.add(e);
                            }
                            final eJ r = k.r(cy.getString("block"));
                            if (r == null) {
                                ru.dU("&cSurface decorator &6" + s + " &cfailed to load. Unknown block &6" + cy.getString("block") + "&c. &6File: " + rd.oV());
                            }
                            else {
                                final gF a = e.a(s, r, cy.getInt("amount"), cy.getInt("max_height"), cy.getInt("min_height"), cy.getDouble("chance"));
                                if (a == null) {
                                    continue;
                                }
                                if (cy.contains("biomes")) {
                                    for (final String s3 : cy.getStringList("biomes")) {
                                        if (rR.el(s3.toUpperCase())) {
                                            a.a(Biome.valueOf(s3.toUpperCase()));
                                        }
                                    }
                                }
                                if (!cy.contains("bottom_blocks")) {
                                    continue;
                                }
                                for (final String s4 : cy.getStringList("bottom_blocks")) {
                                    if (rg.d(s4.toUpperCase(), Material.class)) {
                                        a.t(Material.valueOf(s4.toUpperCase()));
                                    }
                                }
                            }
                        }
                    }
                    if (n != 0 || !Main.Aw.a("debug.surface-decorators.log-loading-no-world", true)) {
                        continue;
                    }
                    final List stringList = cy.getStringList("worlds");
                    if (stringList.size() > 1) {
                        ru.dU("&cSurface decorator &6" + s + " &cfailed to load. No world matched. Maybe wrong names or they don't exists. &6File: " + rd.oV());
                    }
                    else {
                        ru.dU("&cSurface decorator &6" + s + " &cfailed to load. No world matched &6" + (String)stringList.get(0) + "&c. Maybe wrong name or it doesn't exists. &6File: " + rd.oV());
                    }
                }
            }
        }
        else if (Main.Aw.cP("debug.surface-decorators.log-loading-no-populators")) {
            ru.dT(ChatColor.YELLOW + "    No surface_decorators found in file " + rd.oU());
        }
    }
    
    public static void iT() {
        for (gE ge : G.k().bM) {
            ge.register();
            if (Main.Aw.cP("debug.surface-decorators.log-loading")) {
                ru.dT(ChatColor.AQUA + "Registered surface_decorator for world '" + ge.zE.getName());
            }
        }
    }
}
