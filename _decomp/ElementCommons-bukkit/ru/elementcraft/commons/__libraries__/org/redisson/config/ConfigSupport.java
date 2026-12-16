// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFilter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonIgnoreType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.FilterProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.TypeFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonInclude;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import ru.elementcraft.commons.__libraries__.org.redisson.client.FailedNodeDetector;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.KeyManagerFactory;
import java.util.concurrent.ExecutorService;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionListener;
import io.netty.channel.EventLoopGroup;
import ru.elementcraft.commons.__libraries__.org.redisson.client.NettyHook;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NameMapper;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NatMapper;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer.LoadBalancer;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonNodeInitializer;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.AddressResolverGroupFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.ReferenceCodecProvider;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import java.net.URL;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigSupport
{
    protected final ObjectMapper jsonMapper;
    protected final ObjectMapper yamlMapper;
    
    public ConfigSupport() {
        this.jsonMapper = this.createMapper(null, null);
        this.yamlMapper = this.createMapper(new YAMLFactory(), null);
    }
    
    private String resolveEnvParams(final Readable in) {
        final Scanner s = new Scanner(in).useDelimiter("\\A");
        try {
            if (s.hasNext()) {
                return this.resolveEnvParams(s.next());
            }
            return "";
        }
        finally {
            s.close();
        }
    }
    
    private String resolveEnvParams(String content) {
        final Pattern pattern = Pattern.compile("\\$\\{([\\w\\.]+(:-.+?)?)\\}");
        final Matcher m = pattern.matcher(content);
        while (m.find()) {
            final String[] parts = m.group(1).split(":-");
            String v = System.getenv(parts[0]);
            v = System.getProperty(parts[0], v);
            if (v != null) {
                content = content.replace(m.group(), v);
            }
            else {
                if (parts.length != 2) {
                    continue;
                }
                content = content.replace(m.group(), parts[1]);
            }
        }
        return content;
    }
    
    public <T> T fromJSON(String content, final Class<T> configType) throws IOException {
        content = this.resolveEnvParams(content);
        return this.jsonMapper.readValue(content, configType);
    }
    
    public <T> T fromJSON(final File file, final Class<T> configType) throws IOException {
        return this.fromJSON(file, configType, null);
    }
    
    public <T> T fromJSON(final File file, final Class<T> configType, final ClassLoader classLoader) throws IOException {
        final ObjectMapper jsonMapper = this.createMapper(null, classLoader);
        final String content = this.resolveEnvParams(new FileReader(file));
        return jsonMapper.readValue(content, configType);
    }
    
    public <T> T fromJSON(final URL url, final Class<T> configType) throws IOException {
        final String content = this.resolveEnvParams(new InputStreamReader(url.openStream()));
        return this.jsonMapper.readValue(content, configType);
    }
    
    public <T> T fromJSON(final Reader reader, final Class<T> configType) throws IOException {
        final String content = this.resolveEnvParams(reader);
        return this.jsonMapper.readValue(content, configType);
    }
    
    public <T> T fromJSON(final InputStream inputStream, final Class<T> configType) throws IOException {
        final String content = this.resolveEnvParams(new InputStreamReader(inputStream));
        return this.jsonMapper.readValue(content, configType);
    }
    
    public String toJSON(final Config config) throws IOException {
        return this.jsonMapper.writeValueAsString(config);
    }
    
    public <T> T fromYAML(String content, final Class<T> configType) throws IOException {
        content = this.resolveEnvParams(content);
        return this.yamlMapper.readValue(content, configType);
    }
    
    public <T> T fromYAML(final File file, final Class<T> configType) throws IOException {
        return this.fromYAML(file, configType, null);
    }
    
    public <T> T fromYAML(final File file, final Class<T> configType, final ClassLoader classLoader) throws IOException {
        final ObjectMapper yamlMapper = this.createMapper(new YAMLFactory(), classLoader);
        final String content = this.resolveEnvParams(new FileReader(file));
        return yamlMapper.readValue(content, configType);
    }
    
    public <T> T fromYAML(final URL url, final Class<T> configType) throws IOException {
        final String content = this.resolveEnvParams(new InputStreamReader(url.openStream()));
        return this.yamlMapper.readValue(content, configType);
    }
    
    public <T> T fromYAML(final Reader reader, final Class<T> configType) throws IOException {
        final String content = this.resolveEnvParams(reader);
        return this.yamlMapper.readValue(content, configType);
    }
    
    public <T> T fromYAML(final InputStream inputStream, final Class<T> configType) throws IOException {
        final String content = this.resolveEnvParams(new InputStreamReader(inputStream));
        return this.yamlMapper.readValue(content, configType);
    }
    
    public String toYAML(final Config config) throws IOException {
        return this.yamlMapper.writeValueAsString(config);
    }
    
    public static BaseConfig<?> getConfig(final Config configCopy) {
        if (configCopy.getMasterSlaveServersConfig() != null) {
            validate(configCopy.getMasterSlaveServersConfig());
            return configCopy.getMasterSlaveServersConfig();
        }
        if (configCopy.getSingleServerConfig() != null) {
            validate(configCopy.getSingleServerConfig());
            return configCopy.getSingleServerConfig();
        }
        if (configCopy.getSentinelServersConfig() != null) {
            validate(configCopy.getSentinelServersConfig());
            return configCopy.getSentinelServersConfig();
        }
        if (configCopy.getClusterServersConfig() != null) {
            validate(configCopy.getClusterServersConfig());
            return configCopy.getClusterServersConfig();
        }
        if (configCopy.getReplicatedServersConfig() != null) {
            validate(configCopy.getReplicatedServersConfig());
            return configCopy.getReplicatedServersConfig();
        }
        throw new IllegalArgumentException("server(s) address(es) not defined!");
    }
    
    private static void validate(final SingleServerConfig config) {
        if (config.getConnectionPoolSize() < config.getConnectionMinimumIdleSize()) {
            throw new IllegalArgumentException("connectionPoolSize can't be lower than connectionMinimumIdleSize");
        }
    }
    
    private static void validate(final BaseMasterSlaveServersConfig<?> config) {
        if (config.getSlaveConnectionPoolSize() < config.getSlaveConnectionMinimumIdleSize()) {
            throw new IllegalArgumentException("slaveConnectionPoolSize can't be lower than slaveConnectionMinimumIdleSize");
        }
        if (config.getMasterConnectionPoolSize() < config.getMasterConnectionMinimumIdleSize()) {
            throw new IllegalArgumentException("masterConnectionPoolSize can't be lower than masterConnectionMinimumIdleSize");
        }
        if (config.getSubscriptionConnectionPoolSize() < config.getSubscriptionConnectionMinimumIdleSize()) {
            throw new IllegalArgumentException("slaveSubscriptionConnectionMinimumIdleSize can't be lower than slaveSubscriptionConnectionPoolSize");
        }
    }
    
    private ObjectMapper createMapper(final JsonFactory mapping, final ClassLoader classLoader) {
        final ObjectMapper mapper = new ObjectMapper(mapping);
        mapper.addMixIn(Config.class, ConfigMixIn.class);
        mapper.addMixIn(BaseMasterSlaveServersConfig.class, ConfigPropsMixIn.class);
        mapper.addMixIn(ReferenceCodecProvider.class, ClassMixIn.class);
        mapper.addMixIn(AddressResolverGroupFactory.class, ClassMixIn.class);
        mapper.addMixIn(Codec.class, ClassMixIn.class);
        mapper.addMixIn(RedissonNodeInitializer.class, ClassMixIn.class);
        mapper.addMixIn(LoadBalancer.class, ClassMixIn.class);
        mapper.addMixIn(NatMapper.class, ClassMixIn.class);
        mapper.addMixIn(NameMapper.class, ClassMixIn.class);
        mapper.addMixIn(NettyHook.class, ClassMixIn.class);
        mapper.addMixIn(CredentialsResolver.class, ClassMixIn.class);
        mapper.addMixIn(EventLoopGroup.class, ClassMixIn.class);
        mapper.addMixIn(ConnectionListener.class, ClassMixIn.class);
        mapper.addMixIn(ExecutorService.class, ClassMixIn.class);
        mapper.addMixIn(KeyManagerFactory.class, IgnoreMixIn.class);
        mapper.addMixIn(TrustManagerFactory.class, IgnoreMixIn.class);
        mapper.addMixIn(CommandMapper.class, ClassMixIn.class);
        mapper.addMixIn(FailedNodeDetector.class, ClassMixIn.class);
        final FilterProvider filterProvider = new SimpleFilterProvider().addFilter("classFilter", SimpleBeanPropertyFilter.filterOutAllExcept(new String[0]));
        mapper.setFilterProvider(filterProvider);
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        if (classLoader != null) {
            final TypeFactory tf = TypeFactory.defaultInstance().withClassLoader(classLoader);
            mapper.setTypeFactory(tf);
        }
        return mapper;
    }
    
    @JsonIgnoreType
    public static class IgnoreMixIn
    {
    }
    
    @JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "class")
    @JsonFilter("classFilter")
    public static class ClassMixIn
    {
    }
    
    @JsonIgnoreProperties({ "slaveNotUsed" })
    public static class ConfigPropsMixIn
    {
    }
    
    @JsonIgnoreProperties({ "clusterConfig", "sentinelConfig", "singleConfig" })
    public static class ConfigMixIn
    {
        @JsonProperty
        SentinelServersConfig sentinelServersConfig;
        @JsonProperty
        MasterSlaveServersConfig masterSlaveServersConfig;
        @JsonProperty
        SingleServerConfig singleServerConfig;
        @JsonProperty
        ClusterServersConfig clusterServersConfig;
        @JsonProperty
        ReplicatedServersConfig replicatedServersConfig;
    }
}
