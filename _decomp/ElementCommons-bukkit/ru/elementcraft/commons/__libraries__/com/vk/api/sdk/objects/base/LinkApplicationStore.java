// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkApplicationStore implements Validable
{
    @SerializedName("id")
    private Number id;
    @SerializedName("name")
    private String name;
    
    public Number getId() {
        return this.id;
    }
    
    public LinkApplicationStore setId(final Number id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public LinkApplicationStore setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkApplicationStore linkApplicationStore = (LinkApplicationStore)o;
        return Objects.equals(this.name, linkApplicationStore.name) && Objects.equals(this.id, linkApplicationStore.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkApplicationStore{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
