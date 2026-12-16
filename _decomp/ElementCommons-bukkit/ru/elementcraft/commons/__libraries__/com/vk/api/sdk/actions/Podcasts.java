// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.podcasts.PodcastsSearchPodcastQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Podcasts extends AbstractAction
{
    public Podcasts(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("podcasts.searchPodcast")
    public PodcastsSearchPodcastQuery searchPodcast(final UserActor actor, final String searchString) {
        return new PodcastsSearchPodcastQuery(this.getClient(), actor, searchString);
    }
    
    @ApiMethod("podcasts.searchPodcast")
    public PodcastsSearchPodcastQuery searchPodcast(final UserActor actor) {
        return new PodcastsSearchPodcastQuery(this.getClient(), actor);
    }
    
    @ApiMethod("podcasts.searchPodcast")
    public PodcastsSearchPodcastQuery searchPodcast(final GroupActor actor, final String searchString) {
        return new PodcastsSearchPodcastQuery(this.getClient(), actor, searchString);
    }
    
    @ApiMethod("podcasts.searchPodcast")
    public PodcastsSearchPodcastQuery searchPodcast(final GroupActor actor) {
        return new PodcastsSearchPodcastQuery(this.getClient(), actor);
    }
}
