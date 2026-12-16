// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.security.MessageDigest;
import java.io.InputStream;
import java.net.URLConnection;
import java.net.ConnectException;
import org.bukkit.command.ConsoleCommandSender;
import lonelibs.dev.lone.fastnbt.nms.Version;
import java.net.UnknownHostException;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import java.text.MessageFormat;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import org.bukkit.event.player.PlayerJoinEvent;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.ProtocolLibrary;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import dev.lone.itemsadder.Main;
import dev.lone.LoneLibs.config.ConfigFile;
import org.bukkit.plugin.Plugin;

public abstract class qF
{
    static final String Sd;
    final Plugin Se;
    public final qf Sf;
    protected Boolean Sg;
    private final ConfigFile Sh;
    public boolean Si;
    public boolean Sj;
    public String Sk;
    protected String hash;
    
    public qF(final Plugin se, final qf sf) {
        this.Se = se;
        this.Sf = sf;
        this.Sh = new ConfigFile(se, Main.zY, true, "storage/cache/various/resourcepacks.yml", false);
    }
    
    public abstract String getName();
    
    public abstract void nJ();
    
    public abstract void a(final Runnable p0, final CommandSender p1);
    
    public void bz(final Player player) {
        ru.dT(" ");
        ru.dT(" ");
        ru.f((CommandSender)player, ChatColor.GREEN + "[Pack] Saved into " + ChatColor.AQUA + this.Sf.QN.ny());
    }
    
    public abstract String af(final boolean p0);
    
    public abstract void bA(final Player p0);
    
    public boolean k(final CommandSender commandSender) {
        return true;
    }
    
    public void bB(final Player player) {
        Bukkit.getServer().getScheduler().runTaskLaterAsynchronously(this.Se, () -> {
            if (player2 != null && player2.isOnline()) {
                this.bA(player2);
            }
        }, this.Sf.QK);
    }
    
    public int ow() {
        int n = 0;
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            this.bA((Player)iterator.next());
            ++n;
        }
        return n;
    }
    
    public boolean bC(final Player player) {
        if (!this.Sf.QN.Qy) {
            ru.n(player, Main.Ax.dR("resourcepack-not-ready"));
            return false;
        }
        if (this.ox()) {
            l((CommandSender)player);
            return false;
        }
        if (this.Sj) {
            ru.dU("[!] Resourcepack invalid url, can't apply to player: " + this.Sf.QO.af(true));
            ru.n(player, Main.Ax.dR("resourcepack-error"));
            return false;
        }
        return this.Sf.bu(player) != qh.SERVER_SENT;
    }
    
    protected void bD(final Player player) {
        final String af = this.af(true);
        if (iY.Gd) {
            mi.b(player, af, this.hash, this.Sf.QQ && !player.hasPermission("ia.resourcepack.bypasskick"), Main.Ax.c("resourcepack-popup-message", player));
        }
        else {
            final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Server.RESOURCE_PACK_SEND);
            packet.getStrings().write(0, (Object)af);
            packet.getStrings().write(1, (Object)"null");
            ms.a(player, packet);
        }
    }
    
    public boolean ox() {
        if (this.Sg == null) {
            final String af = this.af(false);
            this.Sg = (this.Sf.QO instanceof qP && (af == null || af.isEmpty()));
        }
        return this.Sg;
    }
    
    public boolean oy() {
        final String af = this.af(false);
        return af == null || af.isEmpty();
    }
    
    public void f(final PlayerJoinEvent playerJoinEvent) {
        if (playerJoinEvent.getPlayer().isOp() && (this.ox() || this.oy())) {
            rA.b(() -> {
                l((CommandSender)playerJoinEvent2.getPlayer());
                ru.dU("[Pack] No URL set. Please follow the hosting tutorial " + ChatColor.AQUA + "http://a.devs.beer/first-respack-hosting");
            }, 20L);
            return;
        }
        if (!G.k().ba.QP.Qm) {
            return;
        }
        if (this.Sf.QO.Sj) {
            ru.dU("[!] Resourcepack invalid url, can't apply to player: " + this.af(true));
            return;
        }
        if (!this.Sf.QN.Qy || this.Si) {
            ru.n(playerJoinEvent.getPlayer(), Main.Ax.dR("resourcepack-not-ready"));
            new qG(this, playerJoinEvent).runTaskTimerAsynchronously(Main.iV(), 0L, 5L);
        }
        else {
            this.bB(playerJoinEvent.getPlayer());
        }
    }
    
    public void oz() {
        try {
            if (Files.exists(this.Sf.QN.nv().toPath(), new LinkOption[0])) {
                this.Sf.QN.nB();
            }
        }
        catch (final Throwable t) {
            ru.a("[!] Error calculating local pack hash.", t);
        }
        this.oA();
    }
    
    boolean oA() {
        try {
            final String af = this.af(true);
            if (af == null) {
                return false;
            }
            if (af.equals(this.Sh.getString("last_url"))) {
                this.hash = this.Sh.getString("last_hash");
            }
            else {
                try {
                    this.ag(false);
                    this.hash = cy(af);
                    this.Sh.set("last_hash", (Object)this.hash);
                    this.Sh.set("last_url", (Object)af);
                    this.Sh.save();
                    return true;
                }
                catch (final Throwable t) {
                    ru.a(MessageFormat.format("Failed to calculate resourcepack hash form remote URL {0}.", af), t);
                    return false;
                }
            }
        }
        catch (final Throwable t2) {
            ru.a("Failed to read resourcepack hash from cache file.", t2);
        }
        return false;
    }
    
    void oB() {
        this.ag(true);
    }
    
    void ag(final boolean b) {
        final List sectionKeys = this.Sh.getSectionKeys("");
        final ConfigFile sh = this.Sh;
        Objects.requireNonNull(sh);
        sectionKeys.forEach(sh::remove);
        if (b) {
            this.Sh.save();
        }
    }
    
    void cw(final String s) {
        this.Sh.set("last_etag", (Object)s);
        this.Sh.save();
    }
    
    String oC() {
        return this.Sh.getString("last_etag");
    }
    
    String oD() {
        return this.Sh.getString("last_hash");
    }
    
    public static HttpURLConnection cx(final String spec) {
        final URL url = new URL(spec);
        final HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows; U; Windows NT 6.1; en-GB;     rv:1.9.2.13) Gecko/20101203 Firefox/3.6.13 (.NET CLR 3.5.30729)");
        try {
            if (an(httpURLConnection.getResponseCode())) {
                String headerField = httpURLConnection.getHeaderField("Location");
                if (headerField.startsWith("/")) {
                    headerField = url.getProtocol() + "://" + url.getAuthority() + headerField;
                }
                ru.dT("[Pack] Original request URL: '" + spec + "' redirected to: '" + headerField);
                return cx(headerField);
            }
        }
        catch (final Exception ex) {
            if (ex instanceof UnknownHostException) {
                ru.dU("[Pack] Can't connect to " + spec + ". Error: " + ex);
            }
            else {
                ex.printStackTrace();
            }
            return null;
        }
        return httpURLConnection;
    }
    
    public static boolean an(final int n) {
        return n != 200 && (n == 302 || n == 301 || n == 303);
    }
    
    public static void l(final CommandSender commandSender) {
        if (commandSender instanceof Player) {
            if (Version.isAtLeast(Version.v1_20_R1)) {
                m(commandSender);
            }
            else {
                try {
                    rL.o((Player)commandSender, "{pages:['[\"\",{\"text\":\"Thanks for buying ItemsAdder! \"},{\"text\":\"<3\",\"color\":\"dark_red\"},{\"text\":\"\\\\n\\\\nBefore using the plugin you have to \",\"color\":\"reset\"},{\"text\":\"finish installation\",\"bold\":true,\"underlined\":true,\"color\":\"dark_red\"},{\"text\":\" (it\\'s easy).\\\\n\\\\n\",\"color\":\"reset\"},{\"text\":\"Read how to do it here:\",\"color\":\"dark_green\"},{\"text\":\"\\\\n\",\"color\":\"reset\"},{\"text\":\"Click here: \",\"underlined\":true},{\"text\":\"> LINK <\",\"underlined\":true,\"color\":\"blue\",\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://a.devs.beer/ia-complete-install\"}}]'],title:\"itemsadder first use\",author:LoneDev}");
                }
                catch (final Throwable t) {
                    ru.a("Failed to show guide book to admin.", t);
                }
            }
        }
        m(commandSender);
    }
    
    private static void m(final CommandSender commandSender) {
        commandSender.sendMessage(" ");
        commandSender.sendMessage(" ");
        commandSender.sendMessage(ChatColor.YELLOW + "Welcome! Thanks for buying ItemsAdder! " + ChatColor.RED + "<3");
        commandSender.sendMessage(ChatColor.YELLOW + "Before using the plugin you have to finish installation (it's easy). Read the tutorial here: " + ChatColor.AQUA + "https://a.devs.beer/ia-complete-install");
        commandSender.sendMessage(ChatColor.GREEN + "Have fun! :D");
        commandSender.sendMessage(" ");
        commandSender.sendMessage(" ");
    }
    
    public static void n(final CommandSender commandSender) {
        p(commandSender);
    }
    
    public static void o(final CommandSender commandSender) {
        p(commandSender);
    }
    
    private static void p(final CommandSender commandSender) {
        if (commandSender instanceof ConsoleCommandSender) {
            ru.dU(qF.Sd);
        }
        else {
            ru.i(commandSender, qF.Sd);
        }
    }
    
    public static String cy(final String spec) {
        final URLConnection openConnection = new URL(spec).openConnection();
        openConnection.setConnectTimeout(15000);
        try (final InputStream inputStream = openConnection.getInputStream()) {
            return b(inputStream);
        }
        catch (final ConnectException ex) {
            ex.printStackTrace();
            Main.zY.error("Failed to calculate remote resourcepack hash!");
            Main.zY.warn("Resourcepack will be downloaded each time the player joins because of that.");
            Main.zY.warn("You can calculate your resourcepack file SHA-1 hash and put it into the file:" + G.k().ba.QO.Sh.getPartialFilePath());
            Main.zY.warn("Download it manually from your URL: " + spec);
            Main.zY.warn("Calculate it using this tool: https://a.devs.beer/calculate-pack-hash");
            ex.printStackTrace();
            return "null";
        }
    }
    
    public static String b(final InputStream inputStream) {
        final MessageDigest instance = MessageDigest.getInstance("SHA-1");
        final byte[] array = new byte[2048];
        int read;
        while ((read = inputStream.read(array)) != -1) {
            instance.update(array, 0, read);
        }
        final byte[] digest = instance.digest();
        final StringBuilder sb = new StringBuilder();
        final byte[] array2 = digest;
        for (int length = array2.length, i = 0; i < length; ++i) {
            final String hexString = Integer.toHexString(0xFF & array2[i]);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
    
    public static boolean cz(final String s) {
        return s.equals("application/zip") || s.equals("application/x-zip-compressed");
    }
    
    static {
        Sd = ChatColor.RED + "Warning: You have to run " + ChatColor.YELLOW + "/iazip" + ChatColor.RED + " command which will compress and upload the pack online automatically.\nPlease read the wiki for more information: " + ChatColor.AQUA + "https://a.devs.beer/ia-complete-install";
    }
}
