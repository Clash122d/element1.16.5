// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import java.net.HttpURLConnection;
import java.io.FileNotFoundException;
import java.util.Date;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import dev.lone.itemsadder.Main;
import org.bukkit.plugin.Plugin;

public class qJ extends qF
{
    public qJ(final Plugin plugin, final qf qf) {
        super(plugin, qf);
    }
    
    @Override
    public String getName() {
        return "external";
    }
    
    @Override
    public void nJ() {
    }
    
    @Override
    public String af(final boolean b) {
        String s = Main.Aw.cM("resource-pack.hosting.external-host.url");
        if (s == null || s.isEmpty()) {
            return null;
        }
        if (s.endsWith("dl=0")) {
            s = s.replace("dl=0", "raw=1");
        }
        else if (s.endsWith("dl=1")) {
            s = s.replace("dl=1", "raw=1");
        }
        if (!s.startsWith("http://") && !s.startsWith("https://")) {
            s = "http://" + s;
        }
        if (b && this.Sf.QO.Sk != null) {
            return s + "#" + this.Sf.QO.Sk;
        }
        return s;
    }
    
    @Override
    public void bA(final Player player) {
        if (!this.bC(player)) {
            return;
        }
        if (this.Sf.QO.oy()) {
            qF.o((CommandSender)player);
            return;
        }
        this.bD(player);
    }
    
    @Override
    public void bz(final Player player) {
        ru.dT(ChatColor.GREEN + "[Pack] pack.zip successfully compressed: " + ChatColor.AQUA + G.ac);
        ru.dT(ChatColor.GREEN + "[Pack] Follow this tutorial before asking for support: " + ChatColor.AQUA + "https://itemsadder.devs.beer/plugin-usage/resourcepack-hosting/resourcepack-on-dropbox");
    }
    
    @Override
    public void a(final Runnable runnable, final CommandSender commandSender) {
        this.Sg = null;
        if (this.ox()) {
            qF.l(commandSender);
            return;
        }
        final String af = this.af(false);
        if (af == null || af.isEmpty()) {
            ru.f(commandSender, ChatColor.RED + "[Pack] No URL set. Please upload your pack and set the 'url' in config.yml");
            this.Sj = true;
            return;
        }
        ru.f(commandSender, ChatColor.AQUA + "[Pack] Checking resourcepack url: " + this.af(true));
        rA.a(bukkitRunnable -> {
            if (!this.Si) {
                try {
                    this.Si = true;
                    qF.cx(s);
                    final HttpURLConnection httpURLConnection;
                    if (httpURLConnection != null) {
                        httpURLConnection.getLastModified();
                        final long i;
                        final String anObject;
                        if (i == 0L) {
                            httpURLConnection.getHeaderField("etag");
                            ru.f(commandSender2, ChatColor.AQUA + "[Pack] ETag: " + anObject);
                        }
                        else {
                            Long.toString(i);
                            ru.f(commandSender2, ChatColor.AQUA + "[Pack] LastEdit: " + rL.a(new Date(i)));
                        }
                        this.oC();
                        this.oD();
                        final String s3;
                        final String hash;
                        if (s3 != null && hash != null && s3.equals(anObject)) {
                            ru.f(commandSender2, ChatColor.GREEN + "[Pack] URL should be valid. Remote file didn't change. Skipped hash calculation.");
                            this.hash = hash;
                            httpURLConnection.disconnect();
                            this.Sj = false;
                            bukkitRunnable.cancel();
                            this.Si = false;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            return;
                        }
                        else {
                            this.cw(anObject);
                            httpURLConnection.getContentType();
                            final String s4;
                            if (R.de) {
                                ru.f(commandSender2, ChatColor.YELLOW + "[Pack] Skipped file type checking, this may cause resourcepack apply loop and other issues if the file is not valid. DON'T ASK FOR SUPPORT!");
                                this.Sj = false;
                            }
                            else {
                                qF.cz(s4);
                                final boolean b;
                                if (!b) {
                                    ru.f(commandSender2, ChatColor.RED + "[Pack] URL is not a zip file (" + this.getName() + "). Type: " + s4 + " URL: " + s2);
                                }
                                if (!this.Sj) {
                                    this.Sj = !b;
                                }
                            }
                            this.Sk = Long.toString(i);
                            if (i == 0L) {
                                this.Sk = httpURLConnection.getHeaderField("etag");
                            }
                            this.hash = qF.b(httpURLConnection.getInputStream());
                            httpURLConnection.disconnect();
                            if (this.Sj) {
                                ru.f(commandSender2, ChatColor.RED + "[Pack] URL is not valid (" + this.getName() + "). Type: " + s4 + " URL: " + s2);
                            }
                            else {
                                ru.f(commandSender2, ChatColor.GREEN + "[Pack] URL is valid (" + this.getName() + "). URL: " + s2);
                            }
                        }
                    }
                    else {
                        this.Sj = true;
                    }
                }
                catch (final FileNotFoundException ex) {
                    ru.f(commandSender2, ChatColor.RED + "[Pack] No resourcepack found in this URL. It was probably deleted. URL: " + s2);
                    ex.printStackTrace();
                    this.Sj = true;
                }
                catch (final Exception ex2) {
                    ru.f(commandSender2, ChatColor.RED + "[Pack] URL is not valid. Please check config.yml. URL: " + s2);
                    ex2.printStackTrace();
                    this.Sj = true;
                }
                bukkitRunnable.cancel();
                this.Si = false;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (!this.Sj) {
                    this.oB();
                }
            }
        }, 0L, 10L);
    }
    
    @Override
    public void oz() {
        this.Sf.QN.b((byte[])null);
        this.oA();
    }
}
