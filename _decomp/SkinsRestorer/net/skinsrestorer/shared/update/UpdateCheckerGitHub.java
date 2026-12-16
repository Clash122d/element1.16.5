// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.update;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.api.semver.SemanticVersion;
import net.skinsrestorer.shared.plugin.SRServerPlugin;
import net.skinsrestorer.builddata.BuildData;
import java.util.Optional;
import net.skinsrestorer.shared.connections.http.HttpResponse;
import net.skinsrestorer.api.exception.DataRequestException;
import java.io.IOException;
import java.util.function.Function;
import net.skinsrestorer.shared.update.model.GitHubAssetInfo;
import net.skinsrestorer.shared.exception.DataRequestExceptionShared;
import net.skinsrestorer.shared.update.model.GitHubReleaseInfo;
import java.util.Collections;
import net.skinsrestorer.shared.connections.http.HttpClient;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.log.SRLogger;
import java.net.URI;

public class UpdateCheckerGitHub
{
    private static final URI RELEASES_URL_LATEST;
    private static final String JAR_ASSET_NAME = "SkinsRestorer.jar";
    private static final String LOG_ROW = "§a----------------------------------------------";
    private final SRLogger logger;
    private final SRPlugin plugin;
    private final Injector injector;
    private final HttpClient httpClient;
    private boolean updateDownloaded;
    
    private static String getCheckerPluginVersion() {
        if (SRPlugin.isUnitTest()) {
            return System.getProperty("sr.check.version", "15.0.13");
        }
        return "15.0.13";
    }
    
    public void checkForUpdate(final UpdateCause cause, final UpdateDownloader downloader) {
        try {
            final HttpResponse response = this.httpClient.execute(UpdateCheckerGitHub.RELEASES_URL_LATEST, null, HttpClient.HttpType.JSON, this.plugin.getUserAgent(), HttpClient.HttpMethod.GET, Collections.emptyMap(), 90000);
            final GitHubReleaseInfo releaseInfo = response.getBodyAs(GitHubReleaseInfo.class);
            if (releaseInfo.getAssets() == null || releaseInfo.getAssets().isEmpty()) {
                throw new DataRequestExceptionShared("No release info found");
            }
            final Optional<String> jarAssetUrl = releaseInfo.getAssets().stream().filter(asset -> asset.getName().equals("SkinsRestorer.jar")).map((Function<? super Object, ? extends String>)GitHubAssetInfo::getBrowserDownloadUrl).findFirst();
            if (jarAssetUrl.isPresent() ^ true) {
                throw new DataRequestExceptionShared("No jar asset found in release");
            }
            if (this.isVersionNewer(getCheckerPluginVersion(), releaseInfo.getTagName())) {
                this.plugin.setOutdated();
                if (this.updateDownloaded) {
                    return;
                }
                final String downloadUrl = jarAssetUrl.get();
                this.printUpdateAvailable(cause, releaseInfo.getTagName(), downloadUrl, downloader != null);
                if (downloader != null && downloader.downloadUpdate(downloadUrl)) {
                    this.updateDownloaded = true;
                }
            }
            else {
                if (cause == UpdateCause.SCHEDULED) {
                    return;
                }
                this.printUpToDate(cause);
            }
        }
        catch (final IOException | DataRequestException e) {
            this.logger.warning("Failed to get release info from api.github.com. \n If this message is repeated a lot, please see https://skinsrestorer.net/firewall");
            this.logger.debug(e);
        }
    }
    
    public void printUpToDate(final UpdateCause cause) {
        this.printHeader(cause);
        this.logger.info("§b    Version: §a15.0.13");
        this.logger.info("§b    Commit: §a" + (Object)BuildData.COMMIT_SHORT);
        if (cause == UpdateCause.NO_NETWORK) {
            this.logger.info("§c    No network connection available!");
        }
        else {
            this.logger.info("§a    This is the latest version!");
        }
        this.printFooter();
    }
    
    public void printUpdateAvailable(final UpdateCause cause, final String newVersion, final String downloadUrl, final boolean updateDownloader) {
        this.printHeader(cause);
        this.logger.info("§b    Version: §c15.0.13");
        this.logger.info("§b    Commit: §c" + (Object)BuildData.COMMIT_SHORT);
        if (updateDownloader) {
            this.logger.info("§b    A new version (§a" + (Object)newVersion + "§b) is available! Downloading update...");
        }
        else {
            this.logger.info("§b    A new version (§a" + (Object)newVersion + "§b) is available!");
            this.logger.info("§e    " + (Object)downloadUrl);
        }
        this.printFooter();
    }
    
    private void printHeader(final UpdateCause cause) {
        this.logger.info("§a----------------------------------------------");
        this.logger.info("§a    +==================+");
        this.logger.info("§a    |   SkinsRestorer  |");
        if (cause.isError()) {
            this.logger.info("§a    |------------------|");
            this.logger.info("§a    |    §cError Mode§a    |");
        }
        else {
            final SRServerPlugin serverPlugin = this.injector.getIfAvailable(SRServerPlugin.class);
            if (serverPlugin != null) {
                if (serverPlugin.isProxyMode()) {
                    this.logger.info("§a    |------------------|");
                    this.logger.info("§a    |    §eProxy Mode§a    |");
                }
                else {
                    this.logger.info("§a    |------------------|");
                    this.logger.info("§a    |  §9§n§lStandalone Mode§r§a |");
                }
            }
        }
        this.logger.info("§a    +==================+");
        this.logger.info("§a----------------------------------------------");
    }
    
    private void printFooter() {
        this.logger.info("§a----------------------------------------------");
    }
    
    public boolean isVersionNewer(final String currentVersion, final String newVersion) {
        return SemanticVersion.fromString(newVersion).isNewerThan(SemanticVersion.fromString(currentVersion));
    }
    
    @Inject
    public UpdateCheckerGitHub(final SRLogger logger, final SRPlugin plugin, final Injector injector, final HttpClient httpClient) {
        this.logger = logger;
        this.plugin = plugin;
        this.injector = injector;
        this.httpClient = httpClient;
    }
    
    static {
        RELEASES_URL_LATEST = URI.create("https://api.github.com/repos/SkinsRestorer/SkinsRestorer/releases/latest");
    }
}
