// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatCategory implements Validable
{
    @SerializedName("header")
    @Required
    private String header;
    @SerializedName("lines")
    @Required
    private List<StatLine> lines;
    
    public String getHeader() {
        return this.header;
    }
    
    public StatCategory setHeader(final String header) {
        this.header = header;
        return this;
    }
    
    public List<StatLine> getLines() {
        return this.lines;
    }
    
    public StatCategory setLines(final List<StatLine> lines) {
        this.lines = lines;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.header, this.lines);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatCategory statCategory = (StatCategory)o;
        return Objects.equals(this.header, statCategory.header) && Objects.equals(this.lines, statCategory.lines);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatCategory{");
        sb.append("header='").append(this.header).append("'");
        sb.append(", lines=").append(this.lines);
        sb.append('}');
        return sb.toString();
    }
}
