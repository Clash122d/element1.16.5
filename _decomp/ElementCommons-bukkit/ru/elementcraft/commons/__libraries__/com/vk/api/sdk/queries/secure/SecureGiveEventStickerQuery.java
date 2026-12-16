// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure.responses.GiveEventStickerResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureGiveEventStickerQuery extends AbstractSecureQueryBuilder<SecureGiveEventStickerQuery, List<GiveEventStickerResponse>>
{
    public SecureGiveEventStickerQuery(final VkApiClient client, final ServiceActor actor, final Integer achievementId, final Long... userIds) {
        super(client, "secure.giveEventSticker", Utils.buildParametrizedType(List.class, GiveEventStickerResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.achievementId(achievementId);
        this.userIds(userIds);
    }
    
    public SecureGiveEventStickerQuery(final VkApiClient client, final ServiceActor actor, final Integer achievementId, final List<Long> userIds) {
        super(client, "secure.giveEventSticker", Utils.buildParametrizedType(List.class, GiveEventStickerResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.achievementId(achievementId);
        this.userIds(userIds);
    }
    
    public SecureGiveEventStickerQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.giveEventSticker", Utils.buildParametrizedType(List.class, GiveEventStickerResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("achievement_id")
    public SecureGiveEventStickerQuery achievementId(final Integer value) {
        return ((AbstractQueryBuilder<SecureGiveEventStickerQuery, R>)this).unsafeParam("achievement_id", (int)value);
    }
    
    @ApiParam("user_ids")
    public SecureGiveEventStickerQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<SecureGiveEventStickerQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public SecureGiveEventStickerQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<SecureGiveEventStickerQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected SecureGiveEventStickerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_ids", "achievement_id", "access_token");
    }
}
