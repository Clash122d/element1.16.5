// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class App extends AppMin implements Validable
{
    @SerializedName("author_url")
    private URI authorUrl;
    @SerializedName("banner_1120")
    private URI banner1120;
    @SerializedName("banner_560")
    private URI banner560;
    @SerializedName("catalog_position")
    private Integer catalogPosition;
    @SerializedName("description")
    private String description;
    @SerializedName("friends")
    private List<Integer> friends;
    @SerializedName("genre")
    private String genre;
    @SerializedName("genre_id")
    private Integer genreId;
    @SerializedName("icon_16")
    private URI icon16;
    @SerializedName("international")
    private Boolean international;
    @SerializedName("is_in_catalog")
    private Integer isInCatalog;
    @SerializedName("is_new")
    private BoolInt isNew;
    @SerializedName("leaderboard_type")
    private AppLeaderboardType leaderboardType;
    @SerializedName("members_count")
    private Integer membersCount;
    @SerializedName("platform_id")
    private String platformId;
    @SerializedName("published_date")
    private Integer publishedDate;
    @SerializedName("push_enabled")
    private BoolInt pushEnabled;
    @SerializedName("screen_name")
    private String screenName;
    @SerializedName("section")
    private String section;
    
    public URI getAuthorUrl() {
        return this.authorUrl;
    }
    
    public App setAuthorUrl(final URI authorUrl) {
        this.authorUrl = authorUrl;
        return this;
    }
    
    public URI getBanner1120() {
        return this.banner1120;
    }
    
    public App setBanner1120(final URI banner1120) {
        this.banner1120 = banner1120;
        return this;
    }
    
    public URI getBanner560() {
        return this.banner560;
    }
    
    public App setBanner560(final URI banner560) {
        this.banner560 = banner560;
        return this;
    }
    
    public Integer getCatalogPosition() {
        return this.catalogPosition;
    }
    
    public App setCatalogPosition(final Integer catalogPosition) {
        this.catalogPosition = catalogPosition;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public App setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public List<Integer> getFriends() {
        return this.friends;
    }
    
    public App setFriends(final List<Integer> friends) {
        this.friends = friends;
        return this;
    }
    
    public String getGenre() {
        return this.genre;
    }
    
    public App setGenre(final String genre) {
        this.genre = genre;
        return this;
    }
    
    public Integer getGenreId() {
        return this.genreId;
    }
    
    public App setGenreId(final Integer genreId) {
        this.genreId = genreId;
        return this;
    }
    
    public URI getIcon16() {
        return this.icon16;
    }
    
    public App setIcon16(final URI icon16) {
        this.icon16 = icon16;
        return this;
    }
    
    public Boolean getInternational() {
        return this.international;
    }
    
    public App setInternational(final Boolean international) {
        this.international = international;
        return this;
    }
    
    public Integer getIsInCatalog() {
        return this.isInCatalog;
    }
    
    public App setIsInCatalog(final Integer isInCatalog) {
        this.isInCatalog = isInCatalog;
        return this;
    }
    
    public boolean isNew() {
        return this.isNew == BoolInt.YES;
    }
    
    public BoolInt getIsNew() {
        return this.isNew;
    }
    
    public AppLeaderboardType getLeaderboardType() {
        return this.leaderboardType;
    }
    
    public App setLeaderboardType(final AppLeaderboardType leaderboardType) {
        this.leaderboardType = leaderboardType;
        return this;
    }
    
    public Integer getMembersCount() {
        return this.membersCount;
    }
    
    public App setMembersCount(final Integer membersCount) {
        this.membersCount = membersCount;
        return this;
    }
    
    public String getPlatformId() {
        return this.platformId;
    }
    
    public App setPlatformId(final String platformId) {
        this.platformId = platformId;
        return this;
    }
    
    public Integer getPublishedDate() {
        return this.publishedDate;
    }
    
    public App setPublishedDate(final Integer publishedDate) {
        this.publishedDate = publishedDate;
        return this;
    }
    
    public boolean isPushEnabled() {
        return this.pushEnabled == BoolInt.YES;
    }
    
    public BoolInt getPushEnabled() {
        return this.pushEnabled;
    }
    
    public String getScreenName() {
        return this.screenName;
    }
    
    public App setScreenName(final String screenName) {
        this.screenName = screenName;
        return this;
    }
    
    public String getSection() {
        return this.section;
    }
    
    public App setSection(final String section) {
        this.section = section;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.genreId, this.isInCatalog, this.membersCount, this.description, this.banner560, this.icon16, this.section, this.isNew, this.screenName, this.platformId, this.friends, this.authorUrl, this.pushEnabled, this.genre, this.catalogPosition, this.leaderboardType, this.banner1120, this.publishedDate, this.international);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final App app = (App)o;
        return Objects.equals(this.leaderboardType, app.leaderboardType) && Objects.equals(this.isNew, app.isNew) && Objects.equals(this.icon16, app.icon16) && Objects.equals(this.banner1120, app.banner1120) && Objects.equals(this.description, app.description) && Objects.equals(this.section, app.section) && Objects.equals(this.isInCatalog, app.isInCatalog) && Objects.equals(this.friends, app.friends) && Objects.equals(this.genreId, app.genreId) && Objects.equals(this.authorUrl, app.authorUrl) && Objects.equals(this.pushEnabled, app.pushEnabled) && Objects.equals(this.screenName, app.screenName) && Objects.equals(this.genre, app.genre) && Objects.equals(this.platformId, app.platformId) && Objects.equals(this.banner560, app.banner560) && Objects.equals(this.membersCount, app.membersCount) && Objects.equals(this.international, app.international) && Objects.equals(this.publishedDate, app.publishedDate) && Objects.equals(this.catalogPosition, app.catalogPosition);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("App{");
        sb.append("leaderboardType=").append(this.leaderboardType);
        sb.append(", isNew=").append(this.isNew);
        sb.append(", icon16=").append(this.icon16);
        sb.append(", banner1120=").append(this.banner1120);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", section='").append(this.section).append("'");
        sb.append(", isInCatalog=").append(this.isInCatalog);
        sb.append(", friends=").append(this.friends);
        sb.append(", genreId=").append(this.genreId);
        sb.append(", authorUrl=").append(this.authorUrl);
        sb.append(", pushEnabled=").append(this.pushEnabled);
        sb.append(", screenName='").append(this.screenName).append("'");
        sb.append(", genre='").append(this.genre).append("'");
        sb.append(", platformId='").append(this.platformId).append("'");
        sb.append(", banner560=").append(this.banner560);
        sb.append(", membersCount=").append(this.membersCount);
        sb.append(", international=").append(this.international);
        sb.append(", publishedDate=").append(this.publishedDate);
        sb.append(", catalogPosition=").append(this.catalogPosition);
        sb.append('}');
        return sb.toString();
    }
}
