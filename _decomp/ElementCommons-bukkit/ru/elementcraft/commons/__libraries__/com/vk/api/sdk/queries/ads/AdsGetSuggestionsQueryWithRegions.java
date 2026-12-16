// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Lang;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetSuggestionsSection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetSuggestionsRegionsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetSuggestionsQueryWithRegions extends AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, List<GetSuggestionsRegionsResponse>>
{
    public AdsGetSuggestionsQueryWithRegions(final VkApiClient client, final UserActor actor, final GetSuggestionsSection section) {
        super(client, "ads.getSuggestions", Utils.buildParametrizedType(List.class, GetSuggestionsRegionsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.section(section);
    }
    
    @ApiParam("section")
    public AdsGetSuggestionsQueryWithRegions section(final GetSuggestionsSection value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, R>)this).unsafeParam("section", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetSuggestionsQueryWithRegions ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("q")
    public AdsGetSuggestionsQueryWithRegions q(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("country")
    public AdsGetSuggestionsQueryWithRegions country(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("cities")
    public AdsGetSuggestionsQueryWithRegions cities(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, R>)this).unsafeParam("cities", value);
    }
    
    @ApiParam("lang")
    public AdsGetSuggestionsQueryWithRegions lang(final Lang value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithRegions, R>)this).unsafeParam("lang", (EnumParam)value);
    }
    
    @Override
    protected AdsGetSuggestionsQueryWithRegions getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("section", "access_token");
    }
}
