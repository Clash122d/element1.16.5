// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallpostStat implements Validable
{
    @SerializedName("hide")
    private Integer hide;
    @SerializedName("join_group")
    private Integer joinGroup;
    @SerializedName("links")
    private Integer links;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("reach_ads")
    private Integer reachAds;
    @SerializedName("reach_subscribers")
    private Integer reachSubscribers;
    @SerializedName("reach_subscribers_count")
    private Integer reachSubscribersCount;
    @SerializedName("reach_total")
    private Integer reachTotal;
    @SerializedName("reach_total_count")
    private Integer reachTotalCount;
    @SerializedName("reach_viral")
    private Integer reachViral;
    @SerializedName("report")
    private Integer report;
    @SerializedName("sex_age")
    private List<SexAge> sexAge;
    @SerializedName("to_group")
    private Integer toGroup;
    @SerializedName("unsubscribe")
    private Integer unsubscribe;
    
    public Integer getHide() {
        return this.hide;
    }
    
    public WallpostStat setHide(final Integer hide) {
        this.hide = hide;
        return this;
    }
    
    public Integer getJoinGroup() {
        return this.joinGroup;
    }
    
    public WallpostStat setJoinGroup(final Integer joinGroup) {
        this.joinGroup = joinGroup;
        return this;
    }
    
    public Integer getLinks() {
        return this.links;
    }
    
    public WallpostStat setLinks(final Integer links) {
        this.links = links;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public WallpostStat setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Integer getReachAds() {
        return this.reachAds;
    }
    
    public WallpostStat setReachAds(final Integer reachAds) {
        this.reachAds = reachAds;
        return this;
    }
    
    public Integer getReachSubscribers() {
        return this.reachSubscribers;
    }
    
    public WallpostStat setReachSubscribers(final Integer reachSubscribers) {
        this.reachSubscribers = reachSubscribers;
        return this;
    }
    
    public Integer getReachSubscribersCount() {
        return this.reachSubscribersCount;
    }
    
    public WallpostStat setReachSubscribersCount(final Integer reachSubscribersCount) {
        this.reachSubscribersCount = reachSubscribersCount;
        return this;
    }
    
    public Integer getReachTotal() {
        return this.reachTotal;
    }
    
    public WallpostStat setReachTotal(final Integer reachTotal) {
        this.reachTotal = reachTotal;
        return this;
    }
    
    public Integer getReachTotalCount() {
        return this.reachTotalCount;
    }
    
    public WallpostStat setReachTotalCount(final Integer reachTotalCount) {
        this.reachTotalCount = reachTotalCount;
        return this;
    }
    
    public Integer getReachViral() {
        return this.reachViral;
    }
    
    public WallpostStat setReachViral(final Integer reachViral) {
        this.reachViral = reachViral;
        return this;
    }
    
    public Integer getReport() {
        return this.report;
    }
    
    public WallpostStat setReport(final Integer report) {
        this.report = report;
        return this;
    }
    
    public List<SexAge> getSexAge() {
        return this.sexAge;
    }
    
    public WallpostStat setSexAge(final List<SexAge> sexAge) {
        this.sexAge = sexAge;
        return this;
    }
    
    public Integer getToGroup() {
        return this.toGroup;
    }
    
    public WallpostStat setToGroup(final Integer toGroup) {
        this.toGroup = toGroup;
        return this;
    }
    
    public Integer getUnsubscribe() {
        return this.unsubscribe;
    }
    
    public WallpostStat setUnsubscribe(final Integer unsubscribe) {
        this.unsubscribe = unsubscribe;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reachViral, this.reachSubscribers, this.reachTotal, this.postId, this.joinGroup, this.reachTotalCount, this.hide, this.reachSubscribersCount, this.unsubscribe, this.report, this.reachAds, this.links, this.sexAge, this.toGroup);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallpostStat wallpostStat = (WallpostStat)o;
        return Objects.equals(this.toGroup, wallpostStat.toGroup) && Objects.equals(this.reachAds, wallpostStat.reachAds) && Objects.equals(this.sexAge, wallpostStat.sexAge) && Objects.equals(this.reachSubscribersCount, wallpostStat.reachSubscribersCount) && Objects.equals(this.joinGroup, wallpostStat.joinGroup) && Objects.equals(this.reachSubscribers, wallpostStat.reachSubscribers) && Objects.equals(this.hide, wallpostStat.hide) && Objects.equals(this.postId, wallpostStat.postId) && Objects.equals(this.unsubscribe, wallpostStat.unsubscribe) && Objects.equals(this.reachTotal, wallpostStat.reachTotal) && Objects.equals(this.reachViral, wallpostStat.reachViral) && Objects.equals(this.report, wallpostStat.report) && Objects.equals(this.links, wallpostStat.links) && Objects.equals(this.reachTotalCount, wallpostStat.reachTotalCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallpostStat{");
        sb.append("toGroup=").append(this.toGroup);
        sb.append(", reachAds=").append(this.reachAds);
        sb.append(", sexAge=").append(this.sexAge);
        sb.append(", reachSubscribersCount=").append(this.reachSubscribersCount);
        sb.append(", joinGroup=").append(this.joinGroup);
        sb.append(", reachSubscribers=").append(this.reachSubscribers);
        sb.append(", hide=").append(this.hide);
        sb.append(", postId=").append(this.postId);
        sb.append(", unsubscribe=").append(this.unsubscribe);
        sb.append(", reachTotal=").append(this.reachTotal);
        sb.append(", reachViral=").append(this.reachViral);
        sb.append(", report=").append(this.report);
        sb.append(", links=").append(this.links);
        sb.append(", reachTotalCount=").append(this.reachTotalCount);
        sb.append('}');
        return sb.toString();
    }
}
