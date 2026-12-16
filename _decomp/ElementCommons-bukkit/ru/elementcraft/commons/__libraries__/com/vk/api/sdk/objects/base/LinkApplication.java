// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkApplication implements Validable
{
    @SerializedName("app_id")
    private Number appId;
    @SerializedName("store")
    private LinkApplicationStore store;
    
    public Number getAppId() {
        return this.appId;
    }
    
    public LinkApplication setAppId(final Number appId) {
        this.appId = appId;
        return this;
    }
    
    public LinkApplicationStore getStore() {
        return this.store;
    }
    
    public LinkApplication setStore(final LinkApplicationStore store) {
        this.store = store;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.appId, this.store);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkApplication linkApplication = (LinkApplication)o;
        return Objects.equals(this.store, linkApplication.store) && Objects.equals(this.appId, linkApplication.appId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkApplication{");
        sb.append("store=").append(this.store);
        sb.append(", appId=").append(this.appId);
        sb.append('}');
        return sb.toString();
    }
}
