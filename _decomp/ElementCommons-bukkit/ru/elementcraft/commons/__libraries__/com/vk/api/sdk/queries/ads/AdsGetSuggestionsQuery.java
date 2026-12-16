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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetSuggestionsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetSuggestionsQuery extends AbstractQueryBuilder<AdsGetSuggestionsQuery, List<GetSuggestionsResponse>>
{
    public AdsGetSuggestionsQuery(final VkApiClient client, final UserActor actor, final GetSuggestionsSection section) {
        super(client, "ads.getSuggestions", Utils.buildParametrizedType(List.class, GetSuggestionsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.section(section);
    }
    
    public AdsGetSuggestionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getSuggestions", Utils.buildParametrizedType(List.class, GetSuggestionsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("section")
    public AdsGetSuggestionsQuery section(final GetSuggestionsSection value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQuery, R>)this).unsafeParam("section", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetSuggestionsQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("q")
    public AdsGetSuggestionsQuery q(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("country")
    public AdsGetSuggestionsQuery country(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQuery, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("cities")
    public AdsGetSuggestionsQuery cities(final String value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQuery, R>)this).unsafeParam("cities", value);
    }
    
    @ApiParam("lang")
    public AdsGetSuggestionsQuery lang(final Lang value) {
        return ((AbstractQueryBuilder<AdsGetSuggestionsQuery, R>)this).unsafeParam("lang", (EnumParam)value);
    }
    
    @Override
    protected AdsGetSuggestionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("section", "access_token");
    }
}
