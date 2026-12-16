// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.EditBackgroundId;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsEditQuery extends AbstractQueryBuilder<PollsEditQuery, OkResponse>
{
    public PollsEditQuery(final VkApiClient client, final UserActor actor, final Integer pollId) {
        super(client, "polls.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
    }
    
    public PollsEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PollsEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("poll_id")
    public PollsEditQuery pollId(final Integer value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("poll_id", (int)value);
    }
    
    @ApiParam("question")
    public PollsEditQuery question(final String value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("question", value);
    }
    
    @ApiParam("add_answers")
    public PollsEditQuery addAnswers(final String value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("add_answers", value);
    }
    
    @ApiParam("edit_answers")
    public PollsEditQuery editAnswers(final String value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("edit_answers", value);
    }
    
    @ApiParam("delete_answers")
    public PollsEditQuery deleteAnswers(final String value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("delete_answers", value);
    }
    
    @ApiParam("end_date")
    public PollsEditQuery endDate(final Integer value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("end_date", (int)value);
    }
    
    @ApiParam("photo_id")
    public PollsEditQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("background_id")
    public PollsEditQuery backgroundId(final EditBackgroundId value) {
        return ((AbstractQueryBuilder<PollsEditQuery, R>)this).unsafeParam("background_id", (EnumParam)value);
    }
    
    @Override
    protected PollsEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("poll_id", "access_token");
    }
}
