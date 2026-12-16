// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Subscription implements Validable
{
    @SerializedName("app_id")
    private Integer appId;
    @SerializedName("application_name")
    private String applicationName;
    @SerializedName("cancel_reason")
    private String cancelReason;
    @SerializedName("create_time")
    @Required
    private Integer createTime;
    @SerializedName("expire_time")
    private Integer expireTime;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_game")
    private Boolean isGame;
    @SerializedName("item_id")
    @Required
    private String itemId;
    @SerializedName("next_bill_time")
    private Integer nextBillTime;
    @SerializedName("pending_cancel")
    private Boolean pendingCancel;
    @SerializedName("period")
    @Required
    private Integer period;
    @SerializedName("period_start_time")
    @Required
    private Integer periodStartTime;
    @SerializedName("photo_url")
    private String photoUrl;
    @SerializedName("price")
    @Required
    private Integer price;
    @SerializedName("status")
    @Required
    private String status;
    @SerializedName("test_mode")
    private Boolean testMode;
    @SerializedName("title")
    private String title;
    @SerializedName("trial_expire_time")
    private Integer trialExpireTime;
    @SerializedName("update_time")
    @Required
    private Integer updateTime;
    
    public Integer getAppId() {
        return this.appId;
    }
    
    public Subscription setAppId(final Integer appId) {
        this.appId = appId;
        return this;
    }
    
    public String getApplicationName() {
        return this.applicationName;
    }
    
    public Subscription setApplicationName(final String applicationName) {
        this.applicationName = applicationName;
        return this;
    }
    
    public String getCancelReason() {
        return this.cancelReason;
    }
    
    public Subscription setCancelReason(final String cancelReason) {
        this.cancelReason = cancelReason;
        return this;
    }
    
    public Integer getCreateTime() {
        return this.createTime;
    }
    
    public Subscription setCreateTime(final Integer createTime) {
        this.createTime = createTime;
        return this;
    }
    
    public Integer getExpireTime() {
        return this.expireTime;
    }
    
    public Subscription setExpireTime(final Integer expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Subscription setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsGame() {
        return this.isGame;
    }
    
    public Subscription setIsGame(final Boolean isGame) {
        this.isGame = isGame;
        return this;
    }
    
    public String getItemId() {
        return this.itemId;
    }
    
    public Subscription setItemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }
    
    public Integer getNextBillTime() {
        return this.nextBillTime;
    }
    
    public Subscription setNextBillTime(final Integer nextBillTime) {
        this.nextBillTime = nextBillTime;
        return this;
    }
    
    public Boolean getPendingCancel() {
        return this.pendingCancel;
    }
    
    public Subscription setPendingCancel(final Boolean pendingCancel) {
        this.pendingCancel = pendingCancel;
        return this;
    }
    
    public Integer getPeriod() {
        return this.period;
    }
    
    public Subscription setPeriod(final Integer period) {
        this.period = period;
        return this;
    }
    
    public Integer getPeriodStartTime() {
        return this.periodStartTime;
    }
    
    public Subscription setPeriodStartTime(final Integer periodStartTime) {
        this.periodStartTime = periodStartTime;
        return this;
    }
    
    public String getPhotoUrl() {
        return this.photoUrl;
    }
    
    public Subscription setPhotoUrl(final String photoUrl) {
        this.photoUrl = photoUrl;
        return this;
    }
    
    public Integer getPrice() {
        return this.price;
    }
    
    public Subscription setPrice(final Integer price) {
        this.price = price;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public Subscription setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    public Boolean getTestMode() {
        return this.testMode;
    }
    
    public Subscription setTestMode(final Boolean testMode) {
        this.testMode = testMode;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Subscription setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getTrialExpireTime() {
        return this.trialExpireTime;
    }
    
    public Subscription setTrialExpireTime(final Integer trialExpireTime) {
        this.trialExpireTime = trialExpireTime;
        return this;
    }
    
    public Integer getUpdateTime() {
        return this.updateTime;
    }
    
    public Subscription setUpdateTime(final Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pendingCancel, this.period, this.updateTime, this.trialExpireTime, this.title, this.itemId, this.photoUrl, this.expireTime, this.createTime, this.price, this.testMode, this.appId, this.nextBillTime, this.periodStartTime, this.id, this.cancelReason, this.applicationName, this.isGame, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Subscription subscription = (Subscription)o;
        return Objects.equals(this.period, subscription.period) && Objects.equals(this.createTime, subscription.createTime) && Objects.equals(this.itemId, subscription.itemId) && Objects.equals(this.nextBillTime, subscription.nextBillTime) && Objects.equals(this.trialExpireTime, subscription.trialExpireTime) && Objects.equals(this.expireTime, subscription.expireTime) && Objects.equals(this.pendingCancel, subscription.pendingCancel) && Objects.equals(this.title, subscription.title) && Objects.equals(this.isGame, subscription.isGame) && Objects.equals(this.periodStartTime, subscription.periodStartTime) && Objects.equals(this.cancelReason, subscription.cancelReason) && Objects.equals(this.updateTime, subscription.updateTime) && Objects.equals(this.applicationName, subscription.applicationName) && Objects.equals(this.testMode, subscription.testMode) && Objects.equals(this.price, subscription.price) && Objects.equals(this.id, subscription.id) && Objects.equals(this.photoUrl, subscription.photoUrl) && Objects.equals(this.appId, subscription.appId) && Objects.equals(this.status, subscription.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Subscription{");
        sb.append("period=").append(this.period);
        sb.append(", createTime=").append(this.createTime);
        sb.append(", itemId='").append(this.itemId).append("'");
        sb.append(", nextBillTime=").append(this.nextBillTime);
        sb.append(", trialExpireTime=").append(this.trialExpireTime);
        sb.append(", expireTime=").append(this.expireTime);
        sb.append(", pendingCancel=").append(this.pendingCancel);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", isGame=").append(this.isGame);
        sb.append(", periodStartTime=").append(this.periodStartTime);
        sb.append(", cancelReason='").append(this.cancelReason).append("'");
        sb.append(", updateTime=").append(this.updateTime);
        sb.append(", applicationName='").append(this.applicationName).append("'");
        sb.append(", testMode=").append(this.testMode);
        sb.append(", price=").append(this.price);
        sb.append(", id=").append(this.id);
        sb.append(", photoUrl='").append(this.photoUrl).append("'");
        sb.append(", appId=").append(this.appId);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
