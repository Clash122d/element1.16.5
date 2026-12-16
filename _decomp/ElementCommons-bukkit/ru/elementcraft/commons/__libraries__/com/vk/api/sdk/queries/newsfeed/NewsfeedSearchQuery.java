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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedSearchQuery extends AbstractQueryBuilder<NewsfeedSearchQuery, SearchResponse>
{
    public NewsfeedSearchQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "newsfeed.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public NewsfeedSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public NewsfeedSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("extended")
    public NewsfeedSearchQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("count")
    public NewsfeedSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("latitude")
    public NewsfeedSearchQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public NewsfeedSearchQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("start_time")
    public NewsfeedSearchQuery startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedSearchQuery endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("start_from")
    public NewsfeedSearchQuery startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
