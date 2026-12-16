// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketEvent;
import lonelibs.dev.lone.fastnbt.nms.nbt.NCompound;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Iterator;
import org.bukkit.inventory.meta.BookMeta;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import lonelibs.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import java.util.ArrayList;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.block.Sign;
import lonelibs.net.kyori.adventure.text.Component;
import dev.lone.LoneLibs.nbt.nbtapi.NBTTileEntity;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import dev.lone.LoneLibs.p;
import java.util.regex.Matcher;
import org.apache.commons.lang.StringUtils;
import org.bukkit.permissions.Permissible;
import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;
import dev.lone.LoneLibs.chat.Comp;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import java.util.regex.Pattern;

public class hK implements U
{
    public static final Pattern Dq;
    public static final Pattern Dr;
    public static final Pattern Ds;
    public static final Pattern Dt;
    public static final Pattern Du;
    
    public hK(final Plugin plugin, final hx hx) {
        sf.a((Listener)this, plugin);
        if (R.dM) {
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R3)) {
                hx.b(packetEvent -> hL.b(packetEvent.getPacket()));
            }
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R1)) {
                hx.a(packetEvent2 -> {
                    packetEvent2.getPacket();
                    final PacketContainer packetContainer;
                    if (iV.FG) {
                        hM.d(packetContainer);
                    }
                    final String s = (String)packetContainer.getStrings().readSafely(0);
                    if (s != null) {
                        packetContainer.getStrings().write(0, (Object)Comp.componentToJson(hL.g(Comp.jsonToComponent(s))));
                    }
                });
            }
            else {
                hx.a(packetEvent3 -> hL.b(packetEvent3.getPacket()), packetEvent4 -> {
                    if (iV.FG) {
                        hM.c(packetEvent4.getPacket());
                    }
                    else {
                        hL.a(packetEvent4.getPacket());
                    }
                });
            }
        }
    }
    
    @Override
    public void unregister() {
        super.unregister();
    }
    
    public static String j(final Player player, String s) {
        s = a((Permissible)player, s, hK.Dq, "<r", "ia.user.text_effect.use.r");
        s = a((Permissible)player, s, hK.Dr, "<w", "ia.user.text_effect.use.w");
        s = a((Permissible)player, s, hK.Ds, "<rw", "ia.user.text_effect.use.rw");
        s = a((Permissible)player, s, hK.Dt, "<j", "ia.user.text_effect.use.j");
        s = a((Permissible)player, s, hK.Du, "<rj", "ia.user.text_effect.use.rj");
        return s;
    }
    
    public static String a(final Permissible permissible, String replace, final Pattern pattern, final String target, final String s) {
        final Matcher matcher = pattern.matcher(replace);
        while (matcher.find()) {
            final String group = matcher.group();
            if (!permissible.hasPermission(s)) {
                replace = StringUtils.replace(replace, group, matcher.group(1).replace(target, ""));
            }
        }
        return replace;
    }
    
    public static void y(final eL el) {
        eL.a(el, a -> {
            p.point((Object)false);
            final p<Boolean> p;
            a = hL.a(null, a, p);
            return new eP(a, (boolean)p.v);
        });
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    void a(final AsyncPlayerChatEvent asyncPlayerChatEvent) {
        if (!R.dM) {
            return;
        }
        asyncPlayerChatEvent.setMessage(j(asyncPlayerChatEvent.getPlayer(), asyncPlayerChatEvent.getMessage()));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        if (!R.dM) {
            return;
        }
        if (!playerCommandPreprocessEvent.getMessage().startsWith("/")) {
            return;
        }
        playerCommandPreprocessEvent.setMessage(j(playerCommandPreprocessEvent.getPlayer(), playerCommandPreprocessEvent.getMessage()));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final SignChangeEvent signChangeEvent3) {
        if (!R.dN) {
            return;
        }
        if (!signChangeEvent3.getPlayer().hasPermission("ia.user.text_effect.sign")) {
            return;
        }
        rA.b(() -> {
            signChangeEvent3.getLines();
            final NBTTileEntity nbtTileEntity = new NBTTileEntity(signChangeEvent2.getBlock().getState());
            int i = 0;
            while (i < array.length) {
                final String s = array[i];
                if (s != null) {
                    nbtTileEntity.setString("Text" + (i + 1), Comp.componentToJson(hL.a((Permissible)signChangeEvent2.getPlayer(), (Component)Component.text(s))));
                    ((Sign)signChangeEvent2.getBlock().getState()).update(true, true);
                }
                ++i;
            }
        }, 2L);
    }
    
    public void b(final PlayerEditBookEvent playerEditBookEvent) {
        if (!R.dO) {
            return;
        }
        if (!playerEditBookEvent.getPlayer().hasPermission("ia.user.text_effect.book")) {
            return;
        }
        final BookMeta newBookMeta = playerEditBookEvent.getNewBookMeta();
        final ArrayList list = new ArrayList();
        for (int i = 0; i < newBookMeta.getPages().size(); ++i) {
            list.add(i, hL.a((Permissible)playerEditBookEvent.getPlayer(), (Component)Component.text((String)newBookMeta.getPages().get(i))));
        }
        final ArrayList list2 = new ArrayList();
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            list2.add(BukkitComponentSerializer.gson().serialize((Component)iterator.next()));
        }
        final ItemStack itemStack = new ItemStack(Material.WRITTEN_BOOK);
        itemStack.setItemMeta((ItemMeta)newBookMeta);
        final String json = G.W.toJson((Object)list2);
        final NItem nItem = new NItem(itemStack);
        nItem.merge("{pages: " + json);
        playerEditBookEvent.setNewBookMeta((BookMeta)nItem.getItem().getItemMeta());
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    private void h(final InventoryClickEvent inventoryClickEvent) {
        if (!R.dP) {
            return;
        }
        if (!(inventoryClickEvent.getWhoClicked() instanceof Player)) {
            return;
        }
        if (!(inventoryClickEvent.getInventory() instanceof AnvilInventory)) {
            return;
        }
        if (inventoryClickEvent.getCurrentItem() == null || inventoryClickEvent.getCurrentItem().getType() == Material.AIR) {
            return;
        }
        if (!inventoryClickEvent.getWhoClicked().hasPermission("ia.user.text_effect.anvil")) {
            return;
        }
        final ItemStack currentItem = inventoryClickEvent.getCurrentItem();
        final InventoryView view = inventoryClickEvent.getView();
        final int rawSlot = inventoryClickEvent.getRawSlot();
        if (rawSlot != view.convertSlot(rawSlot)) {
            return;
        }
        if (rawSlot == 2) {
            final NItem nItem = new NItem(currentItem);
            if (nItem.hasKey("display") && nItem.getCompound("display").hasKey("Name")) {
                final NCompound compound = nItem.getCompound("display");
                compound.setString("Name", Comp.componentToJson(hL.a((Permissible)inventoryClickEvent.getWhoClicked(), Comp.jsonToComponent(compound.getString("Name")))));
                nItem.save();
            }
        }
    }
    
    static {
        Dq = Pattern.compile("<r (.*?)>", 2);
        Dr = Pattern.compile("<w (.*?)>", 2);
        Ds = Pattern.compile("<rw (.*?)>", 2);
        Dt = Pattern.compile("<j (.*?)>", 2);
        Du = Pattern.compile("<rj (.*?)>", 2);
    }
}
