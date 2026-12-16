// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersSearchQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersReportQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.ReportType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersGetSubscriptionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersGetSubscriptionsQueryWithExtended;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersGetFollowersQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersGetFollowersQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.users.UsersGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Users extends AbstractAction
{
    public Users(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("users.get")
    public UsersGetQuery get(final UserActor actor) {
        return new UsersGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.get")
    public UsersGetQuery get(final GroupActor actor) {
        return new UsersGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.get")
    public UsersGetQuery get(final ServiceActor actor) {
        return new UsersGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.getFollowers")
    public UsersGetFollowersQuery getFollowers(final UserActor actor) {
        return new UsersGetFollowersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.getFollowers")
    public UsersGetFollowersQuery getFollowers(final ServiceActor actor) {
        return new UsersGetFollowersQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.getFollowers")
    public UsersGetFollowersQueryWithFields getFollowersWithFields(final UserActor actor, final Fields... fields) {
        return new UsersGetFollowersQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("users.getFollowers")
    public UsersGetFollowersQueryWithFields getFollowersWithFields(final ServiceActor actor, final Fields... fields) {
        return new UsersGetFollowersQueryWithFields(this.getClient(), actor, fields);
    }
    
    @ApiMethod("users.getSubscriptions")
    public UsersGetSubscriptionsQueryWithExtended getSubscriptionsExtended(final UserActor actor) {
        return new UsersGetSubscriptionsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("users.getSubscriptions")
    public UsersGetSubscriptionsQueryWithExtended getSubscriptionsExtended(final ServiceActor actor) {
        return new UsersGetSubscriptionsQueryWithExtended(this.getClient(), actor);
    }
    
    @ApiMethod("users.getSubscriptions")
    public UsersGetSubscriptionsQuery getSubscriptions(final UserActor actor) {
        return new UsersGetSubscriptionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.getSubscriptions")
    public UsersGetSubscriptionsQuery getSubscriptions(final ServiceActor actor) {
        return new UsersGetSubscriptionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.report")
    public UsersReportQuery report(final UserActor actor, final Long userId, final ReportType type) {
        return new UsersReportQuery(this.getClient(), actor, userId, type);
    }
    
    @ApiMethod("users.report")
    public UsersReportQuery report(final UserActor actor) {
        return new UsersReportQuery(this.getClient(), actor);
    }
    
    @ApiMethod("users.search")
    public UsersSearchQuery search(final UserActor actor) {
        return new UsersSearchQuery(this.getClient(), actor);
    }
}
