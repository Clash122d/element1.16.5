// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsSavePhotoQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsGetVotersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsGetVotersQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsGetPhotoUploadServerQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsGetByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsGetBackgroundsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsEditQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsDeleteVoteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsCreateQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls.PollsAddVoteQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Polls extends AbstractAction
{
    public Polls(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("polls.addVote")
    public PollsAddVoteQuery addVote(final UserActor actor, final Integer pollId, final Long... answerIds) {
        return new PollsAddVoteQuery(this.getClient(), actor, pollId, answerIds);
    }
    
    @ApiMethod("polls.addVote")
    public PollsAddVoteQuery addVote(final UserActor actor, final Integer pollId, final List<Long> answerIds) {
        return new PollsAddVoteQuery(this.getClient(), actor, pollId, answerIds);
    }
    
    @ApiMethod("polls.addVote")
    public PollsAddVoteQuery addVote(final UserActor actor) {
        return new PollsAddVoteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.create")
    public PollsCreateQuery create(final UserActor actor) {
        return new PollsCreateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.deleteVote")
    public PollsDeleteVoteQuery deleteVote(final UserActor actor, final Integer pollId) {
        return new PollsDeleteVoteQuery(this.getClient(), actor, pollId);
    }
    
    @ApiMethod("polls.deleteVote")
    public PollsDeleteVoteQuery deleteVote(final UserActor actor) {
        return new PollsDeleteVoteQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.edit")
    public PollsEditQuery edit(final UserActor actor, final Integer pollId) {
        return new PollsEditQuery(this.getClient(), actor, pollId);
    }
    
    @ApiMethod("polls.edit")
    public PollsEditQuery edit(final UserActor actor) {
        return new PollsEditQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.getBackgrounds")
    public PollsGetBackgroundsQuery getBackgrounds(final UserActor actor) {
        return new PollsGetBackgroundsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.getById")
    public PollsGetByIdQuery getById(final UserActor actor, final Integer pollId) {
        return new PollsGetByIdQuery(this.getClient(), actor, pollId);
    }
    
    @ApiMethod("polls.getById")
    public PollsGetByIdQuery getById(final UserActor actor) {
        return new PollsGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.getPhotoUploadServer")
    public PollsGetPhotoUploadServerQuery getPhotoUploadServer(final UserActor actor) {
        return new PollsGetPhotoUploadServerQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.getVoters")
    public PollsGetVotersQueryWithFields getVotersWithFields(final UserActor actor, final Integer pollId, final Long[] answerIds, final Fields... fields) {
        return new PollsGetVotersQueryWithFields(this.getClient(), actor, pollId, answerIds, fields);
    }
    
    @ApiMethod("polls.getVoters")
    public PollsGetVotersQueryWithFields getVotersWithFields(final UserActor actor, final Integer pollId, final List<Long> answerIds, final List<Fields> fields) {
        return new PollsGetVotersQueryWithFields(this.getClient(), actor, pollId, answerIds, fields);
    }
    
    @ApiMethod("polls.getVoters")
    public PollsGetVotersQuery getVoters(final UserActor actor, final Integer pollId, final Long... answerIds) {
        return new PollsGetVotersQuery(this.getClient(), actor, pollId, answerIds);
    }
    
    @ApiMethod("polls.getVoters")
    public PollsGetVotersQuery getVoters(final UserActor actor, final Integer pollId, final List<Long> answerIds) {
        return new PollsGetVotersQuery(this.getClient(), actor, pollId, answerIds);
    }
    
    @ApiMethod("polls.getVoters")
    public PollsGetVotersQuery getVoters(final UserActor actor) {
        return new PollsGetVotersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("polls.savePhoto")
    public PollsSavePhotoQuery savePhoto(final UserActor actor) {
        return new PollsSavePhotoQuery(this.getClient(), actor);
    }
}
