// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets.WidgetPage;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetPagesResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("pages")
    @Required
    private List<WidgetPage> pages;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetPagesResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<WidgetPage> getPages() {
        return this.pages;
    }
    
    public GetPagesResponse setPages(final List<WidgetPage> pages) {
        this.pages = pages;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.pages, this.count);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetPagesResponse getPagesResponse = (GetPagesResponse)o;
        return Objects.equals(this.pages, getPagesResponse.pages) && Objects.equals(this.count, getPagesResponse.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetPagesResponse{");
        sb.append("pages=").append(this.pages);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
