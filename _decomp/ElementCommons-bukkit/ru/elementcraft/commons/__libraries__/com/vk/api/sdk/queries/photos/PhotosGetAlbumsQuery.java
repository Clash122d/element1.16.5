// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetAlbumsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetAlbumsQuery extends AbstractQueryBuilder<PhotosGetAlbumsQuery, GetAlbumsResponse>
{
    public PhotosGetAlbumsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "photos.getAlbums", GetAlbumsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public PhotosGetAlbumsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getAlbums", GetAlbumsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosGetAlbumsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("offset")
    public PhotosGetAlbumsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetAlbumsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("need_system")
    public PhotosGetAlbumsQuery needSystem(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("need_system", (boolean)value);
    }
    
    @ApiParam("need_covers")
    public PhotosGetAlbumsQuery needCovers(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("need_covers", (boolean)value);
    }
    
    @ApiParam("photo_sizes")
    public PhotosGetAlbumsQuery photoSizes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("photo_sizes", (boolean)value);
    }
    
    @ApiParam("album_ids")
    public PhotosGetAlbumsQuery albumIds(final Integer... value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @ApiParam("album_ids")
    public PhotosGetAlbumsQuery albumIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<PhotosGetAlbumsQuery, R>)this).unsafeParam("album_ids", value);
    }
    
    @Override
    protected PhotosGetAlbumsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
