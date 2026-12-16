// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LongpollParams implements Validable
{
    @SerializedName("key")
    @Required
    private String key;
    @SerializedName("pts")
    private Integer pts;
    @SerializedName("server")
    @Required
    private String server;
    @SerializedName("ts")
    @Required
    private Integer ts;
    
    public String getKey() {
        return this.key;
    }
    
    public LongpollParams setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public Integer getPts() {
        return this.pts;
    }
    
    public LongpollParams setPts(final Integer pts) {
        this.pts = pts;
        return this;
    }
    
    public String getServer() {
        return this.server;
    }
    
    public LongpollParams setServer(final String server) {
        this.server = server;
        return this;
    }
    
    public Integer getTs() {
        return this.ts;
    }
    
    public LongpollParams setTs(final Integer ts) {
        this.ts = ts;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.server, this.key, this.pts, this.ts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongpollParams longpollParams = (LongpollParams)o;
        return Objects.equals(this.server, longpollParams.server) && Objects.equals(this.key, longpollParams.key) && Objects.equals(this.pts, longpollParams.pts) && Objects.equals(this.ts, longpollParams.ts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LongpollParams{");
        sb.append("server='").append(this.server).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append(", pts=").append(this.pts);
        sb.append(", ts=").append(this.ts);
        sb.append('}');
        return sb.toString();
    }
}
