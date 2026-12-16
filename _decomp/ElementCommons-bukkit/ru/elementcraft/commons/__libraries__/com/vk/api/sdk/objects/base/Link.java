// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Link extends LinkNoProduct implements Validable
{
    @SerializedName("product")
    private LinkProduct product;
    @SerializedName("text")
    private String text;
    
    public LinkProduct getProduct() {
        return this.product;
    }
    
    public Link setProduct(final LinkProduct product) {
        this.product = product;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Link setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.product, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Link link = (Link)o;
        return Objects.equals(this.product, link.product) && Objects.equals(this.text, link.text);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Link{");
        sb.append("product=").append(this.product);
        sb.append(", text='").append(this.text).append("'");
        sb.append('}');
        return sb.toString();
    }
}
