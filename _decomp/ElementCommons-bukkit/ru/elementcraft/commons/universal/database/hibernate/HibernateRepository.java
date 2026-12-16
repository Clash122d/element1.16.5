// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.database.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000*
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010	\u001a\u00020\u0005H$J*\u0010
                                                   \u001a\u0002H\u000b"\u0004\b\u0000\u0010\u000b2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H\u000b0\r¢\u0006\u0002\b\u000f¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002
                                                   \u0000¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/commons/universal/database/hibernate/HibernateRepository;", "", "<init>", "()V", "sessionFactory", "Lru/elementcraft/commons/__libraries__/org/hibernate/SessionFactory;", "setup", "", "destroy", "initSessionFactory", "openSession", "T", "action", "Lkotlin/Function1;", "Lru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "universal" })
public abstract class HibernateRepository
{
    private SessionFactory sessionFactory;
    
    public final void setup() {
        this.sessionFactory = this.initSessionFactory();
    }
    
    public final void destroy() {
        if (this.sessionFactory != null) {
            SessionFactory sessionFactory;
            if ((sessionFactory = this.sessionFactory) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sessionFactory");
                sessionFactory = null;
            }
            sessionFactory.close();
        }
    }
    
    @NotNull
    protected abstract SessionFactory initSessionFactory();
    
    public final <T> T openSession(@NotNull final Function1<? super SessionEnvironment, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        SessionFactory sessionFactory;
        if ((sessionFactory = this.sessionFactory) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionFactory");
            sessionFactory = null;
        }
        return sessionFactory.fromTransaction(HibernateRepository::openSession$lambda$0);
    }
    
    private static final Object openSession$lambda$0(final Function1 $action, final Session it) {
        Intrinsics.checkNotNull(it);
        return $action.invoke(new SessionEnvironment(it));
    }
}
