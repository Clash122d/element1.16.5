// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.update;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.nio.file.attribute.FileAttribute;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.Arrays;
import net.skinsrestorer.shared.utils.SRHelpers;
import java.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import net.skinsrestorer.shared.exception.UpdateException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import java.nio.file.Path;
import net.skinsrestorer.bukkit.utils.PluginJarProvider;
import org.bukkit.Server;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.update.UpdateDownloader;

public class UpdateDownloaderGithub implements UpdateDownloader
{
    private final SRPlugin plugin;
    private final SRLogger logger;
    private final Server server;
    private final PluginJarProvider jarProvider;
    
    private void download(final String downloadUrl, final Path targetFile) throws UpdateException {
        try {
            final HttpsURLConnection connection = (HttpsURLConnection)new URL(downloadUrl).openConnection();
            connection.setRequestProperty("User-Agent", this.plugin.getUserAgent());
            if (connection.getResponseCode() != 200) {
                throw new UpdateException("Download returned status code " + connection.getResponseCode());
            }
            byte[] fileData;
            try (final InputStream is = connection.getInputStream()) {
                if (is == null) {
                    throw new IOException("Failed to open input stream");
                }
                final ByteArrayOutputStream byteData = new ByteArrayOutputStream();
                final byte[] buffer = new byte[4096];
                int read;
                while ((read = is.read(buffer)) != -1) {
                    byteData.write(buffer, 0, read);
                }
                fileData = byteData.toByteArray();
                final String hash = connection.getHeaderField("content-md5");
                if (hash != null && !Arrays.equals(Base64.getDecoder().decode(hash), SRHelpers.md5(fileData))) {
                    throw new UpdateException("Downloaded file is corrupted");
                }
                if (hash == null) {
                    this.logger.warning("[GitHubUpdate] MD5 header not found, cannot verify integrity");
                }
                else {
                    this.logger.debug("[GitHubUpdate] MD5 hash successfully verified");
                }
            }
            Files.write(targetFile, fileData, new OpenOption[0]);
        }
        catch (final IOException e) {
            throw new UpdateException("Download failed", e);
        }
    }
    
    @Override
    public boolean downloadUpdate(final String downloadUrl) {
        final Path pluginFile = this.jarProvider.get();
        final Path updateFolder = this.server.getUpdateFolderFile().toPath();
        try {
            Files.createDirectories(updateFolder, (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final IOException e) {
            this.logger.warning("[GitHubUpdate] Could not create update folder", e);
            return false;
        }
        final Path updateFile = updateFolder.resolve(pluginFile.getFileName());
        this.logger.info("[GitHubUpdate] Downloading update...");
        try {
            final long start = System.currentTimeMillis();
            this.download(downloadUrl, updateFile);
            this.logger.info(String.format("[GitHubUpdate] Downloaded update in %dms", System.currentTimeMillis() - start));
            this.logger.info(String.format("[GitHubUpdate] Update saved as %s", updateFile.getFileName()));
            this.logger.info("[GitHubUpdate] The update will be loaded on the next server restart");
        }
        catch (final UpdateException e2) {
            this.logger.warning("[GitHubUpdate] Could not download update", e2);
            return false;
        }
        return true;
    }
    
    @Inject
    public UpdateDownloaderGithub(final SRPlugin plugin, final SRLogger logger, final Server server, final PluginJarProvider jarProvider) {
        this.plugin = plugin;
        this.logger = logger;
        this.server = server;
        this.jarProvider = jarProvider;
    }
}
