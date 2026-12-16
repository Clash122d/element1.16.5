// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.longpoll;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.ApiRequest;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.util.concurrent.Executors;
import ru.elementcraft.commons.__libraries__.org.apache.http.ConnectionClosedException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.messages.CallbackMessage;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll.responses.GetLongPollEventsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ClientException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.ApiException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.LongPollServer;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetLongPollServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;

abstract class LongPollApi implements CallbackEvent
{
    private static final Logger LOG;
    private final VkApiClient client;
    private final int waitTime;
    private volatile boolean isRunning;
    
    protected LongPollApi(final VkApiClient client, final int waitTime) {
        this.isRunning = false;
        this.client = client;
        this.waitTime = waitTime;
    }
    
    private LongPollServer initServer(final GetLongPollServerResponse lpServerResponse) {
        return new LongPollServer().setKey(lpServerResponse.getKey()).setTs(lpServerResponse.getTs()).setServer(lpServerResponse.getServer());
    }
    
    private LongPollServer getLongPollServer(final UserActor actor, final Long groupId) {
        try {
            return this.initServer(((ApiRequest<GetLongPollServerResponse>)this.client.groupsLongPoll().getLongPollServer(actor, groupId)).execute());
        }
        catch (final ApiException | ClientException e) {
            return null;
        }
    }
    
    private LongPollServer getLongPollServer(final GroupActor actor) {
        try {
            return this.initServer(((ApiRequest<GetLongPollServerResponse>)this.client.groupsLongPoll().getLongPollServer(actor, actor.getGroupId())).execute());
        }
        catch (final ApiException | ClientException e) {
            return null;
        }
    }
    
    private void handleUpdates(final LongPollServer lpServer) throws ConnectionClosedException {
        if (lpServer == null) {
            LongPollApi.LOG.error("Getting LongPoll server was failed");
        }
        this.isRunning = true;
        try {
            LongPollApi.LOG.info("LongPoll handler started to handle events");
            String timestamp = lpServer.getTs();
            while (this.isRunning) {
                final GetLongPollEventsResponse eventsResponse = ((LongPollQueryBuilder<T, GetLongPollEventsResponse>)this.client.longPoll().getEvents(lpServer.getServer(), lpServer.getKey(), timestamp).waitTime(this.waitTime)).execute();
                final Exception e;
                eventsResponse.getUpdates().forEach(e -> this.parse(new GsonHolder().getGson().fromJson(e, CallbackMessage.class)));
                timestamp = eventsResponse.getTs();
            }
            LongPollApi.LOG.info("LongPoll handler stopped to handle events");
        }
        catch (final ApiException | ClientException e) {
            LongPollApi.LOG.error("Getting LongPoll events was failed", (Throwable)e);
            throw new ConnectionClosedException();
        }
        this.isRunning = false;
    }
    
    protected void run(final GroupActor actor) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                final LongPollServer lpServer = this.getLongPollServer(actor);
                this.handleUpdates(lpServer);
            }
            catch (final ConnectionClosedException e) {
                this.run(actor);
            }
        });
    }
    
    protected void run(final UserActor actor, final Long groupId) {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                final LongPollServer lpServer = this.getLongPollServer(actor, groupId);
                this.handleUpdates(lpServer);
            }
            catch (final ConnectionClosedException e) {
                this.run(actor, groupId);
            }
        });
    }
    
    public void stop() {
        this.isRunning = false;
    }
    
    public boolean isRunning() {
        return this.isRunning;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)LongPollApi.class);
    }
}
