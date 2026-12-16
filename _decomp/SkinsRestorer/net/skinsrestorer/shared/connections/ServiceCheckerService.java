// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections;

import java.util.LinkedList;
import java.util.List;
import java.util.HashMap;
import java.util.AbstractMap;
import java.util.Objects;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Optional;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.shared.utils.SRHelpers;
import net.skinsrestorer.shared.log.SRLogger;
import java.util.UUID;
import java.util.Map;

public class ServiceCheckerService
{
    static final Map<String, UUID> PLAYER_MAP;
    static final String MESSAGE_ERROR = "%s <red>\u2718 Error getting %s";
    static final String MESSAGE_ERROR_EXCEPTION = "%s <red>\u2718 Error getting %s: %s";
    static final String UUID_MESSAGE = "%s <green>\u2714 %s UUID: <aqua>%s";
    static final String PROFILE_MESSAGE = "%s <green>\u2714 %s Profile: <aqua>%s";
    final MojangAPIImpl mojangAPI;
    final SRLogger logger;
    
    public ServiceCheckResponse checkServices() {
        final ServiceCheckResponse response = new ServiceCheckResponse();
        final Map.Entry<String, UUID> selectedUser = SRHelpers.getRandomEntry(ServiceCheckerService.PLAYER_MAP.entrySet());
        final String selectedUsername = selectedUser.getKey();
        final UUID selectedUUID = selectedUser.getValue();
        try {
            final Optional<UUID> uuid = this.mojangAPI.getUUIDEclipse(selectedUsername);
            if (uuid.isPresent()) {
                response.addResult(String.format("%s <green>\u2714 %s UUID: <aqua>%s", "Eclipse", selectedUsername, uuid.get()), true, ServiceCheckResponse.ServiceCheckType.UUID);
            }
            else {
                response.addResult(String.format("%s <red>\u2718 Error getting %s", "Eclipse", "UUID"), false, ServiceCheckResponse.ServiceCheckType.UUID);
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error getting Eclipse UUID");
            this.logger.debug(e);
            response.addResult(String.format("%s <red>\u2718 Error getting %s: %s", "Eclipse", "UUID", e.getMessage()), false, ServiceCheckResponse.ServiceCheckType.UUID);
        }
        try {
            final Optional<UUID> uuid = this.mojangAPI.getUUIDMojang(selectedUsername);
            if (uuid.isPresent()) {
                response.addResult(String.format("%s <green>\u2714 %s UUID: <aqua>%s", "Mojang", selectedUsername, uuid.get()), true, ServiceCheckResponse.ServiceCheckType.UUID);
            }
            else {
                response.addResult(String.format("%s <red>\u2718 Error getting %s", "Mojang", "UUID"), false, ServiceCheckResponse.ServiceCheckType.UUID);
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error getting Mojang UUID");
            this.logger.debug(e);
            response.addResult(String.format("%s <red>\u2718 Error getting %s: %s", "Mojang", "UUID", e.getMessage()), false, ServiceCheckResponse.ServiceCheckType.UUID);
        }
        try {
            final Optional<UUID> uuid = this.mojangAPI.getUUIDMineTools(selectedUsername);
            if (uuid.isPresent()) {
                response.addResult(String.format("%s <green>\u2714 %s UUID: <aqua>%s", "MineTools", selectedUsername, uuid.get()), true, ServiceCheckResponse.ServiceCheckType.UUID);
            }
            else {
                response.addResult(String.format("%s <red>\u2718 Error getting %s", "MineTools", "UUID"), false, ServiceCheckResponse.ServiceCheckType.UUID);
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error getting MineTools UUID");
            this.logger.debug(e);
            response.addResult(String.format("%s <red>\u2718 Error getting %s: %s", "MineTools", "UUID", e.getMessage()), false, ServiceCheckResponse.ServiceCheckType.UUID);
        }
        try {
            final Optional<SkinProperty> eclipse = this.mojangAPI.getProfileEclipse(selectedUUID);
            if (eclipse.isPresent()) {
                response.addResult(String.format("%s <green>\u2714 %s Profile: <aqua>%s", "Eclipse", selectedUUID, eclipse.get()), true, ServiceCheckResponse.ServiceCheckType.PROFILE);
            }
            else {
                response.addResult(String.format("%s <red>\u2718 Error getting %s", "Eclipse", "Profile"), false, ServiceCheckResponse.ServiceCheckType.PROFILE);
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error getting Eclipse Profile");
            this.logger.debug(e);
            response.addResult(String.format("%s <red>\u2718 Error getting %s: %s", "Eclipse", "Profile", e.getMessage()), false, ServiceCheckResponse.ServiceCheckType.PROFILE);
        }
        try {
            final Optional<SkinProperty> mojang = this.mojangAPI.getProfileMojang(selectedUUID);
            if (mojang.isPresent()) {
                response.addResult(String.format("%s <green>\u2714 %s Profile: <aqua>%s", "Mojang", selectedUUID, mojang.get()), true, ServiceCheckResponse.ServiceCheckType.PROFILE);
            }
            else {
                response.addResult(String.format("%s <red>\u2718 Error getting %s", "Mojang", "Profile"), false, ServiceCheckResponse.ServiceCheckType.PROFILE);
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error getting Mojang Profile");
            this.logger.debug(e);
            response.addResult(String.format("%s <red>\u2718 Error getting %s: %s", "Mojang", "Profile", e.getMessage()), false, ServiceCheckResponse.ServiceCheckType.PROFILE);
        }
        try {
            final Optional<SkinProperty> mineTools = this.mojangAPI.getProfileMineTools(selectedUUID);
            if (mineTools.isPresent()) {
                response.addResult(String.format("%s <green>\u2714 %s Profile: <aqua>%s", "MineTools", selectedUUID, mineTools.get()), true, ServiceCheckResponse.ServiceCheckType.PROFILE);
            }
            else {
                response.addResult(String.format("%s <red>\u2718 Error getting %s", "MineTools", "Profile"), false, ServiceCheckResponse.ServiceCheckType.PROFILE);
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error getting MineTools Profile");
            this.logger.debug(e);
            response.addResult(String.format("%s <red>\u2718 Error getting %s: %s", "MineTools", "Profile", e.getMessage()), false, ServiceCheckResponse.ServiceCheckType.PROFILE);
        }
        return response;
    }
    
    @Inject
    public ServiceCheckerService(final MojangAPIImpl mojangAPI, final SRLogger logger) {
        this.mojangAPI = mojangAPI;
        this.logger = logger;
    }
    
    static {
        final Map.Entry[] array = { new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull("xknat"), Objects.requireNonNull(UUID.fromString("7dcfc130-344a-4719-9fbe-3176bc2075c6"))), new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull("jeb_"), Objects.requireNonNull(UUID.fromString("853c80ef-3c37-49fd-aa49-938b674adae6"))), new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull("Dinnerbone"), Objects.requireNonNull(UUID.fromString("61699b2e-d327-4a01-9f1e-0ea8c3f06bc6"))), new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull("Grumm"), Objects.requireNonNull(UUID.fromString("e6b5c088-0680-44df-9e1b-9bf11792291b"))) };
        final HashMap player_MAP = new HashMap();
        final Map.Entry[] array2 = array;
        for (int n = 0; array2.length > n; ++n) {
            final HashMap hashMap = player_MAP;
            final Map.Entry entry = array2[n];
            hashMap.put(entry.getKey(), entry.getValue());
        }
        PLAYER_MAP = player_MAP;
    }
    
    public static class ServiceCheckResponse
    {
        final List<ServiceCheckMessage> results;
        
        public ServiceCheckResponse() {
            this.results = new LinkedList<ServiceCheckMessage>();
        }
        
        public boolean allFullySuccessful() {
            return this.results.stream().allMatch(ServiceCheckMessage::success);
        }
        
        public boolean minOneServiceUnavailable() {
            for (final ServiceCheckType type : ServiceCheckType.values()) {
                if (this.getSuccessCount(type) == 0) {
                    return true;
                }
            }
            return false;
        }
        
        public int getSuccessCount(final ServiceCheckType type) {
            return (int)this.results.stream().filter(message -> message.type() == type && message.success()).count();
        }
        
        public int getTotalCount(final ServiceCheckType type) {
            return (int)this.results.stream().filter(message -> message.type() == type).count();
        }
        
        void addResult(final String message, final boolean success, final ServiceCheckType type) {
            this.results.add(new ServiceCheckMessage(message, success, type));
        }
        
        public List<ServiceCheckMessage> getResults() {
            return this.results;
        }
        
        public enum ServiceCheckType
        {
            UUID, 
            PROFILE;
            
            static {
                $VALUES = new ServiceCheckType[] { ServiceCheckType.UUID, ServiceCheckType.PROFILE };
            }
        }
        
        public static final class ServiceCheckMessage
        {
            final String message;
            final boolean success;
            final ServiceCheckType type;
            
            public ServiceCheckMessage(final String message, final boolean success, final ServiceCheckType type) {
                this.message = message;
                this.success = success;
                this.type = type;
            }
            
            public String message() {
                return this.message;
            }
            
            public boolean success() {
                return this.success;
            }
            
            public ServiceCheckType type() {
                return this.type;
            }
            
            @Override
            public boolean equals(final Object o) {
                if (this == o) {
                    return true;
                }
                if (!(o instanceof ServiceCheckMessage)) {
                    return false;
                }
                final ServiceCheckMessage serviceCheckMessage = (ServiceCheckMessage)o;
                return Objects.equals(this.message, serviceCheckMessage.message) && this.success == serviceCheckMessage.success && Objects.equals(this.type, serviceCheckMessage.type);
            }
            
            @Override
            public int hashCode() {
                return ((0 * 31 + Objects.hashCode(this.message)) * 31 + Boolean.hashCode(this.success)) * 31 + Objects.hashCode(this.type);
            }
            
            @Override
            public String toString() {
                return String.format("%s[message=%s, success=%s, type=%s]", this.getClass().getSimpleName(), Objects.toString(this.message), Boolean.toString(this.success), Objects.toString(this.type));
            }
        }
    }
}
