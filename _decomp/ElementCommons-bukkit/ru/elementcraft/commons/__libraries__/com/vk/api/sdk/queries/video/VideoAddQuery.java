// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoAddQuery extends AbstractQueryBuilder<VideoAddQuery, OkResponse>
{
    public VideoAddQuery(final VkApiClient client, final UserActor actor, final Integer videoId, final Long ownerId) {
        super(client, "video.add", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
        this.ownerId(ownerId);
    }
    
    public VideoAddQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.add", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("target_id")
    public VideoAddQuery targetId(final Long value) {
        return ((AbstractQueryBuilder<VideoAddQuery, R>)this).unsafeParam("target_id", value);
    }
    
    @ApiParam("video_id")
    public VideoAddQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoAddQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public VideoAddQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoAddQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected VideoAddQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "owner_id", "access_token");
    }
}
