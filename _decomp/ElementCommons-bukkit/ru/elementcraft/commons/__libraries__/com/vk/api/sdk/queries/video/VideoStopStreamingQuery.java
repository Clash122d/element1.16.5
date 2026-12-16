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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.StopStreamingResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoStopStreamingQuery extends AbstractQueryBuilder<VideoStopStreamingQuery, StopStreamingResponse>
{
    public VideoStopStreamingQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.stopStreaming", StopStreamingResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public VideoStopStreamingQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<VideoStopStreamingQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("video_id")
    public VideoStopStreamingQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoStopStreamingQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @Override
    protected VideoStopStreamingQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
