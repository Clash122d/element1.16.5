// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.impl;

import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Update;
import java.util.List;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.TelegramException;
import ru.elementcraft.commons.__libraries__.telegrambot.response.GetUpdatesResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.Callback;
import ru.elementcraft.commons.__libraries__.telegrambot.request.GetUpdates;
import ru.elementcraft.commons.__libraries__.telegrambot.Cancellable;
import ru.elementcraft.commons.__libraries__.telegrambot.ExceptionHandler;
import ru.elementcraft.commons.__libraries__.telegrambot.UpdatesListener;
import ru.elementcraft.commons.__libraries__.telegrambot.TelegramBot;

public class UpdatesHandler
{
    private TelegramBot bot;
    private UpdatesListener listener;
    private ExceptionHandler exceptionHandler;
    private Cancellable pendingRequest;
    private final long sleepTimeout;
    
    public UpdatesHandler(final long sleepTimeout) {
        this.sleepTimeout = sleepTimeout;
    }
    
    public void start(final TelegramBot bot, final UpdatesListener listener, final ExceptionHandler exceptionHandler, final GetUpdates request) {
        this.bot = bot;
        this.listener = listener;
        this.exceptionHandler = exceptionHandler;
        this.getUpdates(request);
    }
    
    public void stop() {
        this.bot = null;
        this.listener = null;
        this.exceptionHandler = null;
        if (this.pendingRequest != null) {
            this.pendingRequest.cancel();
            this.pendingRequest = null;
        }
    }
    
    private void getUpdates(final GetUpdates request) {
        if (this.bot == null || this.listener == null) {
            return;
        }
        this.pendingRequest = this.bot.execute(request, (Callback<GetUpdates, BaseResponse>)new Callback<GetUpdates, GetUpdatesResponse>() {
            @Override
            public void onResponse(GetUpdates request, final GetUpdatesResponse response) {
                if (UpdatesHandler.this.listener == null) {
                    return;
                }
                if (!response.isOk() || response.updates() == null || response.updates().size() <= 0) {
                    if (!response.isOk()) {
                        if (UpdatesHandler.this.exceptionHandler != null) {
                            final String message = "GetUpdates failed with error_code " + response.errorCode() + " " + response.description();
                            UpdatesHandler.this.exceptionHandler.onException(new TelegramException(message, response));
                        }
                        else {
                            Logger.getGlobal().log(Level.INFO, "Update listener error for request " + request.toWebhookResponse() + " with response " + response.errorCode() + " " + response.description());
                        }
                    }
                    UpdatesHandler.this.sleep();
                    UpdatesHandler.this.getUpdates(request);
                    return;
                }
                List<Update> updates = response.updates();
                if (updates == null) {
                    updates = Collections.emptyList();
                }
                final int lastConfirmedUpdate = UpdatesHandler.this.listener.process(updates);
                if (lastConfirmedUpdate != -2) {
                    final int offset = (lastConfirmedUpdate == -1) ? (UpdatesHandler.this.lastUpdateId(updates) + 1) : (lastConfirmedUpdate + 1);
                    request = request.offset(offset);
                }
                UpdatesHandler.this.getUpdates(request);
            }
            
            @Override
            public void onFailure(final GetUpdates request, final IOException e) {
                if (e.getMessage().equals("Canceled")) {
                    return;
                }
                if (UpdatesHandler.this.exceptionHandler != null) {
                    UpdatesHandler.this.exceptionHandler.onException(new TelegramException(e));
                }
                else {
                    Logger.getGlobal().log(Level.INFO, "Update listener failure", e);
                }
                UpdatesHandler.this.sleep();
                UpdatesHandler.this.getUpdates(request);
            }
        });
    }
    
    private int lastUpdateId(final List<Update> updates) {
        return updates.get(updates.size() - 1).updateId();
    }
    
    private void sleep() {
        if (this.sleepTimeout <= 0L) {
            return;
        }
        try {
            Thread.sleep(this.sleepTimeout);
        }
        catch (final InterruptedException ex) {}
    }
}
