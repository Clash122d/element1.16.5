// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Operation0;

public final class CurrentGeneralValueSpecification extends Operation0 implements NamedExpression
{
    public static final int CURRENT_CATALOG = 0;
    public static final int CURRENT_PATH = 1;
    public static final int CURRENT_ROLE = 2;
    public static final int CURRENT_SCHEMA = 3;
    public static final int CURRENT_USER = 4;
    public static final int SESSION_USER = 5;
    public static final int SYSTEM_USER = 6;
    private static final String[] NAMES;
    private final int specification;
    
    public CurrentGeneralValueSpecification(final int specification) {
        this.specification = specification;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        String s = null;
        switch (this.specification) {
            case 0: {
                s = sessionLocal.getDatabase().getShortName();
                break;
            }
            case 1: {
                final String[] schemaSearchPath = sessionLocal.getSchemaSearchPath();
                if (schemaSearchPath != null) {
                    final StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < schemaSearchPath.length; ++i) {
                        if (i > 0) {
                            sb.append(',');
                        }
                        ParserUtil.quoteIdentifier(sb, schemaSearchPath[i], 0);
                    }
                    s = sb.toString();
                    break;
                }
                s = "";
                break;
            }
            case 2: {
                final Database database = sessionLocal.getDatabase();
                s = database.getPublicRole().getName();
                if (database.getSettings().databaseToLower) {
                    s = StringUtils.toLowerEnglish(s);
                    break;
                }
                break;
            }
            case 3: {
                s = sessionLocal.getCurrentSchemaName();
                break;
            }
            case 4:
            case 5:
            case 6: {
                s = sessionLocal.getUser().getName();
                if (sessionLocal.getDatabase().getSettings().databaseToLower) {
                    s = StringUtils.toLowerEnglish(s);
                    break;
                }
                break;
            }
            default: {
                throw DbException.getInternalError("specification=" + this.specification);
            }
        }
        return (s != null) ? ValueVarchar.get(s, sessionLocal) : ValueNull.INSTANCE;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return sb.append(this.getName());
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    @Override
    public TypeInfo getType() {
        return TypeInfo.TYPE_VARCHAR;
    }
    
    @Override
    public int getCost() {
        return 1;
    }
    
    @Override
    public String getName() {
        return CurrentGeneralValueSpecification.NAMES[this.specification];
    }
    
    static {
        NAMES = new String[] { "CURRENT_CATALOG", "CURRENT_PATH", "CURRENT_ROLE", "CURRENT_SCHEMA", "CURRENT_USER", "SESSION_USER", "SYSTEM_USER" };
    }
}
