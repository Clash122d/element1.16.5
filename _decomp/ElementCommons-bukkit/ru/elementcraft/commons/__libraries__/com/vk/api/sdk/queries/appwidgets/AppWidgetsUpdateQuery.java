// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.appwidgets;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.UpdateType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppWidgetsUpdateQuery extends AbstractQueryBuilder<AppWidgetsUpdateQuery, OkResponse>
{
    public AppWidgetsUpdateQuery(final VkApiClient client, final GroupActor actor, final String code, final UpdateType type) {
        super(client, "appWidgets.update", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.code(code);
        this.type(type);
    }
    
    public AppWidgetsUpdateQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "appWidgets.update", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("code")
    public AppWidgetsUpdateQuery code(final String value) {
        return ((AbstractQueryBuilder<AppWidgetsUpdateQuery, R>)this).unsafeParam("code", value);
    }
    
    @ApiParam("type")
    public AppWidgetsUpdateQuery type(final UpdateType value) {
        return ((AbstractQueryBuilder<AppWidgetsUpdateQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @Override
    protected AppWidgetsUpdateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "code", "access_token");
    }
}
