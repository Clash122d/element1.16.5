// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GetSuggestedSourcesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetSuggestedSourcesQuery extends AbstractQueryBuilder<NewsfeedGetSuggestedSourcesQuery, GetSuggestedSourcesResponse>
{
    public NewsfeedGetSuggestedSourcesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getSuggestedSources", GetSuggestedSourcesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public NewsfeedGetSuggestedSourcesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetSuggestedSourcesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public NewsfeedGetSuggestedSourcesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetSuggestedSourcesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("shuffle")
    public NewsfeedGetSuggestedSourcesQuery shuffle(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedGetSuggestedSourcesQuery, R>)this).unsafeParam("shuffle", (boolean)value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetSuggestedSourcesQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedGetSuggestedSourcesQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetSuggestedSourcesQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedGetSuggestedSourcesQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedGetSuggestedSourcesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
