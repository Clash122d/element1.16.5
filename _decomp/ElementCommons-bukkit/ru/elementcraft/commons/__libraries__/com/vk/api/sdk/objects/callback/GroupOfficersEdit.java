// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupOfficersEdit implements Validable, CallbackEvent
{
    @SerializedName("admin_id")
    @Required
    private Long adminId;
    @SerializedName("level_new")
    @Required
    private GroupOfficerRole levelNew;
    @SerializedName("level_old")
    @Required
    private GroupOfficerRole levelOld;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Long getAdminId() {
        return this.adminId;
    }
    
    public GroupOfficersEdit setAdminId(final Long adminId) {
        this.adminId = adminId;
        return this;
    }
    
    public GroupOfficerRole getLevelNew() {
        return this.levelNew;
    }
    
    public GroupOfficersEdit setLevelNew(final GroupOfficerRole levelNew) {
        this.levelNew = levelNew;
        return this;
    }
    
    public GroupOfficerRole getLevelOld() {
        return this.levelOld;
    }
    
    public GroupOfficersEdit setLevelOld(final GroupOfficerRole levelOld) {
        this.levelOld = levelOld;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public GroupOfficersEdit setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.levelOld, this.adminId, this.userId, this.levelNew);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupOfficersEdit groupOfficersEdit = (GroupOfficersEdit)o;
        return Objects.equals(this.levelOld, groupOfficersEdit.levelOld) && Objects.equals(this.userId, groupOfficersEdit.userId) && Objects.equals(this.adminId, groupOfficersEdit.adminId) && Objects.equals(this.levelNew, groupOfficersEdit.levelNew);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupOfficersEdit{");
        sb.append("levelOld=").append(this.levelOld);
        sb.append(", userId=").append(this.userId);
        sb.append(", adminId=").append(this.adminId);
        sb.append(", levelNew=").append(this.levelNew);
        sb.append('}');
        return sb.toString();
    }
}
