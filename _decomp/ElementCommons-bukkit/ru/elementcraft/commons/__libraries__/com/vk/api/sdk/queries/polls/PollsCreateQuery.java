// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.polls;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.CreateBackgroundId;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.responses.CreateResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsCreateQuery extends AbstractQueryBuilder<PollsCreateQuery, CreateResponse>
{
    public PollsCreateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("question")
    public PollsCreateQuery question(final String value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("question", value);
    }
    
    @ApiParam("is_anonymous")
    public PollsCreateQuery isAnonymous(final Boolean value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("is_anonymous", (boolean)value);
    }
    
    @ApiParam("is_multiple")
    public PollsCreateQuery isMultiple(final Boolean value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("is_multiple", (boolean)value);
    }
    
    @ApiParam("end_date")
    public PollsCreateQuery endDate(final Integer value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("end_date", (int)value);
    }
    
    @ApiParam("owner_id")
    public PollsCreateQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("app_id")
    public PollsCreateQuery appId(final Integer value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("app_id", (int)value);
    }
    
    @ApiParam("add_answers")
    public PollsCreateQuery addAnswers(final String value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("add_answers", value);
    }
    
    @ApiParam("photo_id")
    public PollsCreateQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("background_id")
    public PollsCreateQuery backgroundId(final CreateBackgroundId value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("background_id", (EnumParam)value);
    }
    
    @ApiParam("disable_unvote")
    public PollsCreateQuery disableUnvote(final Boolean value) {
        return ((AbstractQueryBuilder<PollsCreateQuery, R>)this).unsafeParam("disable_unvote", (boolean)value);
    }
    
    @Override
    protected PollsCreateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
