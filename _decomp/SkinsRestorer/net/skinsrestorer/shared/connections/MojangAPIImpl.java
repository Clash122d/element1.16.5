// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.io.IOException;
import java.util.Collections;
import net.skinsrestorer.shared.connections.responses.profile.MineToolsProfileResponse;
import net.skinsrestorer.shared.connections.responses.profile.PropertyResponse;
import net.skinsrestorer.shared.connections.responses.profile.MojangProfileResponse;
import net.skinsrestorer.shared.connections.responses.profile.EclipseProfileResponse;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.connections.responses.uuid.MineToolsUUIDResponse;
import java.util.function.Function;
import net.skinsrestorer.shared.connections.responses.uuid.MojangUUIDResponse;
import net.skinsrestorer.shared.connections.http.HttpResponse;
import net.skinsrestorer.shared.connections.responses.uuid.EclipseUUIDResponse;
import java.net.URI;
import net.skinsrestorer.shared.exception.DataRequestExceptionShared;
import net.skinsrestorer.api.exception.DataRequestException;
import java.util.UUID;
import net.skinsrestorer.shared.utils.ValidationUtil;
import net.skinsrestorer.shared.utils.UUIDUtils;
import net.skinsrestorer.api.property.MojangSkinDataResult;
import java.util.Optional;
import net.skinsrestorer.shared.connections.http.HttpClient;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.utils.MetricsCounter;
import net.skinsrestorer.api.connections.MojangAPI;

public class MojangAPIImpl implements MojangAPI
{
    private static final String UUID_ECLIPSE = "https://eclipse.skinsrestorer.net/mojang/uuid/%playerName%";
    private static final String UUID_MOJANG = "https://api.mojang.com/users/profiles/minecraft/%playerName%";
    private static final String UUID_MINETOOLS = "https://api.minetools.eu/uuid/%playerName%";
    private static final String PROFILE_ECLIPSE = "https://eclipse.skinsrestorer.net/mojang/skin/%uuid%";
    private static final String PROFILE_MOJANG = "https://sessionserver.mojang.com/session/minecraft/profile/%uuid%?unsigned=false";
    private static final String PROFILE_MINETOOLS = "https://api.minetools.eu/profile/%uuid%";
    private final MetricsCounter metricsCounter;
    private final SRLogger logger;
    private final SRPlugin plugin;
    private final HttpClient httpClient;
    
    @Override
    public Optional<MojangSkinDataResult> getSkin(final String nameOrUniqueId) throws DataRequestException {
        final Optional<UUID> uuidParseResult = UUIDUtils.tryParseUniqueId(nameOrUniqueId);
        if (ValidationUtil.invalidMinecraftUsername(nameOrUniqueId) && (uuidParseResult.isPresent() ^ true)) {
            return Optional.empty();
        }
        final Optional<UUID> uuidResult = (uuidParseResult.isPresent() ^ true) ? this.getUUID(nameOrUniqueId) : uuidParseResult;
        if (uuidResult.isPresent() ^ true) {
            return Optional.empty();
        }
        return this.getProfile(uuidResult.get()).flatMap(propertyResponse -> Optional.of(MojangSkinDataResult.of(uuidResult.get(), propertyResponse)));
    }
    
    @Override
    public Optional<UUID> getUUID(final String playerName) throws DataRequestException {
        if (ValidationUtil.invalidMinecraftUsername(playerName)) {
            return Optional.empty();
        }
        try {
            return this.getUUIDMojang(playerName);
        }
        catch (final DataRequestException e) {
            this.logger.debug(e);
            try {
                return this.getUUIDEclipse(playerName);
            }
            catch (final DataRequestException e) {
                this.logger.debug(e);
                try {
                    return this.getUUIDMineTools(playerName);
                }
                catch (final DataRequestException e) {
                    this.logger.debug(e);
                    throw new DataRequestExceptionShared("Failed to get UUID for player: " + (Object)playerName);
                }
            }
        }
    }
    
    public Optional<UUID> getUUIDEclipse(final String playerName) throws DataRequestException {
        final HttpResponse httpResponse = this.readURL(URI.create("https://eclipse.skinsrestorer.net/mojang/uuid/%playerName%".replace("%playerName%", playerName)), MetricsCounter.Service.ECLIPSE_UUID);
        if (httpResponse.statusCode() != 200) {
            throw new DataRequestExceptionShared("Eclipse error: " + httpResponse.statusCode());
        }
        final EclipseUUIDResponse response = httpResponse.getBodyAs(EclipseUUIDResponse.class);
        return Optional.ofNullable(response.uuid());
    }
    
    public Optional<UUID> getUUIDMojang(final String playerName) throws DataRequestException {
        final HttpResponse httpResponse = this.readURL(URI.create("https://api.mojang.com/users/profiles/minecraft/%playerName%".replace("%playerName%", playerName)), MetricsCounter.Service.MOJANG);
        if (httpResponse.statusCode() == 204 || httpResponse.statusCode() == 404 || httpResponse.body().isEmpty()) {
            return Optional.empty();
        }
        if (httpResponse.statusCode() == 429) {
            throw new DataRequestExceptionShared("Please wait a minute before requesting that skin again. (Rate Limited)");
        }
        final MojangUUIDResponse response = httpResponse.getBodyAs(MojangUUIDResponse.class);
        if (response.getError() != null) {
            throw new DataRequestExceptionShared("Mojang error: " + (Object)response.getError());
        }
        return Optional.ofNullable(response.getId()).map((Function<? super String, ? extends UUID>)UUIDUtils::convertToDashed);
    }
    
    protected Optional<UUID> getUUIDMineTools(final String playerName) throws DataRequestException {
        final HttpResponse httpResponse = this.readURL(URI.create("https://api.minetools.eu/uuid/%playerName%".replace("%playerName%", playerName)), MetricsCounter.Service.MINE_TOOLS, 10000);
        final MineToolsUUIDResponse response = httpResponse.getBodyAs(MineToolsUUIDResponse.class);
        if (response.getStatus() != null && response.getStatus().equals("ERR")) {
            throw new DataRequestExceptionShared("MineTools error: " + (Object)response.getStatus());
        }
        return Optional.ofNullable(response.getId()).map((Function<? super String, ? extends UUID>)UUIDUtils::convertToDashed);
    }
    
    @Override
    public Optional<SkinProperty> getProfile(final UUID uuid) throws DataRequestException {
        try {
            return this.getProfileEclipse(uuid);
        }
        catch (final DataRequestException e) {
            this.logger.debug(e);
            try {
                return this.getProfileMojang(uuid);
            }
            catch (final DataRequestException e) {
                this.logger.debug(e);
                try {
                    return this.getProfileMineTools(uuid);
                }
                catch (final DataRequestException e) {
                    this.logger.debug(e);
                    throw new DataRequestExceptionShared("Failed to get profile for player: " + uuid);
                }
            }
        }
    }
    
    public Optional<SkinProperty> getProfileEclipse(final UUID uuid) throws DataRequestException {
        final HttpResponse httpResponse = this.readURL(URI.create("https://eclipse.skinsrestorer.net/mojang/skin/%uuid%".replace("%uuid%", uuid.toString())), MetricsCounter.Service.ECLIPSE_PROFILE);
        if (httpResponse.statusCode() != 200) {
            throw new DataRequestExceptionShared("Eclipse error: " + httpResponse.statusCode());
        }
        final EclipseProfileResponse response = httpResponse.getBodyAs(EclipseProfileResponse.class);
        if (response.skinProperty() == null) {
            return Optional.empty();
        }
        return Optional.of(SkinProperty.of(response.skinProperty().value(), response.skinProperty().signature()));
    }
    
    public Optional<SkinProperty> getProfileMojang(final UUID uuid) throws DataRequestException {
        final HttpResponse httpResponse = this.readURL(URI.create("https://sessionserver.mojang.com/session/minecraft/profile/%uuid%?unsigned=false".replace("%uuid%", UUIDUtils.convertToNoDashes(uuid))), MetricsCounter.Service.MOJANG);
        final MojangProfileResponse response = httpResponse.getBodyAs(MojangProfileResponse.class);
        if (response.getProperties() == null) {
            return Optional.empty();
        }
        final PropertyResponse property = response.getProperties()[0];
        if (property.getValue().isEmpty() || property.getSignature().isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(SkinProperty.of(property.getValue(), property.getSignature()));
    }
    
    protected Optional<SkinProperty> getProfileMineTools(final UUID uuid) throws DataRequestException {
        final HttpResponse httpResponse = this.readURL(URI.create("https://api.minetools.eu/profile/%uuid%".replace("%uuid%", UUIDUtils.convertToNoDashes(uuid))), MetricsCounter.Service.MINE_TOOLS, 10000);
        final MineToolsProfileResponse response = httpResponse.getBodyAs(MineToolsProfileResponse.class);
        if (response.getRaw() == null) {
            return Optional.empty();
        }
        final MineToolsProfileResponse.Raw raw = response.getRaw();
        if (raw.getStatus() != null && raw.getStatus().equals("ERR")) {
            throw new DataRequestExceptionShared("MineTools error: " + (Object)raw.getStatus());
        }
        final PropertyResponse property = raw.getProperties()[0];
        if (property.getValue().isEmpty() || property.getSignature().isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(SkinProperty.of(property.getValue(), property.getSignature()));
    }
    
    private HttpResponse readURL(final URI uri, final MetricsCounter.Service service) throws DataRequestException {
        return this.readURL(uri, service, 5000);
    }
    
    private HttpResponse readURL(final URI uri, final MetricsCounter.Service service, final int timeout) throws DataRequestException {
        this.metricsCounter.increment(service);
        try {
            return this.httpClient.execute(uri, null, HttpClient.HttpType.JSON, this.plugin.getUserAgent(), HttpClient.HttpMethod.GET, Collections.emptyMap(), timeout);
        }
        catch (final IOException e) {
            this.logger.debug("Error while reading URL: " + uri, e);
            throw new DataRequestExceptionShared(e);
        }
    }
    
    @Inject
    public MojangAPIImpl(final MetricsCounter metricsCounter, final SRLogger logger, final SRPlugin plugin, final HttpClient httpClient) {
        this.metricsCounter = metricsCounter;
        this.logger = logger;
        this.plugin = plugin;
        this.httpClient = httpClient;
    }
}
