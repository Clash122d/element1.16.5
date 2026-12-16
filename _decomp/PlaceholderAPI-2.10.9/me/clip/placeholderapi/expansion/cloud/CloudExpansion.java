// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.expansion.cloud;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.clip.placeholderapi.util.TimeUtil;
import java.util.concurrent.TimeUnit;
import java.util.List;

public class CloudExpansion
{
    private String name;
    private String author;
    private String latest_version;
    private String description;
    private String source_url;
    private String dependency_url;
    private boolean hasExpansion;
    private boolean shouldUpdate;
    private boolean verified;
    private long last_update;
    private long ratings_count;
    private double average_rating;
    private List<String> placeholders;
    private List<Version> versions;
    
    public String getTimeSinceLastUpdate() {
        final int time = (int)TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - this.getLastUpdate());
        return TimeUtil.getTime(time);
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getAuthor() {
        return this.author;
    }
    
    public void setAuthor(final String author) {
        this.author = author;
    }
    
    public Version getVersion() {
        return (this.getLatestVersion() == null) ? null : this.getVersion(this.getLatestVersion());
    }
    
    public Version getVersion(final String version) {
        return (this.versions == null) ? null : this.versions.stream().filter(v -> v.getVersion().equals(version)).findFirst().orElse(null);
    }
    
    public List<String> getAvailableVersions() {
        return this.versions.stream().map((Function<? super Object, ?>)Version::getVersion).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public String getLatestVersion() {
        return this.latest_version;
    }
    
    public void setLatestVersion(final String latest_version) {
        this.latest_version = latest_version;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String description) {
        this.description = description;
    }
    
    public String getSourceUrl() {
        return this.source_url;
    }
    
    public void setSourceUrl(final String source_url) {
        this.source_url = source_url;
    }
    
    public String getDependencyUrl() {
        return this.dependency_url;
    }
    
    public void setDependencyUrl(final String dependency_url) {
        this.dependency_url = dependency_url;
    }
    
    public boolean hasExpansion() {
        return this.hasExpansion;
    }
    
    public void setHasExpansion(final boolean hasExpansion) {
        this.hasExpansion = hasExpansion;
    }
    
    public boolean shouldUpdate() {
        return this.shouldUpdate;
    }
    
    public void setShouldUpdate(final boolean shouldUpdate) {
        this.shouldUpdate = shouldUpdate;
    }
    
    public boolean isVerified() {
        return this.verified;
    }
    
    public long getLastUpdate() {
        return this.last_update;
    }
    
    public void setLastUpdate(final long last_update) {
        this.last_update = last_update;
    }
    
    public long getRatingsCount() {
        return this.ratings_count;
    }
    
    public double getAverage_rating() {
        return this.average_rating;
    }
    
    public List<String> getPlaceholders() {
        return this.placeholders;
    }
    
    public void setPlaceholders(final List<String> placeholders) {
        this.placeholders = placeholders;
    }
    
    public List<Version> getVersions() {
        return this.versions;
    }
    
    public void setVersions(final List<Version> versions) {
        this.versions = versions;
    }
    
    public class Version
    {
        private String url;
        private String version;
        private String release_notes;
        
        public String getUrl() {
            return this.url;
        }
        
        public void setUrl(final String url) {
            this.url = url;
        }
        
        public String getVersion() {
            return this.version;
        }
        
        public void setVersion(final String version) {
            this.version = version;
        }
        
        public String getReleaseNotes() {
            return this.release_notes;
        }
        
        public void setReleaseNotes(final String release_notes) {
            this.release_notes = release_notes;
        }
    }
}
