// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class NoteComment implements Validable
{
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("message")
    @Required
    private String message;
    @SerializedName("nid")
    @Required
    private Integer nid;
    @SerializedName("oid")
    @Required
    private Integer oid;
    @SerializedName("reply_to")
    private Integer replyTo;
    @SerializedName("uid")
    @Required
    private Integer uid;
    
    public Integer getDate() {
        return this.date;
    }
    
    public NoteComment setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public NoteComment setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public NoteComment setMessage(final String message) {
        this.message = message;
        return this;
    }
    
    public Integer getNid() {
        return this.nid;
    }
    
    public NoteComment setNid(final Integer nid) {
        this.nid = nid;
        return this;
    }
    
    public Integer getOid() {
        return this.oid;
    }
    
    public NoteComment setOid(final Integer oid) {
        this.oid = oid;
        return this;
    }
    
    public Integer getReplyTo() {
        return this.replyTo;
    }
    
    public NoteComment setReplyTo(final Integer replyTo) {
        this.replyTo = replyTo;
        return this;
    }
    
    public Integer getUid() {
        return this.uid;
    }
    
    public NoteComment setUid(final Integer uid) {
        this.uid = uid;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.uid, this.replyTo, this.nid, this.id, this.oid, this.message);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final NoteComment noteComment = (NoteComment)o;
        return Objects.equals(this.date, noteComment.date) && Objects.equals(this.uid, noteComment.uid) && Objects.equals(this.replyTo, noteComment.replyTo) && Objects.equals(this.nid, noteComment.nid) && Objects.equals(this.id, noteComment.id) && Objects.equals(this.oid, noteComment.oid) && Objects.equals(this.message, noteComment.message);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("NoteComment{");
        sb.append("date=").append(this.date);
        sb.append(", uid=").append(this.uid);
        sb.append(", replyTo=").append(this.replyTo);
        sb.append(", nid=").append(this.nid);
        sb.append(", id=").append(this.id);
        sb.append(", oid=").append(this.oid);
        sb.append(", message='").append(this.message).append("'");
        sb.append('}');
        return sb.toString();
    }
}
