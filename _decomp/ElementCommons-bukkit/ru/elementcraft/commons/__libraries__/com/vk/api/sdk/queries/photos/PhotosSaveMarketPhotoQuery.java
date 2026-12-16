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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveMarketPhotoResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveMarketPhotoQuery extends AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, List<SaveMarketPhotoResponse>>
{
    public PhotosSaveMarketPhotoQuery(final VkApiClient client, final UserActor actor, final String photo, final Integer server, final String hash) {
        super(client, "photos.saveMarketPhoto", Utils.buildParametrizedType(List.class, SaveMarketPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photo(photo);
        this.server(server);
        this.hash(hash);
    }
    
    public PhotosSaveMarketPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.saveMarketPhoto", Utils.buildParametrizedType(List.class, SaveMarketPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public PhotosSaveMarketPhotoQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("photo")
    public PhotosSaveMarketPhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("server")
    public PhotosSaveMarketPhotoQuery server(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, R>)this).unsafeParam("server", (int)value);
    }
    
    @ApiParam("hash")
    public PhotosSaveMarketPhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("crop_data")
    public PhotosSaveMarketPhotoQuery cropData(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, R>)this).unsafeParam("crop_data", value);
    }
    
    @ApiParam("crop_hash")
    public PhotosSaveMarketPhotoQuery cropHash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveMarketPhotoQuery, R>)this).unsafeParam("crop_hash", value);
    }
    
    @Override
    protected PhotosSaveMarketPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo", "server", "hash", "access_token");
    }
}
