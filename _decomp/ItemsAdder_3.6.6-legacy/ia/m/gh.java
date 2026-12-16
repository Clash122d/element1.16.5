// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.data.BlockData;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Iterator;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Biome;
import org.bukkit.World;
import java.util.List;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.TreeType;
import java.util.HashMap;

public class gH extends gD
{
    @Deprecated
    public static HashMap<String, gH> zK;
    public String zL;
    public final int zM;
    public final eJ zN;
    public final eJ zO;
    public final pa zP;
    public final TreeType zQ;
    
    public gH(final String zl, final int n, final int n2, final int n3, final int zm, final double n4, final eJ zn, final eJ zo, final TreeType zq) {
        super(zn, n, n2, n3, n4);
        this.zL = zl;
        this.zM = zm;
        this.zN = zn;
        this.zO = zo;
        this.zQ = zq;
        this.zP = ((block2, blockData2) -> {
            try {
                if (rm.aj(blockData2.getMaterial())) {
                    ej.a(null, block2, true, false, true, false);
                }
                else if (rm.ai(blockData2.getMaterial())) {
                    ej2.a(null, block2, true, false, true, false);
                }
                else {
                    block2.setBlockData(blockData2, false);
                }
            }
            catch (final Exception ex) {
                ru.dV("Error while setting block " + ((block2 == null) ? "" : block2));
                ex.printStackTrace();
                Bukkit.getServer().getPluginManager().disablePlugin((Plugin)Main.iU());
            }
            return true;
        });
    }
    
    public boolean aO(final Block block) {
        return this.k(block, true);
    }
    
    public boolean k(final Block block, final boolean b) {
        if (this.s(block.getRelative(BlockFace.DOWN).getType())) {
            try {
                return pc.ls().a(block.getLocation(), this.zQ, this.zP, b);
            }
            catch (final Throwable t) {
                ru.a("Custom tree '" + this.zL + "' failed to spawn at " + rs.K(block.getLocation()), t);
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    public static void a(final rd rd, final List<eJ> list) {
        final G k = G.k();
        final String cm = rd.cM("info.namespace");
        final List<String> ci = rd.cI("trees_populators");
        if (ci != null) {
            for (String key : ci) {
                final ConfigurationSection cy = rd.cY("trees_populators." + key);
                if (!cy.getBoolean("enabled", true)) {
                    if (!Main.Aw.cP("debug.trees-populators.log-loading-disabled")) {
                        continue;
                    }
                    ru.dT("    Ignored disabled trees populator: " + key + ", namespace: " + cm);
                }
                else {
                    int n = 0;
                    for (World world : Bukkit.getWorlds()) {
                        boolean b = false;
                        if (cy.getStringList("worlds").contains(world.getName())) {
                            b = true;
                        }
                        else {
                            for (final String s : cy.getStringList("worlds")) {
                                if (!s.endsWith("*")) {
                                    continue;
                                }
                                if (world.getName().startsWith(s.substring(0, s.length() - 1))) {
                                    b = true;
                                    break;
                                }
                            }
                        }
                        if (b) {
                            ++n;
                            gG e = null;
                            for (final gG gg : k.bL) {
                                if (gg.zk == world) {
                                    e = gg;
                                }
                            }
                            if (e == null) {
                                e = new gG(world);
                                k.bL.add(e);
                            }
                            final eL n2 = k.n(cy.getString("log"));
                            if (n2 == null) {
                                ru.dU("&cTree populator &6" + key + " &cfailed to load. You didn't specify the 'log'. Please refer to my examples&c. &6File: " + rd.oV());
                            }
                            else if (!eJ.f(n2)) {
                                ru.dU("&cTree populator &6" + key + " &cfailed to load. You have to set a block as 'log' attribute, instead you set &6" + n2.getNamespacedID() + "&c which is not a block. &6File: " + rd.oV());
                            }
                            else {
                                final eL n3 = k.n(cy.getString("leaves"));
                                if (n3 == null) {
                                    ru.dU("&cTree populator &6" + key + " &cfailed to load. You didn't specify the 'leaves'. Please refer to my examples&c. &6File: " + rd.oV());
                                }
                                if (!eJ.f(n3)) {
                                    ru.dU("&cTree populator &6" + key + " &cfailed to load. You have to set a block as 'leaves' attribute, instead you set &6" + n3.getNamespacedID() + "&c which is not a block. &6File: " + rd.oV());
                                }
                                else {
                                    TreeType treeType = TreeType.TREE;
                                    final String string = cy.getString("tree_type", "TREE");
                                    if (rR.em(string)) {
                                        treeType = TreeType.valueOf(string);
                                    }
                                    list.add((eJ)n3);
                                    final gH a = e.a(rd, key, cy.getInt("amount"), cy.getInt("max_height", 100), cy.getInt("min_height", 5), cy.getInt("iterations"), cy.getDouble("chance"), (eJ)n2, (eJ)n3, cy.getBoolean("remove_vanilla_trees"), treeType);
                                    if (a == null) {
                                        continue;
                                    }
                                    if (cy.contains("biomes")) {
                                        for (final String s2 : cy.getStringList("biomes")) {
                                            if (rR.el(s2.toUpperCase())) {
                                                a.a(Biome.valueOf(s2.toUpperCase()));
                                            }
                                        }
                                    }
                                    if (cy.contains("bottom_blocks")) {
                                        for (final String s3 : cy.getStringList("bottom_blocks")) {
                                            if (rg.d(s3.toUpperCase(), Material.class)) {
                                                a.t(Material.valueOf(s3.toUpperCase()));
                                            }
                                        }
                                    }
                                    gH.zK.put(key, a);
                                }
                            }
                        }
                    }
                    if (n != 0 || !Main.Aw.a("debug.trees-populators.log-loading-no-world", true)) {
                        continue;
                    }
                    final List stringList = cy.getStringList("worlds");
                    if (stringList.size() > 1) {
                        ru.dU("&cTree populator &6" + key + " &cfailed to load. No world matched. Maybe wrong names or they don't exists. &6File: " + rd.oV());
                    }
                    else {
                        ru.dU("&cTree populator &6" + key + " &cfailed to load. No world matched &6" + (String)stringList.get(0) + "&c. Maybe wrong name or it doesn't exists. &6File: " + rd.oV());
                    }
                }
            }
        }
        else if (Main.Aw.cP("debug.trees-populators.log-loading-no-populators")) {
            ru.dT(ChatColor.YELLOW + "    No trees_populators found in file " + rd.oU());
        }
    }
    
    public static void iT() {
        for (gG gg : G.k().bL) {
            gg.register();
            if (Main.Aw.cP("debug.trees-populators.log-loading")) {
                ru.dT(ChatColor.AQUA + "Registered trees_populator for world '" + gg.zk.getName() + "' ");
            }
        }
    }
    
    static {
        gH.zK = new HashMap<String, gH>();
    }
}
