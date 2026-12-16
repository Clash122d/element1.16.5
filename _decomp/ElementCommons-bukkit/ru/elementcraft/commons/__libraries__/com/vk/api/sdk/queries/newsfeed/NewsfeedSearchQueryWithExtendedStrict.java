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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.SearchExtendedStrictResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedSearchQueryWithExtendedStrict extends AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, SearchExtendedStrictResponse>
{
    public NewsfeedSearchQueryWithExtendedStrict(final VkApiClient client, final ServiceActor actor) {
        super(client, "newsfeed.search", SearchExtendedStrictResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.extended(true);
    }
    
    public NewsfeedSearchQueryWithExtendedStrict(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.search", SearchExtendedStrictResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("q")
    public NewsfeedSearchQueryWithExtendedStrict q(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("extended")
    public NewsfeedSearchQueryWithExtendedStrict extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("count")
    public NewsfeedSearchQueryWithExtendedStrict count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("latitude")
    public NewsfeedSearchQueryWithExtendedStrict latitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public NewsfeedSearchQueryWithExtendedStrict longitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("start_time")
    public NewsfeedSearchQueryWithExtendedStrict startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedSearchQueryWithExtendedStrict endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("start_from")
    public NewsfeedSearchQueryWithExtendedStrict startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQueryWithExtendedStrict fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQueryWithExtendedStrict fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithExtendedStrict, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedSearchQueryWithExtendedStrict getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
