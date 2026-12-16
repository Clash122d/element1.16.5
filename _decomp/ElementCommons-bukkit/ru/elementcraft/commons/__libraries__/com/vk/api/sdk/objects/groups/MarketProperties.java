// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketProperties implements Validable
{
    @SerializedName("has_market_app")
    private Boolean hasMarketApp;
    @SerializedName("market")
    private MarketInfo market;
    @SerializedName("using_vkpay_market_app")
    private Boolean usingVkpayMarketApp;
    
    public Boolean getHasMarketApp() {
        return this.hasMarketApp;
    }
    
    public MarketProperties setHasMarketApp(final Boolean hasMarketApp) {
        this.hasMarketApp = hasMarketApp;
        return this;
    }
    
    public MarketInfo getMarket() {
        return this.market;
    }
    
    public MarketProperties setMarket(final MarketInfo market) {
        this.market = market;
        return this;
    }
    
    public Boolean getUsingVkpayMarketApp() {
        return this.usingVkpayMarketApp;
    }
    
    public MarketProperties setUsingVkpayMarketApp(final Boolean usingVkpayMarketApp) {
        this.usingVkpayMarketApp = usingVkpayMarketApp;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.market, this.hasMarketApp, this.usingVkpayMarketApp);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketProperties marketProperties = (MarketProperties)o;
        return Objects.equals(this.market, marketProperties.market) && Objects.equals(this.hasMarketApp, marketProperties.hasMarketApp) && Objects.equals(this.usingVkpayMarketApp, marketProperties.usingVkpayMarketApp);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketProperties{");
        sb.append("market=").append(this.market);
        sb.append(", hasMarketApp=").append(this.hasMarketApp);
        sb.append(", usingVkpayMarketApp=").append(this.usingVkpayMarketApp);
        sb.append('}');
        return sb.toString();
    }
}
