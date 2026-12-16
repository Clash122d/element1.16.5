// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.net.HttpURLConnection;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.io.FileInputStream;
import org.bukkit.boss.BossBar;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import java.io.IOException;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class qR extends qQ
{
    private static final String Sz = "\r\n";
    private final rd SA;
    
    public qR(final qH qh) {
        super("https://catbox.moe/user/api.php");
        this.SA = qh.Sp;
    }
    
    @Override
    public String a(final qd qd, final Player player) {
        final String ei = T.eI;
        if (ei == null || ei.length() < 10) {
            ru.dU(" ");
            ru.dU(ChatColor.RED + "[Pack] Can't upload the resourcepack.");
            ru.dU(ChatColor.RED + "[Pack] Please specify a userhash for Catbox. Read more here: https://a.devs.beer/catbox-userhash");
            ru.dU(" ");
            return null;
        }
        this.Sy = true;
        final List<String> cw = this.SA.cW("previous_files_names");
        if (!cw.isEmpty()) {
            ru.dT(ChatColor.AQUA + "[Pack] Deleting old resourcepacks...");
            try {
                qT.a(ei, cw);
            }
            catch (final IOException ex) {
                ru.f((CommandSender)player, ChatColor.RED + "[Pack] Can't delete old resourcepacks of " + this.Sx + ". Error: " + ex);
            }
        }
        ru.dT(ChatColor.AQUA + "[Pack] Uploading resourcepack...");
        BossBar bossBar;
        if (player == null) {
            bossBar = null;
        }
        else {
            bossBar = Bukkit.createBossBar("Uploading...", BarColor.GREEN, BarStyle.SEGMENTED_6, new BarFlag[0]);
            bossBar.setProgress(0.0);
            bossBar.addPlayer(player);
        }
        try {
            final String a = qU.a(ei, qd.nv(), null);
            if (a == null) {
                ru.dT("Pack URL is null.");
                return null;
            }
            cw.add(a.replace(this.Sx, ""));
            this.SA.c("previous_files_names", cw);
            this.SA.fT();
            if (player != null) {
                ru.n(player, ChatColor.GREEN + "[Pack] Finished uploading resourcepack: " + a);
            }
            ru.dT(ChatColor.GREEN + "[Pack] Finished uploading resourcepack: " + a);
            return a;
        }
        catch (final Throwable t) {
            ru.f((CommandSender)player, ChatColor.RED + "[Pack] Can't upload the resourcepack automatically to " + this.Sx + ". Error: " + t);
            return null;
        }
        finally {
            this.Sy = false;
            if (bossBar != null) {
                bossBar.removeAll();
            }
        }
    }
    
    public String b(final qd qd, final Player player) {
        this.Sy = true;
        String s = null;
        URLConnection urlConnection = null;
        OutputStream outputStream = null;
        final InputStream inputStream = null;
        BossBar bossBar = null;
        try {
            final FileInputStream fileInputStream = new FileInputStream(qd.nv());
            urlConnection = new URL(this.Sx).openConnection();
            urlConnection.setDoOutput(true);
            urlConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows; U; Windows NT 6.1; en-GB;     rv:1.9.2.13) Gecko/20101203 Firefox/3.6.13 (.NET CLR 3.5.30729)");
            final byte[] array = new byte[fileInputStream.available()];
            fileInputStream.read(array);
            final String s2 = "-----------------------------1337133713371337\r\n" + "Content-Disposition: form-data; name=\"pack\"; filename=\"pack.zip\"\r\n" + "Content-Type: application/x-zip-compressed\r\n" + "\r\n";
            final String s3 = "\r\n-----------------------------1337133713371337--\r\n";
            urlConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=---------------------------1337133713371337");
            urlConnection.setRequestProperty("Content-Length", String.valueOf(s2.length() + s3.length() + array.length));
            outputStream = urlConnection.getOutputStream();
            outputStream.write(s2.getBytes());
            if (player != null) {
                bossBar = Bukkit.createBossBar("Uploading...", BarColor.GREEN, BarStyle.SEGMENTED_6, new BarFlag[0]);
                bossBar.setProgress(0.0);
                bossBar.addPlayer(player);
            }
            ru.dT(ChatColor.AQUA + "[Pack] Uploading resourcepack...");
            int i = 0;
            int len = 1024;
            do {
                System.out.println("write:" + i + " / " + array.length);
                if (i + len > array.length) {
                    len = array.length - i;
                }
                outputStream.write(array, i, len);
                i += len;
                if (player != null) {
                    bossBar.setTitle(rL.b(i) + " / " + rL.b(array.length));
                    bossBar.setProgress((double)(i / (float)array.length));
                }
            } while (i < array.length);
            if (player != null) {
                bossBar.setProgress(1.0);
                bossBar.setTitle(rL.b(i) + " / " + rL.b(array.length) + " - checking URL...");
            }
            System.out.println("written:" + i);
            outputStream.write(s3.getBytes());
            outputStream.flush();
            final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (line.contains("https://files.catbox.moe/")) {
                    s = line;
                    break;
                }
                System.out.println(line);
            }
            bufferedReader.close();
            if (player != null) {
                ru.n(player, ChatColor.GREEN + "[Pack] Finished uploading resourcepack: " + s);
            }
            ru.dT(ChatColor.GREEN + "[Pack] Finished uploading resourcepack: " + s);
        }
        catch (final Exception ex) {
            ru.f((CommandSender)player, ChatColor.RED + "[Pack] Can't upload the resourcepack automatically to " + this.Sx + ". Error: " + ex);
            this.Sy = false;
            s = null;
            try {
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (urlConnection != null) {
                    ((HttpURLConnection)urlConnection).disconnect();
                }
            }
            catch (final Exception ex2) {
                ex2.printStackTrace();
            }
        }
        finally {
            try {
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (urlConnection != null) {
                    ((HttpURLConnection)urlConnection).disconnect();
                }
            }
            catch (final Exception ex3) {
                ex3.printStackTrace();
            }
        }
        if (bossBar != null) {
            bossBar.removeAll();
        }
        this.Sy = false;
        return s;
    }
}
