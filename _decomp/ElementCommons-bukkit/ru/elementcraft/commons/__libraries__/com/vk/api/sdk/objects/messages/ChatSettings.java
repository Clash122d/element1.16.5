// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatSettings implements Validable
{
    @SerializedName("acl")
    @Required
    private ChatSettingsAcl acl;
    @SerializedName("active_ids")
    private List<Long> activeIds;
    @SerializedName("admin_ids")
    private List<Long> adminIds;
    @SerializedName("disappearing_chat_link")
    private String disappearingChatLink;
    @SerializedName("friends_count")
    private Integer friendsCount;
    @SerializedName("is_disappearing")
    private Boolean isDisappearing;
    @SerializedName("is_group_channel")
    private Boolean isGroupChannel;
    @SerializedName("is_service")
    private Boolean isService;
    @SerializedName("members_count")
    private Integer membersCount;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("permissions")
    private ChatSettingsPermissions permissions;
    @SerializedName("photo")
    private ChatSettingsPhoto photo;
    @SerializedName("pinned_message")
    private PinnedMessage pinnedMessage;
    @SerializedName("pinned_messages_count")
    private Integer pinnedMessagesCount;
    @SerializedName("state")
    @Required
    private ChatSettingsState state;
    @SerializedName("theme")
    private String theme;
    @SerializedName("title")
    @Required
    private String title;
    
    public ChatSettingsAcl getAcl() {
        return this.acl;
    }
    
    public ChatSettings setAcl(final ChatSettingsAcl acl) {
        this.acl = acl;
        return this;
    }
    
    public List<Long> getActiveIds() {
        return this.activeIds;
    }
    
    public ChatSettings setActiveIds(final List<Long> activeIds) {
        this.activeIds = activeIds;
        return this;
    }
    
    public List<Long> getAdminIds() {
        return this.adminIds;
    }
    
    public ChatSettings setAdminIds(final List<Long> adminIds) {
        this.adminIds = adminIds;
        return this;
    }
    
    public String getDisappearingChatLink() {
        return this.disappearingChatLink;
    }
    
    public ChatSettings setDisappearingChatLink(final String disappearingChatLink) {
        this.disappearingChatLink = disappearingChatLink;
        return this;
    }
    
    public Integer getFriendsCount() {
        return this.friendsCount;
    }
    
    public ChatSettings setFriendsCount(final Integer friendsCount) {
        this.friendsCount = friendsCount;
        return this;
    }
    
    public Boolean getIsDisappearing() {
        return this.isDisappearing;
    }
    
    public ChatSettings setIsDisappearing(final Boolean isDisappearing) {
        this.isDisappearing = isDisappearing;
        return this;
    }
    
    public Boolean getIsGroupChannel() {
        return this.isGroupChannel;
    }
    
    public ChatSettings setIsGroupChannel(final Boolean isGroupChannel) {
        this.isGroupChannel = isGroupChannel;
        return this;
    }
    
    public Boolean getIsService() {
        return this.isService;
    }
    
    public ChatSettings setIsService(final Boolean isService) {
        this.isService = isService;
        return this;
    }
    
    public Integer getMembersCount() {
        return this.membersCount;
    }
    
    public ChatSettings setMembersCount(final Integer membersCount) {
        this.membersCount = membersCount;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public ChatSettings setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public ChatSettingsPermissions getPermissions() {
        return this.permissions;
    }
    
    public ChatSettings setPermissions(final ChatSettingsPermissions permissions) {
        this.permissions = permissions;
        return this;
    }
    
    public ChatSettingsPhoto getPhoto() {
        return this.photo;
    }
    
    public ChatSettings setPhoto(final ChatSettingsPhoto photo) {
        this.photo = photo;
        return this;
    }
    
    public PinnedMessage getPinnedMessage() {
        return this.pinnedMessage;
    }
    
    public ChatSettings setPinnedMessage(final PinnedMessage pinnedMessage) {
        this.pinnedMessage = pinnedMessage;
        return this;
    }
    
    public Integer getPinnedMessagesCount() {
        return this.pinnedMessagesCount;
    }
    
    public ChatSettings setPinnedMessagesCount(final Integer pinnedMessagesCount) {
        this.pinnedMessagesCount = pinnedMessagesCount;
        return this;
    }
    
    public ChatSettingsState getState() {
        return this.state;
    }
    
    public ChatSettings setState(final ChatSettingsState state) {
        this.state = state;
        return this;
    }
    
    public String getTheme() {
        return this.theme;
    }
    
    public ChatSettings setTheme(final String theme) {
        this.theme = theme;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ChatSettings setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.membersCount, this.disappearingChatLink, this.photo, this.isDisappearing, this.friendsCount, this.acl, this.ownerId, this.title, this.pinnedMessage, this.adminIds, this.permissions, this.isGroupChannel, this.theme, this.state, this.activeIds, this.pinnedMessagesCount, this.isService);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatSettings chatSettings = (ChatSettings)o;
        return Objects.equals(this.friendsCount, chatSettings.friendsCount) && Objects.equals(this.isGroupChannel, chatSettings.isGroupChannel) && Objects.equals(this.activeIds, chatSettings.activeIds) && Objects.equals(this.ownerId, chatSettings.ownerId) && Objects.equals(this.photo, chatSettings.photo) && Objects.equals(this.pinnedMessagesCount, chatSettings.pinnedMessagesCount) && Objects.equals(this.acl, chatSettings.acl) && Objects.equals(this.title, chatSettings.title) && Objects.equals(this.pinnedMessage, chatSettings.pinnedMessage) && Objects.equals(this.isService, chatSettings.isService) && Objects.equals(this.isDisappearing, chatSettings.isDisappearing) && Objects.equals(this.permissions, chatSettings.permissions) && Objects.equals(this.disappearingChatLink, chatSettings.disappearingChatLink) && Objects.equals(this.adminIds, chatSettings.adminIds) && Objects.equals(this.membersCount, chatSettings.membersCount) && Objects.equals(this.theme, chatSettings.theme) && Objects.equals(this.state, chatSettings.state);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatSettings{");
        sb.append("friendsCount=").append(this.friendsCount);
        sb.append(", isGroupChannel=").append(this.isGroupChannel);
        sb.append(", activeIds=").append(this.activeIds);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", photo=").append(this.photo);
        sb.append(", pinnedMessagesCount=").append(this.pinnedMessagesCount);
        sb.append(", acl=").append(this.acl);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", pinnedMessage=").append(this.pinnedMessage);
        sb.append(", isService=").append(this.isService);
        sb.append(", isDisappearing=").append(this.isDisappearing);
        sb.append(", permissions=").append(this.permissions);
        sb.append(", disappearingChatLink='").append(this.disappearingChatLink).append("'");
        sb.append(", adminIds=").append(this.adminIds);
        sb.append(", membersCount=").append(this.membersCount);
        sb.append(", theme='").append(this.theme).append("'");
        sb.append(", state=").append(this.state);
        sb.append('}');
        return sb.toString();
    }
}
