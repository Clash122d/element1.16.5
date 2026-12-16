// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc.profile;

import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import com.mojang.authlib.GameProfileRepository;
import com.google.common.base.Throwables;
import net.citizensnpcs.api.util.Messaging;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import com.mojang.authlib.Agent;
import net.citizensnpcs.util.NMS;
import java.util.Collection;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.Deque;

class ProfileFetchThread implements Runnable
{
    private final Deque<ProfileRequest> queue;
    private final Map<String, ProfileRequest> requested;
    private final Object sync;
    
    ProfileFetchThread() {
        this.queue = new ArrayDeque<ProfileRequest>();
        this.requested = new HashMap<String, ProfileRequest>(40);
        this.sync = new Object();
    }
    
    void fetch(String name, @Nullable final ProfileFetchHandler handler) {
        Preconditions.checkNotNull((Object)name);
        name = name.toLowerCase();
        ProfileRequest request;
        synchronized (this.sync) {
            request = this.requested.get(name);
            if (request == null) {
                request = new ProfileRequest(name, handler);
                this.queue.add(request);
                this.requested.put(name, request);
                return;
            }
            if (request.getResult() == ProfileFetchResult.TOO_MANY_REQUESTS) {
                this.queue.add(request);
            }
        }
        if (handler != null) {
            if (request.getResult() == ProfileFetchResult.PENDING || request.getResult() == ProfileFetchResult.TOO_MANY_REQUESTS) {
                addHandler(request, handler);
            }
            else {
                sendResult(handler, request);
            }
        }
    }
    
    public void fetchForced(String name, final ProfileFetchHandler handler) {
        Preconditions.checkNotNull((Object)name);
        name = name.toLowerCase();
        ProfileRequest request;
        synchronized (this.sync) {
            request = this.requested.get(name);
            if (request != null) {
                if (request.getResult() == ProfileFetchResult.TOO_MANY_REQUESTS) {
                    this.queue.add(request);
                }
                else {
                    this.requested.remove(name);
                    this.queue.remove(request);
                    request = null;
                }
            }
            if (request == null) {
                request = new ProfileRequest(name, handler);
                this.queue.add(request);
                this.requested.put(name, request);
                return;
            }
        }
        if (handler != null) {
            if (request.getResult() == ProfileFetchResult.PENDING || request.getResult() == ProfileFetchResult.TOO_MANY_REQUESTS) {
                addHandler(request, handler);
            }
            else {
                sendResult(handler, request);
            }
        }
    }
    
    private void fetchRequests(final Collection<ProfileRequest> requests) {
        Preconditions.checkNotNull((Object)requests);
        final GameProfileRepository repo = NMS.getGameProfileRepository();
        final String[] playerNames = new String[requests.size()];
        int i = 0;
        for (final ProfileRequest request : requests) {
            playerNames[i++] = request.getPlayerName();
        }
        repo.findProfilesByNames(playerNames, Agent.MINECRAFT, (ProfileLookupCallback)new ProfileLookupCallback() {
            public void onProfileLookupFailed(final GameProfile profile, final Exception e) {
                if (Messaging.isDebugging()) {
                    Messaging.debug("Profile lookup for player '" + profile.getName() + "' failed: " + getExceptionMsg(e));
                    Messaging.debug(Throwables.getStackTraceAsString((Throwable)e));
                }
                final ProfileRequest request = findRequest(profile.getName(), requests);
                if (request == null) {
                    return;
                }
                if (isProfileNotFound(e)) {
                    request.setResult(null, ProfileFetchResult.NOT_FOUND);
                }
                else if (isTooManyRequests(e)) {
                    request.setResult(null, ProfileFetchResult.TOO_MANY_REQUESTS);
                }
                else {
                    request.setResult(null, ProfileFetchResult.FAILED);
                }
            }
            
            public void onProfileLookupSucceeded(final GameProfile profile) {
                Messaging.idebug(() -> "Fetched profile " + profile.getId() + " for player " + profile.getName());
                final ProfileRequest request = findRequest(profile.getName(), requests);
                if (request == null) {
                    return;
                }
                try {
                    request.setResult(NMS.fillProfileProperties(profile, true), ProfileFetchResult.SUCCESS);
                }
                catch (final Throwable e) {
                    if (Messaging.isDebugging()) {
                        Messaging.debug("Filling profile lookup for player '" + profile.getName() + "' failed: " + getExceptionMsg(e) + " " + isTooManyRequests(e));
                        Messaging.debug(Throwables.getStackTraceAsString(e));
                    }
                    if (isTooManyRequests(e)) {
                        request.setResult(null, ProfileFetchResult.TOO_MANY_REQUESTS);
                    }
                    else {
                        request.setResult(null, ProfileFetchResult.FAILED);
                    }
                }
            }
        });
    }
    
    @Override
    public void run() {
        final List<ProfileRequest> requests;
        synchronized (this.sync) {
            if (this.queue.isEmpty()) {
                return;
            }
            requests = new ArrayList<ProfileRequest>(this.queue);
            this.queue.clear();
        }
        this.fetchRequests(requests);
    }
    
    private static void addHandler(final ProfileRequest request, final ProfileFetchHandler handler) {
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), (Runnable)new Runnable() {
            @Override
            public void run() {
                request.addHandler(handler);
            }
        }, 1L);
    }
    
    @Nullable
    private static ProfileRequest findRequest(String name, final Collection<ProfileRequest> requests) {
        name = name.toLowerCase();
        for (final ProfileRequest request : requests) {
            if (request.getPlayerName().equals(name)) {
                return request;
            }
        }
        return null;
    }
    
    private static String getExceptionMsg(final Throwable e) {
        return Throwables.getRootCause(e).getMessage();
    }
    
    private static boolean isProfileNotFound(final Exception e) {
        final String message = e.getMessage();
        final String cause = (e.getCause() != null) ? e.getCause().getMessage() : null;
        return (message != null && message.contains("did not find")) || (cause != null && cause.contains("did not find"));
    }
    
    private static boolean isTooManyRequests(final Throwable e) {
        final String message = e.getMessage();
        final String cause = (e.getCause() != null) ? e.getCause().getMessage() : null;
        return (message != null && message.contains("too many requests")) || (cause != null && cause.contains("too many requests"));
    }
    
    private static void sendResult(final ProfileFetchHandler handler, final ProfileRequest request) {
        Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> handler.onResult(request), 1L);
    }
}
