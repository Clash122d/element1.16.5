// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetDownloadVersionUrlResponse implements Validable
{
    @SerializedName("app_title")
    private String appTitle;
    @SerializedName("build_id")
    private Integer buildId;
    @SerializedName("build_name")
    private String buildName;
    @SerializedName("build_title")
    private String buildTitle;
    @SerializedName("bundle_name")
    private String bundleName;
    @SerializedName("url")
    @Required
    private String url;
    
    public String getAppTitle() {
        return this.appTitle;
    }
    
    public GetDownloadVersionUrlResponse setAppTitle(final String appTitle) {
        this.appTitle = appTitle;
        return this;
    }
    
    public Integer getBuildId() {
        return this.buildId;
    }
    
    public GetDownloadVersionUrlResponse setBuildId(final Integer buildId) {
        this.buildId = buildId;
        return this;
    }
    
    public String getBuildName() {
        return this.buildName;
    }
    
    public GetDownloadVersionUrlResponse setBuildName(final String buildName) {
        this.buildName = buildName;
        return this;
    }
    
    public String getBuildTitle() {
        return this.buildTitle;
    }
    
    public GetDownloadVersionUrlResponse setBuildTitle(final String buildTitle) {
        this.buildTitle = buildTitle;
        return this;
    }
    
    public String getBundleName() {
        return this.bundleName;
    }
    
    public GetDownloadVersionUrlResponse setBundleName(final String bundleName) {
        this.bundleName = bundleName;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public GetDownloadVersionUrlResponse setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.buildName, this.bundleName, this.buildId, this.appTitle, this.buildTitle, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetDownloadVersionUrlResponse getDownloadVersionUrlResponse = (GetDownloadVersionUrlResponse)o;
        return Objects.equals(this.buildId, getDownloadVersionUrlResponse.buildId) && Objects.equals(this.appTitle, getDownloadVersionUrlResponse.appTitle) && Objects.equals(this.buildTitle, getDownloadVersionUrlResponse.buildTitle) && Objects.equals(this.bundleName, getDownloadVersionUrlResponse.bundleName) && Objects.equals(this.url, getDownloadVersionUrlResponse.url) && Objects.equals(this.buildName, getDownloadVersionUrlResponse.buildName);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetDownloadVersionUrlResponse{");
        sb.append("buildId=").append(this.buildId);
        sb.append(", appTitle='").append(this.appTitle).append("'");
        sb.append(", buildTitle='").append(this.buildTitle).append("'");
        sb.append(", bundleName='").append(this.bundleName).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append(", buildName='").append(this.buildName).append("'");
        sb.append('}');
        return sb.toString();
    }
}
