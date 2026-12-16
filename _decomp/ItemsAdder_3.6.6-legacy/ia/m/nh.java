// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.Inventory;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryCloseEvent;
import com.comphenix.protocol.wrappers.MinecraftKey;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketListener;
import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import lonelibs.net.kyori.adventure.key.Key;
import lonelibs.net.kyori.adventure.text.format.TextDecoration;
import lonelibs.net.kyori.adventure.text.format.TextColor;
import lonelibs.net.kyori.adventure.text.TextComponent;
import lonelibs.net.kyori.adventure.text.Component;
import org.bukkit.Keyed;
import java.util.Objects;
import org.bukkit.inventory.FurnaceInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.CraftingInventory;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import org.bukkit.entity.Player;
import dev.lone.LoneLibs.data.WeakList;
import com.comphenix.protocol.events.PacketAdapter;
import dev.lone.itemsadder.Main;
import org.bukkit.event.Listener;

public abstract class nH<T, K> implements nG, Listener
{
    public static String Mx;
    protected final Main My;
    public final G Mz;
    protected PacketAdapter MA;
    protected PacketAdapter MB;
    protected PacketAdapter MC;
    static WeakList<Player> MD;
    WeakHashMap<Player, String> ME;
    protected WeakHashMap<Player, nJ> MF;
    private fR MG;
    private fS MH;
    private fQ MI;
    public WeakHashMap<Player, List<eL>> MJ;
    protected HashMap<T, K> MK;
    
    public nH() {
        this.ME = new WeakHashMap<Player, String>();
        this.MF = new WeakHashMap<Player, nJ>();
        this.MJ = new WeakHashMap<Player, List<eL>>();
        this.MK = new HashMap<T, K>();
        this.My = Main.iU();
        this.Mz = G.k();
    }
    
    public static void a(final Player player, final fN fn) {
        if (R.dK) {
            ru.n(player, Main.Ax.dR("no-craft-permission"));
        }
        rA.b(() -> b(player2, fn2), 1L);
    }
    
    protected void a(final PacketEvent packetEvent, final PacketContainer packetContainer, final String s) {
        final Player player = packetEvent.getPlayer();
        if (this.a(player, packetEvent)) {
            return;
        }
        if (iE.aF(player)) {
            packetEvent.setCancelled(true);
            return;
        }
        if (G.k().bC.bq(s) != null) {
            packetEvent.setCancelled(true);
        }
        rA.d(() -> {
            ((Boolean)packetContainer2.getBooleans().read(0)).booleanValue();
            j(player2, false);
            player2.getOpenInventory().getTopInventory();
            if (fn != null) {
                packetEvent2.setCancelled(true);
                final FurnaceInventory furnaceInventory;
                if (furnaceInventory instanceof CraftingInventory) {
                    final CraftingInventory craftingInventory = (CraftingInventory)furnaceInventory;
                    this.b(craftingInventory);
                    nI ni = null;
                    if (!this.m(player2, s2)) {
                        final boolean b2;
                        if (!b2) {
                            final ItemStack[] array = rL.a(craftingInventory.getMatrix());
                            craftingInventory.clear();
                            rm.a(player2, array);
                            ni = this.a(b, player2, fn);
                        }
                        else {
                            this.a(b, player2, fn);
                            j(player2, true);
                        }
                    }
                    else {
                        ni = this.a(b, player2, fn);
                    }
                    if (ni == null || !ni.MP) {
                        n(packetEvent2);
                    }
                    if (ni != null) {
                        if (ni.MP) {
                            this.ME.put(player2, s2);
                        }
                        if (ni.MO) {
                            n(packetEvent2);
                            this.bo(player2);
                        }
                    }
                }
                else if (furnaceInventory instanceof FurnaceInventory) {
                    final FurnaceInventory furnaceInventory2 = furnaceInventory;
                    this.a(furnaceInventory2);
                    final boolean b3;
                    if (!this.m(player2, s2)) {
                        if (!b3) {
                            furnaceInventory2.getSmelting();
                            furnaceInventory2.setSmelting((ItemStack)null);
                            final ItemStack itemStack;
                            rm.e(player2, itemStack);
                            if (!this.b(b, player2, fn)) {
                                n(packetEvent2);
                            }
                        }
                        else {
                            this.b(b, player2, fn);
                        }
                    }
                    else {
                        this.b(b, player2, fn);
                    }
                    if (b3) {
                        n(packetEvent2);
                    }
                    this.ME.put(player2, s2);
                }
            }
        });
    }
    
    private boolean m(final Player player, final String anObject) {
        return this.ME.containsKey(player) && this.ME.get(player).equals(anObject);
    }
    
    @Deprecated
    public <Z extends fN> Z a(final Class<Z> clazz, final Player key) {
        final String s = this.ME.get(key);
        if (s == null) {
            return null;
        }
        final fN bq = G.k().bC.bq(s);
        if (clazz.isInstance(bq)) {
            return (Z)bq;
        }
        return null;
    }
    
    public void bo(final Player key) {
        this.ME.remove(key);
    }
    
    private boolean a(final Player obj, final PacketEvent packetEvent) {
        nJ value = this.MF.get(obj);
        if (value == null) {
            value = new nJ(obj);
            this.MF.put(obj, value);
        }
        else {
            if (value.lj()) {
                Objects.requireNonNull(obj);
                rA.d(obj::closeInventory);
                packetEvent.setCancelled(true);
                return true;
            }
            if (value.lg()) {
                packetEvent.setCancelled(true);
                value.lh();
                return true;
            }
        }
        value.li();
        return false;
    }
    
    public static void b(final Player player, final fN fn) {
        if (fn.ip()) {
            j(player, false);
            a(player, fn.in().getKey());
        }
        if (R.dJ) {
            final ItemStack clone = fn.ik().clone();
            Object o = rm.am(clone);
            if (o == null) {
                o = Component.translatable(lW.kE().af(clone));
            }
            rm.a(clone, ((TextComponent)((TextComponent)Component.text("!A@").color(TextColor.color(255, 255, 255))).decoration(TextDecoration.ITALIC, false)).font(Key.key("_iainternal:gui")).append(((Component)o).font(Key.key("minecraft:default"))));
            int n = 2;
            if (fn instanceof gc) {
                n = 0;
            }
            lW.b(player, clone, n);
        }
    }
    
    protected nI a(final boolean b, final Player player, final fN fn) {
        if (fn == null) {
            return null;
        }
        if (!a.a((HumanEntity)player, fn)) {
            b(player, fn);
            return null;
        }
        if (!(fn instanceof gc)) {
            ru.dU("Unexpected Non-Crafting table recipe used in crafting table by " + player.getName() + ". Is this user hacking?");
            return null;
        }
        final ro ro = new ro(player);
        final CraftingInventory craftingInventory = (CraftingInventory)player.getOpenInventory().getTopInventory();
        final nI a = this.a((gc)fn, b, ro, craftingInventory.getMatrix());
        if (a != null) {
            if (a.ML > 0) {
                j(player, a.MP = true);
                ro.pi();
                a.c(craftingInventory);
            }
            else if (!craftingInventory.isEmpty()) {
                ro.pi();
                if (a.lf()) {
                    a.c(craftingInventory);
                }
            }
        }
        return a;
    }
    
    protected boolean b(final boolean b, final Player player, final fN fn) {
        if (fn != null) {
            if (!a.a((HumanEntity)player, fn)) {
                b(player, fn);
                return false;
            }
            final FurnaceInventory furnaceInventory = (FurnaceInventory)player.getOpenInventory().getTopInventory();
            if (!(fn instanceof fW)) {
                ru.dU("Unexpected Non-Cooking table recipe used in Furnace by " + player.getName() + ". Is this user hacking?");
                return false;
            }
            final ro ro = new ro(player);
            final nI a = this.a(fn, b, ro, new ItemStack[] { furnaceInventory.getItem(0) }, new ItemStack[] { ((fW)fn).iw().getItem() });
            if (a.ML > 0) {
                j(player, true);
                ro.pi();
                furnaceInventory.setItem(0, a.MN[0]);
                return true;
            }
            if (a.MM > 0) {
                j(player, false);
                ro.pi();
                furnaceInventory.setItem(0, a.MN[0]);
            }
        }
        return false;
    }
    
    private nI a(final gc gc, final boolean b, final ro ro, final ItemStack[] array) {
        final ItemStack[] o = gc.O(array.length < 9);
        for (int i = 0; i < o.length; ++i) {
            if (rm.aL(o[i]) && !rm.aL(array[i])) {
                return nI.le();
            }
        }
        for (final ItemStack itemStack : array) {
            if (!rm.aL(itemStack)) {
                if (itemStack.getAmount() + 1 > itemStack.getType().getMaxStackSize()) {
                    return null;
                }
            }
        }
        if (gc.yF) {
            return this.b(gc, b, ro, array);
        }
        return this.a(gc, b, ro, array, o);
    }
    
    private nI b(final gc gc, final boolean b, final ro ro, final ItemStack[] array) {
        final nI ni = new nI(array);
        do {
            ni.MM = 0;
            final byte[] array2 = new byte[array.length];
            for (final ga ga : gc.iE()) {
                if (ga.iC()) {
                    continue;
                }
                final Material type = ga.getItem().getType();
                boolean b2 = false;
                for (int i = 0; i < ro.ew(); ++i) {
                    final rp ax = ro.ax(i);
                    if (ax != null) {
                        if (!ax.TC) {
                            if (ga.B(ax.TB)) {
                                final ItemStack[] mn = ni.MN;
                                boolean b3 = false;
                                for (int j = 0; j < mn.length; ++j) {
                                    if (!rm.aL(mn[j])) {
                                        if (ga.B(mn[j])) {
                                            final int amount = mn[j].getAmount() + 1;
                                            if (amount <= type.getMaxStackSize()) {
                                                ax.aA(1);
                                                mn[j].setAmount(amount);
                                                array2[j] = 1;
                                                b3 = true;
                                                b2 = true;
                                                break;
                                            }
                                        }
                                    }
                                }
                                if (!b3) {
                                    for (int k = 0; k < mn.length; ++k) {
                                        if (rm.aL(mn[k])) {
                                            mn[k] = ax.aA(1);
                                            array2[k] = 1;
                                            b2 = true;
                                            break;
                                        }
                                        if (array2[k] != 1) {
                                            if (!rm.aL(mn[k])) {
                                                mn[k] = null;
                                            }
                                        }
                                    }
                                }
                                if (b2) {
                                    final nI ni2 = ni;
                                    ++ni2.MM;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (ni.MM == gc.xK) {
                final nI ni3 = ni;
                ++ni3.ML;
            }
        } while (b && ni.MM == gc.xK && ni.ML < 64);
        return ni;
    }
    
    private nI a(final fN fn, final boolean b, final ro ro, final ItemStack[] array, final ItemStack[] array2) {
        int maxStackSize = 64;
        for (final ItemStack itemStack : array2) {
            if (!rm.aL(itemStack)) {
                if (itemStack.getType().getMaxStackSize() < maxStackSize) {
                    maxStackSize = itemStack.getType().getMaxStackSize();
                }
            }
        }
        final nI ni = new nI(array);
        do {
            ni.MM = 0;
            for (int j = 0; j < array2.length; ++j) {
                final ItemStack itemStack2 = array2[j];
                if (!rm.aL(itemStack2)) {
                    if (!ni.j(j, maxStackSize)) {
                        break;
                    }
                    final eL el = (itemStack2 instanceof eL) ? ((eL)itemStack2) : null;
                    final boolean b2 = el != null;
                    boolean b3 = false;
                    for (int k = 0; k < ro.ew(); ++k) {
                        final rp ax = ro.ax(k);
                        if (ax != null) {
                            if (!ax.TC) {
                                if (b2) {
                                    if (eL.b(el, ax.TB)) {
                                        b3 = true;
                                    }
                                }
                                else if (itemStack2.getType() == ax.pk() && !eL.isCustomItem(ax.TB)) {
                                    b3 = true;
                                }
                                if (b3) {
                                    final nI ni2 = ni;
                                    ++ni2.MM;
                                    final ItemStack aa = ax.aA(1);
                                    if (ni.MN[j] == null) {
                                        ni.MN[j] = aa;
                                        break;
                                    }
                                    if ((!b2 && (ni.MN[j].getType() != ax.pk() || eL.isCustomItem(ni.MN[j]))) || (b2 && !eL.b(el, ni.MN[j]))) {
                                        rm.d(ro.getPlayer(), ni.MN[j]);
                                        ni.MN[j] = aa;
                                        break;
                                    }
                                    rm.aw(ni.MN[j]);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (ni.MM == fn.xK) {
                final nI ni3 = ni;
                ++ni3.ML;
            }
        } while (b && ni.MM == fn.xK);
        return ni;
    }
    
    protected boolean b(final CraftingInventory craftingInventory) {
        if (craftingInventory.getContents().length == 0) {
            return true;
        }
        final ItemStack[] contents = craftingInventory.getContents();
        for (int length = contents.length, i = 0; i < length; ++i) {
            if (!rm.aL(contents[i])) {
                return false;
            }
        }
        return true;
    }
    
    protected boolean a(final FurnaceInventory furnaceInventory) {
        return rm.aL(furnaceInventory.getResult()) && rm.aL(furnaceInventory.getSmelting());
    }
    
    protected boolean bp(final Player player) {
        return nH.MD.contains((Object)player);
    }
    
    protected static void j(final Player player, final boolean b) {
        if (b) {
            nH.MD.add((Object)player);
        }
        else {
            nH.MD.remove((Object)player);
        }
    }
    
    protected void lb() {
        ms.a((PacketListener)this.MA);
        ms.a((PacketListener)this.MC);
        ms.a((PacketListener)this.MB);
        if (R.dZ) {
            this.MG = new fR((Plugin)this.My);
        }
        else if (R.ea || R.eb) {
            this.MH = new fS((Plugin)this.My, this);
        }
        else if (R.ec || R.ed) {
            this.MI = new fQ((Plugin)this.My, this);
        }
    }
    
    public void lc() {
        ms.b((PacketListener)this.MA);
        ms.b((PacketListener)this.MB);
        ms.b((PacketListener)this.MC);
        sf.a((Listener)this.MG);
        sf.a((Listener)this.MH);
        sf.a((Listener)this.MI);
        this.MJ.clear();
        this.MK.clear();
        sf.a((Listener)this);
    }
    
    public static void n(final PacketEvent packetEvent) {
        a(packetEvent.getPlayer(), (int)packetEvent.getPacket().getIntegers().read(0), packetEvent.getPacket().getModifier().read(1));
    }
    
    public static void a(final Player player, final NamespacedKey namespacedKey) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.AUTO_RECIPE);
        packet.getModifier().write(0, (Object)lW.kE().aX(player));
        packet.getMinecraftKeys().write(0, (Object)new MinecraftKey(namespacedKey.getNamespace(), namespacedKey.getKey()));
        ms.a(player, packet, false);
    }
    
    public static void a(final Player player, final int i, final Object o) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.AUTO_RECIPE);
        packet.getModifier().write(0, (Object)i);
        packet.getModifier().write(1, o);
        ms.a(player, packet, false);
    }
    
    @Deprecated
    public static void bq(final Player player) {
        c(player, G.k().bC.ir());
    }
    
    @Deprecated
    public static void c(final Player player, final List list) {
        final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.RECIPES);
        packet.getModifier().write(1, (Object)list);
        ms.a(player, packet, false);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final InventoryCloseEvent inventoryCloseEvent) {
        this.ME.remove(inventoryCloseEvent.getPlayer());
        this.MF.remove(inventoryCloseEvent.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void f(final PlayerQuitEvent playerQuitEvent) {
        this.MJ.remove(playerQuitEvent.getPlayer());
    }
    
    public abstract void ld();
    
    static {
        nH.Mx = "zzzfake_";
        nH.MD = (WeakList<Player>)WeakList.create((Class)Player.class);
    }
}
