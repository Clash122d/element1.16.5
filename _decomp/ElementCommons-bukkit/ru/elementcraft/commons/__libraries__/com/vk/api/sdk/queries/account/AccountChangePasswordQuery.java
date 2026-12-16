// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses.ChangePasswordResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountChangePasswordQuery extends AbstractQueryBuilder<AccountChangePasswordQuery, ChangePasswordResponse>
{
    public AccountChangePasswordQuery(final VkApiClient client, final UserActor actor, final String newPassword) {
        super(client, "account.changePassword", ChangePasswordResponse.class);
        this.accessToken(actor.getAccessToken());
        this.newPassword(newPassword);
    }
    
    public AccountChangePasswordQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.changePassword", ChangePasswordResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("restore_sid")
    public AccountChangePasswordQuery restoreSid(final String value) {
        return ((AbstractQueryBuilder<AccountChangePasswordQuery, R>)this).unsafeParam("restore_sid", value);
    }
    
    @ApiParam("change_password_hash")
    public AccountChangePasswordQuery changePasswordHash(final String value) {
        return ((AbstractQueryBuilder<AccountChangePasswordQuery, R>)this).unsafeParam("change_password_hash", value);
    }
    
    @ApiParam("old_password")
    public AccountChangePasswordQuery oldPassword(final String value) {
        return ((AbstractQueryBuilder<AccountChangePasswordQuery, R>)this).unsafeParam("old_password", value);
    }
    
    @ApiParam("new_password")
    public AccountChangePasswordQuery newPassword(final String value) {
        return ((AbstractQueryBuilder<AccountChangePasswordQuery, R>)this).unsafeParam("new_password", value);
    }
    
    @Override
    protected AccountChangePasswordQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("new_password", "access_token");
    }
}
