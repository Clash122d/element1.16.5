// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public final class Comment extends DbObject
{
    private final int objectType;
    private final String quotedObjectName;
    private String commentText;
    
    public Comment(final Database database, final int n, final DbObject dbObject) {
        super(database, n, getKey(dbObject), 2);
        this.objectType = dbObject.getType();
        this.quotedObjectName = dbObject.getSQL(0);
    }
    
    private static String getTypeName(final int i) {
        switch (i) {
            case 11: {
                return "CONSTANT";
            }
            case 5: {
                return "CONSTRAINT";
            }
            case 9: {
                return "ALIAS";
            }
            case 1: {
                return "INDEX";
            }
            case 7: {
                return "ROLE";
            }
            case 10: {
                return "SCHEMA";
            }
            case 3: {
                return "SEQUENCE";
            }
            case 0: {
                return "TABLE";
            }
            case 4: {
                return "TRIGGER";
            }
            case 2: {
                return "USER";
            }
            case 12: {
                return "DOMAIN";
            }
            default: {
                return "type" + i;
            }
        }
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("COMMENT ON ");
        sb.append(getTypeName(this.objectType)).append(' ').append(this.quotedObjectName).append(" IS ");
        if (this.commentText == null) {
            sb.append("NULL");
        }
        else {
            StringUtils.quoteStringSQL(sb, this.commentText);
        }
        return sb.toString();
    }
    
    @Override
    public int getType() {
        return 13;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.database.removeMeta(sessionLocal, this.getId());
    }
    
    @Override
    public void checkRename() {
        throw DbException.getInternalError();
    }
    
    static String getKey(final DbObject dbObject) {
        final StringBuilder append = new StringBuilder(getTypeName(dbObject.getType())).append(' ');
        dbObject.getSQL(append, 0);
        return append.toString();
    }
    
    public void setCommentText(final String commentText) {
        this.commentText = commentText;
    }
}
