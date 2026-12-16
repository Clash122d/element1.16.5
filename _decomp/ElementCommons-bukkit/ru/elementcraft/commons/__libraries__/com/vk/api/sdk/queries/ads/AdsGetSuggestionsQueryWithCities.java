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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetSuggestionsCitiesResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetSuggestionsQueryWithCities extends AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, List<GetSuggestionsCitiesResponse>>
{
    public AdsGetSuggestionsQueryWithCities(final VkApiClient client, final UserActor actor, final GetSuggestionsSection section, final String cities) {
        super(client, "ads.getSuggestions", Utils.buildParametrizedType(List.class, GetSuggestionsCitiesResponse.class));
        this.accessToken(actor.getAccessToken());
        this.section(section);
        this.cities(cities);
    }
    
    @ApiParam("section")
    public AdsGetSuggestionsQueryWithCities section(final GetSuggestionsSection value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, R>)this).unsafeParam("section", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetSuggestionsQueryWithCities ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("q")
    public AdsGetSuggestionsQueryWithCities q(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("country")
    public AdsGetSuggestionsQueryWithCities country(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("cities")
    protected AdsGetSuggestionsQueryWithCities cities(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, R>)this).unsafeParam("cities", value);
    }
    
    @ApiParam("lang")
    public AdsGetSuggestionsQueryWithCities lang(final Lang value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithCities, R>)this).unsafeParam("lang", (EnumParam)value);
    }
    
    @Override
    protected AdsGetSuggestionsQueryWithCities getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("section", "access_token");
    }
}
