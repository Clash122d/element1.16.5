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

public class VideoRestoreQuery extends AbstractQueryBuilder<VideoRestoreQuery, OkResponse>
{
    public VideoRestoreQuery(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.restore", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
    }
    
    public VideoRestoreQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.restore", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("video_id")
    public VideoRestoreQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoRestoreQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("owner_id")
    public VideoRestoreQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoRestoreQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected VideoRestoreQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
