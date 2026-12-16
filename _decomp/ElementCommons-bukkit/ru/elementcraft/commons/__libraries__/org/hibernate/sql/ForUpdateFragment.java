// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.RowLockStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class ForUpdateFragment
{
    private final StringBuilder aliases;
    private final Dialect dialect;
    private final LockOptions lockOptions;
    
    public ForUpdateFragment(final Dialect dialect, final LockOptions lockOptions, final Map<String, String[]> keyColumnNames) throws QueryException {
        this.aliases = new StringBuilder();
        this.dialect = dialect;
        LockMode upgradeType = null;
        this.lockOptions = lockOptions;
        if (!lockOptions.getAliasSpecificLocks().iterator().hasNext()) {
            final LockMode lockMode = lockOptions.getLockMode();
            if (LockMode.READ.lessThan(lockMode)) {
                upgradeType = lockMode;
            }
        }
        else {
            for (final Map.Entry<String, LockMode> me : lockOptions.getAliasSpecificLocks()) {
                final LockMode lockMode2 = me.getValue();
                if (LockMode.READ.lessThan(lockMode2)) {
                    final String tableAlias = me.getKey();
                    if (dialect.getWriteRowLockStrategy() == RowLockStrategy.COLUMN) {
                        String[] keyColumns = keyColumnNames.get(tableAlias);
                        if (keyColumns == null) {
                            throw new IllegalArgumentException("alias not found: " + tableAlias);
                        }
                        final String[] qualify;
                        keyColumns = (qualify = StringHelper.qualify(tableAlias, keyColumns));
                        for (final String keyColumn : qualify) {
                            this.addTableAlias(keyColumn);
                        }
                    }
                    else {
                        this.addTableAlias(tableAlias);
                    }
                    if (upgradeType != null && lockMode2 != upgradeType) {
                        throw new QueryException("Mixed LockModes");
                    }
                    upgradeType = lockMode2;
                }
            }
        }
    }
    
    public ForUpdateFragment addTableAlias(final String alias) {
        if (this.aliases.length() > 0) {
            this.aliases.append(", ");
        }
        this.aliases.append(alias);
        return this;
    }
    
    public String toFragmentString() {
        if (this.aliases.length() == 0) {
            return this.dialect.getForUpdateString(this.lockOptions);
        }
        return this.dialect.getForUpdateString(this.aliases.toString(), this.lockOptions);
    }
}
