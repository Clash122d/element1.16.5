// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.update.model;

import java.util.List;
import net.skinsrestorer.shadow.google.gson.annotations.SerializedName;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({ "UWF_UNWRITTEN_FIELD", "URF_UNREAD_FIELD" })
public class GitHubReleaseInfo
{
    @SerializedName("tag_name")
    private String tagName;
    private String name;
    private List<GitHubAssetInfo> assets;
    
    public String getTagName() {
        return this.tagName;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<GitHubAssetInfo> getAssets() {
        return this.assets;
    }
}
