// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Chat implements Validable
{
    @SerializedName("admin_id")
    @Required
    private Long adminId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_default_photo")
    private Boolean isDefaultPhoto;
    @SerializedName("is_group_channel")
    private Boolean isGroupChannel;
    @SerializedName("kicked")
    private BoolInt kicked;
    @SerializedName("left")
    private BoolInt left;
    @SerializedName("members_count")
    @Required
    private Integer membersCount;
    @SerializedName("photo_100")
    private URI photo100;
    @SerializedName("photo_200")
    private URI photo200;
    @SerializedName("photo_50")
    private URI photo50;
    @SerializedName("push_settings")
    private ChatPushSettings pushSettings;
    @SerializedName("title")
    private String title;
    @SerializedName("type")
    @Required
    private String type;
    @SerializedName("users")
    @Required
    private List<Long> users;
    
    public Long getAdminId() {
        return this.adminId;
    }
    
    public Chat setAdminId(final Long adminId) {
        this.adminId = adminId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Chat setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsDefaultPhoto() {
        return this.isDefaultPhoto;
    }
    
    public Chat setIsDefaultPhoto(final Boolean isDefaultPhoto) {
        this.isDefaultPhoto = isDefaultPhoto;
        return this;
    }
    
    public Boolean getIsGroupChannel() {
        return this.isGroupChannel;
    }
    
    public Chat setIsGroupChannel(final Boolean isGroupChannel) {
        this.isGroupChannel = isGroupChannel;
        return this;
    }
    
    public boolean isKicked() {
        return this.kicked == BoolInt.YES;
    }
    
    public BoolInt getKicked() {
        return this.kicked;
    }
    
    public boolean isLeft() {
        return this.left == BoolInt.YES;
    }
    
    public BoolInt getLeft() {
        return this.left;
    }
    
    public Integer getMembersCount() {
        return this.membersCount;
    }
    
    public Chat setMembersCount(final Integer membersCount) {
        this.membersCount = membersCount;
        return this;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public Chat setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public Chat setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public Chat setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    public ChatPushSettings getPushSettings() {
        return this.pushSettings;
    }
    
    public Chat setPushSettings(final ChatPushSettings pushSettings) {
        this.pushSettings = pushSettings;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Chat setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public Chat setType(final String type) {
        this.type = type;
        return this;
    }
    
    public List<Long> getUsers() {
        return this.users;
    }
    
    public Chat setUsers(final List<Long> users) {
        this.users = users;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.membersCount, this.photo50, this.kicked, this.photo200, this.title, this.type, this.users, this.photo100, this.left, this.isGroupChannel, this.adminId, this.pushSettings, this.id, this.isDefaultPhoto);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Chat chat = (Chat)o;
        return Objects.equals(this.photo50, chat.photo50) && Objects.equals(this.isDefaultPhoto, chat.isDefaultPhoto) && Objects.equals(this.isGroupChannel, chat.isGroupChannel) && Objects.equals(this.kicked, chat.kicked) && Objects.equals(this.title, chat.title) && Objects.equals(this.type, chat.type) && Objects.equals(this.users, chat.users) && Objects.equals(this.left, chat.left) && Objects.equals(this.pushSettings, chat.pushSettings) && Objects.equals(this.adminId, chat.adminId) && Objects.equals(this.membersCount, chat.membersCount) && Objects.equals(this.id, chat.id) && Objects.equals(this.photo100, chat.photo100) && Objects.equals(this.photo200, chat.photo200);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Chat{");
        sb.append("photo50=").append(this.photo50);
        sb.append(", isDefaultPhoto=").append(this.isDefaultPhoto);
        sb.append(", isGroupChannel=").append(this.isGroupChannel);
        sb.append(", kicked=").append(this.kicked);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", users=").append(this.users);
        sb.append(", left=").append(this.left);
        sb.append(", pushSettings=").append(this.pushSettings);
        sb.append(", adminId=").append(this.adminId);
        sb.append(", membersCount=").append(this.membersCount);
        sb.append(", id=").append(this.id);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", photo200=").append(this.photo200);
        sb.append('}');
        return sb.toString();
    }
}
