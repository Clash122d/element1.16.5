// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PromotedPostReach implements Validable
{
    @SerializedName("hide")
    @Required
    private Integer hide;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("join_group")
    @Required
    private Integer joinGroup;
    @SerializedName("links")
    @Required
    private Integer links;
    @SerializedName("pretty_cards_clicks")
    private Integer prettyCardsClicks;
    @SerializedName("reach_subscribers")
    @Required
    private Integer reachSubscribers;
    @SerializedName("reach_total")
    @Required
    private Integer reachTotal;
    @SerializedName("report")
    @Required
    private Integer report;
    @SerializedName("to_group")
    @Required
    private Integer toGroup;
    @SerializedName("unsubscribe")
    @Required
    private Integer unsubscribe;
    @SerializedName("video_views_100p")
    private Integer videoViews100p;
    @SerializedName("video_views_10s")
    private Integer videoViews10s;
    @SerializedName("video_views_25p")
    private Integer videoViews25p;
    @SerializedName("video_views_3s")
    private Integer videoViews3s;
    @SerializedName("video_views_50p")
    private Integer videoViews50p;
    @SerializedName("video_views_75p")
    private Integer videoViews75p;
    @SerializedName("video_views_start")
    private Integer videoViewsStart;
    
    public Integer getHide() {
        return this.hide;
    }
    
    public PromotedPostReach setHide(final Integer hide) {
        this.hide = hide;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PromotedPostReach setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getJoinGroup() {
        return this.joinGroup;
    }
    
    public PromotedPostReach setJoinGroup(final Integer joinGroup) {
        this.joinGroup = joinGroup;
        return this;
    }
    
    public Integer getLinks() {
        return this.links;
    }
    
    public PromotedPostReach setLinks(final Integer links) {
        this.links = links;
        return this;
    }
    
    public Integer getPrettyCardsClicks() {
        return this.prettyCardsClicks;
    }
    
    public PromotedPostReach setPrettyCardsClicks(final Integer prettyCardsClicks) {
        this.prettyCardsClicks = prettyCardsClicks;
        return this;
    }
    
    public Integer getReachSubscribers() {
        return this.reachSubscribers;
    }
    
    public PromotedPostReach setReachSubscribers(final Integer reachSubscribers) {
        this.reachSubscribers = reachSubscribers;
        return this;
    }
    
    public Integer getReachTotal() {
        return this.reachTotal;
    }
    
    public PromotedPostReach setReachTotal(final Integer reachTotal) {
        this.reachTotal = reachTotal;
        return this;
    }
    
    public Integer getReport() {
        return this.report;
    }
    
    public PromotedPostReach setReport(final Integer report) {
        this.report = report;
        return this;
    }
    
    public Integer getToGroup() {
        return this.toGroup;
    }
    
    public PromotedPostReach setToGroup(final Integer toGroup) {
        this.toGroup = toGroup;
        return this;
    }
    
    public Integer getUnsubscribe() {
        return this.unsubscribe;
    }
    
    public PromotedPostReach setUnsubscribe(final Integer unsubscribe) {
        this.unsubscribe = unsubscribe;
        return this;
    }
    
    public Integer getVideoViews100p() {
        return this.videoViews100p;
    }
    
    public PromotedPostReach setVideoViews100p(final Integer videoViews100p) {
        this.videoViews100p = videoViews100p;
        return this;
    }
    
    public Integer getVideoViews10s() {
        return this.videoViews10s;
    }
    
    public PromotedPostReach setVideoViews10s(final Integer videoViews10s) {
        this.videoViews10s = videoViews10s;
        return this;
    }
    
    public Integer getVideoViews25p() {
        return this.videoViews25p;
    }
    
    public PromotedPostReach setVideoViews25p(final Integer videoViews25p) {
        this.videoViews25p = videoViews25p;
        return this;
    }
    
    public Integer getVideoViews3s() {
        return this.videoViews3s;
    }
    
    public PromotedPostReach setVideoViews3s(final Integer videoViews3s) {
        this.videoViews3s = videoViews3s;
        return this;
    }
    
    public Integer getVideoViews50p() {
        return this.videoViews50p;
    }
    
    public PromotedPostReach setVideoViews50p(final Integer videoViews50p) {
        this.videoViews50p = videoViews50p;
        return this;
    }
    
    public Integer getVideoViews75p() {
        return this.videoViews75p;
    }
    
    public PromotedPostReach setVideoViews75p(final Integer videoViews75p) {
        this.videoViews75p = videoViews75p;
        return this;
    }
    
    public Integer getVideoViewsStart() {
        return this.videoViewsStart;
    }
    
    public PromotedPostReach setVideoViewsStart(final Integer videoViewsStart) {
        this.videoViewsStart = videoViewsStart;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reachSubscribers, this.videoViewsStart, this.videoViews100p, this.reachTotal, this.joinGroup, this.videoViews10s, this.videoViews50p, this.hide, this.videoViews75p, this.unsubscribe, this.prettyCardsClicks, this.videoViews25p, this.report, this.links, this.id, this.toGroup, this.videoViews3s);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PromotedPostReach promotedPostReach = (PromotedPostReach)o;
        return Objects.equals(this.prettyCardsClicks, promotedPostReach.prettyCardsClicks) && Objects.equals(this.toGroup, promotedPostReach.toGroup) && Objects.equals(this.videoViews10s, promotedPostReach.videoViews10s) && Objects.equals(this.videoViews75p, promotedPostReach.videoViews75p) && Objects.equals(this.videoViews25p, promotedPostReach.videoViews25p) && Objects.equals(this.joinGroup, promotedPostReach.joinGroup) && Objects.equals(this.reachSubscribers, promotedPostReach.reachSubscribers) && Objects.equals(this.hide, promotedPostReach.hide) && Objects.equals(this.unsubscribe, promotedPostReach.unsubscribe) && Objects.equals(this.reachTotal, promotedPostReach.reachTotal) && Objects.equals(this.videoViewsStart, promotedPostReach.videoViewsStart) && Objects.equals(this.videoViews50p, promotedPostReach.videoViews50p) && Objects.equals(this.report, promotedPostReach.report) && Objects.equals(this.links, promotedPostReach.links) && Objects.equals(this.id, promotedPostReach.id) && Objects.equals(this.videoViews100p, promotedPostReach.videoViews100p) && Objects.equals(this.videoViews3s, promotedPostReach.videoViews3s);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PromotedPostReach{");
        sb.append("prettyCardsClicks=").append(this.prettyCardsClicks);
        sb.append(", toGroup=").append(this.toGroup);
        sb.append(", videoViews10s=").append(this.videoViews10s);
        sb.append(", videoViews75p=").append(this.videoViews75p);
        sb.append(", videoViews25p=").append(this.videoViews25p);
        sb.append(", joinGroup=").append(this.joinGroup);
        sb.append(", reachSubscribers=").append(this.reachSubscribers);
        sb.append(", hide=").append(this.hide);
        sb.append(", unsubscribe=").append(this.unsubscribe);
        sb.append(", reachTotal=").append(this.reachTotal);
        sb.append(", videoViewsStart=").append(this.videoViewsStart);
        sb.append(", videoViews50p=").append(this.videoViews50p);
        sb.append(", report=").append(this.report);
        sb.append(", links=").append(this.links);
        sb.append(", id=").append(this.id);
        sb.append(", videoViews100p=").append(this.videoViews100p);
        sb.append(", videoViews3s=").append(this.videoViews3s);
        sb.append('}');
        return sb.toString();
    }
}
