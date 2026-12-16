// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosMoveQuery extends AbstractQueryBuilder<PhotosMoveQuery, OkResponse>
{
    public PhotosMoveQuery(final VkApiClient client, final UserActor actor, final Integer targetAlbumId, final Integer... photoIds) {
        super(client, "photos.move", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.targetAlbumId(targetAlbumId);
        this.photoIds(photoIds);
    }
    
    public PhotosMoveQuery(final VkApiClient client, final UserActor actor, final Integer targetAlbumId, final List<Integer> photoIds) {
        super(client, "photos.move", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.targetAlbumId(targetAlbumId);
        this.photoIds(photoIds);
    }
    
    public PhotosMoveQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.move", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosMoveQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosMoveQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("target_album_id")
    public PhotosMoveQuery targetAlbumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosMoveQuery, R>)this).unsafeParam("target_album_id", (int)value);
    }
    
    @ApiParam("photo_ids")
    public PhotosMoveQuery photoIds(final Integer... value) {
        return ((AbstractQueryBuilder<PhotosMoveQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @ApiParam("photo_ids")
    public PhotosMoveQuery photoIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<PhotosMoveQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @Override
    protected PhotosMoveQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_ids", "target_album_id", "access_token");
    }
}
