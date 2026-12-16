// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.podcasts;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.podcasts.responses.SearchPodcastResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PodcastsSearchPodcastQuery extends AbstractQueryBuilder<PodcastsSearchPodcastQuery, SearchPodcastResponse>
{
    public PodcastsSearchPodcastQuery(final VkApiClient client, final GroupActor actor, final String searchString) {
        super(client, "podcasts.searchPodcast", SearchPodcastResponse.class);
        this.accessToken(actor.getAccessToken());
        this.searchString(searchString);
    }
    
    public PodcastsSearchPodcastQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "podcasts.searchPodcast", SearchPodcastResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public PodcastsSearchPodcastQuery(final VkApiClient client, final UserActor actor, final String searchString) {
        super(client, "podcasts.searchPodcast", SearchPodcastResponse.class);
        this.accessToken(actor.getAccessToken());
        this.searchString(searchString);
    }
    
    public PodcastsSearchPodcastQuery(final VkApiClient client, final UserActor actor) {
        super(client, "podcasts.searchPodcast", SearchPodcastResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("search_string")
    public PodcastsSearchPodcastQuery searchString(final String value) {
        return ((AbstractQueryBuilder<PodcastsSearchPodcastQuery, R>)this).unsafeParam("search_string", value);
    }
    
    @ApiParam("offset")
    public PodcastsSearchPodcastQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PodcastsSearchPodcastQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PodcastsSearchPodcastQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PodcastsSearchPodcastQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected PodcastsSearchPodcastQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("search_string", "access_token");
    }
}
