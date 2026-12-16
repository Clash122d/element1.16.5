// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.pages;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.responses.GetTitlesResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesGetTitlesQuery extends AbstractQueryBuilder<PagesGetTitlesQuery, List<GetTitlesResponse>>
{
    public PagesGetTitlesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.getTitles", Utils.buildParametrizedType(List.class, GetTitlesResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public PagesGetTitlesQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PagesGetTitlesQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected PagesGetTitlesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
