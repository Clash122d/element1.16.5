// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.maven;

import java.net.MalformedURLException;
import java.util.Objects;
import com.google.common.base.Suppliers;
import java.net.URLClassLoader;
import me.lucko.helper.internal.LoaderUtils;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.io.File;
import me.lucko.helper.utils.Log;
import com.google.common.base.Supplier;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class LibraryLoader
{
    private static final Supplier<URLClassLoaderAccess> URL_INJECTOR;
    
    public static void loadAll(final Object object) {
        loadAll(object.getClass());
    }
    
    public static void loadAll(final Class<?> clazz) {
        final MavenLibrary[] libs = clazz.getDeclaredAnnotationsByType(MavenLibrary.class);
        if (libs == null) {
            return;
        }
        for (final MavenLibrary lib : libs) {
            load(lib.groupId(), lib.artifactId(), lib.version(), lib.repo().url());
        }
    }
    
    public static void load(final String groupId, final String artifactId, final String version) {
        load(groupId, artifactId, version, "https://repo1.maven.org/maven2");
    }
    
    public static void load(final String groupId, final String artifactId, final String version, final String repoUrl) {
        load(new Dependency(groupId, artifactId, version, repoUrl));
    }
    
    public static void load(final Dependency d) {
        Log.info(String.format("Loading dependency %s:%s:%s from %s", d.getGroupId(), d.getArtifactId(), d.getVersion(), d.getRepoUrl()));
        final String name = d.getArtifactId() + "-" + d.getVersion();
        final File saveLocation = new File(getLibFolder(), name + ".jar");
        if (!saveLocation.exists()) {
            try {
                Log.info("Dependency '" + name + "' is not already in the libraries folder. Attempting to download...");
                final URL url = d.getUrl();
                try (final InputStream is = url.openStream()) {
                    Files.copy(is, saveLocation.toPath(), new CopyOption[0]);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            Log.info("Dependency '" + name + "' successfully downloaded.");
        }
        if (!saveLocation.exists()) {
            throw new RuntimeException("Unable to download dependency: " + d.toString());
        }
        try {
            ((URLClassLoaderAccess)LibraryLoader.URL_INJECTOR.get()).addURL(saveLocation.toURI().toURL());
        }
        catch (final Exception e) {
            throw new RuntimeException("Unable to load dependency: " + saveLocation.toString(), e);
        }
        Log.info("Loaded dependency '" + name + "' successfully.");
    }
    
    private static File getLibFolder() {
        final File pluginDataFolder = LoaderUtils.getPlugin().getDataFolder();
        final File pluginsDir = pluginDataFolder.getParentFile();
        final File helperDir = new File(pluginsDir, "helper");
        final File libs = new File(helperDir, "libraries");
        libs.mkdirs();
        return libs;
    }
    
    static {
        URL_INJECTOR = Suppliers.memoize(() -> URLClassLoaderAccess.create((URLClassLoader)LoaderUtils.getPlugin().getClass().getClassLoader()));
    }
    
    @NonnullByDefault
    public static final class Dependency
    {
        private final String groupId;
        private final String artifactId;
        private final String version;
        private final String repoUrl;
        
        public Dependency(final String groupId, final String artifactId, final String version, final String repoUrl) {
            this.groupId = Objects.requireNonNull(groupId, "groupId");
            this.artifactId = Objects.requireNonNull(artifactId, "artifactId");
            this.version = Objects.requireNonNull(version, "version");
            this.repoUrl = Objects.requireNonNull(repoUrl, "repoUrl");
        }
        
        public String getGroupId() {
            return this.groupId;
        }
        
        public String getArtifactId() {
            return this.artifactId;
        }
        
        public String getVersion() {
            return this.version;
        }
        
        public String getRepoUrl() {
            return this.repoUrl;
        }
        
        public URL getUrl() throws MalformedURLException {
            String repo = this.repoUrl;
            if (!repo.endsWith("/")) {
                repo += "/";
            }
            repo += "%s/%s/%s/%s-%s.jar";
            final String url = String.format(repo, this.groupId.replace(".", "/"), this.artifactId, this.version, this.artifactId, this.version);
            return new URL(url);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Dependency)) {
                return false;
            }
            final Dependency other = (Dependency)o;
            return this.getGroupId().equals(other.getGroupId()) && this.getArtifactId().equals(other.getArtifactId()) && this.getVersion().equals(other.getVersion()) && this.getRepoUrl().equals(other.getRepoUrl());
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getGroupId().hashCode();
            result = result * 59 + this.getArtifactId().hashCode();
            result = result * 59 + this.getVersion().hashCode();
            result = result * 59 + this.getRepoUrl().hashCode();
            return result;
        }
        
        @Override
        public String toString() {
            return "LibraryLoader.Dependency(groupId=" + this.getGroupId() + ", artifactId=" + this.getArtifactId() + ", version=" + this.getVersion() + ", repoUrl=" + this.getRepoUrl() + ")";
        }
    }
}
