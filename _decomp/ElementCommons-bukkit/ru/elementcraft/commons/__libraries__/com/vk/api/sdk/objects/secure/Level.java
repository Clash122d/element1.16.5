// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Level implements Validable
{
    @SerializedName("level")
    private Integer level;
    @SerializedName("uid")
    private Integer uid;
    
    public Integer getLevel() {
        return this.level;
    }
    
    public Level setLevel(final Integer level) {
        this.level = level;
        return this;
    }
    
    public Integer getUid() {
        return this.uid;
    }
    
    public Level setUid(final Integer uid) {
        this.uid = uid;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uid, this.level);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Level level = (Level)o;
        return Objects.equals(this.uid, level.uid) && Objects.equals(level, level.level);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Level{");
        sb.append("uid=").append(this.uid);
        sb.append(", level=").append(this.level);
        sb.append('}');
        return sb.toString();
    }
}
