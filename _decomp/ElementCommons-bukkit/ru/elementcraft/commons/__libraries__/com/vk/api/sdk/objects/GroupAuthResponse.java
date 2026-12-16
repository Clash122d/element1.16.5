// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.deserializers.GroupAuthResponseDeserializer;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.JsonAdapter;

@JsonAdapter(GroupAuthResponseDeserializer.class)
public class GroupAuthResponse
{
    private Map<Integer, String> accessTokens;
    @SerializedName("expires_in")
    private Integer expiresIn;
    @SerializedName("error")
    private String error;
    
    public GroupAuthResponse(final Map<Integer, String> accessTokens, final Integer expiresIn, final String error) {
        this.accessTokens = accessTokens;
        this.expiresIn = expiresIn;
        this.error = error;
    }
    
    public Map<Integer, String> getAccessTokens() {
        return this.accessTokens;
    }
    
    public Integer getExpiresIn() {
        return this.expiresIn;
    }
    
    public String getError() {
        return this.error;
    }
}
