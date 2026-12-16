// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Collections;
import me.main__.util.SerializationConfig.IllegalPropertyValueException;
import me.main__.util.SerializationConfig.Serializor;
import java.util.Iterator;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import me.main__.util.SerializationConfig.Validator;
import com.onarandombox.MultiverseCore.configuration.WorldPropertyValidator;
import java.util.HashMap;
import org.bukkit.World;
import java.util.List;
import org.bukkit.Location;
import com.onarandombox.MultiverseCore.configuration.SpawnLocation;
import org.bukkit.GameMode;
import com.onarandombox.MultiverseCore.enums.AllowedPortalType;
import com.onarandombox.MultiverseCore.configuration.EntryFee;
import com.onarandombox.MultiverseCore.configuration.SpawnSettings;
import org.bukkit.Difficulty;
import me.main__.util.SerializationConfig.VirtualProperty;
import com.onarandombox.MultiverseCore.enums.EnglishChatStyle;
import com.onarandombox.MultiverseCore.enums.EnglishChatColor;
import me.main__.util.SerializationConfig.Property;
import java.util.Map;
import org.bukkit.configuration.serialization.SerializableAs;
import me.main__.util.SerializationConfig.SerializationConfig;

@SerializableAs("MVWorld")
public class WorldProperties extends SerializationConfig
{
    private static final Map<String, String> PROPERTY_ALIASES;
    private final boolean keepSpawnFallback;
    @Property(description = "Sorry, 'hidden' must either be: true or false.")
    private volatile boolean hidden;
    @Property(description = "Alias must be a valid string.")
    private volatile String alias;
    @Property(serializor = EnumPropertySerializor.class, description = "Sorry, 'color' must be a valid color-name.")
    private volatile EnglishChatColor color;
    @Property(serializor = EnumPropertySerializor.class, description = "Sorry, 'style' must be a valid style-name.")
    private volatile EnglishChatStyle style;
    @Property(description = "Sorry, 'pvp' must either be: true or false.", virtualType = Boolean.class, persistVirtual = true)
    volatile VirtualProperty<Boolean> pvp;
    @Property(description = "Scale must be a positive double value. ex: 2.3")
    private volatile double scale;
    @Property(description = "You must set this to the NAME not alias of a world.")
    private volatile String respawnWorld;
    @Property(description = "Sorry, this must either be: true or false.")
    private volatile boolean allowWeather;
    @Property(serializor = DifficultyPropertySerializor.class, virtualType = Difficulty.class, persistVirtual = true, description = "Difficulty must be set as one of the following: peaceful easy normal hard")
    volatile VirtualProperty<Difficulty> difficulty;
    @Property(description = "Sorry, 'animals' must either be: true or false.")
    private volatile SpawnSettings spawning;
    @Property
    private volatile EntryFee entryfee;
    @Property(description = "Sorry, 'hunger' must either be: true or false.")
    private volatile boolean hunger;
    @Property(description = "Sorry, 'autoheal' must either be: true or false.")
    private volatile boolean autoHeal;
    @Property(description = "Sorry, 'adjustspawn' must either be: true or false.")
    private volatile boolean adjustSpawn;
    @Property(serializor = EnumPropertySerializor.class, description = "Allow portal forming must be NONE, ALL, NETHER or END.")
    private volatile AllowedPortalType portalForm;
    @Property(serializor = GameModePropertySerializor.class, description = "GameMode must be set as one of the following: survival creative")
    private volatile GameMode gameMode;
    @Property(description = "Sorry, this must either be: true or false.", virtualType = Boolean.class, persistVirtual = true)
    volatile VirtualProperty<Boolean> keepSpawnInMemory;
    @Property
    volatile SpawnLocation spawnLocation;
    @Property(virtualType = Location.class, description = "There is no help available for this variable. Go bug Rigby90 about it.")
    volatile VirtualProperty<Location> spawn;
    @Property(description = "Set this to false ONLY if you don't want this world to load itself on server restart.")
    private volatile boolean autoLoad;
    @Property(description = "If a player dies in this world, shoudld they go to their bed?")
    private volatile boolean bedRespawn;
    @Property
    private volatile List<String> worldBlacklist;
    @Property(serializor = TimePropertySerializor.class, virtualType = Long.class, description = "Set the time to whatever you want! (Will NOT freeze time)")
    volatile VirtualProperty<Long> time;
    @Property
    volatile World.Environment environment;
    @Property
    volatile long seed;
    @Property
    private volatile String generator;
    @Property
    private volatile int playerLimit;
    @Property
    private volatile boolean allowFlight;
    
    static {
        (PROPERTY_ALIASES = new HashMap<String, String>()).put("curr", "entryfee.currency");
        WorldProperties.PROPERTY_ALIASES.put("currency", "entryfee.currency");
        WorldProperties.PROPERTY_ALIASES.put("price", "entryfee.amount");
        WorldProperties.PROPERTY_ALIASES.put("scaling", "scale");
        WorldProperties.PROPERTY_ALIASES.put("aliascolor", "color");
        WorldProperties.PROPERTY_ALIASES.put("heal", "autoHeal");
        WorldProperties.PROPERTY_ALIASES.put("storm", "allowWeather");
        WorldProperties.PROPERTY_ALIASES.put("weather", "allowWeather");
        WorldProperties.PROPERTY_ALIASES.put("spawnmemory", "keepSpawnInMemory");
        WorldProperties.PROPERTY_ALIASES.put("memory", "keepSpawnInMemory");
        WorldProperties.PROPERTY_ALIASES.put("mode", "gameMode");
        WorldProperties.PROPERTY_ALIASES.put("diff", "difficulty");
        WorldProperties.PROPERTY_ALIASES.put("spawnlocation", "spawn");
        WorldProperties.PROPERTY_ALIASES.put("limit", "playerLimit");
        WorldProperties.PROPERTY_ALIASES.put("animals", "spawning.animals.spawn");
        WorldProperties.PROPERTY_ALIASES.put("monsters", "spawning.monsters.spawn");
        WorldProperties.PROPERTY_ALIASES.put("animalsrate", "spawning.animals.spawnrate");
        WorldProperties.PROPERTY_ALIASES.put("monstersrate", "spawning.monsters.spawnrate");
        WorldProperties.PROPERTY_ALIASES.put("flight", "allowFlight");
        WorldProperties.PROPERTY_ALIASES.put("fly", "allowFlight");
        WorldProperties.PROPERTY_ALIASES.put("allowfly", "allowFlight");
    }
    
    public WorldProperties(final Map<String, Object> values) {
        super(values);
        final Object keepSpawnObject = values.get("keepSpawnInMemory");
        this.keepSpawnFallback = (keepSpawnObject == null || Boolean.parseBoolean(keepSpawnObject.toString()));
    }
    
    public WorldProperties() {
        this.keepSpawnFallback = true;
    }
    
    public WorldProperties(final boolean fixSpawn, final World.Environment environment) {
        if (!fixSpawn) {
            this.adjustSpawn = false;
        }
        this.setScaling(getDefaultScale(environment));
        this.keepSpawnFallback = true;
    }
    
    void setMVWorld(final MVWorld world) {
        this.registerObjectUsing(world);
        this.registerGlobalValidator(new WorldPropertyValidator());
    }
    
    void setValidator(final String fieldName, final Validator validator) {
        this.registerValidator(fieldName, validator);
    }
    
    public void copyValues(final SerializationConfig other) {
        super.copyValues(other);
    }
    
    public void cacheVirtualProperties() {
        try {
            this.buildVPropChanges();
        }
        catch (final IllegalStateException ex) {}
    }
    
    @Override
    protected void setDefaults() {
        this.hidden = false;
        this.alias = new String();
        this.color = EnglishChatColor.WHITE;
        this.style = EnglishChatStyle.NORMAL;
        this.scale = 1.0;
        this.respawnWorld = new String();
        this.allowWeather = true;
        this.spawning = new SpawnSettings();
        this.entryfee = new EntryFee();
        this.hunger = true;
        this.autoHeal = true;
        this.adjustSpawn = true;
        this.portalForm = AllowedPortalType.ALL;
        this.gameMode = GameMode.SURVIVAL;
        this.spawnLocation = new MVWorld.NullLocation();
        this.autoLoad = true;
        this.bedRespawn = true;
        this.worldBlacklist = new ArrayList<String>();
        this.generator = null;
        this.playerLimit = -1;
        this.allowFlight = true;
    }
    
    private static double getDefaultScale(final World.Environment environment) {
        if (environment == World.Environment.NETHER) {
            return 8.0;
        }
        if (environment == World.Environment.THE_END) {
            return 16.0;
        }
        return 1.0;
    }
    
    protected static Map<String, String> getAliases() {
        return WorldProperties.PROPERTY_ALIASES;
    }
    
    void flushChanges() {
        this.flushPendingVPropChanges();
    }
    
    public String getAlias() {
        return this.alias;
    }
    
    public void setAlias(final String alias) {
        this.setPropertyValueUnchecked("alias", alias);
    }
    
    public World.Environment getEnvironment() {
        return this.environment;
    }
    
    public void setEnvironment(final World.Environment environment) {
        this.setPropertyValueUnchecked("environment", environment);
    }
    
    public long getSeed() {
        return this.seed;
    }
    
    public void setSeed(final long seed) {
        this.setPropertyValueUnchecked("seed", seed);
    }
    
    public String getGenerator() {
        return this.generator;
    }
    
    public void setGenerator(final String generator) {
        this.setPropertyValueUnchecked("generator", generator);
    }
    
    public int getPlayerLimit() {
        return this.playerLimit;
    }
    
    public void setPlayerLimit(final int limit) {
        this.setPropertyValueUnchecked("playerLimit", limit);
    }
    
    public boolean canAnimalsSpawn() {
        return this.spawning.getAnimalSettings().doSpawn();
    }
    
    public void setAllowAnimalSpawn(final boolean animals) {
        this.setPropertyValueUnchecked("spawning.animals.spawn", animals);
    }
    
    public List<String> getAnimalList() {
        return this.spawning.getAnimalSettings().getExceptions();
    }
    
    public boolean canMonstersSpawn() {
        return this.spawning.getMonsterSettings().doSpawn();
    }
    
    public void setAllowMonsterSpawn(final boolean monsters) {
        this.setPropertyValueUnchecked("spawning.monsters.spawn", monsters);
    }
    
    public int getAnimalSpawnRate() {
        return this.spawning.getAnimalSettings().getSpawnRate();
    }
    
    public int getMonsterSpawnRate() {
        return this.spawning.getMonsterSettings().getSpawnRate();
    }
    
    public List<String> getMonsterList() {
        return this.spawning.getMonsterSettings().getExceptions();
    }
    
    public boolean isPVPEnabled() {
        return this.pvp.get();
    }
    
    public void setPVPMode(final boolean pvp) {
        this.setPropertyValueUnchecked("pvp", pvp);
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    public void setHidden(final boolean hidden) {
        this.setPropertyValueUnchecked("hidden", hidden);
    }
    
    public List<String> getWorldBlacklist() {
        return this.worldBlacklist;
    }
    
    public double getScaling() {
        return this.scale;
    }
    
    public boolean setScaling(final double scaling) {
        return this.setPropertyValueUnchecked("scale", scaling);
    }
    
    public boolean setColor(final String aliasColor) {
        return this.setPropertyUnchecked("color", aliasColor);
    }
    
    public boolean setColor(final EnglishChatColor color) {
        return this.setPropertyValueUnchecked("color", color);
    }
    
    public EnglishChatColor getColor() {
        return this.color;
    }
    
    public String getRespawnToWorld() {
        return this.respawnWorld;
    }
    
    public boolean setRespawnToWorld(final String respawnToWorld) {
        return this.setPropertyValueUnchecked("respawnWorld", respawnToWorld);
    }
    
    public int getCurrency() {
        return this.entryfee.getCurrency();
    }
    
    public void setCurrency(final int currency) {
        this.setPropertyValueUnchecked("entryfee.currency", currency);
    }
    
    public double getPrice() {
        return this.entryfee.getAmount();
    }
    
    public void setPrice(final double price) {
        this.setPropertyValueUnchecked("entryfee.amount", price);
    }
    
    public boolean setGameMode(final String mode) {
        return this.setPropertyUnchecked("gameMode", mode);
    }
    
    public boolean setGameMode(final GameMode mode) {
        return this.setPropertyValueUnchecked("gameMode", mode);
    }
    
    public GameMode getGameMode() {
        return this.gameMode;
    }
    
    public void setEnableWeather(final boolean weather) {
        this.setPropertyValueUnchecked("allowWeather", weather);
    }
    
    public boolean isWeatherEnabled() {
        return this.allowWeather;
    }
    
    public boolean isKeepingSpawnInMemory() {
        if (this.keepSpawnInMemory == null) {
            return this.keepSpawnFallback;
        }
        try {
            return this.keepSpawnInMemory.get();
        }
        catch (final IllegalStateException e) {
            return this.keepSpawnFallback;
        }
    }
    
    public void setKeepSpawnInMemory(final boolean value) {
        this.setPropertyValueUnchecked("keepSpawnInMemory", value);
    }
    
    public boolean getHunger() {
        return this.hunger;
    }
    
    public void setHunger(final boolean hunger) {
        this.setPropertyValueUnchecked("hunger", hunger);
    }
    
    public Location getSpawnLocation() {
        return this.spawn.get();
    }
    
    public void setSpawnLocation(final Location l) {
        this.setPropertyValueUnchecked("spawn", l);
    }
    
    public Difficulty getDifficulty() {
        return this.difficulty.get();
    }
    
    @Deprecated
    public boolean setDifficulty(final String difficulty) {
        return this.setPropertyUnchecked("difficulty", difficulty);
    }
    
    public boolean setDifficulty(final Difficulty difficulty) {
        return this.setPropertyValueUnchecked("difficulty", difficulty);
    }
    
    public boolean getAutoHeal() {
        return this.autoHeal;
    }
    
    public void setAutoHeal(final boolean heal) {
        this.setPropertyValueUnchecked("autoHeal", heal);
    }
    
    public void setAdjustSpawn(final boolean adjust) {
        this.setPropertyValueUnchecked("adjustSpawn", adjust);
    }
    
    public boolean getAdjustSpawn() {
        return this.adjustSpawn;
    }
    
    public void setAutoLoad(final boolean load) {
        this.setPropertyValueUnchecked("autoLoad", load);
    }
    
    public boolean getAutoLoad() {
        return this.autoLoad;
    }
    
    public void setBedRespawn(final boolean respawn) {
        this.setPropertyValueUnchecked("bedRespawn", respawn);
    }
    
    public boolean getBedRespawn() {
        return this.bedRespawn;
    }
    
    public String getAllPropertyNames() {
        ChatColor myColor = ChatColor.AQUA;
        final StringBuilder result = new StringBuilder();
        final Map<String, Object> serialized = this.serialize();
        for (final String key : serialized.keySet()) {
            result.append(myColor).append(key).append(' ');
            myColor = ((myColor == ChatColor.AQUA) ? ChatColor.GOLD : ChatColor.AQUA);
        }
        return result.toString();
    }
    
    public String getTime() {
        return this.getPropertyUnchecked("time");
    }
    
    public boolean setTime(final String timeAsString) {
        return this.setPropertyUnchecked("time", timeAsString);
    }
    
    public AllowedPortalType getAllowedPortals() {
        return this.portalForm;
    }
    
    public void allowPortalMaking(final AllowedPortalType portalType) {
        this.setPropertyValueUnchecked("portalForm", portalType);
    }
    
    public EnglishChatStyle getStyle() {
        return this.style;
    }
    
    public boolean setStyle(final String style) {
        return this.setPropertyUnchecked("style", style);
    }
    
    public boolean getAllowFlight() {
        return this.allowFlight;
    }
    
    public void setAllowFlight(final boolean allowFlight) {
        this.setPropertyValueUnchecked("allowFlight", allowFlight);
    }
    
    private static final class DifficultyPropertySerializor implements Serializor<Difficulty, String>
    {
        @Override
        public String serialize(final Difficulty from) {
            return from.toString();
        }
        
        @Override
        public Difficulty deserialize(final String serialized, final Class<Difficulty> wanted) throws IllegalPropertyValueException {
            try {
                return Difficulty.getByValue(Integer.parseInt(serialized));
            }
            catch (final Exception ex) {
                try {
                    return Difficulty.valueOf(serialized.toUpperCase());
                }
                catch (final Exception ex2) {
                    throw new IllegalPropertyValueException();
                }
            }
        }
    }
    
    private static final class EnumPropertySerializor<T extends Enum<T>> implements Serializor<T, String>
    {
        @Override
        public String serialize(final T from) {
            return from.toString();
        }
        
        @Override
        public T deserialize(final String serialized, final Class<T> wanted) throws IllegalPropertyValueException {
            try {
                return Enum.valueOf(wanted, serialized.toUpperCase());
            }
            catch (final IllegalArgumentException e) {
                throw new IllegalPropertyValueException(e);
            }
        }
    }
    
    private static final class GameModePropertySerializor implements Serializor<GameMode, String>
    {
        @Override
        public String serialize(final GameMode from) {
            return from.toString();
        }
        
        @Override
        public GameMode deserialize(final String serialized, final Class<GameMode> wanted) throws IllegalPropertyValueException {
            try {
                return GameMode.getByValue(Integer.parseInt(serialized));
            }
            catch (final NumberFormatException ex) {
                try {
                    return GameMode.valueOf(serialized.toUpperCase());
                }
                catch (final Exception ex2) {
                    throw new IllegalPropertyValueException();
                }
            }
        }
    }
    
    private static final class TimePropertySerializor implements Serializor<Long, String>
    {
        private static final String TIME_REGEX = "(\\d\\d?):?(\\d\\d)(a|p)?m?";
        private static final Map<String, String> TIME_ALIASES;
        
        static {
            final Map<String, String> staticTimes = new HashMap<String, String>();
            staticTimes.put("morning", "8:00");
            staticTimes.put("day", "12:00");
            staticTimes.put("noon", "12:00");
            staticTimes.put("midnight", "0:00");
            staticTimes.put("night", "20:00");
            TIME_ALIASES = Collections.unmodifiableMap((Map<? extends String, ? extends String>)staticTimes);
        }
        
        @Override
        public String serialize(final Long from) {
            final int hours = (int)((from / 1000L + 8L) % 24L);
            final int minutes = (int)(60L * (from % 1000L) / 1000L);
            return String.format("%d:%02d", hours, minutes);
        }
        
        @Override
        public Long deserialize(String serialized, final Class<Long> wanted) throws IllegalPropertyValueException {
            if (TimePropertySerializor.TIME_ALIASES.containsKey(serialized.toLowerCase())) {
                serialized = TimePropertySerializor.TIME_ALIASES.get(serialized.toLowerCase());
            }
            final Pattern pattern = Pattern.compile("(\\d\\d?):?(\\d\\d)(a|p)?m?", 2);
            final Matcher matcher = pattern.matcher(serialized);
            matcher.find();
            int hour = 0;
            double minute = 0.0;
            final int count = matcher.groupCount();
            if (count >= 2) {
                hour = Integer.parseInt(matcher.group(1));
                minute = Integer.parseInt(matcher.group(2));
            }
            if (count == 4 && matcher.group(3).equals("p")) {
                hour += 12;
            }
            if (hour == 24) {
                hour = 0;
            }
            if (hour > 23 || hour < 0) {
                throw new IllegalPropertyValueException("Illegal hour!");
            }
            if (minute > 59.0 || minute < 0.0) {
                throw new IllegalPropertyValueException("Illegal minute!");
            }
            double totaltime = (hour + minute / 60.0) * 1000.0;
            totaltime -= 8000.0;
            if (totaltime < 0.0) {
                totaltime += 24000.0;
            }
            return (long)totaltime;
        }
    }
}
