// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.widgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets.responses.GetPagesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WidgetsGetPagesQuery extends AbstractQueryBuilder<WidgetsGetPagesQuery, GetPagesResponse>
{
    public WidgetsGetPagesQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "widgets.getPages", GetPagesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public WidgetsGetPagesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "widgets.getPages", GetPagesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("widget_api_id")
    public WidgetsGetPagesQuery widgetApiId(final Integer value) {
        return ((AbstractQueryBuilder<WidgetsGetPagesQuery, R>)this).unsafeParam("widget_api_id", (int)value);
    }
    
    @ApiParam("order")
    public WidgetsGetPagesQuery order(final String value) {
        return ((AbstractQueryBuilder<WidgetsGetPagesQuery, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("period")
    public WidgetsGetPagesQuery period(final String value) {
        return ((AbstractQueryBuilder<WidgetsGetPagesQuery, R>)this).unsafeParam("period", value);
    }
    
    @ApiParam("offset")
    public WidgetsGetPagesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<WidgetsGetPagesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WidgetsGetPagesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<WidgetsGetPagesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected WidgetsGetPagesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
