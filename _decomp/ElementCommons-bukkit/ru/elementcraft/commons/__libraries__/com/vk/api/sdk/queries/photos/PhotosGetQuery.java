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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetQuery extends AbstractQueryBuilder<PhotosGetQuery, GetResponse>
{
    public PhotosGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "photos.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public PhotosGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosGetQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public PhotosGetQuery albumId(final String value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("album_id", value);
    }
    
    @ApiParam("rev")
    public PhotosGetQuery rev(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("rev", (boolean)value);
    }
    
    @ApiParam("extended")
    public PhotosGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("feed_type")
    public PhotosGetQuery feedType(final String value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("feed_type", value);
    }
    
    @ApiParam("feed")
    public PhotosGetQuery feed(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("feed", (int)value);
    }
    
    @ApiParam("photo_sizes")
    public PhotosGetQuery photoSizes(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("photo_sizes", (boolean)value);
    }
    
    @ApiParam("offset")
    public PhotosGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("photo_ids")
    public PhotosGetQuery photoIds(final String... value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @ApiParam("photo_ids")
    public PhotosGetQuery photoIds(final List<String> value) {
        return ((AbstractQueryBuilder<PhotosGetQuery, R>)this).unsafeParam("photo_ids", value);
    }
    
    @Override
    protected PhotosGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
