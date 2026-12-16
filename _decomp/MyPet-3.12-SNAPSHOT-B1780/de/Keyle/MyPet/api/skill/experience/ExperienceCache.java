// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill.experience;

import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.FileInputStream;
import de.Keyle.MyPet.util.gson.Gson;
import java.io.OutputStreamWriter;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.FileOutputStream;
import de.Keyle.MyPet.api.util.intervaltree.DoubleInterval;
import de.Keyle.MyPet.util.gson.JsonElement;
import java.util.Iterator;
import de.Keyle.MyPet.api.util.intervaltree.Interval;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import java.io.File;
import de.Keyle.MyPet.api.util.intervaltree.IntervalTree;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Map;
import de.Keyle.MyPet.util.gson.JsonObject;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

@ServiceName("ExperienceCache")
@Load(Load.State.OnLoad)
public class ExperienceCache implements ServiceContainer
{
    String calculator;
    long version;
    JsonObject expMap;
    Map<String, Map<MyPetType, IntervalTree<Double, Integer>>> intervalMap;
    File cacheFile;
    
    public ExperienceCache() {
        this.calculator = null;
        this.version = 0L;
        this.expMap = new JsonObject();
        this.intervalMap = new HashMap<String, Map<MyPetType, IntervalTree<Double, Integer>>>();
        this.cacheFile = new File(MyPetApi.getPlugin().getDataFolder(), "exp.cache");
    }
    
    public double getExp(final String worldGroup, final MyPetType type, final int level) throws LevelNotCalculatedException {
        if (this.expMap.has(worldGroup)) {
            final JsonObject typeMap = this.expMap.getAsJsonObject(worldGroup);
            if (typeMap.has(type.name())) {
                final JsonObject expMap = typeMap.getAsJsonObject(type.name());
                if (expMap.has("" + level)) {
                    return expMap.get("" + level).getAsDouble();
                }
            }
        }
        throw new LevelNotCalculatedException(type, level);
    }
    
    public int getLevel(final String worldGroup, final MyPetType type, final double exp) {
        if (this.intervalMap.containsKey(worldGroup)) {
            final Map<MyPetType, IntervalTree<Double, Integer>> typeIntervalMap = this.intervalMap.get(worldGroup);
            if (typeIntervalMap.containsKey(type)) {
                final IntervalTree<Double, Integer> tree = new IntervalTree<Double, Integer>();
                for (final Interval<Double, Integer> i : tree.query(exp)) {
                    if (i.getStart() != exp) {
                        return i.getValue();
                    }
                }
            }
        }
        return 0;
    }
    
    public void insertExp(final String worldGroup, final MyPetType type, final int level, final double exp) {
        if (level < 1) {
            return;
        }
        if (worldGroup.isEmpty()) {
            return;
        }
        if (!this.expMap.has(worldGroup)) {
            this.expMap.add(worldGroup, new JsonObject());
            this.intervalMap.put(worldGroup, new HashMap<MyPetType, IntervalTree<Double, Integer>>());
        }
        final JsonObject typeMap = this.expMap.get(worldGroup).getAsJsonObject();
        final Map<MyPetType, IntervalTree<Double, Integer>> typeIntervalMap = this.intervalMap.get(worldGroup);
        if (!typeMap.has(type.name())) {
            typeMap.add(type.name(), new JsonObject());
            typeIntervalMap.put(type, new IntervalTree<Double, Integer>());
        }
        final JsonObject expMap = typeMap.get(type.name()).getAsJsonObject();
        final IntervalTree<Double, Integer> tree = typeIntervalMap.get(type);
        expMap.addProperty("" + level, exp);
        if (expMap.has("" + (level - 1))) {
            final DoubleInterval<Integer> interval = (DoubleInterval)new DoubleInterval(level - 1).builder().greaterEqual(Double.valueOf(expMap.get("" + (level - 1)).getAsDouble())).less(Double.valueOf(exp)).build();
            tree.add((Interval<Double, Integer>)interval);
        }
        if (expMap.has("" + (level + 1))) {
            final DoubleInterval<Integer> interval = (DoubleInterval)new DoubleInterval(level).builder().greaterEqual(Double.valueOf(exp)).less(Double.valueOf(expMap.get("" + (level + 1)).getAsDouble())).build();
            tree.add((Interval<Double, Integer>)interval);
        }
    }
    
    @Override
    public boolean onEnable() {
        if (this.cacheFile.exists()) {
            this.load();
        }
        return true;
    }
    
    @Override
    public void onDisable() {
        this.save();
        this.version = 0L;
        this.calculator = null;
        this.expMap.entrySet().clear();
        this.intervalMap.clear();
    }
    
    public void checkVersion(final ExperienceCalculator calculator) {
        final long version = calculator.getVersion();
        final String identifier = calculator.getIdentifier();
        if (version != this.version || !identifier.equals(this.calculator)) {
            this.expMap.entrySet().clear();
            this.version = version;
            this.calculator = identifier;
            MyPetApi.getLogger().info("Current Exp-Cache is invalid, it will be recalculated.");
            this.save();
        }
    }
    
    protected void save() {
        try (final OutputStreamWriter oos = new OutputStreamWriter(new GZIPOutputStream(new FileOutputStream(this.cacheFile)))) {
            final JsonObject cacheObject = new JsonObject();
            cacheObject.add("expMap", this.expMap);
            cacheObject.addProperty("version", this.version);
            cacheObject.addProperty("calculator", this.calculator);
            final Gson gson = new Gson();
            oos.write(gson.toJson(cacheObject));
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    protected void load() {
        try (final InputStreamReader reader = new InputStreamReader(new GZIPInputStream(new FileInputStream(this.cacheFile)), StandardCharsets.UTF_8)) {
            final Gson gson = new Gson();
            final JsonObject cacheObject = gson.fromJson(reader, JsonObject.class);
            this.expMap = cacheObject.get("expMap").getAsJsonObject();
            this.version = cacheObject.get("version").getAsLong();
            this.calculator = cacheObject.get("calculator").getAsString();
            this.loadIntervals();
        }
        catch (final Throwable e) {
            this.cacheFile.delete();
            this.version = 0L;
            this.calculator = null;
            this.expMap.entrySet().clear();
            this.intervalMap.clear();
        }
    }
    
    protected void loadIntervals() {
        for (final String worldGroup : this.expMap.keySet()) {
            final Map<MyPetType, IntervalTree<Double, Integer>> typeIntervalMap = new HashMap<MyPetType, IntervalTree<Double, Integer>>();
            this.intervalMap.put(worldGroup, typeIntervalMap);
            final JsonObject typeMap = this.expMap.getAsJsonObject(worldGroup);
            for (final String typeObject : typeMap.keySet()) {
                final MyPetType type = MyPetType.byName(typeObject);
                final IntervalTree<Double, Integer> tree = new IntervalTree<Double, Integer>();
                typeIntervalMap.put(type, tree);
                final JsonObject expMap = typeMap.get(type.name()).getAsJsonObject();
                for (final String levelObject : expMap.keySet()) {
                    final int level = Integer.parseInt(levelObject);
                    final double exp = expMap.get("" + level).getAsDouble();
                    if (expMap.has("" + (level - 1))) {
                        final DoubleInterval<Integer> interval = (DoubleInterval)new DoubleInterval(level - 1).builder().greaterEqual(Double.valueOf(expMap.get("" + (level - 1)).getAsDouble())).less(Double.valueOf(exp)).build();
                        if (tree.query((Interval<Double, Integer>)interval).size() == 0) {
                            tree.add((Interval<Double, Integer>)interval);
                        }
                    }
                    if (expMap.has("" + (level + 1))) {
                        final DoubleInterval<Integer> interval = (DoubleInterval)new DoubleInterval(level).builder().greaterEqual(Double.valueOf(exp)).less(Double.valueOf(expMap.get("" + (level + 1)).getAsDouble())).build();
                        if (tree.query((Interval<Double, Integer>)interval).size() != 0) {
                            continue;
                        }
                        tree.add((Interval<Double, Integer>)interval);
                    }
                }
            }
        }
    }
    
    public class LevelNotCalculatedException extends Exception
    {
        private final MyPetType type;
        private final int level;
        
        public LevelNotCalculatedException(final MyPetType type, final int level) {
            super("Exp for " + type + " at level " + level + " not yet calculated!");
            this.type = type;
            this.level = level;
        }
        
        public MyPetType getType() {
            return this.type;
        }
        
        public int getLevel() {
            return this.level;
        }
    }
}
