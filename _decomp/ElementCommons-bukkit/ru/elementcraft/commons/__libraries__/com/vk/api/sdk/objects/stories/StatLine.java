// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatLine implements Validable
{
    @SerializedName("counter")
    private Integer counter;
    @SerializedName("is_unavailable")
    private Boolean isUnavailable;
    @SerializedName("name")
    @Required
    private String name;
    
    public Integer getCounter() {
        return this.counter;
    }
    
    public StatLine setCounter(final Integer counter) {
        this.counter = counter;
        return this;
    }
    
    public Boolean getIsUnavailable() {
        return this.isUnavailable;
    }
    
    public StatLine setIsUnavailable(final Boolean isUnavailable) {
        this.isUnavailable = isUnavailable;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public StatLine setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.counter, this.isUnavailable);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatLine statLine = (StatLine)o;
        return Objects.equals(this.name, statLine.name) && Objects.equals(this.counter, statLine.counter) && Objects.equals(this.isUnavailable, statLine.isUnavailable);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatLine{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", counter=").append(this.counter);
        sb.append(", isUnavailable=").append(this.isUnavailable);
        sb.append('}');
        return sb.toString();
    }
}
