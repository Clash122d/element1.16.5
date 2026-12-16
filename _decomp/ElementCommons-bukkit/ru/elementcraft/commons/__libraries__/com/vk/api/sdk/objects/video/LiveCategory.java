// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LiveCategory implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("label")
    @Required
    private String label;
    @SerializedName("sublist")
    private List<LiveCategory> sublist;
    
    public Integer getId() {
        return this.id;
    }
    
    public LiveCategory setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public LiveCategory setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    public List<LiveCategory> getSublist() {
        return this.sublist;
    }
    
    public LiveCategory setSublist(final List<LiveCategory> sublist) {
        this.sublist = sublist;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.sublist, this.id, this.label);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LiveCategory liveCategory = (LiveCategory)o;
        return Objects.equals(this.sublist, liveCategory.sublist) && Objects.equals(this.id, liveCategory.id) && Objects.equals(this.label, liveCategory.label);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LiveCategory{");
        sb.append("sublist=").append(this.sublist);
        sb.append(", id=").append(this.id);
        sb.append(", label='").append(this.label).append("'");
        sb.append('}');
        return sb.toString();
    }
}
