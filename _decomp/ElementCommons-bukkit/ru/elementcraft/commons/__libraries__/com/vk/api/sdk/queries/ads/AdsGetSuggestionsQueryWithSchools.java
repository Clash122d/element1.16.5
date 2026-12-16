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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetSuggestionsSchoolsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetSuggestionsQueryWithSchools extends AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, List<GetSuggestionsSchoolsResponse>>
{
    public AdsGetSuggestionsQueryWithSchools(final VkApiClient client, final UserActor actor, final GetSuggestionsSection section) {
        super(client, "ads.getSuggestions", Utils.buildParametrizedType(List.class, GetSuggestionsSchoolsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.section(section);
    }
    
    @ApiParam("section")
    public AdsGetSuggestionsQueryWithSchools section(final GetSuggestionsSection value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, R>)this).unsafeParam("section", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetSuggestionsQueryWithSchools ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("q")
    public AdsGetSuggestionsQueryWithSchools q(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("country")
    public AdsGetSuggestionsQueryWithSchools country(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("cities")
    public AdsGetSuggestionsQueryWithSchools cities(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, R>)this).unsafeParam("cities", value);
    }
    
    @ApiParam("lang")
    public AdsGetSuggestionsQueryWithSchools lang(final Lang value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQueryWithSchools, R>)this).unsafeParam("lang", (EnumParam)value);
    }
    
    @Override
    protected AdsGetSuggestionsQueryWithSchools getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("section", "access_token");
    }
}
