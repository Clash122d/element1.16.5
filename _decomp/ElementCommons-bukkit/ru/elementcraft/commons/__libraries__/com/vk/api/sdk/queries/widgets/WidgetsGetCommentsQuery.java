// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.widgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WidgetsGetCommentsQuery extends AbstractQueryBuilder<WidgetsGetCommentsQuery, GetCommentsResponse>
{
    public WidgetsGetCommentsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "widgets.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public WidgetsGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "widgets.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("widget_api_id")
    public WidgetsGetCommentsQuery widgetApiId(final Integer value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("widget_api_id", (int)value);
    }
    
    @ApiParam("url")
    public WidgetsGetCommentsQuery url(final String value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("url", value);
    }
    
    @ApiParam("page_id")
    public WidgetsGetCommentsQuery pageId(final String value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("page_id", value);
    }
    
    @ApiParam("order")
    public WidgetsGetCommentsQuery order(final String value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("order", value);
    }
    
    @ApiParam("offset")
    public WidgetsGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public WidgetsGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public WidgetsGetCommentsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public WidgetsGetCommentsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<WidgetsGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected WidgetsGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
