// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.scheduler.BukkitRunnable;
import lonelibs.net.kyori.adventure.text.Component;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.server.BroadcastMessageEvent;
import org.bukkit.event.server.ServerCommandEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import dev.lone.itemsadder.a;
import org.bukkit.command.Command;
import dev.lone.LoneLibs.p;
import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;
import org.apache.commons.lang.StringUtils;
import org.bukkit.permissions.Permissible;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.CommandSender;
import dev.lone.itemsadder.Core.OtherPlugins.Vault.GenericVault;
import dev.lone.itemsadder.Core.OtherPlugins.Vault.GenericVaultManager;
import com.comphenix.protocol.events.PacketContainer;
import java.util.Iterator;
import org.bukkit.scoreboard.Team;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.injector.GamePhase;
import com.comphenix.protocol.events.PacketAdapter;
import com.google.gson.JsonSyntaxException;
import dev.lone.LoneLibs.chat.Comp;
import org.bukkit.event.Listener;
import dev.lone.LoneLibs.nbt.nbtapi.utils.MinecraftVersion;
import dev.lone.itemsadder.Main;
import java.util.Collections;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import java.util.Map;
import com.comphenix.protocol.events.PacketListener;
import java.util.regex.Pattern;
import java.util.Collection;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class hF implements U, CommandExecutor, TabCompleter
{
    private static boolean Db;
    private static boolean Dc;
    private static boolean Dd;
    public static boolean De;
    public static String Df;
    private final G Dg;
    private final Collection<aS> Dh;
    public static final Pattern Di;
    private final PacketListener Dj;
    private final Map<String, String> Dk;
    private final Map<String, String> Dl;
    private final Map<String, String> Dm;
    private final Map<String, String> Dn;
    
    public hF(final Plugin plugin, final G dg, final hx hx) {
        this.Dk = Collections.synchronizedMap(new HashMap<String, String>());
        this.Dl = Collections.synchronizedMap(new HashMap<String, String>());
        this.Dm = Collections.synchronizedMap(new HashMap<String, String>());
        this.Dn = Collections.synchronizedMap(new HashMap<String, String>());
        this.Dg = dg;
        this.Dh = dg.aT.ki.values();
        Main.bs("iaimage").setTabCompleter((TabCompleter)this);
        hF.Dd = Main.Aw.cP("font_images.scoreboard-teams.enabled");
        hF.Dc = Main.Aw.cP("font_images.player-display-name.enabled");
        hF.Db = Main.Aw.cP("font_images.vault-prefix-suffix.enabled");
        hF.De = Main.Aw.cP("font_images.chat.add-hover-suggestion");
        hF.Df = Main.Ax.dR("font-image-chat-hover");
        if (MinecraftVersion.getVersion().getVersionId() <= MinecraftVersion.MC1_15_R1.getVersionId()) {
            new hJ(plugin).register();
        }
        sf.a((Listener)this, plugin);
        if (R.dL) {
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R3)) {
                hx.b(packetEvent -> hH.a(packetEvent.getPacket(), hF.De, hF.Df));
            }
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_19_R1)) {
                hx.a(packetEvent2 -> {
                    packetEvent2.getPacket();
                    final PacketContainer packetContainer;
                    final String s = (String)packetContainer.getStrings().readSafely(0);
                    if (s != null) {
                        try {
                            packetContainer.getStrings().write(0, (Object)Comp.componentToJson(hH.a(Comp.jsonToComponent(s), hF.De, hF.Df)));
                        }
                        catch (final JsonSyntaxException ex) {
                            if (R.eH) {
                                Main.zY.warn("Failed to handle system chat message packet.");
                                Main.zY.warn("(you can disable this message in config.yml 'debug.issues.log_font_image_replace_json_syntax_exception')");
                                ex.printStackTrace();
                            }
                        }
                    }
                    if (iV.FI) {
                        hI.a(0, packetEvent2, hF.De, hF.Df);
                    }
                    else {
                        hH.a(packetContainer, hF.De, hF.Df);
                    }
                    return;
                });
            }
            else {
                hx.a(packetEvent3 -> hH.a(packetEvent3.getPacket(), hF.De, hF.Df), packetEvent4 -> {
                    if (iV.FG) {
                        hI.a(1, packetEvent4, hF.De, hF.Df);
                    }
                    else {
                        hH.b(packetEvent4.getPacket(), hF.De, hF.Df);
                    }
                    return;
                });
            }
        }
        ms.a(this.Dj = (PacketListener)new hG(this, PacketAdapter.params().plugin(plugin).serverSide().optionAsync().gamePhase(GamePhase.PLAYING).types(new PacketType[] { PacketType$Play$Server.OPEN_WINDOW }).listenerPriority(ListenerPriority.HIGH)));
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            this.p((Player)iterator.next());
            rA.d(() -> this.ax(player));
        }
        if (hF.Dc) {
            rA.b(p0 -> {
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator4;
                while (iterator4.hasNext()) {
                    this.ay(iterator4.next());
                }
                return;
            }, 20L, Main.Aw.cN("font_images.player-display-name.update-every-ticks"));
        }
        if (hF.Db) {
            rA.b(p0 -> {
                Bukkit.getOnlinePlayers().iterator();
                final Iterator iterator5;
                while (iterator5.hasNext()) {
                    this.az(iterator5.next());
                }
                return;
            }, 20L, Main.Aw.cN("font_images.vault-prefix-suffix.update-every-ticks"));
        }
        if (hF.Dd) {
            rA.b(p0 -> {
                Bukkit.getScoreboardManager().getMainScoreboard().getTeams().iterator();
                final Iterator iterator6;
                while (iterator6.hasNext()) {
                    final Team team = iterator6.next();
                    team.setDisplayName(replaceFontImages(team.getDisplayName()));
                    team.setPrefix(replaceFontImages(team.getPrefix()));
                    team.setSuffix(replaceFontImages(team.getSuffix()));
                }
                return;
            }, 20L, Main.Aw.cN("font_images.scoreboard-teams.update-every-ticks"));
        }
        final Iterator iterator2 = Bukkit.getOnlinePlayers().iterator();
        while (iterator2.hasNext()) {
            mW.kN().b((Player)iterator2.next(), G.k().aT.kh);
        }
        if (R.dw) {
            final Iterator iterator3 = Bukkit.getOnlinePlayers().iterator();
            while (iterator3.hasNext()) {
                this.g((Player)iterator3.next(), false);
            }
        }
    }
    
    @Override
    public void unregister() {
        super.unregister();
        ms.b(this.Dj);
    }
    
    private void ax(final Player player) {
        this.ay(player);
        this.az(player);
    }
    
    private void ay(final Player player) {
        if (hF.Dc) {
            if (this.aB(player)) {
                player.setDisplayName(replaceFontImages(player.getDisplayName()));
            }
            if (this.aC(player)) {
                player.setPlayerListName(replaceFontImages(player.getPlayerListName()));
            }
        }
    }
    
    private void az(final Player player) {
        if (hF.Db) {
            if (!GenericVaultManager.hasHooked()) {
                return;
            }
            if (GenericVaultManager.vaultHook != null) {
                if (this.a(player, GenericVaultManager.vaultHook)) {
                    GenericVaultManager.vaultHook.setPlayerPrefix(player, replaceFontImages(GenericVaultManager.vaultHook.getPlayerPrefix(player)));
                }
                if (this.b(player, GenericVaultManager.vaultHook)) {
                    GenericVaultManager.vaultHook.setPlayerSuffix(player, replaceFontImages(GenericVaultManager.vaultHook.getPlayerSuffix(player)));
                }
            }
            if (GenericVaultManager.pexHook != null) {
                if (this.a(player, GenericVaultManager.pexHook)) {
                    GenericVaultManager.pexHook.setPlayerPrefix(player, replaceFontImages(GenericVaultManager.pexHook.getPlayerPrefix(player)));
                }
                if (this.b(player, GenericVaultManager.pexHook)) {
                    GenericVaultManager.pexHook.setPlayerSuffix(player, replaceFontImages(GenericVaultManager.pexHook.getPlayerSuffix(player)));
                }
            }
        }
    }
    
    private List<String> a(final CommandSender commandSender, final String[] array) {
        final ArrayList list = new ArrayList();
        if (array[array.length - 1].isEmpty()) {
            for (final aS as : this.Dh) {
                if (as.di() && commandSender.hasPermission(as.dk())) {
                    list.add(as.r(false));
                }
            }
        }
        else {
            for (final aS as2 : this.Dh) {
                if (as2.di() && as2.getId().contains(array[array.length - 1]) && commandSender.hasPermission(as2.dk())) {
                    list.add(as2.r(false));
                }
            }
        }
        return list;
    }
    
    public static String a(final Permissible permissible, final String s) {
        return a(permissible, s, true);
    }
    
    public static String a(final Permissible permissible, String input, final boolean b) {
        final Matcher matcher = hF.Di.matcher(input);
        while (matcher.find()) {
            final String group = matcher.group();
            final aS am = G.k().aT.am(group);
            if (am == null) {
                final String ao = G.k().aT.ao(group);
                if (ao == null) {
                    continue;
                }
                input = StringUtils.replace(input, group, ao);
            }
            else {
                if (!permissible.hasPermission(am.dk())) {
                    continue;
                }
                if (b) {
                    input = input.replace((CharSequence)group, ChatColor.WHITE + am.r(false) + ChatColor.RESET);
                }
                else {
                    input = StringUtils.replace(input, group, am.r(false));
                }
            }
        }
        return input;
    }
    
    public static String replaceFontImages(String input) {
        final Matcher matcher = hF.Di.matcher(input);
        while (matcher.find()) {
            final String group = matcher.group();
            final aS am = G.k().aT.am(group);
            if (am == null) {
                final String ao = G.k().aT.ao(group);
                if (ao == null) {
                    continue;
                }
                input = StringUtils.replace(input, group, ao);
            }
            else {
                input = StringUtils.replace(input, group, ChatColor.WHITE + am.r(false) + ChatColor.RESET);
            }
        }
        return input;
    }
    
    public static boolean bE(final String input) {
        return hF.Di.matcher(input).find();
    }
    
    public static String h(final Player player, String replace) {
        final Matcher matcher = hF.Di.matcher(replace);
        while (matcher.find()) {
            final String group = matcher.group();
            final aS am = G.k().aT.am(group);
            if (am == null) {
                continue;
            }
            if (player.hasPermission(am.dk())) {
                continue;
            }
            replace = StringUtils.replace(replace, group, StringUtils.replace(group, ":", " "));
        }
        return replace;
    }
    
    public String i(final Player player, final String s) {
        return this.a(player, s, true);
    }
    
    public String a(final Player player, final String s, final boolean b) {
        final StringBuilder sb = new StringBuilder();
        try {
            for (int length = s.length(), i = 0; i < length; ++i) {
                final aS a = this.Dg.aT.a(s, i);
                if (a != null) {
                    if (player.hasPermission(a.dk())) {
                        sb.append(b ? a.dl() : "#");
                        if (a.dm()) {
                            ++i;
                        }
                    }
                }
                else {
                    sb.append(s.charAt(i));
                }
            }
        }
        catch (final Exception ex) {}
        return sb.toString();
    }
    
    public String b(final Player player, final String s, final boolean b) {
        final StringBuilder sb = new StringBuilder();
        try {
            for (int length = s.length(), i = 0; i < length; ++i) {
                final aS a = this.Dg.aT.a(s, i);
                if (a != null) {
                    if (!player.hasPermission(a.dk())) {
                        sb.append(a.getId());
                    }
                    else {
                        if (b) {
                            sb.append(a.dg());
                        }
                        else {
                            sb.append(a.dl());
                        }
                        if (a.dm()) {
                            ++i;
                        }
                    }
                }
                else {
                    sb.append(s.charAt(i));
                }
            }
        }
        catch (final Exception ex) {}
        return sb.toString();
    }
    
    public static void y(final eL el) {
        eL.a(el, a -> {
            p.point((Object)false);
            final p<Boolean> p;
            a = hH.a(a, p);
            return new eP(a, (boolean)p.v);
        });
    }
    
    private void aA(final Player player) {
        this.g(player, true);
    }
    
    private void g(final Player player, final boolean b) {
        if (b) {
            mW.kN().b(player, G.k().aT.kh);
        }
        final ArrayList list = new ArrayList();
        final Iterator<Map.Entry<String, aS>> iterator = G.k().aT.ki.entrySet().iterator();
        while (iterator.hasNext()) {
            final aS as = ((Map.Entry<K, aS>)iterator.next()).getValue();
            if (!as.di()) {
                continue;
            }
            if (!player.hasPermission(as.dk())) {
                continue;
            }
            list.add(as.dl());
        }
        if (list.size() > 0) {
            mW.kN().a(player, list);
        }
    }
    
    private boolean a(final Player player, final GenericVault genericVault) {
        final String s = this.Dm.get(player.getName());
        return s != null && !s.equals(genericVault.getPlayerPrefix(player));
    }
    
    private boolean b(final Player player, final GenericVault genericVault) {
        final String s = this.Dn.get(player.getName());
        return s != null && !s.equals(genericVault.getPlayerSuffix(player));
    }
    
    public boolean aB(final Player player) {
        final String s = this.Dk.get(player.getName());
        return s != null && !s.equals(player.getDisplayName());
    }
    
    private boolean aC(final Player player) {
        final String s = this.Dl.get(player.getName());
        return s != null && !s.equals(player.getPlayerListName());
    }
    
    private void p(final Player player) {
        this.Dk.put(player.getName(), player.getDisplayName());
        this.Dl.put(player.getName(), player.getPlayerListName());
        if (GenericVaultManager.vaultHook != null) {
            this.Dm.put(player.getName(), GenericVaultManager.vaultHook.getPlayerPrefix(player));
            this.Dn.put(player.getName(), GenericVaultManager.vaultHook.getPlayerSuffix(player));
        }
        if (GenericVaultManager.pexHook != null) {
            this.Dm.put(player.getName(), GenericVaultManager.pexHook.getPlayerPrefix(player));
            this.Dn.put(player.getName(), GenericVaultManager.pexHook.getPlayerSuffix(player));
        }
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (a.a(commandSender, "ia.user.image.hints")) {
            return this.a(commandSender, array);
        }
        return null;
    }
    
    public boolean onCommand(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        if (!a.a(commandSender, "ia.user.image.gui")) {
            return true;
        }
        if (array.length > 0) {
            return true;
        }
        new hE().au((Player)commandSender);
        return true;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    void e(final PlayerJoinEvent playerJoinEvent) {
        final Player player = playerJoinEvent.getPlayer();
        if (player.hasMetadata("NPC")) {
            return;
        }
        this.p(player);
        this.ax(player);
        if (R.dw) {
            this.aA(player);
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    void a(final AsyncPlayerChatEvent asyncPlayerChatEvent) {
        rA.d(() -> {
            this.ay(asyncPlayerChatEvent2.getPlayer());
            this.az(asyncPlayerChatEvent2.getPlayer());
            return;
        });
        asyncPlayerChatEvent.setMessage(this.b(asyncPlayerChatEvent.getPlayer(), asyncPlayerChatEvent.getMessage(), true));
        asyncPlayerChatEvent.setMessage(h(asyncPlayerChatEvent.getPlayer(), asyncPlayerChatEvent.getMessage()));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        if (!Main.Aw.cP("font_images.command.enabled")) {
            return;
        }
        if (!playerCommandPreprocessEvent.getMessage().startsWith("/")) {
            return;
        }
        playerCommandPreprocessEvent.setMessage(this.i(playerCommandPreprocessEvent.getPlayer(), playerCommandPreprocessEvent.getMessage()));
        playerCommandPreprocessEvent.setMessage(h(playerCommandPreprocessEvent.getPlayer(), playerCommandPreprocessEvent.getMessage()));
        if (!playerCommandPreprocessEvent.getPlayer().hasPermission("ia.user.image.command")) {
            return;
        }
        final Iterator<String> iterator = Main.Aw.cW("font_images.command.excluded").iterator();
        while (iterator.hasNext()) {
            if (playerCommandPreprocessEvent.getMessage().startsWith("/" + (String)iterator.next())) {
                return;
            }
        }
        playerCommandPreprocessEvent.setMessage(a((Permissible)playerCommandPreprocessEvent.getPlayer(), playerCommandPreprocessEvent.getMessage()));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final ServerCommandEvent serverCommandEvent) {
        if (!Main.Aw.cP("font_images.command.commandblocks")) {
            return;
        }
        final Iterator<String> iterator = Main.Aw.cW("font_images.command.excluded").iterator();
        while (iterator.hasNext()) {
            if (serverCommandEvent.getCommand().startsWith(iterator.next())) {
                return;
            }
        }
        serverCommandEvent.setCommand(a((Permissible)serverCommandEvent.getSender(), serverCommandEvent.getCommand()));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final BroadcastMessageEvent broadcastMessageEvent) {
        if (iV.FG) {
            broadcastMessageEvent.message(hI.a(broadcastMessageEvent.message()));
        }
        else {
            broadcastMessageEvent.setMessage(replaceFontImages(broadcastMessageEvent.getMessage()));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final SignChangeEvent signChangeEvent) {
        if (!Main.Aw.cP("font_images.sign.enabled")) {
            return;
        }
        for (int i = 0; i < signChangeEvent.getLines().length; ++i) {
            signChangeEvent.setLine(i, this.a(signChangeEvent.getPlayer(), signChangeEvent.getLine(i), false));
        }
        if (!signChangeEvent.getPlayer().hasPermission("ia.user.image.sign")) {
            return;
        }
        for (int j = 0; j < signChangeEvent.getLines().length; ++j) {
            signChangeEvent.setLine(j, a((Permissible)signChangeEvent.getPlayer(), signChangeEvent.getLine(j)));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void b(final PlayerEditBookEvent playerEditBookEvent) {
        G.k().bU.b(playerEditBookEvent);
        if (!Main.Aw.cP("font_images.book.enabled")) {
            return;
        }
        final boolean hasPermission = playerEditBookEvent.getPlayer().hasPermission("ia.user.image.book");
        final BookMeta newBookMeta = playerEditBookEvent.getNewBookMeta();
        final ArrayList pages = new ArrayList();
        for (int i = 0; i < newBookMeta.getPages().size(); ++i) {
            pages.add(i, this.a(playerEditBookEvent.getPlayer(), (String)newBookMeta.getPages().get(i), false));
            if (hasPermission) {
                pages.set(i, a((Permissible)playerEditBookEvent.getPlayer(), (String)pages.get(i)));
            }
        }
        newBookMeta.setPages((List)pages);
        playerEditBookEvent.setNewBookMeta(newBookMeta);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    private void h(final InventoryClickEvent inventoryClickEvent) {
        if (!(inventoryClickEvent.getWhoClicked() instanceof Player)) {
            return;
        }
        if (!(inventoryClickEvent.getInventory() instanceof AnvilInventory)) {
            return;
        }
        if (inventoryClickEvent.getCurrentItem() == null || inventoryClickEvent.getCurrentItem().getType() == Material.AIR) {
            return;
        }
        final boolean hasPermission = inventoryClickEvent.getWhoClicked().hasPermission("ia.user.image.anvil");
        final ItemStack currentItem = inventoryClickEvent.getCurrentItem();
        final InventoryView view = inventoryClickEvent.getView();
        final int rawSlot = inventoryClickEvent.getRawSlot();
        if (rawSlot != view.convertSlot(rawSlot)) {
            return;
        }
        if (rawSlot == 2) {
            final ItemMeta itemMeta = currentItem.getItemMeta();
            itemMeta.setDisplayName(this.i((Player)inventoryClickEvent.getWhoClicked(), currentItem.getItemMeta().getDisplayName()));
            if (hasPermission) {
                itemMeta.setDisplayName(a((Permissible)inventoryClickEvent.getWhoClicked(), currentItem.getItemMeta().getDisplayName(), false));
            }
            if (ChatColor.stripColor(itemMeta.getDisplayName()).isEmpty()) {
                final eL c = G.k().c(currentItem);
                if (c != null) {
                    itemMeta.setDisplayName(c.getDisplayName());
                }
            }
            currentItem.setItemMeta(itemMeta);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void c(final PlayerTeleportEvent playerTeleportEvent) {
        if (playerTeleportEvent.getPlayer().hasMetadata("NPC")) {
            return;
        }
        this.ay(playerTeleportEvent.getPlayer());
        this.az(playerTeleportEvent.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final PlayerDeathEvent playerDeathEvent) {
        if (playerDeathEvent.getEntity().hasMetadata("NPC")) {
            return;
        }
        this.ay(playerDeathEvent.getEntity());
        this.az(playerDeathEvent.getEntity());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final PlayerRespawnEvent playerRespawnEvent) {
        if (playerRespawnEvent.getPlayer().hasMetadata("NPC")) {
            return;
        }
        this.ay(playerRespawnEvent.getPlayer());
        this.az(playerRespawnEvent.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final PlayerQuitEvent playerQuitEvent) {
        if (playerQuitEvent.getPlayer().hasMetadata("NPC")) {
            return;
        }
        this.Dk.remove(playerQuitEvent.getPlayer().getName());
        this.Dl.remove(playerQuitEvent.getPlayer().getName());
        this.Dm.remove(playerQuitEvent.getPlayer().getName());
        this.Dn.remove(playerQuitEvent.getPlayer().getName());
    }
    
    static {
        Di = Pattern.compile(":([a-z_\\-0-9]+):", 2);
    }
}
