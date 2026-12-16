// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsAddVoteQuery extends AbstractQueryBuilder<PollsAddVoteQuery, BoolResponse>
{
    public PollsAddVoteQuery(final VkApiClient client, final UserActor actor, final Integer pollId, final Long... answerIds) {
        super(client, "polls.addVote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
        this.answerIds(answerIds);
    }
    
    public PollsAddVoteQuery(final VkApiClient client, final UserActor actor, final Integer pollId, final List<Long> answerIds) {
        super(client, "polls.addVote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
        this.answerIds(answerIds);
    }
    
    public PollsAddVoteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.addVote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PollsAddVoteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsAddVoteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("poll_id")
    public PollsAddVoteQuery pollId(final Integer value) {
        return ((AbstractQueryBuilder<PollsAddVoteQuery, R>)this).unsafeParam("poll_id", (int)value);
    }
    
    @ApiParam("is_board")
    public PollsAddVoteQuery isBoard(final Boolean value) {
        return ((AbstractQueryBuilder<PollsAddVoteQuery, R>)this).unsafeParam("is_board", (boolean)value);
    }
    
    @ApiParam("answer_ids")
    public PollsAddVoteQuery answerIds(final Long... value) {
        return ((AbstractQueryBuilder<PollsAddVoteQuery, R>)this).unsafeParam("answer_ids", value);
    }
    
    @ApiParam("answer_ids")
    public PollsAddVoteQuery answerIds(final List<Long> value) {
        return ((AbstractQueryBuilder<PollsAddVoteQuery, R>)this).unsafeParam("answer_ids", value);
    }
    
    @Override
    protected PollsAddVoteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("poll_id", "answer_ids", "access_token");
    }
}
