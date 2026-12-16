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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetAlbumsByVideoExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetAlbumsByVideoQueryWithExtended extends AbstractQueryBuilder<VideoGetAlbumsByVideoQueryWithExtended, GetAlbumsByVideoExtendedResponse>
{
    public VideoGetAlbumsByVideoQueryWithExtended(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer videoId) {
        super(client, "video.getAlbumsByVideo", GetAlbumsByVideoExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.videoId(videoId);
        this.extended(true);
    }
    
    @ApiParam("target_id")
    public VideoGetAlbumsByVideoQueryWithExtended targetId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQueryWithExtended, R>)this).unsafeParam("target_id", value);
    }
    
    @ApiParam("owner_id")
    public VideoGetAlbumsByVideoQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoGetAlbumsByVideoQueryWithExtended videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQueryWithExtended, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("extended")
    protected VideoGetAlbumsByVideoQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsByVideoQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected VideoGetAlbumsByVideoQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "owner_id", "access_token");
    }
}
