// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.AddAlbumResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoAddAlbumQuery extends AbstractQueryBuilder<VideoAddAlbumQuery, AddAlbumResponse>
{
    public VideoAddAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.addAlbum", AddAlbumResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public VideoAddAlbumQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<VideoAddAlbumQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("title")
    public VideoAddAlbumQuery title(final String value) {
        return ((AbstractQueryBuilder<VideoAddAlbumQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("privacy")
    public VideoAddAlbumQuery privacy(final String... value) {
        return ((AbstractQueryBuilder<VideoAddAlbumQuery, R>)this).unsafeParam("privacy", value);
    }
    
    @ApiParam("privacy")
    public VideoAddAlbumQuery privacy(final List<String> value) {
        return ((AbstractQueryBuilder<VideoAddAlbumQuery, R>)this).unsafeParam("privacy", value);
    }
    
    @Override
    protected VideoAddAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
