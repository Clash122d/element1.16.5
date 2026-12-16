// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LinkButton;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatPreview implements Validable
{
    @SerializedName("admin_id")
    private Long adminId;
    @SerializedName("button")
    private LinkButton button;
    @SerializedName("is_don")
    private Boolean isDon;
    @SerializedName("is_group_channel")
    private Boolean isGroupChannel;
    @SerializedName("is_member")
    private Boolean isMember;
    @SerializedName("is_nft")
    private Boolean isNft;
    @SerializedName("joined")
    private Boolean joined;
    @SerializedName("local_id")
    private Integer localId;
    @SerializedName("members")
    private List<Long> members;
    @SerializedName("members_count")
    private Integer membersCount;
    @SerializedName("photo")
    private ChatSettingsPhoto photo;
    @SerializedName("title")
    private String title;
    
    public Long getAdminId() {
        return this.adminId;
    }
    
    public ChatPreview setAdminId(final Long adminId) {
        this.adminId = adminId;
        return this;
    }
    
    public LinkButton getButton() {
        return this.button;
    }
    
    public ChatPreview setButton(final LinkButton button) {
        this.button = button;
        return this;
    }
    
    public Boolean getIsDon() {
        return this.isDon;
    }
    
    public ChatPreview setIsDon(final Boolean isDon) {
        this.isDon = isDon;
        return this;
    }
    
    public Boolean getIsGroupChannel() {
        return this.isGroupChannel;
    }
    
    public ChatPreview setIsGroupChannel(final Boolean isGroupChannel) {
        this.isGroupChannel = isGroupChannel;
        return this;
    }
    
    public Boolean getIsMember() {
        return this.isMember;
    }
    
    public ChatPreview setIsMember(final Boolean isMember) {
        this.isMember = isMember;
        return this;
    }
    
    public Boolean getIsNft() {
        return this.isNft;
    }
    
    public ChatPreview setIsNft(final Boolean isNft) {
        this.isNft = isNft;
        return this;
    }
    
    public Boolean getJoined() {
        return this.joined;
    }
    
    public ChatPreview setJoined(final Boolean joined) {
        this.joined = joined;
        return this;
    }
    
    public Integer getLocalId() {
        return this.localId;
    }
    
    public ChatPreview setLocalId(final Integer localId) {
        this.localId = localId;
        return this;
    }
    
    public List<Long> getMembers() {
        return this.members;
    }
    
    public ChatPreview setMembers(final List<Long> members) {
        this.members = members;
        return this;
    }
    
    public Integer getMembersCount() {
        return this.membersCount;
    }
    
    public ChatPreview setMembersCount(final Integer membersCount) {
        this.membersCount = membersCount;
        return this;
    }
    
    public ChatSettingsPhoto getPhoto() {
        return this.photo;
    }
    
    public ChatPreview setPhoto(final ChatSettingsPhoto photo) {
        this.photo = photo;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ChatPreview setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.button, this.membersCount, this.isDon, this.joined, this.members, this.isGroupChannel, this.adminId, this.photo, this.isMember, this.title, this.localId, this.isNft);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatPreview chatPreview = (ChatPreview)o;
        return Objects.equals(this.button, chatPreview.button) && Objects.equals(this.isDon, chatPreview.isDon) && Objects.equals(this.isMember, chatPreview.isMember) && Objects.equals(this.localId, chatPreview.localId) && Objects.equals(this.isGroupChannel, chatPreview.isGroupChannel) && Objects.equals(this.joined, chatPreview.joined) && Objects.equals(this.adminId, chatPreview.adminId) && Objects.equals(this.members, chatPreview.members) && Objects.equals(this.isNft, chatPreview.isNft) && Objects.equals(this.photo, chatPreview.photo) && Objects.equals(this.membersCount, chatPreview.membersCount) && Objects.equals(this.title, chatPreview.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatPreview{");
        sb.append("button=").append(this.button);
        sb.append(", isDon=").append(this.isDon);
        sb.append(", isMember=").append(this.isMember);
        sb.append(", localId=").append(this.localId);
        sb.append(", isGroupChannel=").append(this.isGroupChannel);
        sb.append(", joined=").append(this.joined);
        sb.append(", adminId=").append(this.adminId);
        sb.append(", members=").append(this.members);
        sb.append(", isNft=").append(this.isNft);
        sb.append(", photo=").append(this.photo);
        sb.append(", membersCount=").append(this.membersCount);
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
