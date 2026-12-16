// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses.LiveGetCategoriesResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoLiveGetCategoriesQuery extends AbstractQueryBuilder<VideoLiveGetCategoriesQuery, List<LiveGetCategoriesResponse>>
{
    public VideoLiveGetCategoriesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.liveGetCategories", Utils.buildParametrizedType(List.class, LiveGetCategoriesResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected VideoLiveGetCategoriesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
