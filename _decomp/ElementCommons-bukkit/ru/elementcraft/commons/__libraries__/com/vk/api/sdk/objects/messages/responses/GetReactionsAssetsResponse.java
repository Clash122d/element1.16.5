// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.ReactionAssetItem;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetReactionsAssetsResponse implements Validable
{
    @SerializedName("assets")
    @Required
    private List<ReactionAssetItem> assets;
    @SerializedName("override_assets")
    private List<ReactionAssetItem> overrideAssets;
    @SerializedName("version")
    @Required
    private Integer version;
    
    public List<ReactionAssetItem> getAssets() {
        return this.assets;
    }
    
    public GetReactionsAssetsResponse setAssets(final List<ReactionAssetItem> assets) {
        this.assets = assets;
        return this;
    }
    
    public List<ReactionAssetItem> getOverrideAssets() {
        return this.overrideAssets;
    }
    
    public GetReactionsAssetsResponse setOverrideAssets(final List<ReactionAssetItem> overrideAssets) {
        this.overrideAssets = overrideAssets;
        return this;
    }
    
    public Integer getVersion() {
        return this.version;
    }
    
    public GetReactionsAssetsResponse setVersion(final Integer version) {
        this.version = version;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.assets, this.overrideAssets, this.version);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetReactionsAssetsResponse getReactionsAssetsResponse = (GetReactionsAssetsResponse)o;
        return Objects.equals(this.overrideAssets, getReactionsAssetsResponse.overrideAssets) && Objects.equals(this.assets, getReactionsAssetsResponse.assets) && Objects.equals(this.version, getReactionsAssetsResponse.version);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetReactionsAssetsResponse{");
        sb.append("overrideAssets=").append(this.overrideAssets);
        sb.append(", assets=").append(this.assets);
        sb.append(", version=").append(this.version);
        sb.append('}');
        return sb.toString();
    }
}
