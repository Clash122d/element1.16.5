// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.CommentsFilters;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetCommentsQuery extends AbstractQueryBuilder<NewsfeedGetCommentsQuery, GetCommentsResponse>
{
    public NewsfeedGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public NewsfeedGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("reposts")
    public NewsfeedGetCommentsQuery reposts(final String value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("reposts", value);
    }
    
    @ApiParam("start_time")
    public NewsfeedGetCommentsQuery startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedGetCommentsQuery endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("last_comments_count")
    public NewsfeedGetCommentsQuery lastCommentsCount(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("last_comments_count", (int)value);
    }
    
    @ApiParam("start_from")
    public NewsfeedGetCommentsQuery startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("filters")
    public NewsfeedGetCommentsQuery filters(final CommentsFilters... value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("filters", (EnumParam[])value);
    }
    
    @ApiParam("filters")
    public NewsfeedGetCommentsQuery filters(final List<CommentsFilters> value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetCommentsQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetCommentsQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
