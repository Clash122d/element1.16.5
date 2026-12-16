// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.database.hibernate.session;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.SelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import kotlin.Pair;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.hibernate.NaturalIdLoadAccess;
import java.util.function.Supplier;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000v
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\f\u001a\u0002H\r"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u0002H\r¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001J)\u0010\u0013\u001a\u0004\u0018\u0001H\r"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00142\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0002\u0010\u0016J-\u0010\u0013\u001a\u0004\u0018\u0001H\r"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00172\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0002\u0010\u0018J9\u0010\u0019\u001a\u0002H\r"\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00172\u0006\u0010\u0015\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\r0\u001b¢\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\r0\u001e"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0014J$\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\r0 "\b\b\u0000\u0010\r*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0017J$\u0010!\u001a\b\u0012\u0004\u0012\u0002H\r0""\b\b\u0000\u0010\r*\u00020\u00012\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\r0$J,\u0010!\u001a\b\u0012\u0004\u0012\u0002H\r0""\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\r0\u0017J]\u0010!\u001a\b\u0012\u0004\u0012\u0002H\r0""\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u0002H\r0\u00172*\u0010(\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010*0)"\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010*¢\u0006\u0002\u0010+J?\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020&2*\u0010(\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010*0)"\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010*¢\u0006\u0002\u0010/J\u001f\u00100\u001a\b\u0012\u0004\u0012\u0002H201"\u0006\b\u0000\u00102\u0018\u00012\u0006\u0010.\u001a\u00020&H\u0086\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020	8F¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000b¨\u00063""" }, d2 = { "Lru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment;", "", "session", "Lru/elementcraft/commons/__libraries__/org/hibernate/Session;", "<init>", "(Lorg/hibernate/Session;)V", "getSession", "()Lorg/hibernate/Session;", "criteriaBuilder", "Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaBuilder;", "getCriteriaBuilder", "()Ljakarta/persistence/criteria/CriteriaBuilder;", "merge", "T", "entity", "(Ljava/lang/Object;)Ljava/lang/Object;", "remove", "", "persist", "get", "Ljava/lang/Class;", "id", "(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "getOrCreate", "creator", "Ljava/util/function/Supplier;", "(Lkotlin/reflect/KClass;Ljava/lang/Object;Ljava/util/function/Supplier;)Ljava/lang/Object;", "byNaturalId", "Lru/elementcraft/commons/__libraries__/org/hibernate/NaturalIdLoadAccess;", "all", "Ljava/util/stream/Stream;", "createQuery", "Lru/elementcraft/commons/__libraries__/org/hibernate/query/Query;", "criteriaQuery", "Lru/elementcraft/commons/__libraries__/jakarta/persistence/criteria/CriteriaQuery;", "query", "", "resultClass", "parameters", "", "Lkotlin/Pair;", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/Pair;)Lorg/hibernate/query/Query;", "createMutationQuery", "Lru/elementcraft/commons/__libraries__/org/hibernate/query/MutationQuery;", "hql", "(Ljava/lang/String;[Lkotlin/Pair;)Lorg/hibernate/query/MutationQuery;", "createSelectionQuery", "Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;", "RESULT", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        SessionEnvironment.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        + 2 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,66:1
                        13402#2,2:67
                        13402#2,2:69
                        *S KotlinDebug
                        *F
                        + 1 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        *L
                        52#1:67,2
                        58#1:69,2
                        *E
                        """ })
public final class SessionEnvironment
{
    @NotNull
    private final Session session;
    
    public SessionEnvironment(@NotNull final Session session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
    }
    
    @NotNull
    public final Session getSession() {
        return this.session;
    }
    
    @NotNull
    public final CriteriaBuilder getCriteriaBuilder() {
        final HibernateCriteriaBuilder criteriaBuilder = this.session.getCriteriaBuilder();
        Intrinsics.checkNotNullExpressionValue(criteriaBuilder, "getCriteriaBuilder(...)");
        return criteriaBuilder;
    }
    
    public final <T> T merge(final T entity) {
        return this.session.merge(entity);
    }
    
    public final void remove(@NotNull final Object entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.session.remove(entity);
    }
    
    @NotNull
    public final Object persist(@NotNull final Object entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.session.persist(entity);
        return Unit.INSTANCE;
    }
    
    @Nullable
    public final <T> T get(@NotNull final Class<T> entity, @NotNull final Object id) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(id, "id");
        return this.session.get(entity, id);
    }
    
    @Nullable
    public final <T> T get(@NotNull final KClass<T> entity, @NotNull final Object id) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(id, "id");
        return this.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass<T>)entity), id);
    }
    
    @NotNull
    public final <T> T getOrCreate(@NotNull final KClass<T> entity, @NotNull final Object id, @NotNull final Supplier<T> creator) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(creator, "creator");
        T t;
        if ((t = this.get((Class<T>)JvmClassMappingKt.getJavaClass((KClass<T>)entity), id)) == null) {
            t = this.merge(creator.get());
        }
        return t;
    }
    
    @NotNull
    public final <T> NaturalIdLoadAccess<T> byNaturalId(@NotNull final Class<T> entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        final NaturalIdLoadAccess<T> byNaturalId = this.session.byNaturalId(entity);
        Intrinsics.checkNotNullExpressionValue(byNaturalId, "byNaturalId(...)");
        return byNaturalId;
    }
    
    @NotNull
    public final <T> Stream<T> all(@NotNull final KClass<T> entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        final CriteriaQuery query = this.getCriteriaBuilder().createQuery((Class<Object>)JvmClassMappingKt.getJavaClass((KClass<T>)entity));
        final CriteriaQuery select = query.select(query.from(JvmClassMappingKt.getJavaClass(entity)));
        Intrinsics.checkNotNullExpressionValue(select, "select(...)");
        final Stream<Object> resultStream = (Stream<Object>)this.createQuery((CriteriaQuery<T>)select).getResultStream();
        Intrinsics.checkNotNullExpressionValue(resultStream, "getResultStream(...)");
        return (Stream<T>)resultStream;
    }
    
    @NotNull
    public final <T> Query<T> createQuery(@NotNull final CriteriaQuery<T> criteriaQuery) {
        Intrinsics.checkNotNullParameter(criteriaQuery, "criteriaQuery");
        final Query<T> query = this.session.createQuery(criteriaQuery);
        Intrinsics.checkNotNullExpressionValue(query, "createQuery(...)");
        return query;
    }
    
    @NotNull
    public final <T> Query<T> createQuery(@NotNull final String query, @NotNull final KClass<T> resultClass) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(resultClass, "resultClass");
        final Query<Object> query2 = (Query<Object>)this.session.createQuery(query, (Class<T>)JvmClassMappingKt.getJavaClass((KClass<R>)resultClass));
        Intrinsics.checkNotNullExpressionValue(query2, "createQuery(...)");
        return (Query<T>)query2;
    }
    
    @NotNull
    public final <T> Query<T> createQuery(@NotNull final String query, @NotNull final KClass<T> resultClass, @NotNull final Pair<String, ?>... parameters) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(resultClass, "resultClass");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        final Query it;
        final Query<T> query2 = it = this.createQuery(query, resultClass);
        final int n = 0;
        final Object[] $this$forEach$iv = parameters;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Pair param;
            final Object element$iv = param = (Pair)$this$forEach$iv[i];
            final int n2 = 0;
            it.setParameter((String)param.getFirst(), param.getSecond());
        }
        return query2;
    }
    
    @NotNull
    public final MutationQuery createMutationQuery(@NotNull final String hql, @NotNull final Pair<String, ?>... parameters) {
        Intrinsics.checkNotNullParameter(hql, "hql");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        final MutationQuery query = this.session.createMutationQuery(hql);
        final Object[] $this$forEach$iv = parameters;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Pair it;
            final Object element$iv = it = (Pair)$this$forEach$iv[i];
            final int n = 0;
            query.setParameter((String)it.getFirst(), it.getSecond());
        }
        Intrinsics.checkNotNull(query);
        return query;
    }
}
