// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class UnknownParameterException extends HibernateException
{
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    private final String tableName;
    private final String columnName;
    private final ParameterUsage usage;
    
    public UnknownParameterException(final MutationType mutationType, final MutationTarget<?> mutationTarget, final String tableName, final String columnName, final ParameterUsage usage) {
        super(String.format(Locale.ROOT, "Unable to locate parameter `%s.%s` for %s - %s : %s", tableName, columnName, usage, mutationType.name(), mutationTarget.getRolePath()));
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.tableName = tableName;
        this.columnName = columnName;
        this.usage = usage;
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "UnknownParameterException(`%s.%s` for %s - %s : %s)", this.tableName, this.columnName, this.usage, this.mutationType.name(), StringHelper.collapse(this.mutationTarget.getRolePath()));
    }
}
