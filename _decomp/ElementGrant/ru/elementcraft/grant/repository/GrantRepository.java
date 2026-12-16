// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.repository;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import java.util.List;
import ru.elementcraft.grant.repository.entity.GivenDonate;
import ru.elementcraft.grant.repository.entity.GivenElementModern;
import kotlin.jvm.internal.Reflection;
import ru.elementcraft.grant.repository.entity.GivenElement;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.jcache.MissingCacheStrategy;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.Action;
import kotlin.reflect.KClass;
import ru.elementcraft.commons.universal.database.hibernate.SessionFactoryBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import ru.elementcraft.commons.universal.database.hibernate.HibernateRepository;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\f""" }, d2 = { "Lru/elementcraft/grant/repository/GrantRepository;", "Lru/elementcraft/commons/universal/database/hibernate/HibernateRepository;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "initSessionFactory", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "getAllGivenElements", "", "Lru/elementcraft/grant/repository/entity/GivenElement;", "element-grant" })
@SourceDebugExtension({ """
                        SMAP
                        GrantRepository.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 GrantRepository.kt
                        ru/elementcraft/grant/repository/GrantRepository
                        + 2 SessionFactoryBuilder.kt
                        ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder$Companion
                        + 3 SessionFactoryBuilder.kt
                        ru/elementcraft/commons/universal/database/hibernate/SessionFactoryBuilder
                        *L
                        1#1,41:1
                        156#2,2:42
                        158#2:50
                        100#3,2:44
                        100#3,2:46
                        100#3,2:48
                        *S KotlinDebug
                        *F
                        + 1 GrantRepository.kt
                        ru/elementcraft/grant/repository/GrantRepository
                        *L
                        20#1:42,2
                        20#1:50
                        22#1:44,2
                        23#1:46,2
                        24#1:48,2
                        *E
                        """ })
public final class GrantRepository extends HibernateRepository
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public GrantRepository(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.configurationProvider = configurationProvider;
    }
    
    @NotNull
    protected SessionFactory initSessionFactory() {
        final SessionFactoryBuilder.Companion this_$iv = SessionFactoryBuilder.Companion;
        final int $i$f$build = 0;
        final SessionFactoryBuilder $this$initSessionFactory_u24lambda_u240;
        final SessionFactoryBuilder sessionFactoryBuilder = $this$initSessionFactory_u24lambda_u240 = new SessionFactoryBuilder((String)null, (String)null, (String)null, (KClass)null, (KClass)null, (Action)null, (Set)null, (Boolean)null, (KClass)null, (KClass)null, (MissingCacheStrategy)null, (Integer)null, (Boolean)null, (ClassLoader)null, (Function1)null, 32767, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$initSessionFactory_u24lambda_u240.import(((Configuration)this.configurationProvider.get()).getMariadb());
        SessionFactoryBuilder this_$iv2 = $this$initSessionFactory_u24lambda_u240;
        int $i$f$addAnnotatedClass = 0;
        this_$iv2.getAnnotatedClasses().add(Reflection.getOrCreateKotlinClass((Class)GivenElement.class));
        this_$iv2 = $this$initSessionFactory_u24lambda_u240;
        $i$f$addAnnotatedClass = 0;
        this_$iv2.getAnnotatedClasses().add(Reflection.getOrCreateKotlinClass((Class)GivenElementModern.class));
        this_$iv2 = $this$initSessionFactory_u24lambda_u240;
        $i$f$addAnnotatedClass = 0;
        this_$iv2.getAnnotatedClasses().add(Reflection.getOrCreateKotlinClass((Class)GivenDonate.class));
        return sessionFactoryBuilder.build();
    }
    
    @NotNull
    public final List<GivenElement> getAllGivenElements() {
        final Object openSession = this.openSession(GrantRepository::getAllGivenElements$lambda$1);
        Intrinsics.checkNotNullExpressionValue(openSession, "openSession(...)");
        return (List<GivenElement>)openSession;
    }
    
    private static final List getAllGivenElements$lambda$1(final SessionEnvironment $this$openSession) {
        Intrinsics.checkNotNullParameter((Object)$this$openSession, "$this$openSession");
        final CriteriaBuilder cb = $this$openSession.getCriteriaBuilder();
        final CriteriaQuery cq = cb.createQuery((Class)GivenElement.class);
        final Root root = cq.from((Class)GivenElement.class);
        cq.select((Selection)root);
        Intrinsics.checkNotNull((Object)cq);
        return $this$openSession.createQuery(cq).getResultList();
    }
}
