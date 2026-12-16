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

public class VideoDeleteQuery extends AbstractQueryBuilder<VideoDeleteQuery, OkResponse>
{
    public VideoDeleteQuery(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
    }
    
    public VideoDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.delete", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("video_id")
    public VideoDeleteQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoDeleteQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public VideoDeleteQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoDeleteQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("target_id")
    public VideoDeleteQuery targetId(final Long value) {
        return ((AbstractQueryBuilder<VideoDeleteQuery, R>)this).unsafeParam("target_id", value);
    }
    
    @Override
    protected VideoDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
