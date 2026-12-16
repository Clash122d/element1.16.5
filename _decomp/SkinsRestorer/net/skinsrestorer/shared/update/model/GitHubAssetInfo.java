// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.update.model;

import net.skinsrestorer.shadow.google.gson.annotations.SerializedName;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class GitHubAssetInfo
{
    private String url;
    private int id;
    private String name;
    @SerializedName("browser_download_url")
    private String browserDownloadUrl;
    
    public String getUrl() {
        return this.url;
    }
    
    public int getId() {
        return this.id;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getBrowserDownloadUrl() {
        return this.browserDownloadUrl;
    }
}
