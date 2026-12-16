// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GetMentionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetMentionsQuery extends AbstractQueryBuilder<NewsfeedGetMentionsQuery, GetMentionsResponse>
{
    public NewsfeedGetMentionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getMentions", GetMentionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public NewsfeedGetMentionsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NewsfeedGetMentionsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("start_time")
    public NewsfeedGetMentionsQuery startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetMentionsQuery, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedGetMentionsQuery endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetMentionsQuery, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("offset")
    public NewsfeedGetMentionsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetMentionsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public NewsfeedGetMentionsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetMentionsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected NewsfeedGetMentionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
