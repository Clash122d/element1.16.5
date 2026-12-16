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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetAlbumsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetAlbumsQueryWithExtended extends AbstractQueryBuilder<VideoGetAlbumsQueryWithExtended, GetAlbumsExtendedResponse>
{
    public VideoGetAlbumsQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "video.getAlbums", GetAlbumsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public VideoGetAlbumsQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("offset")
    public VideoGetAlbumsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public VideoGetAlbumsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected VideoGetAlbumsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_system")
    public VideoGetAlbumsQueryWithExtended needSystem(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetAlbumsQueryWithExtended, R>)this).unsafeParam("need_system", (boolean)value);
    }
    
    @Override
    protected VideoGetAlbumsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
