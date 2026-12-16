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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.responses.SavePhotoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PollsSavePhotoQuery extends AbstractQueryBuilder<PollsSavePhotoQuery, SavePhotoResponse>
{
    public PollsSavePhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "polls.savePhoto", SavePhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("photo")
    public PollsSavePhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PollsSavePhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("hash")
    public PollsSavePhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PollsSavePhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @Override
    protected PollsSavePhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
