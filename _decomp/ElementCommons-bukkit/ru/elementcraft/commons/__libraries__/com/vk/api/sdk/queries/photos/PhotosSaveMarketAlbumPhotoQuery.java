// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveMarketAlbumPhotoResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveMarketAlbumPhotoQuery extends AbstractQueryBuilder<PhotosSaveMarketAlbumPhotoQuery, List<SaveMarketAlbumPhotoResponse>>
{
    public PhotosSaveMarketAlbumPhotoQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String photo, final Integer server, final String hash) {
        super(client, "photos.saveMarketAlbumPhoto", Utils.buildParametrizedType(List.class, SaveMarketAlbumPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.photo(photo);
        this.server(server);
        this.hash(hash);
    }
    
    public PhotosSaveMarketAlbumPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.saveMarketAlbumPhoto", Utils.buildParametrizedType(List.class, SaveMarketAlbumPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public PhotosSaveMarketAlbumPhotoQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketAlbumPhotoQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("photo")
    public PhotosSaveMarketAlbumPhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketAlbumPhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("server")
    public PhotosSaveMarketAlbumPhotoQuery server(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketAlbumPhotoQuery, R>)this).unsafeParam("server", (int)value);
    }
    
    @ApiParam("hash")
    public PhotosSaveMarketAlbumPhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketAlbumPhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @Override
    protected PhotosSaveMarketAlbumPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo", "group_id", "server", "hash", "access_token");
    }
}
