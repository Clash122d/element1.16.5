// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util;

import com.google.common.hash.Hasher;
import java.io.InputStream;
import java.io.IOException;
import com.google.common.hash.Hashing;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import org.bukkit.ChatColor;
import java.io.File;
import org.apache.commons.lang.StringUtils;
import de.Keyle.MyPet.api.MyPetVersion;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.util.gson.Gson;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.api.Util;
import java.util.Optional;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Configuration;

public class Updater
{
    protected static Update latest;
    protected String plugin;
    protected Thread thread;
    
    public Updater(final String plugin) {
        this.plugin = plugin;
        Updater.latest = null;
    }
    
    public void update() {
        if (Configuration.Update.CHECK) {
            final Runnable updateRunner = () -> {
                final Optional<Update> update = this.check();
                if (update.isPresent()) {
                    Updater.latest = update.get();
                    this.notifyVersion();
                    if (Configuration.Update.DOWNLOAD) {
                        this.download();
                    }
                }
                else {
                    MyPetApi.getLogger().info("No Update available.");
                }
                return;
            };
            if (Configuration.Update.ASYNC) {
                new Thread(updateRunner).start();
            }
            else {
                updateRunner.run();
            }
        }
    }
    
    protected Optional<Update> check() {
        try {
            final String url = "https://api.github.com/repos/MyPetORG/MyPet/releases";
            final String content = Util.readUrlContent(url);
            final JsonArray resultArr = new Gson().fromJson(content, JsonArray.class);
            int i = 0;
            while (i < resultArr.size()) {
                final JsonObject release = (JsonObject)resultArr.get(i);
                if (release.has("prerelease") && release.get("prerelease").getAsBoolean() == MyPetVersion.isDevBuild()) {
                    final String rawVersion = release.get("name").getAsString();
                    final String[] split = rawVersion.split("-");
                    final int build = Integer.parseInt(split[split.length - 1].substring(1));
                    if (MyPetVersion.getBuild().isEmpty() || build <= Integer.parseInt(MyPetVersion.getBuild())) {
                        return Optional.empty();
                    }
                    if (!release.get("body").getAsString().contains(MyPetApi.getCompatUtil().getInternalVersion())) {
                        return Optional.empty();
                    }
                    String version = "";
                    for (int j = 0; j < split.length - 1; ++j) {
                        version += split[j];
                        if (j < split.length - 2) {
                            version += "-";
                        }
                    }
                    final String downloadURL = release.get("assets").getAsJsonArray().get(0).getAsJsonObject().get("browser_download_url").getAsString();
                    return Optional.of(new Update(version, build, downloadURL));
                }
                else {
                    ++i;
                }
            }
        }
        catch (final Exception ignored) {
            ignored.printStackTrace();
        }
        return Optional.empty();
    }
    
    private void notifyVersion() {
        String m = "#  A new ";
        m += (MyPetVersion.isDevBuild() ? "build" : "version");
        m = m + " is available: " + Updater.latest + " #";
        MyPetApi.getLogger().info(StringUtils.repeat("#", m.length()));
        MyPetApi.getLogger().info(m);
        MyPetApi.getLogger().info("#  https://github.com/MyPetORG/MyPet/releases" + StringUtils.repeat(" ", m.length() - 46) + "#");
        MyPetApi.getLogger().info(StringUtils.repeat("#", m.length()));
    }
    
    public void download() {
        File pluginFile;
        if (Configuration.Update.REPLACE_OLD) {
            pluginFile = new File(MyPetApi.getPlugin().getFile().getParentFile().getAbsolutePath(), "update/" + MyPetApi.getPlugin().getFile().getName());
        }
        else {
            pluginFile = new File(MyPetApi.getPlugin().getFile().getParentFile().getAbsolutePath(), "update/MyPet-" + Updater.latest.getVersion() + ".jar");
        }
        if (!pluginFile.getParentFile().exists()) {
            pluginFile.getParentFile().mkdirs();
        }
        final String finalUrl = Updater.latest.getDownloadURL();
        final Runnable downloadRunner = () -> {
            MyPetApi.getLogger().info(ChatColor.RED + "Start update download: " + ChatColor.RESET + Updater.latest);
            try {
                final URL website = new URL(finalUrl);
                final HttpURLConnection httpConn = (HttpURLConnection)website.openConnection();
                final int responseCode = httpConn.getResponseCode();
                if (responseCode != 200) {
                    httpConn.disconnect();
                    return;
                }
                else {
                    final InputStream inputStream = httpConn.getInputStream();
                    final FileOutputStream outputStream = new FileOutputStream(pluginFile);
                    final Hasher hasher = Hashing.sha256().newHasher();
                    final byte[] buffer = new byte[4096];
                    while (true) {
                        final int bytesRead = inputStream.read(buffer);
                        final Object o;
                        if (o != -1) {
                            outputStream.write(buffer, 0, bytesRead);
                            hasher.putBytes(buffer, 0, bytesRead);
                        }
                        else {
                            break;
                        }
                    }
                    outputStream.close();
                    inputStream.close();
                }
            }
            catch (final IOException e) {
                return;
            }
            final String message = "Finished update download.";
            String message2 = null;
            Label_0267_1: {
                if (!Configuration.Update.REPLACE_OLD) {
                    if (!MyPetApi.getPlugin().getFile().getName().equals("MyPet-" + Updater.latest.getVersion() + ".jar")) {
                        message2 = message + " The file was stored in the \"update\" folder.";
                        break Label_0267_1;
                    }
                }
                message2 = message + " The update will be loaded on the next server start.";
            }
            MyPetApi.getLogger().info(message2);
            return;
        };
        if (!Configuration.Update.ASYNC) {
            downloadRunner.run();
        }
        else {
            (this.thread = new Thread(downloadRunner)).start();
        }
    }
    
    public void waitForDownload() {
        if (Configuration.Update.ASYNC && this.thread != null && this.thread.isAlive()) {
            MyPetApi.getLogger().info("Wait for the update download to finish...");
            try {
                this.thread.join();
            }
            catch (final InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    public static Update getLatest() {
        return Updater.latest;
    }
    
    public static boolean isUpdateAvailable() {
        return Updater.latest != null;
    }
    
    static {
        Updater.latest = null;
    }
    
    public class Update
    {
        String version;
        int build;
        String downloadURL;
        
        public Update(final String version, final int build, final String downloadURL) {
            this.version = version;
            this.build = build;
            this.downloadURL = downloadURL;
        }
        
        public String getVersion() {
            return this.version;
        }
        
        public int getBuild() {
            return this.build;
        }
        
        public String getDownloadURL() {
            return this.downloadURL;
        }
        
        @Override
        public String toString() {
            return this.version + " #" + this.build;
        }
    }
}
