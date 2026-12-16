// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.updatecheck;

import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.CommandSource;
import java.text.MessageFormat;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.IOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import com.earth2me.essentials.Essentials;

public final class UpdateChecker
{
    private static final String REPO = "EssentialsX/Essentials";
    private static final String BRANCH = "2.x";
    private static final String LATEST_RELEASE_URL = "https://api.github.com/repos/EssentialsX/Essentials/releases/latest";
    private static final String LATEST_RELEASE_PROXY_URL = "https://webapi.essentialsx.net/api/v1/github/essx-v2/releases/latest";
    private static final String DISTANCE_URL = "https://api.github.com/repos/EssentialsX/Essentials/compare/{0}...{1}";
    private static final String DISTANCE_PROXY_URL = "https://webapi.essentialsx.net/api/v1/github/essx-v2/compare/{0}/{1}";
    private final Essentials ess;
    private final String versionIdentifier;
    private final String versionBranch;
    private final boolean devBuild;
    private long lastFetchTime;
    private CompletableFuture<RemoteVersion> pendingDevFuture;
    private CompletableFuture<RemoteVersion> pendingReleaseFuture;
    private String latestRelease;
    private RemoteVersion cachedDev;
    private RemoteVersion cachedRelease;
    
    public UpdateChecker(final Essentials ess) {
        this.lastFetchTime = 0L;
        this.latestRelease = null;
        this.cachedDev = null;
        this.cachedRelease = null;
        String identifier = "INVALID";
        String branch = "INVALID";
        boolean dev = false;
        final InputStream inputStream = UpdateChecker.class.getClassLoader().getResourceAsStream("release");
        if (inputStream != null) {
            final List<String> versionStr = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).lines().collect((Collector<? super String, ?, List<String>>)Collectors.toList());
            if (versionStr.size() == 2) {
                if (versionStr.get(0).matches("\\d+\\.\\d+\\.\\d+-(?:dev|rc|beta|alpha)\\+\\d+-[0-9a-f]{7,40}")) {
                    identifier = versionStr.get(0).split("-")[2];
                    dev = true;
                }
                else {
                    identifier = versionStr.get(0);
                }
                branch = versionStr.get(1);
            }
        }
        this.ess = ess;
        this.versionIdentifier = identifier;
        this.versionBranch = branch;
        this.devBuild = dev;
    }
    
    public boolean isDevBuild() {
        return this.devBuild;
    }
    
    public CompletableFuture<RemoteVersion> fetchLatestDev() {
        if (this.cachedDev != null && System.currentTimeMillis() - this.lastFetchTime <= 1800000L) {
            return CompletableFuture.completedFuture(this.cachedDev);
        }
        if (this.pendingDevFuture != null) {
            return this.pendingDevFuture;
        }
        this.pendingDevFuture = new CompletableFuture<RemoteVersion>();
        this.ess.runTaskAsynchronously(() -> {
            final CompletableFuture<RemoteVersion> pendingDevFuture = this.pendingDevFuture;
            this.fetchDistance("2.x", this.getVersionIdentifier());
            final RemoteVersion cachedDev;
            pendingDevFuture.complete(this.cachedDev = cachedDev);
            this.pendingDevFuture = null;
            this.lastFetchTime = System.currentTimeMillis();
            return;
        });
        return this.pendingDevFuture;
    }
    
    public CompletableFuture<RemoteVersion> fetchLatestRelease() {
        if (this.cachedRelease != null && System.currentTimeMillis() - this.lastFetchTime <= 1800000L) {
            return CompletableFuture.completedFuture(this.cachedRelease);
        }
        if (this.pendingReleaseFuture != null) {
            return this.pendingReleaseFuture;
        }
        this.pendingReleaseFuture = new CompletableFuture<RemoteVersion>();
        this.ess.runTaskAsynchronously(() -> {
            try {
                final HttpURLConnection connection = this.tryRequestWithFallback("https://api.github.com/repos/EssentialsX/Essentials/releases/latest", "https://webapi.essentialsx.net/api/v1/github/essx-v2/releases/latest");
                if (connection.getResponseCode() == 404) {
                    final CompletableFuture<RemoteVersion> pendingReleaseFuture = this.pendingReleaseFuture;
                    final RemoteVersion cachedRelease = new RemoteVersion(BranchStatus.UNKNOWN);
                    pendingReleaseFuture.complete(this.cachedRelease = cachedRelease);
                }
                else if (connection.getResponseCode() == 500 || connection.getResponseCode() == 403) {
                    this.pendingReleaseFuture.complete(new RemoteVersion(BranchStatus.ERROR));
                }
                else {
                    try {
                        new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                        final BufferedReader bufferedReader;
                        try (final BufferedReader reader = bufferedReader) {
                            this.latestRelease = ((JsonObject)new Gson().fromJson((Reader)reader, (Class)JsonObject.class)).get("tag_name").getAsString();
                            final CompletableFuture<RemoteVersion> pendingReleaseFuture2 = this.pendingReleaseFuture;
                            this.fetchDistance(this.latestRelease, this.getVersionIdentifier());
                            final RemoteVersion cachedRelease2;
                            pendingReleaseFuture2.complete(this.cachedRelease = cachedRelease2);
                        }
                    }
                    catch (final JsonSyntaxException | NumberFormatException e) {
                        e.printStackTrace();
                        this.pendingReleaseFuture.complete(new RemoteVersion(BranchStatus.ERROR));
                    }
                }
            }
            catch (final IOException e2) {
                e2.printStackTrace();
                this.pendingReleaseFuture.complete(new RemoteVersion(BranchStatus.ERROR));
            }
            this.pendingReleaseFuture = null;
            this.lastFetchTime = System.currentTimeMillis();
            return;
        });
        return this.pendingReleaseFuture;
    }
    
    public String getVersionIdentifier() {
        return this.versionIdentifier;
    }
    
    public String getVersionBranch() {
        return this.versionBranch;
    }
    
    public String getBuildInfo() {
        return "id:'" + this.getVersionIdentifier() + "' branch:'" + this.getVersionBranch() + "' isDev:" + this.isDevBuild();
    }
    
    public String getLatestRelease() {
        return this.latestRelease;
    }
    
    private HttpURLConnection tryRequestWithFallback(final String githubUrl, final String fallbackUrl) throws IOException {
        HttpURLConnection connection = (HttpURLConnection)new URL(githubUrl).openConnection();
        try {
            connection.connect();
            if (connection.getResponseCode() != 500 && connection.getResponseCode() != 403) {
                return connection;
            }
        }
        catch (final IOException ex) {}
        connection = (HttpURLConnection)new URL(fallbackUrl).openConnection();
        connection.connect();
        return connection;
    }
    
    private RemoteVersion tryProcessDistance(final HttpURLConnection connection) throws IOException {
        try {
            final BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
            try {
                final JsonObject obj = (JsonObject)new Gson().fromJson((Reader)reader, (Class)JsonObject.class);
                final String asString = obj.get("status").getAsString();
                switch (asString) {
                    case "identical": {
                        final RemoteVersion remoteVersion = new RemoteVersion(BranchStatus.IDENTICAL, 0);
                        reader.close();
                        return remoteVersion;
                    }
                    case "ahead": {
                        final RemoteVersion remoteVersion2 = new RemoteVersion(BranchStatus.AHEAD, 0);
                        reader.close();
                        return remoteVersion2;
                    }
                    case "behind": {
                        final RemoteVersion remoteVersion3 = new RemoteVersion(BranchStatus.BEHIND, obj.get("behind_by").getAsInt());
                        reader.close();
                        return remoteVersion3;
                    }
                    case "diverged": {
                        final RemoteVersion remoteVersion4 = new RemoteVersion(BranchStatus.DIVERGED, obj.get("behind_by").getAsInt());
                        reader.close();
                        return remoteVersion4;
                    }
                    default: {
                        final RemoteVersion remoteVersion5 = new RemoteVersion(BranchStatus.UNKNOWN);
                        reader.close();
                        return remoteVersion5;
                    }
                }
            }
            catch (final Throwable t) {
                try {
                    reader.close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
                throw t;
            }
        }
        catch (final JsonSyntaxException | NumberFormatException e) {
            e.printStackTrace();
            return new RemoteVersion(BranchStatus.ERROR);
        }
    }
    
    private RemoteVersion fetchDistance(final String head, final String hash) {
        try {
            final HttpURLConnection connection = this.tryRequestWithFallback(MessageFormat.format("https://api.github.com/repos/EssentialsX/Essentials/compare/{0}...{1}", head, hash), MessageFormat.format("https://webapi.essentialsx.net/api/v1/github/essx-v2/compare/{0}/{1}", head, hash));
            if (connection.getResponseCode() == 404) {
                return new RemoteVersion(BranchStatus.UNKNOWN);
            }
            if (connection.getResponseCode() == 500 || connection.getResponseCode() == 403) {
                return new RemoteVersion(BranchStatus.ERROR);
            }
            return this.tryProcessDistance(connection);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return new RemoteVersion(BranchStatus.ERROR);
        }
    }
    
    public Component[] getVersionMessages(final boolean sendLatestMessage, final boolean verboseErrors, final CommandSource source) {
        if (!this.ess.getSettings().isUpdateCheckEnabled()) {
            return new Component[] { source.tlComponent("versionCheckDisabled", new Object[0]) };
        }
        if (this.isDevBuild()) {
            final RemoteVersion latestDev = this.fetchLatestDev().join();
            switch (latestDev.getBranchStatus().ordinal()) {
                case 0: {
                    return sendLatestMessage ? new Component[] { source.tlComponent("versionDevLatest", new Object[0]) } : new Component[0];
                }
                case 2: {
                    return new Component[] { source.tlComponent("versionDevBehind", latestDev.getDistance()), source.tlComponent("versionReleaseNewLink", "https://essentialsx.net/downloads.html") };
                }
                case 1:
                case 3: {
                    return new Component[] { source.tlComponent((latestDev.getDistance() == 0) ? "versionDevDivergedLatest" : "versionDevDiverged", latestDev.getDistance()), source.tlComponent("versionDevDivergedBranch", this.getVersionBranch()) };
                }
                case 5: {
                    return verboseErrors ? new Component[] { source.tlComponent("versionCustom", this.getBuildInfo()) } : new Component[0];
                }
                case 4: {
                    return new Component[] { source.tlComponent(verboseErrors ? "versionError" : "versionErrorPlayer", this.getBuildInfo()) };
                }
                default: {
                    return new Component[0];
                }
            }
        }
        else {
            final RemoteVersion latestRelease = this.fetchLatestRelease().join();
            switch (latestRelease.getBranchStatus().ordinal()) {
                case 0: {
                    return sendLatestMessage ? new Component[] { source.tlComponent("versionReleaseLatest", new Object[0]) } : new Component[0];
                }
                case 2: {
                    return new Component[] { source.tlComponent("versionReleaseNew", this.getLatestRelease()), source.tlComponent("versionReleaseNewLink", "https://essentialsx.net/downloads.html?branch=stable") };
                }
                case 1:
                case 3:
                case 5: {
                    return verboseErrors ? new Component[] { source.tlComponent("versionCustom", this.getBuildInfo()) } : new Component[0];
                }
                case 4: {
                    return new Component[] { source.tlComponent(verboseErrors ? "versionError" : "versionErrorPlayer", this.getBuildInfo()) };
                }
                default: {
                    return new Component[0];
                }
            }
        }
    }
    
    private static class RemoteVersion
    {
        private final BranchStatus branchStatus;
        private final int distance;
        
        RemoteVersion(final BranchStatus branchStatus) {
            this(branchStatus, 0);
        }
        
        RemoteVersion(final BranchStatus branchStatus, final int distance) {
            this.branchStatus = branchStatus;
            this.distance = distance;
        }
        
        public BranchStatus getBranchStatus() {
            return this.branchStatus;
        }
        
        public int getDistance() {
            return this.distance;
        }
    }
    
    private enum BranchStatus
    {
        IDENTICAL, 
        AHEAD, 
        BEHIND, 
        DIVERGED, 
        ERROR, 
        UNKNOWN;
    }
}
