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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.CreateAlbumResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosCreateAlbumQuery extends AbstractQueryBuilder<PhotosCreateAlbumQuery, CreateAlbumResponse>
{
    public PhotosCreateAlbumQuery(final VkApiClient client, final UserActor actor, final String title) {
        super(client, "photos.createAlbum", CreateAlbumResponse.class);
        this.accessToken(actor.getAccessToken());
        this.title(title);
    }
    
    public PhotosCreateAlbumQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.createAlbum", CreateAlbumResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("title")
    public PhotosCreateAlbumQuery title(final String value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("group_id")
    public PhotosCreateAlbumQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("description")
    public PhotosCreateAlbumQuery description(final String value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("upload_by_admins_only")
    public PhotosCreateAlbumQuery uploadByAdminsOnly(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("upload_by_admins_only", (boolean)value);
    }
    
    @ApiParam("comments_disabled")
    public PhotosCreateAlbumQuery commentsDisabled(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("comments_disabled", (boolean)value);
    }
    
    @ApiParam("privacy_view")
    public PhotosCreateAlbumQuery privacyView(final String... value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_view")
    public PhotosCreateAlbumQuery privacyView(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("privacy_view", value);
    }
    
    @ApiParam("privacy_comment")
    public PhotosCreateAlbumQuery privacyComment(final String... value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @ApiParam("privacy_comment")
    public PhotosCreateAlbumQuery privacyComment(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosCreateAlbumQuery, R>)this).unsafeParam("privacy_comment", value);
    }
    
    @Override
    protected PhotosCreateAlbumQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("title", "access_token");
    }
}
