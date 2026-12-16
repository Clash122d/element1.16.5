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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetAlbumsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetAlbumsQuery extends AbstractQueryBuilder<VideoGetAlbumsQuery, GetAlbumsResponse>
{
    public VideoGetAlbumsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.getAlbums", GetAlbumsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoGetAlbumsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("offset")
    public VideoGetAlbumsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public VideoGetAlbumsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public VideoGetAlbumsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_system")
    public VideoGetAlbumsQuery needSystem(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQuery, R>)this).unsafeParam("need_system", (boolean)value);
    }
    
    @Override
    protected VideoGetAlbumsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
