// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.responses.GetVotersResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsGetVotersQuery extends AbstractQueryBuilder<PollsGetVotersQuery, List<GetVotersResponse>>
{
    public PollsGetVotersQuery(final VkApiClient client, final UserActor actor, final Integer pollId, final Long... answerIds) {
        super(client, "polls.getVoters", Utils.buildParametrizedType(List.class, GetVotersResponse.class));
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
        this.answerIds(answerIds);
    }
    
    public PollsGetVotersQuery(final VkApiClient client, final UserActor actor, final Integer pollId, final List<Long> answerIds) {
        super(client, "polls.getVoters", Utils.buildParametrizedType(List.class, GetVotersResponse.class));
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
        this.answerIds(answerIds);
    }
    
    public PollsGetVotersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.getVoters", Utils.buildParametrizedType(List.class, GetVotersResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PollsGetVotersQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("poll_id")
    public PollsGetVotersQuery pollId(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("poll_id", (int)value);
    }
    
    @ApiParam("is_board")
    public PollsGetVotersQuery isBoard(final Boolean value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("is_board", (boolean)value);
    }
    
    @ApiParam("friends_only")
    public PollsGetVotersQuery friendsOnly(final Boolean value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("friends_only", (boolean)value);
    }
    
    @ApiParam("offset")
    public PollsGetVotersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PollsGetVotersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("name_case")
    public PollsGetVotersQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("answer_ids")
    public PollsGetVotersQuery answerIds(final Long... value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("answer_ids", value);
    }
    
    @ApiParam("answer_ids")
    public PollsGetVotersQuery answerIds(final List<Long> value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("answer_ids", value);
    }
    
    @ApiParam("fields")
    public PollsGetVotersQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public PollsGetVotersQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<PollsGetVotersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected PollsGetVotersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("poll_id", "answer_ids", "access_token");
    }
}
