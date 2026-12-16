// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AppMin implements Validable
{
    @SerializedName("author_owner_id")
    private Integer authorOwnerId;
    @SerializedName("background_loader_color")
    private String backgroundLoaderColor;
    @SerializedName("icon_139")
    private URI icon139;
    @SerializedName("icon_150")
    private URI icon150;
    @SerializedName("icon_278")
    private URI icon278;
    @SerializedName("icon_576")
    private URI icon576;
    @SerializedName("icon_75")
    private URI icon75;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_installed")
    private Boolean isInstalled;
    @SerializedName("loader_icon")
    private String loaderIcon;
    @SerializedName("screen_orientation")
    private Integer screenOrientation;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("type")
    @Required
    private AppType type;
    
    public Integer getAuthorOwnerId() {
        return this.authorOwnerId;
    }
    
    public AppMin setAuthorOwnerId(final Integer authorOwnerId) {
        this.authorOwnerId = authorOwnerId;
        return this;
    }
    
    public String getBackgroundLoaderColor() {
        return this.backgroundLoaderColor;
    }
    
    public AppMin setBackgroundLoaderColor(final String backgroundLoaderColor) {
        this.backgroundLoaderColor = backgroundLoaderColor;
        return this;
    }
    
    public URI getIcon139() {
        return this.icon139;
    }
    
    public AppMin setIcon139(final URI icon139) {
        this.icon139 = icon139;
        return this;
    }
    
    public URI getIcon150() {
        return this.icon150;
    }
    
    public AppMin setIcon150(final URI icon150) {
        this.icon150 = icon150;
        return this;
    }
    
    public URI getIcon278() {
        return this.icon278;
    }
    
    public AppMin setIcon278(final URI icon278) {
        this.icon278 = icon278;
        return this;
    }
    
    public URI getIcon576() {
        return this.icon576;
    }
    
    public AppMin setIcon576(final URI icon576) {
        this.icon576 = icon576;
        return this;
    }
    
    public URI getIcon75() {
        return this.icon75;
    }
    
    public AppMin setIcon75(final URI icon75) {
        this.icon75 = icon75;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public AppMin setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsInstalled() {
        return this.isInstalled;
    }
    
    public AppMin setIsInstalled(final Boolean isInstalled) {
        this.isInstalled = isInstalled;
        return this;
    }
    
    public String getLoaderIcon() {
        return this.loaderIcon;
    }
    
    public AppMin setLoaderIcon(final String loaderIcon) {
        this.loaderIcon = loaderIcon;
        return this;
    }
    
    public Integer getScreenOrientation() {
        return this.screenOrientation;
    }
    
    public AppMin setScreenOrientation(final Integer screenOrientation) {
        this.screenOrientation = screenOrientation;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public AppMin setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public AppType getType() {
        return this.type;
    }
    
    public AppMin setType(final AppType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.icon75, this.loaderIcon, this.isInstalled, this.title, this.type, this.icon139, this.screenOrientation, this.icon576, this.icon278, this.authorOwnerId, this.id, this.backgroundLoaderColor, this.icon150);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AppMin appMin = (AppMin)o;
        return Objects.equals(this.icon278, appMin.icon278) && Objects.equals(this.loaderIcon, appMin.loaderIcon) && Objects.equals(this.icon576, appMin.icon576) && Objects.equals(this.icon75, appMin.icon75) && Objects.equals(this.title, appMin.title) && Objects.equals(this.type, appMin.type) && Objects.equals(this.icon150, appMin.icon150) && Objects.equals(this.isInstalled, appMin.isInstalled) && Objects.equals(this.authorOwnerId, appMin.authorOwnerId) && Objects.equals(this.backgroundLoaderColor, appMin.backgroundLoaderColor) && Objects.equals(this.screenOrientation, appMin.screenOrientation) && Objects.equals(this.icon139, appMin.icon139) && Objects.equals(this.id, appMin.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AppMin{");
        sb.append("icon278=").append(this.icon278);
        sb.append(", loaderIcon='").append(this.loaderIcon).append("'");
        sb.append(", icon576=").append(this.icon576);
        sb.append(", icon75=").append(this.icon75);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type=").append(this.type);
        sb.append(", icon150=").append(this.icon150);
        sb.append(", isInstalled=").append(this.isInstalled);
        sb.append(", authorOwnerId=").append(this.authorOwnerId);
        sb.append(", backgroundLoaderColor='").append(this.backgroundLoaderColor).append("'");
        sb.append(", screenOrientation=").append(this.screenOrientation);
        sb.append(", icon139=").append(this.icon139);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
