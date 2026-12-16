// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.ReportType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class UsersReportQuery extends AbstractQueryBuilder<UsersReportQuery, OkResponse>
{
    public UsersReportQuery(final VkApiClient client, final UserActor actor, final Long userId, final ReportType type) {
        super(client, "users.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
        this.type(type);
    }
    
    public UsersReportQuery(final VkApiClient client, final UserActor actor) {
        super(client, "users.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public UsersReportQuery userId(final Long value) {
        return ((AbstractQueryBuilder<UsersReportQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("type")
    public UsersReportQuery type(final ReportType value) {
        return ((AbstractQueryBuilder<UsersReportQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("comment")
    public UsersReportQuery comment(final String value) {
        return ((AbstractQueryBuilder<UsersReportQuery, R>)this).unsafeParam("comment", value);
    }
    
    @Override
    protected UsersReportQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "user_id", "access_token");
    }
}
