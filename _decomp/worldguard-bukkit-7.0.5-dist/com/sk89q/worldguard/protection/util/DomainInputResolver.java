// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.util;

import javax.annotation.Nullable;
import com.google.common.base.Function;
import com.google.common.collect.UnmodifiableIterator;
import java.util.regex.Matcher;
import java.util.List;
import com.google.common.base.Joiner;
import java.io.IOException;
import com.sk89q.worldguard.util.profile.Profile;
import java.util.UUID;
import com.sk89q.worldguard.util.profile.util.UUIDs;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.util.profile.resolver.ProfileService;
import java.util.regex.Pattern;
import com.sk89q.worldguard.domains.DefaultDomain;
import java.util.concurrent.Callable;

public class DomainInputResolver implements Callable<DefaultDomain>
{
    private static final Pattern GROUP_PATTERN;
    private final ProfileService profileService;
    private final String[] input;
    private UserLocatorPolicy locatorPolicy;
    
    public DomainInputResolver(final ProfileService profileService, final String[] input) {
        this.locatorPolicy = UserLocatorPolicy.UUID_ONLY;
        Preconditions.checkNotNull((Object)profileService);
        Preconditions.checkNotNull((Object)input);
        this.profileService = profileService;
        this.input = input;
    }
    
    public UserLocatorPolicy getLocatorPolicy() {
        return this.locatorPolicy;
    }
    
    public void setLocatorPolicy(final UserLocatorPolicy locatorPolicy) {
        Preconditions.checkNotNull((Object)locatorPolicy);
        this.locatorPolicy = locatorPolicy;
    }
    
    @Override
    public DefaultDomain call() throws UnresolvedNamesException {
        final DefaultDomain domain = new DefaultDomain();
        final List<String> namesToQuery = new ArrayList<String>();
        for (final String s : this.input) {
            final Matcher m = DomainInputResolver.GROUP_PATTERN.matcher(s);
            if (m.matches()) {
                domain.addGroup(m.group(1));
            }
            else {
                final UUID uuid = parseUUID(s);
                if (uuid != null) {
                    domain.addPlayer(UUID.fromString(UUIDs.addDashes(s.replaceAll("^uuid:", ""))));
                }
                else {
                    switch (this.locatorPolicy) {
                        case NAME_ONLY: {
                            domain.addPlayer(s);
                            break;
                        }
                        case UUID_ONLY: {
                            namesToQuery.add(s.toLowerCase());
                            break;
                        }
                        case UUID_AND_NAME: {
                            domain.addPlayer(s);
                            namesToQuery.add(s.toLowerCase());
                            break;
                        }
                    }
                }
            }
        }
        if (!namesToQuery.isEmpty()) {
            try {
                for (final Profile profile : this.profileService.findAllByName(namesToQuery)) {
                    namesToQuery.remove(profile.getName().toLowerCase());
                    domain.addPlayer(profile.getUniqueId());
                }
            }
            catch (final IOException e) {
                throw new UnresolvedNamesException("The UUID lookup service failed so the names entered could not be turned into UUIDs");
            }
            catch (final InterruptedException e2) {
                throw new UnresolvedNamesException("UUID lookup was interrupted");
            }
        }
        if (!namesToQuery.isEmpty()) {
            throw new UnresolvedNamesException("Unable to resolve the names " + Joiner.on(", ").join((Iterable)namesToQuery));
        }
        return domain;
    }
    
    @Deprecated
    public Function<DefaultDomain, DefaultDomain> createAddAllFunction(final DefaultDomain target) {
        return (Function<DefaultDomain, DefaultDomain>)(domain -> {
            target.addAll(domain);
            return domain;
        });
    }
    
    @Deprecated
    public Function<DefaultDomain, DefaultDomain> createRemoveAllFunction(final DefaultDomain target) {
        return (Function<DefaultDomain, DefaultDomain>)(domain -> {
            target.removeAll(domain);
            return domain;
        });
    }
    
    @Nullable
    public static UUID parseUUID(final String input) {
        Preconditions.checkNotNull((Object)input);
        try {
            return UUID.fromString(UUIDs.addDashes(input.replaceAll("^uuid:", "")));
        }
        catch (final IllegalArgumentException e) {
            return null;
        }
    }
    
    static {
        GROUP_PATTERN = Pattern.compile("(?i)^[G]:(.+)$");
    }
    
    public enum UserLocatorPolicy
    {
        UUID_ONLY, 
        NAME_ONLY, 
        UUID_AND_NAME;
    }
}
