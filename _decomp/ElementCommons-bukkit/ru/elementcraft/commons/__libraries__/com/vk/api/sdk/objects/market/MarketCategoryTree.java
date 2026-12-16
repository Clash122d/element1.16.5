// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketCategoryTree implements Validable
{
    @SerializedName("children")
    private List<MarketCategoryTree> children;
    @SerializedName("icon_name")
    private String iconName;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("page_description")
    private String pageDescription;
    @SerializedName("page_title")
    private String pageTitle;
    @SerializedName("seo_name")
    private String seoName;
    @SerializedName("url")
    private String url;
    @SerializedName("view")
    private MarketCategoryTreeView view;
    
    public List<MarketCategoryTree> getChildren() {
        return this.children;
    }
    
    public MarketCategoryTree setChildren(final List<MarketCategoryTree> children) {
        this.children = children;
        return this;
    }
    
    public String getIconName() {
        return this.iconName;
    }
    
    public MarketCategoryTree setIconName(final String iconName) {
        this.iconName = iconName;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketCategoryTree setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public MarketCategoryTree setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getPageDescription() {
        return this.pageDescription;
    }
    
    public MarketCategoryTree setPageDescription(final String pageDescription) {
        this.pageDescription = pageDescription;
        return this;
    }
    
    public String getPageTitle() {
        return this.pageTitle;
    }
    
    public MarketCategoryTree setPageTitle(final String pageTitle) {
        this.pageTitle = pageTitle;
        return this;
    }
    
    public String getSeoName() {
        return this.seoName;
    }
    
    public MarketCategoryTree setSeoName(final String seoName) {
        this.seoName = seoName;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public MarketCategoryTree setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    public MarketCategoryTreeView getView() {
        return this.view;
    }
    
    public MarketCategoryTree setView(final MarketCategoryTreeView view) {
        this.view = view;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.view, this.children, this.iconName, this.pageTitle, this.name, this.pageDescription, this.id, this.url, this.seoName);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketCategoryTree marketCategoryTree = (MarketCategoryTree)o;
        return Objects.equals(this.view, marketCategoryTree.view) && Objects.equals(this.children, marketCategoryTree.children) && Objects.equals(this.pageTitle, marketCategoryTree.pageTitle) && Objects.equals(this.name, marketCategoryTree.name) && Objects.equals(this.seoName, marketCategoryTree.seoName) && Objects.equals(this.id, marketCategoryTree.id) && Objects.equals(this.iconName, marketCategoryTree.iconName) && Objects.equals(this.url, marketCategoryTree.url) && Objects.equals(this.pageDescription, marketCategoryTree.pageDescription);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketCategoryTree{");
        sb.append("view=").append(this.view);
        sb.append(", children=").append(this.children);
        sb.append(", pageTitle='").append(this.pageTitle).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", seoName='").append(this.seoName).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", iconName='").append(this.iconName).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append(", pageDescription='").append(this.pageDescription).append("'");
        sb.append('}');
        return sb.toString();
    }
}
