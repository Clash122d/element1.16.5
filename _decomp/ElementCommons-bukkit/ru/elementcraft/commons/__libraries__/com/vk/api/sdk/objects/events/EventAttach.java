// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.events;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFullMemberStatus;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class EventAttach implements Validable
{
    @SerializedName("address")
    private String address;
    @SerializedName("button_text")
    @Required
    private String buttonText;
    @SerializedName("friends")
    @Required
    private List<Long> friends;
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("is_favorite")
    @Required
    private Boolean isFavorite;
    @SerializedName("member_status")
    private GroupFullMemberStatus memberStatus;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("time")
    private Integer time;
    
    public String getAddress() {
        return this.address;
    }
    
    public EventAttach setAddress(final String address) {
        this.address = address;
        return this;
    }
    
    public String getButtonText() {
        return this.buttonText;
    }
    
    public EventAttach setButtonText(final String buttonText) {
        this.buttonText = buttonText;
        return this;
    }
    
    public List<Long> getFriends() {
        return this.friends;
    }
    
    public EventAttach setFriends(final List<Long> friends) {
        this.friends = friends;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public EventAttach setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public EventAttach setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public GroupFullMemberStatus getMemberStatus() {
        return this.memberStatus;
    }
    
    public EventAttach setMemberStatus(final GroupFullMemberStatus memberStatus) {
        this.memberStatus = memberStatus;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public EventAttach setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getTime() {
        return this.time;
    }
    
    public EventAttach setTime(final Integer time) {
        this.time = time;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.buttonText, this.address, this.memberStatus, this.id, this.text, this.time, this.friends, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EventAttach eventAttach = (EventAttach)o;
        return Objects.equals(this.address, eventAttach.address) && Objects.equals(this.isFavorite, eventAttach.isFavorite) && Objects.equals(this.memberStatus, eventAttach.memberStatus) && Objects.equals(this.buttonText, eventAttach.buttonText) && Objects.equals(this.id, eventAttach.id) && Objects.equals(this.text, eventAttach.text) && Objects.equals(this.time, eventAttach.time) && Objects.equals(this.friends, eventAttach.friends);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("EventAttach{");
        sb.append("address='").append(this.address).append("'");
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", memberStatus=").append(this.memberStatus);
        sb.append(", buttonText='").append(this.buttonText).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", time=").append(this.time);
        sb.append(", friends=").append(this.friends);
        sb.append('}');
        return sb.toString();
    }
}
