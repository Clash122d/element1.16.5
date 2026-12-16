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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetLongPollServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetLongPollServerQuery extends AbstractQueryBuilder<VideoGetLongPollServerQuery, GetLongPollServerResponse>
{
    public VideoGetLongPollServerQuery(final VkApiClient client, final UserActor actor, final Integer videoId) {
        super(client, "video.getLongPollServer", GetLongPollServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.videoId(videoId);
    }
    
    public VideoGetLongPollServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.getLongPollServer", GetLongPollServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoGetLongPollServerQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetLongPollServerQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoGetLongPollServerQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetLongPollServerQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @Override
    protected VideoGetLongPollServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "access_token");
    }
}
