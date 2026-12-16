// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetMiniAppPoliciesResponse implements Validable
{
    @SerializedName("privacy_policy")
    private URI privacyPolicy;
    @SerializedName("terms")
    private URI terms;
    
    public URI getPrivacyPolicy() {
        return this.privacyPolicy;
    }
    
    public GetMiniAppPoliciesResponse setPrivacyPolicy(final URI privacyPolicy) {
        this.privacyPolicy = privacyPolicy;
        return this;
    }
    
    public URI getTerms() {
        return this.terms;
    }
    
    public GetMiniAppPoliciesResponse setTerms(final URI terms) {
        this.terms = terms;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.terms, this.privacyPolicy);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetMiniAppPoliciesResponse getMiniAppPoliciesResponse = (GetMiniAppPoliciesResponse)o;
        return Objects.equals(this.terms, getMiniAppPoliciesResponse.terms) && Objects.equals(this.privacyPolicy, getMiniAppPoliciesResponse.privacyPolicy);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetMiniAppPoliciesResponse{");
        sb.append("terms=").append(this.terms);
        sb.append(", privacyPolicy=").append(this.privacyPolicy);
        sb.append('}');
        return sb.toString();
    }
}
