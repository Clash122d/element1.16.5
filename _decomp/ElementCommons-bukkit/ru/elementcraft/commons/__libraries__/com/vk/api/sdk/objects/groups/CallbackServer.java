// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CallbackServer implements Validable
{
    @SerializedName("creator_id")
    @Required
    private Integer creatorId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("secret_key")
    @Required
    private String secretKey;
    @SerializedName("status")
    @Required
    private CallbackServerStatus status;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("url")
    @Required
    private String url;
    
    public Integer getCreatorId() {
        return this.creatorId;
    }
    
    public CallbackServer setCreatorId(final Integer creatorId) {
        this.creatorId = creatorId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public CallbackServer setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getSecretKey() {
        return this.secretKey;
    }
    
    public CallbackServer setSecretKey(final String secretKey) {
        this.secretKey = secretKey;
        return this;
    }
    
    public CallbackServerStatus getStatus() {
        return this.status;
    }
    
    public CallbackServer setStatus(final CallbackServerStatus status) {
        this.status = status;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public CallbackServer setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public CallbackServer setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.secretKey, this.creatorId, this.id, this.title, this.url, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CallbackServer callbackServer = (CallbackServer)o;
        return Objects.equals(this.secretKey, callbackServer.secretKey) && Objects.equals(this.creatorId, callbackServer.creatorId) && Objects.equals(this.id, callbackServer.id) && Objects.equals(this.title, callbackServer.title) && Objects.equals(this.url, callbackServer.url) && Objects.equals(this.status, callbackServer.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CallbackServer{");
        sb.append("secretKey='").append(this.secretKey).append("'");
        sb.append(", creatorId=").append(this.creatorId);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
