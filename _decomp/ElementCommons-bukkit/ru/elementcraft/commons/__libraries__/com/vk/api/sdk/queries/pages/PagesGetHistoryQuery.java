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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages.responses.GetHistoryResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PagesGetHistoryQuery extends AbstractQueryBuilder<PagesGetHistoryQuery, List<GetHistoryResponse>>
{
    public PagesGetHistoryQuery(final VkApiClient client, final UserActor actor, final Integer pageId) {
        super(client, "pages.getHistory", Utils.buildParametrizedType(List.class, GetHistoryResponse.class));
        this.accessToken(actor.getAccessToken());
        this.pageId(pageId);
    }
    
    public PagesGetHistoryQuery(final VkApiClient client, final UserActor actor) {
        super(client, "pages.getHistory", Utils.buildParametrizedType(List.class, GetHistoryResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("page_id")
    public PagesGetHistoryQuery pageId(final Integer value) {
        return ((AbstractQueryBuilder<PagesGetHistoryQuery, R>)this).unsafeParam("page_id", (int)value);
    }
    
    @ApiParam("group_id")
    public PagesGetHistoryQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PagesGetHistoryQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public PagesGetHistoryQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PagesGetHistoryQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected PagesGetHistoryQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token", "page_id");
    }
}
