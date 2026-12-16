// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.responses.GetByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsGetByIdQuery extends AbstractQueryBuilder<PollsGetByIdQuery, GetByIdResponse>
{
    public PollsGetByIdQuery(final VkApiClient client, final UserActor actor, final Integer pollId) {
        super(client, "polls.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
    }
    
    public PollsGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PollsGetByIdQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("is_board")
    public PollsGetByIdQuery isBoard(final Boolean value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("is_board", (boolean)value);
    }
    
    @ApiParam("poll_id")
    public PollsGetByIdQuery pollId(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("poll_id", (int)value);
    }
    
    @ApiParam("extended")
    public PollsGetByIdQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("friends_count")
    public PollsGetByIdQuery friendsCount(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("friends_count", (int)value);
    }
    
    @ApiParam("name_case")
    public PollsGetByIdQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public PollsGetByIdQuery fields(final String... value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public PollsGetByIdQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<PollsGetByIdQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected PollsGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("poll_id", "access_token");
    }
}
