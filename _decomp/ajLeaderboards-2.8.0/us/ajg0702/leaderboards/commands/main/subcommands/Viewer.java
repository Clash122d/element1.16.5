// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.main.subcommands;

import java.io.OutputStream;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.net.HttpURLConnection;
import us.ajg0702.leaderboards.Debug;
import java.net.MalformedURLException;
import java.util.logging.Level;
import java.net.URL;
import us.ajg0702.leaderboards.libs.kyori.adventure.audience.Audience;
import org.bukkit.Bukkit;
import java.util.List;
import us.ajg0702.leaderboards.commands.base.CommandSender;
import java.util.Collections;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import us.ajg0702.leaderboards.commands.base.SubCommand;

public class Viewer extends SubCommand
{
    private final LeaderboardPlugin plugin;
    
    public Viewer(final LeaderboardPlugin plugin) {
        super("viewer", Collections.singletonList("webviewer"), null, "Export all board data to be viewed in the Web Viewer");
        this.plugin = plugin;
    }
    
    @Override
    public List<String> autoComplete(final CommandSender sender, final String[] args) {
        return Collections.emptyList();
    }
    
    @Override
    public void execute(final CommandSender sender, final String[] args, final String label) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)this.plugin, () -> {
            final JsonObject obj = this.plugin.getExporter().export(sender);
            if (obj == null) {
                sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.fail", new String[0]));
            }
            else {
                final String data = obj.toString();
                sender.sendMessage(this.plugin.getMessages().getComponent("commands.viewer.uploading", new String[0]));
                final String link = this.plugin.getAConfig().getString("bytebin-link");
                URL url;
                try {
                    url = new URL(link);
                }
                catch (final MalformedURLException e) {
                    this.plugin.getLogger().log(Level.SEVERE, "An error occurred while exporting to viewer:", e);
                    sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.fail", new String[0]));
                    return;
                }
                Debug.info("Uploading export to " + link);
                try {
                    final HttpURLConnection con = (HttpURLConnection)url.openConnection();
                    con.setRequestMethod("POST");
                    con.setRequestProperty("User-Agent", "AJLB-exporter/" + this.plugin.getDescription().getVersion());
                    con.setRequestProperty("Content-Type", "application/json");
                    con.setDoOutput(true);
                    try (final OutputStream os = con.getOutputStream()) {
                        final byte[] input = data.getBytes(StandardCharsets.UTF_8);
                        os.write(input, 0, input.length);
                    }
                    new BufferedReader(new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8));
                    final BufferedReader bufferedReader;
                    final BufferedReader br = bufferedReader;
                    try {
                        final StringBuilder response = new StringBuilder();
                        while (true) {
                            final String responseLine = br.readLine();
                            final Object o;
                            if (o != null) {
                                response.append(responseLine.trim());
                            }
                            else {
                                break;
                            }
                        }
                        final JsonObject responseJson = (JsonObject)new Gson().fromJson(response.toString(), (Class)JsonObject.class);
                        final String webLink = this.plugin.getAConfig().getString("web-link").replace("{code}", responseJson.get("key").getAsString());
                        sender.sendMessage(this.plugin.getMessages().getComponent("commands.viewer.success", "URL:" + webLink));
                        br.close();
                    }
                    catch (final Throwable t2) {
                        try {
                            br.close();
                        }
                        catch (final Throwable exception2) {
                            t2.addSuppressed(exception2);
                        }
                        throw t2;
                    }
                }
                catch (final IOException e2) {
                    this.plugin.getLogger().log(Level.SEVERE, "An error occurred while exporting to viewer:", e2);
                    sender.sendMessage(this.plugin.getMessages().getComponent("commands.export.fail", new String[0]));
                }
            }
        });
    }
}
