// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.search;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.search.responses.GetHintsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class SearchGetHintsQuery extends AbstractQueryBuilder<SearchGetHintsQuery, GetHintsResponse>
{
    public SearchGetHintsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "search.getHints", GetHintsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public SearchGetHintsQuery q(final String value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("offset")
    public SearchGetHintsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("limit")
    public SearchGetHintsQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("search_global")
    public SearchGetHintsQuery searchGlobal(final Boolean value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("search_global", (boolean)value);
    }
    
    @ApiParam("filters")
    public SearchGetHintsQuery filters(final String... value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("filters")
    public SearchGetHintsQuery filters(final List<String> value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("fields")
    public SearchGetHintsQuery fields(final String... value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public SearchGetHintsQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<SearchGetHintsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected SearchGetHintsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
