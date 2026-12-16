// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.SearchSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoSearchQuery extends AbstractQueryBuilder<VideoSearchQuery, SearchResponse>
{
    public VideoSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public VideoSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("sort")
    public VideoSearchQuery sort(final SearchSort value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("hd")
    public VideoSearchQuery hd(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("hd", (int)value);
    }
    
    @ApiParam("adult")
    public VideoSearchQuery adult(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("adult", (boolean)value);
    }
    
    @ApiParam("live")
    public VideoSearchQuery live(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("live", (boolean)value);
    }
    
    @ApiParam("search_own")
    public VideoSearchQuery searchOwn(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("search_own", (boolean)value);
    }
    
    @ApiParam("offset")
    public VideoSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("longer")
    public VideoSearchQuery longer(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("longer", (int)value);
    }
    
    @ApiParam("shorter")
    public VideoSearchQuery shorter(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("shorter", (int)value);
    }
    
    @ApiParam("count")
    public VideoSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public VideoSearchQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("owner_id")
    public VideoSearchQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("filters")
    public VideoSearchQuery filters(final String... value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("filters")
    public VideoSearchQuery filters(final List<String> value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("fields")
    public VideoSearchQuery fields(final String... value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public VideoSearchQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<VideoSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected VideoSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
