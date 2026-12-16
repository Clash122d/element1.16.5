// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.GeoDistanceDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.CodecDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ObjectMapReplayDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.LongCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoOrder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.geo.GeoSearchParams;
import ru.elementcraft.commons.__libraries__.org.redisson.api.geo.GeoSearchArgs;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.ListMultiDecoder2;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.GeoPositionDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.GeoPositionMapDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoPosition;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.decoder.MapGetAllDecoder;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoUnit;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.api.GeoEntry;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MultiDecoder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RGeo;

public class RedissonGeo<V> extends RedissonScoredSortedSet<V> implements RGeo<V>
{
    private static final MultiDecoder<Map<Object, Object>> POSTITION_DECODER;
    private static final MultiDecoder<Map<Object, Object>> DISTANCE_DECODER;
    private static final RedisCommand<Map<Object, Object>> GEORADIUS_RO_DISTANCE;
    private static final RedisCommand<Map<Object, Object>> GEOSEARCH_DISTANCE;
    private static final RedisCommand<Map<Object, Object>> GEOSEARCH_POS;
    private static final RedisCommand<Map<Object, Object>> GEORADIUS_RO_POS;
    private static final RedisCommand<Map<Object, Object>> GEORADIUSBYMEMBER_RO_DISTANCE;
    private static final RedisCommand<Map<Object, Object>> GEORADIUSBYMEMBER_RO_POS;
    
    public RedissonGeo(final CommandAsyncExecutor connectionManager, final String name, final RedissonClient redisson) {
        super(connectionManager, name, redisson);
    }
    
    public RedissonGeo(final Codec codec, final CommandAsyncExecutor connectionManager, final String name, final RedissonClient redisson) {
        super(codec, connectionManager, name, redisson);
    }
    
    @Override
    public RFuture<Long> addAsync(final double longitude, final double latitude, final V member) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEOADD, this.getRawName(), this.convert(longitude), this.convert(latitude), this.encode(member));
    }
    
    private String convert(final double longitude) {
        return BigDecimal.valueOf(longitude).toPlainString();
    }
    
    @Override
    public long add(final double longitude, final double latitude, final V member) {
        return this.get(this.addAsync(longitude, latitude, member));
    }
    
    @Override
    public long add(final GeoEntry... entries) {
        return this.get(this.addAsync(entries));
    }
    
    @Override
    public RFuture<Long> addAsync(final GeoEntry... entries) {
        return this.addAsync("", entries);
    }
    
    private RFuture<Long> addAsync(final String subCommand, final GeoEntry... entries) {
        final List<Object> params = new ArrayList<Object>(entries.length + 2);
        params.add(this.getRawName());
        if (!subCommand.isEmpty()) {
            params.add(subCommand);
        }
        for (final GeoEntry entry : entries) {
            params.add(entry.getLongitude());
            params.add(entry.getLatitude());
            this.encode(params, entry.getMember());
        }
        return this.commandExecutor.writeAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.GEOADD, params.toArray());
    }
    
    @Override
    public Boolean addIfExists(final double longitude, final double latitude, final V member) {
        return this.get(this.addIfExistsAsync(longitude, latitude, member));
    }
    
    @Override
    public long addIfExists(final GeoEntry... entries) {
        return this.get(this.addIfExistsAsync(entries));
    }
    
    @Override
    public RFuture<Boolean> addIfExistsAsync(final double longitude, final double latitude, final V member) {
        return this.commandExecutor.evalWriteAsync(this.getRawName(), this.codec, RedisCommands.EVAL_BOOLEAN, "local value = redis.call('geopos', KEYS[1], ARGV[3]); if value[1] ~= false then redis.call('geoadd', KEYS[1], ARGV[1], ARGV[2], ARGV[3]); return 1; end; return 0; ", (List<Object>)Collections.singletonList(this.getRawName()), this.convert(longitude), this.convert(latitude), this.encode(member));
    }
    
    @Override
    public RFuture<Long> addIfExistsAsync(final GeoEntry... entries) {
        return this.addAsync("XX", entries);
    }
    
    @Override
    public boolean tryAdd(final double longitude, final double latitude, final V member) {
        return this.get(this.tryAddAsync(longitude, latitude, member));
    }
    
    @Override
    public long tryAdd(final GeoEntry... entries) {
        return this.get(this.tryAddAsync(entries));
    }
    
    @Override
    public RFuture<Boolean> tryAddAsync(final double longitude, final double latitude, final V member) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEOADD_BOOLEAN, this.getRawName(), "NX", this.convert(longitude), this.convert(latitude), this.encode(member));
    }
    
    @Override
    public RFuture<Long> tryAddAsync(final GeoEntry... entries) {
        return this.addAsync("NX", entries);
    }
    
    @Override
    public Double dist(final V firstMember, final V secondMember, final GeoUnit geoUnit) {
        return this.get(this.distAsync(firstMember, secondMember, geoUnit));
    }
    
    @Override
    public RFuture<Double> distAsync(final V firstMember, final V secondMember, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, RedisCommands.GEODIST, this.getRawName(), this.encode(firstMember), this.encode(secondMember), geoUnit);
    }
    
    @Override
    public Map<V, String> hash(final V... members) {
        return this.get(this.hashAsync(members));
    }
    
    @Override
    public RFuture<Map<V, String>> hashAsync(final V... members) {
        final List<Object> params = new ArrayList<Object>(members.length + 1);
        params.add(this.getRawName());
        for (final Object member : members) {
            this.encode(params, member);
        }
        final RedisCommand<Map<Object, Object>> command = new RedisCommand<Map<Object, Object>>("GEOHASH", new MapGetAllDecoder((List<Object>)Arrays.asList(members), 0));
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, command, params.toArray());
    }
    
    @Override
    public Map<V, GeoPosition> pos(final V... members) {
        return this.get(this.posAsync(members));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> posAsync(final V... members) {
        final List<Object> params = new ArrayList<Object>(members.length + 1);
        params.add(this.getRawName());
        for (final Object member : members) {
            this.encode(params, member);
        }
        final MultiDecoder<Map<Object, Object>> decoder = (MultiDecoder<Map<Object, Object>>)new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new GeoPositionMapDecoder((List<Object>)Arrays.asList(members)), new GeoPositionDecoder() });
        final RedisCommand<Map<Object, Object>> command = new RedisCommand<Map<Object, Object>>("GEOPOS", decoder);
        return this.commandExecutor.readAsync(this.getRawName(), StringCodec.INSTANCE, command, params.toArray());
    }
    
    @Override
    public List<V> search(final GeoSearchArgs args) {
        return this.get(this.searchAsync(args));
    }
    
    @Override
    public RFuture<List<V>> searchAsync(final GeoSearchArgs args) {
        final GeoSearchParams params = (GeoSearchParams)args;
        final List<Object> commandParams = new ArrayList<Object>();
        commandParams.add(this.getRawName());
        RedisCommand command = null;
        if (params.getLatitude() != null && params.getLongitude() != null) {
            command = RedisCommands.GEORADIUS_RO;
            if (params.getHeight() != null) {
                command = RedisCommands.GEOSEARCH;
                commandParams.add("FROMLONLAT");
            }
            commandParams.add(this.convert(params.getLongitude()));
            commandParams.add(this.convert(params.getLatitude()));
        }
        if (params.getMember() != null) {
            command = RedisCommands.GEORADIUSBYMEMBER_RO;
            if (params.getHeight() != null) {
                command = RedisCommands.GEOSEARCH;
                commandParams.add("FROMMEMBER");
            }
            commandParams.add(this.encode(params.getMember()));
        }
        if (params.getRadius() != null && params.getUnit() != null) {
            commandParams.add(params.getRadius());
            commandParams.add(params.getUnit());
        }
        if (params.getHeight() != null && params.getUnit() != null) {
            commandParams.add("BYBOX");
            commandParams.add(params.getWidth());
            commandParams.add(params.getHeight());
            commandParams.add(params.getUnit());
            if (params.getOrder() != null) {
                commandParams.add(params.getOrder());
            }
        }
        if (params.getCount() != null) {
            commandParams.add("COUNT");
            commandParams.add(params.getCount());
            if (params.isCountAny()) {
                commandParams.add("ANY");
            }
        }
        if (params.getHeight() == null && params.getOrder() != null) {
            commandParams.add(params.getOrder());
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, (RedisCommand<Object>)command, commandParams.toArray());
    }
    
    @Override
    public Map<V, Double> searchWithDistance(final GeoSearchArgs args) {
        return this.get(this.searchWithDistanceAsync(args));
    }
    
    @Override
    public RFuture<Map<V, Double>> searchWithDistanceAsync(final GeoSearchArgs args) {
        final GeoSearchParams params = (GeoSearchParams)args;
        final List<Object> commandParams = new ArrayList<Object>();
        commandParams.add(this.getRawName());
        RedisCommand command = null;
        if (params.getLatitude() != null && params.getLongitude() != null) {
            command = RedissonGeo.GEORADIUS_RO_DISTANCE;
            if (params.getHeight() != null) {
                command = RedissonGeo.GEOSEARCH_DISTANCE;
                commandParams.add("FROMLONLAT");
            }
            commandParams.add(this.convert(params.getLongitude()));
            commandParams.add(this.convert(params.getLatitude()));
        }
        if (params.getMember() != null) {
            command = RedissonGeo.GEORADIUSBYMEMBER_RO_DISTANCE;
            if (params.getHeight() != null) {
                command = RedissonGeo.GEOSEARCH_DISTANCE;
                commandParams.add("FROMMEMBER");
            }
            commandParams.add(this.encode(params.getMember()));
        }
        if (params.getRadius() != null && params.getUnit() != null) {
            commandParams.add(params.getRadius());
            commandParams.add(params.getUnit());
        }
        if (params.getHeight() != null && params.getUnit() != null) {
            commandParams.add("BYBOX");
            commandParams.add(params.getWidth());
            commandParams.add(params.getHeight());
            commandParams.add(params.getUnit());
            if (params.getOrder() != null) {
                commandParams.add(params.getOrder());
            }
        }
        if (params.getHeight() == null) {
            commandParams.add("WITHDIST");
        }
        if (params.getCount() != null) {
            commandParams.add("COUNT");
            commandParams.add(params.getCount());
            if (params.isCountAny()) {
                commandParams.add("ANY");
            }
        }
        if (params.getHeight() == null && params.getOrder() != null) {
            commandParams.add(params.getOrder());
        }
        if (params.getHeight() != null) {
            commandParams.add("WITHDIST");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, (RedisCommand<Object>)command, commandParams.toArray());
    }
    
    @Override
    public Map<V, GeoPosition> searchWithPosition(final GeoSearchArgs args) {
        return this.get(this.searchWithPositionAsync(args));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> searchWithPositionAsync(final GeoSearchArgs args) {
        final GeoSearchParams params = (GeoSearchParams)args;
        final List<Object> commandParams = new ArrayList<Object>();
        commandParams.add(this.getRawName());
        RedisCommand command = null;
        if (params.getLatitude() != null && params.getLongitude() != null) {
            command = RedissonGeo.GEORADIUS_RO_POS;
            if (params.getHeight() != null) {
                command = RedissonGeo.GEOSEARCH_POS;
                commandParams.add("FROMLONLAT");
            }
            commandParams.add(this.convert(params.getLongitude()));
            commandParams.add(this.convert(params.getLatitude()));
        }
        if (params.getMember() != null) {
            command = RedissonGeo.GEORADIUSBYMEMBER_RO_POS;
            if (params.getHeight() != null) {
                command = RedissonGeo.GEOSEARCH_POS;
                commandParams.add("FROMMEMBER");
            }
            commandParams.add(this.encode(params.getMember()));
        }
        if (params.getRadius() != null && params.getUnit() != null) {
            commandParams.add(params.getRadius());
            commandParams.add(params.getUnit());
        }
        if (params.getHeight() != null && params.getUnit() != null) {
            commandParams.add("BYBOX");
            commandParams.add(params.getWidth());
            commandParams.add(params.getHeight());
            commandParams.add(params.getUnit());
            if (params.getOrder() != null) {
                commandParams.add(params.getOrder());
            }
        }
        if (params.getHeight() == null) {
            commandParams.add("WITHCOORD");
        }
        if (params.getCount() != null) {
            commandParams.add("COUNT");
            commandParams.add(params.getCount());
            if (params.isCountAny()) {
                commandParams.add("ANY");
            }
        }
        if (params.getHeight() == null && params.getOrder() != null) {
            commandParams.add(params.getOrder());
        }
        if (params.getHeight() != null) {
            commandParams.add("WITHCOORD");
        }
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, (RedisCommand<Object>)command, commandParams.toArray());
    }
    
    @Override
    public List<V> radius(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusAsync(longitude, latitude, radius, geoUnit));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUS_RO, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit);
    }
    
    @Override
    public List<V> radius(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusAsync(longitude, latitude, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUS_RO, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "COUNT", count);
    }
    
    @Override
    public List<V> radius(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.get(this.radiusAsync(longitude, latitude, radius, geoUnit, geoOrder));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUS_RO, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, geoOrder);
    }
    
    @Override
    public List<V> radius(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusAsync(longitude, latitude, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUS_RO, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "COUNT", count, geoOrder);
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusWithDistanceAsync(longitude, latitude, radius, geoUnit));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_DISTANCE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHDIST");
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusWithDistanceAsync(longitude, latitude, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_DISTANCE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHDIST", "COUNT", count);
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.get(this.radiusWithDistanceAsync(longitude, latitude, radius, geoUnit, geoOrder));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_DISTANCE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHDIST", geoOrder);
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusWithDistanceAsync(longitude, latitude, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_DISTANCE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHDIST", "COUNT", count, geoOrder);
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusWithPositionAsync(longitude, latitude, radius, geoUnit));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_POS, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHCOORD");
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusWithPositionAsync(longitude, latitude, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_POS, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHCOORD", "COUNT", count);
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.get(this.radiusWithPositionAsync(longitude, latitude, radius, geoUnit, geoOrder));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_POS, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHCOORD", geoOrder);
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusWithPositionAsync(longitude, latitude, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUS_RO_POS, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "WITHCOORD", "COUNT", count, geoOrder);
    }
    
    @Override
    public List<V> radius(final V member, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusAsync(member, radius, geoUnit));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final V member, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_RO, this.getRawName(), this.encode(member), radius, geoUnit);
    }
    
    @Override
    public List<V> radius(final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusAsync(member, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_RO, this.getRawName(), this.encode(member), radius, geoUnit, "COUNT", count);
    }
    
    @Override
    public List<V> radius(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.get(this.radiusAsync(member, radius, geoUnit, geoOrder));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_RO, this.getRawName(), this.encode(member), radius, geoUnit, geoOrder);
    }
    
    @Override
    public List<V> radius(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusAsync(member, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<List<V>> radiusAsync(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_RO, this.getRawName(), this.encode(member), radius, geoUnit, "COUNT", count, geoOrder);
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final V member, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusWithDistanceAsync(member, radius, geoUnit));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final V member, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_DISTANCE, this.getRawName(), this.encode(member), radius, geoUnit, "WITHDIST");
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusWithDistanceAsync(member, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_DISTANCE, this.getRawName(), this.encode(member), radius, geoUnit, "WITHDIST", "COUNT", count);
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.get(this.radiusWithDistanceAsync(member, radius, geoUnit, geoOrder));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_DISTANCE, this.getRawName(), this.encode(member), radius, geoUnit, "WITHDIST", geoOrder);
    }
    
    @Override
    public Map<V, Double> radiusWithDistance(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusWithDistanceAsync(member, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<Map<V, Double>> radiusWithDistanceAsync(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_DISTANCE, this.getRawName(), this.encode(member), radius, geoUnit, "WITHDIST", "COUNT", count, geoOrder);
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final V member, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusWithPositionAsync(member, radius, geoUnit));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V member, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_POS, this.getRawName(), this.encode(member), radius, geoUnit, "WITHCOORD");
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusWithPositionAsync(member, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_POS, this.getRawName(), this.encode(member), radius, geoUnit, "WITHCOORD", "COUNT", count);
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.get(this.radiusWithPositionAsync(member, radius, geoUnit, geoOrder));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_POS, this.getRawName(), this.encode(member), radius, geoUnit, "WITHCOORD", geoOrder);
    }
    
    @Override
    public Map<V, GeoPosition> radiusWithPosition(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusWithPositionAsync(member, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<Map<V, GeoPosition>> radiusWithPositionAsync(final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.readAsync(this.getRawName(), this.codec, RedissonGeo.GEORADIUSBYMEMBER_RO_POS, this.getRawName(), this.encode(member), radius, geoUnit, "WITHCOORD", "COUNT", count, geoOrder);
    }
    
    @Override
    public long radiusStoreTo(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusStoreToAsync(destName, longitude, latitude, radius, geoUnit));
    }
    
    @Override
    public RFuture<Long> radiusStoreToAsync(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GEORADIUS_STORE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "STORE", destName);
    }
    
    @Override
    public long storeSearchTo(final String destName, final GeoSearchArgs args) {
        return this.get(this.storeSearchToAsync(destName, args));
    }
    
    @Override
    public RFuture<Long> storeSearchToAsync(final String destName, final GeoSearchArgs args) {
        final GeoSearchParams params = (GeoSearchParams)args;
        final List<Object> commandParams = new ArrayList<Object>();
        if (params.getHeight() != null) {
            commandParams.add(destName);
        }
        commandParams.add(this.getRawName());
        RedisCommand command = null;
        if (params.getLatitude() != null && params.getLongitude() != null) {
            command = RedisCommands.GEORADIUS_STORE;
            if (params.getHeight() != null) {
                command = RedisCommands.GEOSEARCHSTORE_STORE;
                commandParams.add("FROMLONLAT");
            }
            commandParams.add(this.convert(params.getLongitude()));
            commandParams.add(this.convert(params.getLatitude()));
        }
        if (params.getMember() != null) {
            command = RedisCommands.GEORADIUSBYMEMBER_STORE;
            if (params.getHeight() != null) {
                command = RedisCommands.GEOSEARCHSTORE_STORE;
                commandParams.add("FROMMEMBER");
            }
            commandParams.add(this.encode(params.getMember()));
        }
        if (params.getRadius() != null && params.getUnit() != null) {
            commandParams.add(params.getRadius());
            commandParams.add(params.getUnit());
        }
        if (params.getHeight() != null && params.getUnit() != null) {
            commandParams.add("BYBOX");
            commandParams.add(params.getWidth());
            commandParams.add(params.getHeight());
            commandParams.add(params.getUnit());
            if (params.getOrder() != null) {
                commandParams.add(params.getOrder());
            }
        }
        if (params.getCount() != null) {
            commandParams.add("COUNT");
            commandParams.add(params.getCount());
            if (params.isCountAny()) {
                commandParams.add("ANY");
            }
        }
        if (params.getHeight() == null && params.getOrder() != null) {
            commandParams.add(params.getOrder());
        }
        if (params.getHeight() == null) {
            commandParams.add("STORE");
            commandParams.add(destName);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, (RedisCommand<Object>)command, commandParams.toArray());
    }
    
    @Override
    public long radiusStoreTo(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusStoreToAsync(destName, longitude, latitude, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<Long> radiusStoreToAsync(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GEORADIUS_STORE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "COUNT", count, "STORE", destName);
    }
    
    @Override
    public long radiusStoreTo(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusStoreToAsync(destName, longitude, latitude, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<Long> radiusStoreToAsync(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GEORADIUS_STORE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, geoOrder, "COUNT", count, "STORE", destName);
    }
    
    @Override
    public long radiusStoreTo(final String destName, final V member, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusStoreToAsync(destName, member, radius, geoUnit));
    }
    
    @Override
    public RFuture<Long> radiusStoreToAsync(final String destName, final V member, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_STORE, this.getRawName(), this.encode(member), radius, geoUnit, "STORE", destName);
    }
    
    @Override
    public long radiusStoreTo(final String destName, final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusStoreToAsync(destName, member, radius, geoUnit, count));
    }
    
    @Override
    public RFuture<Long> radiusStoreToAsync(final String destName, final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_STORE, this.getRawName(), this.encode(member), radius, geoUnit, "COUNT", count, "STORE", destName);
    }
    
    @Override
    public long radiusStoreTo(final String destName, final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusStoreToAsync(destName, member, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public RFuture<Long> radiusStoreToAsync(final String destName, final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_STORE, this.getRawName(), this.encode(member), radius, geoUnit, geoOrder, "COUNT", count, "STORE", destName);
    }
    
    @Override
    public long storeSortedSearchTo(final String destName, final GeoSearchArgs args) {
        return this.get(this.storeSortedSearchToAsync(destName, args));
    }
    
    @Override
    public RFuture<Long> storeSortedSearchToAsync(final String destName, final GeoSearchArgs args) {
        final GeoSearchParams params = (GeoSearchParams)args;
        final List<Object> commandParams = new ArrayList<Object>();
        if (params.getHeight() != null) {
            commandParams.add(destName);
        }
        commandParams.add(this.getRawName());
        RedisCommand command = null;
        if (params.getLatitude() != null && params.getLongitude() != null) {
            command = RedisCommands.GEORADIUS_STORE;
            if (params.getHeight() != null) {
                command = RedisCommands.GEOSEARCHSTORE_STORE;
                commandParams.add("FROMLONLAT");
            }
            commandParams.add(this.convert(params.getLongitude()));
            commandParams.add(this.convert(params.getLatitude()));
        }
        if (params.getMember() != null) {
            command = RedisCommands.GEORADIUSBYMEMBER_STORE;
            if (params.getHeight() != null) {
                command = RedisCommands.GEOSEARCHSTORE_STORE;
                commandParams.add("FROMMEMBER");
            }
            commandParams.add(this.encode(params.getMember()));
        }
        if (params.getRadius() != null && params.getUnit() != null) {
            commandParams.add(params.getRadius());
            commandParams.add(params.getUnit());
        }
        if (params.getHeight() != null && params.getUnit() != null) {
            commandParams.add("BYBOX");
            commandParams.add(params.getWidth());
            commandParams.add(params.getHeight());
            commandParams.add(params.getUnit());
            if (params.getOrder() != null) {
                commandParams.add(params.getOrder());
            }
        }
        if (params.getCount() != null) {
            commandParams.add("COUNT");
            commandParams.add(params.getCount());
            if (params.isCountAny()) {
                commandParams.add("ANY");
            }
        }
        if (params.getHeight() == null && params.getOrder() != null) {
            commandParams.add(params.getOrder());
        }
        commandParams.add("STOREDIST");
        if (params.getHeight() == null) {
            commandParams.add(destName);
        }
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, (RedisCommand<Object>)command, commandParams.toArray());
    }
    
    @Override
    public RFuture<Long> radiusStoreSortedToAsync(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GEORADIUS_STORE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "STOREDIST", destName);
    }
    
    @Override
    public RFuture<Long> radiusStoreSortedToAsync(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GEORADIUS_STORE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, "COUNT", count, "STOREDIST", destName);
    }
    
    @Override
    public RFuture<Long> radiusStoreSortedToAsync(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), LongCodec.INSTANCE, RedisCommands.GEORADIUS_STORE, this.getRawName(), this.convert(longitude), this.convert(latitude), radius, geoUnit, geoOrder, "COUNT", count, "STOREDIST", destName);
    }
    
    @Override
    public RFuture<Long> radiusStoreSortedToAsync(final String destName, final V member, final double radius, final GeoUnit geoUnit) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_STORE, this.getRawName(), this.encode(member), radius, geoUnit, "STOREDIST", destName);
    }
    
    @Override
    public RFuture<Long> radiusStoreSortedToAsync(final String destName, final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_STORE, this.getRawName(), this.encode(member), radius, geoUnit, "COUNT", count, "STOREDIST", destName);
    }
    
    @Override
    public RFuture<Long> radiusStoreSortedToAsync(final String destName, final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.commandExecutor.writeAsync(this.getRawName(), this.codec, RedisCommands.GEORADIUSBYMEMBER_STORE, this.getRawName(), this.encode(member), radius, geoUnit, geoOrder, "COUNT", count, "STOREDIST", destName);
    }
    
    @Override
    public long radiusStoreSortedTo(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusStoreSortedToAsync(destName, longitude, latitude, radius, geoUnit));
    }
    
    @Override
    public long radiusStoreSortedTo(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusStoreSortedToAsync(destName, longitude, latitude, radius, geoUnit, count));
    }
    
    @Override
    public long radiusStoreSortedTo(final String destName, final double longitude, final double latitude, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusStoreSortedToAsync(destName, longitude, latitude, radius, geoUnit, geoOrder, count));
    }
    
    @Override
    public long radiusStoreSortedTo(final String destName, final V member, final double radius, final GeoUnit geoUnit) {
        return this.get(this.radiusStoreSortedToAsync(destName, member, radius, geoUnit));
    }
    
    @Override
    public long radiusStoreSortedTo(final String destName, final V member, final double radius, final GeoUnit geoUnit, final int count) {
        return this.get(this.radiusStoreSortedToAsync(destName, member, radius, geoUnit));
    }
    
    @Override
    public long radiusStoreSortedTo(final String destName, final V member, final double radius, final GeoUnit geoUnit, final GeoOrder geoOrder, final int count) {
        return this.get(this.radiusStoreSortedToAsync(destName, member, radius, geoUnit));
    }
    
    static {
        POSTITION_DECODER = new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectMapReplayDecoder2(), new CodecDecoder(), new GeoPositionDecoder() });
        DISTANCE_DECODER = new ListMultiDecoder2((MultiDecoder<?>[])new MultiDecoder[] { new ObjectMapReplayDecoder2(), new GeoDistanceDecoder() });
        GEORADIUS_RO_DISTANCE = new RedisCommand<Map<Object, Object>>("GEORADIUS_RO", RedissonGeo.DISTANCE_DECODER);
        GEOSEARCH_DISTANCE = new RedisCommand<Map<Object, Object>>("GEOSEARCH", RedissonGeo.DISTANCE_DECODER);
        GEOSEARCH_POS = new RedisCommand<Map<Object, Object>>("GEOSEARCH", RedissonGeo.POSTITION_DECODER);
        GEORADIUS_RO_POS = new RedisCommand<Map<Object, Object>>("GEORADIUS_RO", RedissonGeo.POSTITION_DECODER);
        GEORADIUSBYMEMBER_RO_DISTANCE = new RedisCommand<Map<Object, Object>>("GEORADIUSBYMEMBER_RO", RedissonGeo.DISTANCE_DECODER);
        GEORADIUSBYMEMBER_RO_POS = new RedisCommand<Map<Object, Object>>("GEORADIUSBYMEMBER_RO", RedissonGeo.POSTITION_DECODER);
    }
}
