// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosEditAlbumQuery extends AbstractQueryBuilder<PhotosEditAlbumQuery, OkResponse>
{
    public PhotosEditAlbumQuery(final VkApiClient client, final UserActor actor, final Integer albumId) {
        super(client, "photos.editAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.albumId(albumId);
    }
    
    public PhotosEditAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.editAlbum", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("album_id")
    public PhotosEditAlbumQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("title")
    public PhotosEditAlbumQuery title(final String value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("description")
    public PhotosEditAlbumQuery description(final String value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("owner_id")
    public PhotosEditAlbumQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("upload_by_admins_only")
    public PhotosEditAlbumQuery uploadByAdminsOnly(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("upload_by_admins_only", (boolean)value);
    }
    
    @ApiParam("comments_disabled")
    public PhotosEditAlbumQuery commentsDisabled(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("comments_disabled", (boolean)value);
    }
    
    @ApiParam("privacy_view")
    public PhotosEditAlbumQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public PhotosEditAlbumQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public PhotosEditAlbumQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public PhotosEditAlbumQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosEditAlbumQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected PhotosEditAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("album_id", "access_token");
    }
}
