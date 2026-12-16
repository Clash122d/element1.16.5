// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Notification implements Validable
{
    @SerializedName("date")
    private Integer date;
    @SerializedName("feedback")
    private Feedback feedback;
    @SerializedName("inner_type")
    @Required
    private NotificationInnerType innerType;
    @SerializedName("parent")
    private Notification parent;
    @SerializedName("reply")
    private Reply reply;
    @SerializedName("type")
    private String type;
    
    public Integer getDate() {
        return this.date;
    }
    
    public Notification setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Feedback getFeedback() {
        return this.feedback;
    }
    
    public Notification setFeedback(final Feedback feedback) {
        this.feedback = feedback;
        return this;
    }
    
    public NotificationInnerType getInnerType() {
        return this.innerType;
    }
    
    public Notification setInnerType(final NotificationInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public Notification getParent() {
        return this.parent;
    }
    
    public Notification setParent(final Notification parent) {
        this.parent = parent;
        return this;
    }
    
    public Reply getReply() {
        return this.reply;
    }
    
    public Notification setReply(final Reply reply) {
        this.reply = reply;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public Notification setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.feedback, this.parent, this.innerType, this.reply, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Notification notification = (Notification)o;
        return Objects.equals(this.date, notification.date) && Objects.equals(this.feedback, notification.feedback) && Objects.equals(this.parent, notification.parent) && Objects.equals(this.innerType, notification.innerType) && Objects.equals(this.reply, notification.reply) && Objects.equals(this.type, notification.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Notification{");
        sb.append("date=").append(this.date);
        sb.append(", feedback=").append(this.feedback);
        sb.append(", parent=").append(this.parent);
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", reply=").append(this.reply);
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
