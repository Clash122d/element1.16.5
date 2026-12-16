// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.GetSortAlbum;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoGetQuery extends AbstractQueryBuilder<VideoGetQuery, GetResponse>
{
    public VideoGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoGetQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public VideoGetQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("count")
    public VideoGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public VideoGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("extended")
    public VideoGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("sort_album")
    public VideoGetQuery sortAlbum(final GetSortAlbum value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("sort_album", (EnumParam)value);
    }
    
    @ApiParam("videos")
    public VideoGetQuery videos(final String... value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("videos", value);
    }
    
    @ApiParam("videos")
    public VideoGetQuery videos(final List<String> value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("videos", value);
    }
    
    @ApiParam("fields")
    public VideoGetQuery fields(final String... value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public VideoGetQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<VideoGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected VideoGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
