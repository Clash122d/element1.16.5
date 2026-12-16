// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import org.slf4j.LoggerFactory;
import java.util.Iterator;
import com.google.common.collect.Lists;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.datafixers.types.Type;
import java.util.Objects;
import blib.com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.ints.IntSortedSet;
import java.util.List;
import blib.com.mojang.datafixers.schemas.Schema;
import it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
import blib.com.mojang.datafixers.functions.PointFreeRule;
import org.slf4j.Logger;

public class DataFixerUpper implements DataFixer
{
    public static boolean ERRORS_ARE_FATAL;
    private static final Logger LOGGER;
    protected static final PointFreeRule OPTIMIZATION_RULE;
    private final Int2ObjectSortedMap<Schema> schemas;
    private final List<DataFix> globalList;
    private final IntSortedSet fixerVersions;
    private final Long2ObjectMap<TypeRewriteRule> rules;
    
    protected DataFixerUpper(final Int2ObjectSortedMap<Schema> schemas, final List<DataFix> globalList, final IntSortedSet fixerVersions) {
        this.rules = (Long2ObjectMap<TypeRewriteRule>)Long2ObjectMaps.synchronize((Long2ObjectMap)new Long2ObjectOpenHashMap());
        this.schemas = schemas;
        this.globalList = globalList;
        this.fixerVersions = fixerVersions;
    }
    
    @Override
    public <T> Dynamic<T> update(final DSL.TypeReference type, final Dynamic<T> input, final int version, final int newVersion) {
        if (version < newVersion) {
            final Type<?> dataType = this.getType(type, version);
            final DataResult<T> andWrite;
            final DataResult<T> read = andWrite = dataType.readAndWrite(input.getOps(), this.getType(type, newVersion), this.getRule(version, newVersion), DataFixerUpper.OPTIMIZATION_RULE, input.getValue());
            final Logger logger = DataFixerUpper.LOGGER;
            Objects.requireNonNull(logger);
            final T result = andWrite.resultOrPartial(logger::error).orElse(input.getValue());
            return new Dynamic<T>(input.getOps(), result);
        }
        return input;
    }
    
    @Override
    public Schema getSchema(final int key) {
        return (Schema)this.schemas.get(getLowestSchemaSameVersion(this.schemas, key));
    }
    
    protected Type<?> getType(final DSL.TypeReference type, final int version) {
        return this.getSchema(DataFixUtils.makeKey(version)).getTypeRaw(type);
    }
    
    protected static int getLowestSchemaSameVersion(final Int2ObjectSortedMap<Schema> schemas, final int versionKey) {
        if (versionKey < schemas.firstIntKey()) {
            return schemas.firstIntKey();
        }
        return schemas.subMap(0, versionKey + 1).lastIntKey();
    }
    
    private int getLowestFixSameVersion(final int versionKey) {
        if (versionKey < this.fixerVersions.firstInt()) {
            return this.fixerVersions.firstInt() - 1;
        }
        return this.fixerVersions.subSet(0, versionKey + 1).lastInt();
    }
    
    protected TypeRewriteRule getRule(final int version, final int newVersion) {
        if (version >= newVersion) {
            return TypeRewriteRule.nop();
        }
        final long key = (long)version << 32 | (long)newVersion;
        return (TypeRewriteRule)this.rules.computeIfAbsent(key, k -> {
            final int expandedVersion = this.getLowestFixSameVersion(DataFixUtils.makeKey(version));
            final List<TypeRewriteRule> rules = Lists.newArrayList();
            for (final DataFix fix : this.globalList) {
                final int expandedFixVersion = fix.getVersionKey();
                final int fixVersion = DataFixUtils.getVersion(expandedFixVersion);
                if (expandedFixVersion > expandedVersion && fixVersion <= newVersion) {
                    final TypeRewriteRule fixRule = fix.getRule();
                    if (fixRule == TypeRewriteRule.nop()) {
                        continue;
                    }
                    rules.add(fixRule);
                }
            }
            return TypeRewriteRule.seq(rules);
        });
    }
    
    protected IntSortedSet fixerVersions() {
        return this.fixerVersions;
    }
    
    static {
        DataFixerUpper.ERRORS_ARE_FATAL = false;
        LOGGER = LoggerFactory.getLogger((Class)DataFixerUpper.class);
        OPTIMIZATION_RULE = DataFixUtils.make(() -> PointFreeRule.everywhere(PointFreeRule.seq(PointFreeRule.CataFuseSame.INSTANCE, PointFreeRule.CataFuseDifferent.INSTANCE, PointFreeRule.CompRewrite.together(PointFreeRule.LensComp.INSTANCE, PointFreeRule.SortProj.INSTANCE, PointFreeRule.SortInj.INSTANCE)), PointFreeRule.AppNest.INSTANCE));
    }
}
