// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.utils;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.responses.GetLastShortenedLinksResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UtilsGetLastShortenedLinksQuery extends AbstractQueryBuilder<UtilsGetLastShortenedLinksQuery, GetLastShortenedLinksResponse>
{
    public UtilsGetLastShortenedLinksQuery(final VkApiClient client, final UserActor actor) {
        super(client, "utils.getLastShortenedLinks", GetLastShortenedLinksResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public UtilsGetLastShortenedLinksQuery count(final Integer value) {
        return ((AbstractQueryBuilder<UtilsGetLastShortenedLinksQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public UtilsGetLastShortenedLinksQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<UtilsGetLastShortenedLinksQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected UtilsGetLastShortenedLinksQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
