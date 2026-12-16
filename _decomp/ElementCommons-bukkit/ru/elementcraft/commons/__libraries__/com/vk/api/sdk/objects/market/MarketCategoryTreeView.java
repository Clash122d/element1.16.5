// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketCategoryTreeView implements Validable
{
    @SerializedName("root_path")
    private List<String> rootPath;
    @SerializedName("selected")
    private Boolean selected;
    @SerializedName("type")
    private MarketCategoryTreeViewType type;
    
    public List<String> getRootPath() {
        return this.rootPath;
    }
    
    public MarketCategoryTreeView setRootPath(final List<String> rootPath) {
        this.rootPath = rootPath;
        return this;
    }
    
    public Boolean getSelected() {
        return this.selected;
    }
    
    public MarketCategoryTreeView setSelected(final Boolean selected) {
        this.selected = selected;
        return this;
    }
    
    public MarketCategoryTreeViewType getType() {
        return this.type;
    }
    
    public MarketCategoryTreeView setType(final MarketCategoryTreeViewType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rootPath, this.type, this.selected);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketCategoryTreeView marketCategoryTreeView = (MarketCategoryTreeView)o;
        return Objects.equals(this.rootPath, marketCategoryTreeView.rootPath) && Objects.equals(this.type, marketCategoryTreeView.type) && Objects.equals(this.selected, marketCategoryTreeView.selected);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketCategoryTreeView{");
        sb.append("rootPath='").append(this.rootPath).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", selected=").append(this.selected);
        sb.append('}');
        return sb.toString();
    }
}
