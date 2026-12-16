// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.Map;
import org.bukkit.inventory.ItemStack;
import org.bukkit.ChatColor;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Material;
import java.util.HashMap;

public class eJ extends eY
{
    public fh uc;
    public fc mt;
    boolean mM;
    public int mJ;
    public float ud;
    private float ue;
    public boolean uf;
    HashMap<String, Boolean> ug;
    HashMap<String, Boolean> uh;
    HashMap<String, Boolean> ui;
    HashMap<String, Boolean> uj;
    
    public eJ(final boolean uv, final rd rd, final String s, final String s2, final Material material, final int n, final fk fk, final fd fd, final boolean mm, final int n2, final List<String> list, final List<String> list2, final List<String> list3, final List<String> list4, final float ud, final boolean b, final boolean b2, final boolean b3, final boolean b4, final int n3, final int n4, final List<fb> list5) {
        super(uv, rd, s, s2, material, fk);
        if (!(this.uv = uv)) {
            this.uc = new fh(this, n, fd, b, b2, b3, b4, n3, n4, list5);
        }
        this.mt = new fc(this);
        this.mM = mm;
        this.mJ = rL.l(n2, 0, 15);
        this.ud = ud;
        this.ug = new HashMap<String, Boolean>();
        for (final String key : list) {
            this.ug.put(key, G.k().o(key));
        }
        this.uh = new HashMap<String, Boolean>();
        for (final String key2 : list2) {
            this.uh.put(key2, G.k().o(key2));
        }
        this.ui = new HashMap<String, Boolean>();
        for (final String key3 : list3) {
            this.ui.put(key3, G.k().o(key3));
        }
        this.uj = new HashMap<String, Boolean>();
        for (final String key4 : list4) {
            this.uj.put(key4, G.k().o(key4));
        }
    }
    
    public void a(final String s, final float n, final float n2) {
        this.mt.a(s, n, n2);
    }
    
    public void b(final String s, final float n, final float n2) {
        this.mt.b(s, n, n2);
    }
    
    public void c(final String s, final float n, final float n2) {
        this.mt.c(s, n, n2);
    }
    
    public void d(final String s, final float n, final float n2) {
        this.mt.d(s, n, n2);
    }
    
    public void e(final String s, final float n, final float n2) {
        this.mt.e(s, n, n2);
    }
    
    public boolean el() {
        return this.mM;
    }
    
    public int ei() {
        return this.mJ;
    }
    
    public void D(final boolean uf) {
        this.uf = uf;
    }
    
    public void e(final float ue) {
        if (ue == -1.0f) {
            this.ue = this.ud * 3.0f;
        }
        else {
            this.ue = ue;
        }
    }
    
    public float gA() {
        return this.ue;
    }
    
    @Override
    public boolean x(final Location location) {
        return this.b(null, location);
    }
    
    public boolean b(final Player player, final Location location) {
        return this.a(player, location, true, false);
    }
    
    public boolean c(final Player player, final Block block) {
        return this.a(player, block, true, false, true, true);
    }
    
    @Override
    public boolean av(final Block block) {
        return this.a(null, block, true, false, true, true);
    }
    
    @Override
    public boolean aw(final Block block) {
        return this.a(null, block, false, false, true, false);
    }
    
    @Override
    public boolean f(final Block block, final boolean b) {
        return this.a(null, block, false, false, true, false);
    }
    
    @Override
    public boolean ax(final Block block) {
        return this.c(null, block);
    }
    
    @Override
    public boolean g(final Block block, final boolean b) {
        return this.a(null, block, true, false, true, true);
    }
    
    public boolean a(final Player player, final Location location, final boolean b, final boolean b2) {
        return this.a(player, location.getBlock(), b, b2, true, true);
    }
    
    public boolean b(final Player player, final Location location, final boolean b, final boolean b2) {
        return this.a(player, location.getBlock(), b, b2, true, true, false);
    }
    
    public boolean ay(final Block block) {
        return this.a(null, block, true, false, false, true);
    }
    
    public boolean a(final Player player, final Block block, final boolean b, final boolean b2, final boolean b3, final boolean b4) {
        return this.a(player, block, b, b2, b3, b4, true);
    }
    
    public boolean a(final Player player, final Block block, final boolean b, final boolean b2, final boolean b3, final boolean b4, final boolean b5) {
        if (this.uc == null) {
            ru.dU("ERROR placing '" + this.getNamespacedID() + "'. Somehow the placedBlockModel is null, is this a template?");
            return false;
        }
        Block block2;
        if (b && this.uc.wl) {
            block2 = block.getLocation().add(0.0, 1.0, 0.0).getBlock();
            if (b5 && player != null && !rs.b(block2, player)) {
                return false;
            }
            kY.ku().m(block, true);
        }
        else {
            block2 = block;
        }
        switch (eK.uk[this.vw.ordinal()]) {
            case 1: {
                if (!R.cC) {
                    this.a(player, this.vw);
                    break;
                }
                this.uc.j(block2, b3);
                break;
            }
            case 2: {
                if (!R.cD) {
                    this.a(player, this.vw);
                    break;
                }
                this.uc.j(block2, b3);
                break;
            }
            case 3: {
                if (!R.cE) {
                    this.a(player, this.vw);
                    break;
                }
                this.uc.j(block2, b3);
                break;
            }
            case 4: {
                rA.e(() -> this.uc.j(block3, b6), b2);
                break;
            }
            case 5: {
                if (!R.cF) {
                    this.a(player, this.vw);
                    return false;
                }
                this.uc.j(block2, b3);
                final Block relative = block2.getRelative(BlockFace.UP);
                if (jr.aT(relative)) {
                    relative.setType(Material.AIR, false);
                    break;
                }
                break;
            }
        }
        if (this.mJ != -1 && b4) {
            ra.d(block2, this.mJ);
        }
        G.k().b(block2).e(block2, this.getNamespacedID());
        return true;
    }
    
    private void a(final Player player, final fk fk) {
        if (player != null) {
            ru.n(player, "" + ChatColor.RED + fk + " blocks are disabled.\nPlease set " + ChatColor.YELLOW + "disable-" + fk + ": false" + ChatColor.RED + " in your config.yml.");
        }
    }
    
    public static eJ az(final Block block) {
        return (eJ)G.k().n(G.k().b(block).W(block));
    }
    
    public static boolean aA(final Block block) {
        return h(block.getType());
    }
    
    @Deprecated
    public static boolean h(final Block block, final boolean b) {
        return a(block.getType(), b);
    }
    
    public static boolean h(final Material material) {
        return material == Material.NOTE_BLOCK || material == Material.BROWN_MUSHROOM_BLOCK || material == Material.RED_MUSHROOM_BLOCK || material == Material.MUSHROOM_STEM || material == Material.CHORUS_PLANT || material == Material.TRIPWIRE || material == Material.SPAWNER;
    }
    
    public static boolean i(final Material material) {
        return material == Material.STRING || h(material);
    }
    
    public static boolean a(final Material material, final boolean b) {
        if (b) {
            return material == Material.BROWN_MUSHROOM_BLOCK || material == Material.RED_MUSHROOM_BLOCK || material == Material.MUSHROOM_STEM;
        }
        return h(material);
    }
    
    public static boolean f(final Material material) {
        return material == Material.BROWN_MUSHROOM_BLOCK || material == Material.RED_MUSHROOM_BLOCK || material == Material.MUSHROOM_STEM;
    }
    
    public static boolean j(final Material material) {
        return material == Material.CHORUS_PLANT;
    }
    
    public static boolean k(final Material material) {
        return material == Material.NOTE_BLOCK;
    }
    
    public boolean n(final ItemStack itemStack) {
        boolean b = false;
        if (this.uh.size() == 0 && this.ug.size() == 0) {
            return true;
        }
        final String s = eL.isCustomItem(itemStack) ? eL.r(itemStack) : null;
        if (this.uh.size() > 0) {
            for (final Map.Entry<String, V> entry : this.uh.entrySet()) {
                if (entry.getKey().equals("HAND") && !rm.ah(itemStack)) {
                    b = true;
                    break;
                }
                if (entry.getValue()) {
                    if (eL.d(itemStack, entry.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
                else if (s != null) {
                    if (s.contains(entry.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
                else {
                    if (itemStack.getType().toString().contains(entry.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
            }
        }
        else {
            b = true;
        }
        if (this.ug.size() > 0) {
            for (final Map.Entry<String, V> entry2 : this.ug.entrySet()) {
                if (entry2.getKey().equals("HAND")) {
                    if (rm.ah(itemStack)) {
                        continue;
                    }
                    b = false;
                }
                if (entry2.getValue()) {
                    if (eL.d(itemStack, entry2.getKey())) {
                        b = false;
                        break;
                    }
                    continue;
                }
                else if (s != null) {
                    if (s.contains(entry2.getKey())) {
                        b = false;
                        break;
                    }
                    continue;
                }
                else {
                    if (!itemStack.getType().toString().contains(entry2.getKey())) {
                        continue;
                    }
                    b = false;
                }
            }
        }
        return b;
    }
    
    public boolean o(final ItemStack itemStack) {
        boolean b = false;
        if (this.uj.size() > 0) {
            for (final Map.Entry<String, V> entry : this.uj.entrySet()) {
                if (entry.getKey().equals("HAND") && !rm.ah(itemStack)) {
                    b = true;
                    break;
                }
                if (entry.getValue()) {
                    if (eL.d(itemStack, entry.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
                else if (eL.isCustomItem(itemStack)) {
                    if (eL.r(itemStack).contains(entry.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
                else {
                    if (itemStack.getType().toString().contains(entry.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
            }
        }
        else {
            b = true;
        }
        if (this.ui.size() > 0) {
            for (final Map.Entry<String, V> entry2 : this.ui.entrySet()) {
                if (entry2.getKey().equals("HAND")) {
                    if (rm.ah(itemStack)) {
                        continue;
                    }
                    b = false;
                }
                if (entry2.getValue()) {
                    if (!eL.d(itemStack, entry2.getKey())) {
                        continue;
                    }
                    b = false;
                }
                else if (eL.isCustomItem(itemStack)) {
                    if (eL.r(itemStack).contains(entry2.getKey())) {
                        b = true;
                        break;
                    }
                    continue;
                }
                else {
                    if (!itemStack.getType().toString().contains(entry2.getKey())) {
                        continue;
                    }
                    b = false;
                }
            }
        }
        return b;
    }
    
    public static boolean f(final eL el) {
        return el instanceof eJ;
    }
}
