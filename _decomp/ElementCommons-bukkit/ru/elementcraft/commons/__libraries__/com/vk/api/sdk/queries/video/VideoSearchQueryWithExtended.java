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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.SearchExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoSearchQueryWithExtended extends AbstractQueryBuilder<VideoSearchQueryWithExtended, SearchExtendedResponse>
{
    public VideoSearchQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "video.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("q")
    public VideoSearchQueryWithExtended q(final String value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("sort")
    public VideoSearchQueryWithExtended sort(final SearchSort value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("hd")
    public VideoSearchQueryWithExtended hd(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("hd", (int)value);
    }
    
    @ApiParam("adult")
    public VideoSearchQueryWithExtended adult(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("adult", (boolean)value);
    }
    
    @ApiParam("live")
    public VideoSearchQueryWithExtended live(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("live", (boolean)value);
    }
    
    @ApiParam("search_own")
    public VideoSearchQueryWithExtended searchOwn(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("search_own", (boolean)value);
    }
    
    @ApiParam("offset")
    public VideoSearchQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("longer")
    public VideoSearchQueryWithExtended longer(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("longer", (int)value);
    }
    
    @ApiParam("shorter")
    public VideoSearchQueryWithExtended shorter(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("shorter", (int)value);
    }
    
    @ApiParam("count")
    public VideoSearchQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected VideoSearchQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("owner_id")
    public VideoSearchQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("filters")
    public VideoSearchQueryWithExtended filters(final String... value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("filters")
    public VideoSearchQueryWithExtended filters(final List<String> value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("fields")
    public VideoSearchQueryWithExtended fields(final String... value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public VideoSearchQueryWithExtended fields(final List<String> value) {
        return ((AbstractQueryBuilder<VideoSearchQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected VideoSearchQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
