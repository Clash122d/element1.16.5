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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.SearchExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedSearchQueryWithExtended extends AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, SearchExtendedResponse>
{
    public NewsfeedSearchQueryWithExtended(final VkApiClient client, final ServiceActor actor) {
        super(client, "newsfeed.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.extended(true);
    }
    
    public NewsfeedSearchQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("q")
    public NewsfeedSearchQueryWithExtended q(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("extended")
    protected NewsfeedSearchQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("count")
    public NewsfeedSearchQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("latitude")
    public NewsfeedSearchQueryWithExtended latitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public NewsfeedSearchQueryWithExtended longitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("start_time")
    public NewsfeedSearchQueryWithExtended startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedSearchQueryWithExtended endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("start_from")
    public NewsfeedSearchQueryWithExtended startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedSearchQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
