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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.GetUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsGetPhotoUploadServerQuery extends AbstractQueryBuilder<PollsGetPhotoUploadServerQuery, GetUploadServerResponse>
{
    public PollsGetPhotoUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.getPhotoUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PollsGetPhotoUploadServerQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PollsGetPhotoUploadServerQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected PollsGetPhotoUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
