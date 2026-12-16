// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsDeleteVoteQuery extends AbstractQueryBuilder<PollsDeleteVoteQuery, BoolResponse>
{
    public PollsDeleteVoteQuery(final VkApiClient client, final UserActor actor, final Integer pollId) {
        super(client, "polls.deleteVote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
    }
    
    public PollsDeleteVoteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.deleteVote", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PollsDeleteVoteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsDeleteVoteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("poll_id")
    public PollsDeleteVoteQuery pollId(final Integer value) {
        return ((AbstractQueryBuilder<PollsDeleteVoteQuery, R>)this).unsafeParam("poll_id", (int)value);
    }
    
    @ApiParam("is_board")
    public PollsDeleteVoteQuery isBoard(final Boolean value) {
        return ((AbstractQueryBuilder<PollsDeleteVoteQuery, R>)this).unsafeParam("is_board", (boolean)value);
    }
    
    @Override
    protected PollsDeleteVoteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("poll_id", "access_token");
    }
}
