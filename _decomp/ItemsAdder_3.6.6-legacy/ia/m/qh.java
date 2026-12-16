// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.player.PlayerJoinEvent;
import java.net.HttpURLConnection;
import java.util.Date;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import java.io.File;
import org.bukkit.plugin.Plugin;

public abstract class qH extends qF
{
    private final Object Sn;
    private qQ So;
    public final rd Sp;
    private final String Sq;
    private qN Sr;
    private boolean Ss;
    public boolean St;
    public boolean Su;
    
    public qH(final Plugin plugin, final String sq, final qf qf, final Object sn, final String s) {
        super(plugin, qf);
        this.Su = false;
        this.Sp = new rd(plugin, true, "storage" + File.separator + "cache" + File.separator + "various" + File.separator + s + ".yml", false, false, false, (Character)null);
        this.Sn = sn;
        this.Sq = sq;
        if (!(this.Ss = this.Sp.a("accepted-privacy", false))) {
            this.Sr = new qN(plugin, this);
        }
    }
    
    public void a(final qQ so) {
        this.So = so;
    }
    
    @Override
    public String getName() {
        return this.Sq;
    }
    
    @Override
    public void nJ() {
        if (this.Sr != null) {
            this.Sr.nJ();
        }
    }
    
    @Override
    public boolean k(final CommandSender commandSender) {
        if (this.Ss) {
            return true;
        }
        this.St = true;
        this.c((CommandSender)Bukkit.getConsoleSender(), true);
        if (commandSender instanceof Player) {
            this.bG((Player)commandSender);
        }
        return false;
    }
    
    @Override
    public void bA(final Player player) {
        if (!this.Ss) {
            qF.n((CommandSender)player);
            return;
        }
        if (!this.bC(player)) {
            return;
        }
        if (this.oy()) {
            qF.n((CommandSender)player);
            return;
        }
        this.bD(player);
    }
    
    @Override
    public String af(final boolean b) {
        String b2 = this.Sp.B("pack_url", null);
        if (b2 == null || b2.isEmpty()) {
            return null;
        }
        if (!b2.startsWith("http://") && !b2.startsWith("https://")) {
            b2 = "http://" + b2;
        }
        if (b && this.Sk != null) {
            return b2 + "#" + this.Sk;
        }
        return b2;
    }
    
    @Override
    public void bz(final Player player) {
        if (!this.Ss) {
            this.c((CommandSender)player, false);
            return;
        }
        ru.dT(ChatColor.GREEN + "[Pack] Resource pack successfully compressed. Uploading...");
        this.bF(player);
    }
    
    @Override
    public void a(final Runnable runnable, final CommandSender commandSender) {
        this.Sg = null;
        if (this.So.oF()) {
            return;
        }
        if (!this.Ss) {
            return;
        }
        if (this.ox()) {
            qF.l(commandSender);
            return;
        }
        this.hash = this.Sf.QN.nA();
        this.af(false);
        final String af = this.af(true);
        if (af == null || af.isEmpty()) {
            if (!this.Su) {
                qF.n(commandSender);
            }
            this.Sj = true;
            if (runnable != null) {
                runnable.run();
            }
        }
        else {
            rA.a(bukkitRunnable -> {
                if (!this.Si) {
                    try {
                        this.Si = true;
                        qF.cx(s);
                        final HttpURLConnection httpURLConnection;
                        if (httpURLConnection != null) {
                            httpURLConnection.getContentType();
                            httpURLConnection.getLastModified();
                            final String s3;
                            if (!this.Sj) {
                                this.Sj = !qF.cz(s3);
                            }
                            final long n;
                            this.Sk = Long.toString(n);
                            if (n == 0L) {
                                this.Sk = httpURLConnection.getHeaderField("etag");
                            }
                            httpURLConnection.disconnect();
                            if (n != 0L) {
                                final String s4 = ", LastEdit: " + rL.a(new Date(n));
                            }
                            else {
                                final String s4 = "";
                            }
                            if (this.Sj) {
                                final String s5;
                                ru.f(commandSender2, ChatColor.RED + "[Pack] Resourcepack URL is not valid, not a zip file (" + this.getName() + "). Type: " + s3 + s5 + " URL: " + s2);
                            }
                            else {
                                final String s5;
                                ru.f(commandSender2, ChatColor.GREEN + "[Pack] Resourcepack URL is valid (" + this.getName() + ")" + s5 + ". URL: " + s2);
                            }
                        }
                        else {
                            this.Sj = true;
                        }
                    }
                    catch (final Exception ex) {
                        ru.f(commandSender2, ChatColor.RED + "[Pack] Resourcepack URL is not valid. Please check config.yml. URL: " + s2);
                        this.Sj = true;
                        ex.printStackTrace();
                    }
                    bukkitRunnable.cancel();
                    this.Si = false;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, 0L, 10L);
        }
    }
    
    @Override
    public void f(final PlayerJoinEvent playerJoinEvent) {
        if (!this.Ss) {
            return;
        }
        super.f(playerJoinEvent);
    }
    
    public void b(final CommandSender commandSender, final boolean b) {
        it.Dy = false;
        ik.Dy = false;
        this.St = false;
        this.Ss = b;
        this.Sp.c("accepted-privacy", b);
        this.Sp.fT();
        this.Sp.reload();
        if (b) {
            ru.i(commandSender, ChatColor.GREEN + "You accepted the privacy policy!\n" + ChatColor.GRAY + "Now compressing and uploading the pack...");
            it.a(commandSender, iv.ALL);
        }
        else {
            ru.i(commandSender, ChatColor.RED + "You declined the privacy policy!\n" + ChatColor.GRAY + "Please accept it or open config.yml of ItemsAdder and decide another hosting method.");
        }
    }
    
    private void c(final CommandSender commandSender, final boolean b) {
        if (b) {
            ru.i(commandSender, "" + ChatColor.RED);
            ru.i(commandSender, "" + ChatColor.RED);
            ru.i(commandSender, "" + ChatColor.RED);
            ru.i(commandSender, "" + ChatColor.RED);
        }
        ru.i(commandSender, ChatColor.YELLOW + "You have to accept the privacy policy!");
        ru.i(commandSender, ChatColor.YELLOW + "Click here to read: " + ChatColor.AQUA + this.Sn);
        ru.i(commandSender, ChatColor.YELLOW + "Then use " + ChatColor.AQUA + "/acceptprivacy" + ChatColor.YELLOW + " command to accept.");
        ru.i(commandSender, ChatColor.YELLOW + "Open config.yml of ItemsAdder and disable " + this.getName() + ", then use /iareload to decline.");
        if (b) {
            ru.i(commandSender, "" + ChatColor.RED);
            ru.i(commandSender, "" + ChatColor.RED);
            ru.i(commandSender, "" + ChatColor.RED);
            ru.i(commandSender, "" + ChatColor.RED);
        }
    }
    
    private void bF(final Player player) {
        final String a = this.So.a(this.Sf.QN, player);
        if (a != null) {
            this.Sp.c("pack_url", a);
            this.Sp.fT();
            this.Sp.reload();
        }
        this.Su = (a == null);
    }
    
    private void bG(final Player player) {
        rL.o(player, "{pages:['[\"\",{\"text\":\"To use the automatic upload you have to accept the \",\"color\":\"gold\"},{\"text\":\"privacy policy.\",\"color\":\"dark_aqua\"},{\"text\":\"\\\\n\\\\n\",\"color\":\"reset\"},{\"text\":\"  \",\"color\":\"gold\"},{\"text\":\"Click here to\",\"underlined\":true,\"color\":\"blue\",\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://ploudos.com/privacypolicy/\"}},{\"text\":\" read it\",\"underlined\":true,\"color\":\"blue\"},{\"text\":\"\\\\n\\\\n\\\\n\\\\n   \",\"color\":\"reset\"},{\"text\":\"ACCEPT\",\"underlined\":true,\"color\":\"dark_green\",\"clickEvent\":{\"action\":\"run_command\",\"value\":\"/acceptprivacy\"}},{\"text\":\"   \",\"color\":\"reset\"},{\"text\":\"DECLINE\",\"underlined\":true,\"color\":\"dark_red\",\"clickEvent\":{\"action\":\"run_command\",\"value\":\"/declineprivacy\"}}]'],title:Book,author:\"http://minecraft.tools/\"}");
    }
}
