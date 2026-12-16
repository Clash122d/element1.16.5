// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Region implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("title")
    private String title;
    
    public Integer getId() {
        return this.id;
    }
    
    public Region setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Region setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Region region = (Region)o;
        return Objects.equals(this.id, region.id) && Objects.equals(this.title, region.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Region{");
        sb.append("id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
