// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsImportTargetContactsQuery extends AbstractQueryBuilder<AdsImportTargetContactsQuery, Integer>
{
    public AdsImportTargetContactsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer targetGroupId, final String contacts) {
        super(client, "ads.importTargetContacts", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.targetGroupId(targetGroupId);
        this.contacts(contacts);
    }
    
    public AdsImportTargetContactsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.importTargetContacts", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsImportTargetContactsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsImportTargetContactsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsImportTargetContactsQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsImportTargetContactsQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("target_group_id")
    public AdsImportTargetContactsQuery targetGroupId(final Integer value) {
        return ((AbstractQueryBuilder<AdsImportTargetContactsQuery, R>)this).unsafeParam("target_group_id", (int)value);
    }
    
    @ApiParam("contacts")
    public AdsImportTargetContactsQuery contacts(final String value) {
        return ((AbstractQueryBuilder<AdsImportTargetContactsQuery, R>)this).unsafeParam("contacts", value);
    }
    
    @Override
    protected AdsImportTargetContactsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("contacts", "target_group_id", "account_id", "access_token");
    }
}
