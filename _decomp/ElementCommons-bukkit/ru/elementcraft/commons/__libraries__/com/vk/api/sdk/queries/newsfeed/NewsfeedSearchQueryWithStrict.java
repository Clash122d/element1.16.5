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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.SearchStrictResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedSearchQueryWithStrict extends AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, SearchStrictResponse>
{
    public NewsfeedSearchQueryWithStrict(final VkApiClient client, final ServiceActor actor) {
        super(client, "newsfeed.search", SearchStrictResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public NewsfeedSearchQueryWithStrict(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.search", SearchStrictResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public NewsfeedSearchQueryWithStrict q(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("extended")
    public NewsfeedSearchQueryWithStrict extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("count")
    public NewsfeedSearchQueryWithStrict count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("latitude")
    public NewsfeedSearchQueryWithStrict latitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public NewsfeedSearchQueryWithStrict longitude(final Number value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("start_time")
    public NewsfeedSearchQueryWithStrict startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedSearchQueryWithStrict endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("start_from")
    public NewsfeedSearchQueryWithStrict startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQueryWithStrict fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedSearchQueryWithStrict fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedSearchQueryWithStrict, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedSearchQueryWithStrict getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
