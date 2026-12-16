// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.responses.GetVotersFieldsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsGetVotersQueryWithFields extends AbstractQueryBuilder<PollsGetVotersQueryWithFields, List<GetVotersFieldsResponse>>
{
    public PollsGetVotersQueryWithFields(final VkApiClient client, final UserActor actor, final Integer pollId, final Long[] answerIds, final Fields... fields) {
        super(client, "polls.getVoters", Utils.buildParametrizedType(List.class, GetVotersFieldsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
        this.answerIds(answerIds);
        this.fields(fields);
    }
    
    public PollsGetVotersQueryWithFields(final VkApiClient client, final UserActor actor, final Integer pollId, final List<Long> answerIds, final List<Fields> fields) {
        super(client, "polls.getVoters", Utils.buildParametrizedType(List.class, GetVotersFieldsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.pollId(pollId);
        this.answerIds(answerIds);
        this.fields(fields);
    }
    
    @ApiParam("owner_id")
    public PollsGetVotersQueryWithFields ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("poll_id")
    public PollsGetVotersQueryWithFields pollId(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("poll_id", (int)value);
    }
    
    @ApiParam("is_board")
    public PollsGetVotersQueryWithFields isBoard(final Boolean value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("is_board", (boolean)value);
    }
    
    @ApiParam("friends_only")
    public PollsGetVotersQueryWithFields friendsOnly(final Boolean value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("friends_only", (boolean)value);
    }
    
    @ApiParam("offset")
    public PollsGetVotersQueryWithFields offset(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PollsGetVotersQueryWithFields count(final Integer value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("name_case")
    public PollsGetVotersQueryWithFields nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("answer_ids")
    public PollsGetVotersQueryWithFields answerIds(final Long... value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("answer_ids", value);
    }
    
    @ApiParam("answer_ids")
    public PollsGetVotersQueryWithFields answerIds(final List<Long> value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("answer_ids", value);
    }
    
    @ApiParam("fields")
    protected PollsGetVotersQueryWithFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    protected PollsGetVotersQueryWithFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<PollsGetVotersQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected PollsGetVotersQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("poll_id", "answer_ids", "access_token");
    }
}
