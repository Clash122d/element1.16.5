// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir.debug;

import java.util.Deque;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.BinaryNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.TernaryNode;
import java.util.ArrayDeque;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Symbol;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Ignore;
import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Token;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Debug;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Terminal;
import java.util.LinkedList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Block;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import java.lang.annotation.Annotation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Reference;
import java.util.ArrayList;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import java.lang.reflect.Field;

public final class ASTWriter
{
    private static final ClassValue<Field[]> accessibleFields;
    private final Node root;
    private static final int TABWIDTH = 4;
    
    public ASTWriter(final Node root) {
        this.root = root;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        this.printAST(sb, null, null, "root", this.root, 0);
        return sb.toString();
    }
    
    public Node[] toArray() {
        final List<Node> preorder = new ArrayList<Node>();
        this.printAST(new StringBuilder(), preorder, null, "root", this.root, 0);
        return preorder.toArray(new Node[0]);
    }
    
    private void printAST(final StringBuilder sb, final List<Node> preorder, final Field field, final String name, final Node node, final int indent) {
        indent(sb, indent);
        if (node == null) {
            sb.append("[Object ");
            sb.append(name);
            sb.append(" null]\n");
            return;
        }
        if (preorder != null) {
            preorder.add(node);
        }
        final boolean isReference = field != null && field.isAnnotationPresent(Reference.class);
        final Class<?> clazz = node.getClass();
        String type = clazz.getName();
        type = type.substring(type.lastIndexOf(46) + 1, type.length());
        int truncate = type.indexOf("Node");
        if (truncate == -1) {
            truncate = type.indexOf("Statement");
        }
        if (truncate != -1) {
            type = type.substring(0, truncate);
        }
        type = type.toLowerCase();
        if (isReference) {
            type = "ref: " + type;
        }
        Symbol symbol;
        if (node instanceof IdentNode) {
            symbol = ((IdentNode)node).getSymbol();
        }
        else {
            symbol = null;
        }
        if (symbol != null) {
            type = type + ">" + symbol;
        }
        if (node instanceof Block && ((Block)node).needsScope()) {
            type += " <scope>";
        }
        final List<Field> children = new LinkedList<Field>();
        if (!isReference) {
            enqueueChildren(node, clazz, children);
        }
        String status = "";
        if (node instanceof Terminal && ((Terminal)node).isTerminal()) {
            status += " Terminal";
        }
        if (node instanceof Statement && ((Statement)node).hasGoto()) {
            status += " Goto ";
        }
        if (symbol != null) {
            status += symbol;
        }
        status = status.trim();
        if (!"".equals(status)) {
            status = " [" + status;
        }
        if (symbol != null) {
            String tname = ((Expression)node).getType().toString();
            if (tname.indexOf(46) != -1) {
                tname = tname.substring(tname.lastIndexOf(46) + 1, tname.length());
            }
            status = status + " (" + tname;
        }
        status = status + " @" + Debug.id(node);
        if (children.isEmpty()) {
            sb.append("[").append(type).append(' ').append(name).append(" = '").append(node).append("'").append(status).append("] ").append('\n');
        }
        else {
            sb.append("[").append(type).append(' ').append(name).append(' ').append(Token.toString(node.getToken())).append(status).append("]").append('\n');
            for (Field child : children) {
                if (child.isAnnotationPresent(Ignore.class)) {
                    continue;
                }
                Object value;
                try {
                    value = child.get(node);
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    Context.printStackTrace(e);
                    return;
                }
                if (value instanceof Node) {
                    this.printAST(sb, preorder, child, child.getName(), (Node)value, indent + 1);
                }
                else {
                    if (!(value instanceof Collection)) {
                        continue;
                    }
                    int pos = 0;
                    indent(sb, indent + 1);
                    sb.append('[').append(child.getName()).append("[0..").append(((Collection)value).size()).append("]]").append('\n');
                    for (Node member : (Collection)value) {
                        this.printAST(sb, preorder, child, child.getName() + "[" + pos++, member, indent + 2);
                    }
                }
            }
        }
    }
    
    private static void enqueueChildren(final Node node, final Class<?> nodeClass, final List<Field> children) {
        final Deque<Class<?>> stack = new ArrayDeque<Class<?>>();
        Class<?> clazz = nodeClass;
        do {
            stack.push(clazz);
            clazz = clazz.getSuperclass();
        } while (clazz != null);
        if (node instanceof TernaryNode) {
            stack.push(stack.removeLast());
        }
        final Iterator<Class<?>> iter = (node instanceof BinaryNode) ? stack.descendingIterator() : stack.iterator();
        while (iter.hasNext()) {
            final Class<?> c = iter.next();
            for (final Field f : ASTWriter.accessibleFields.get(c)) {
                try {
                    final Object child = f.get(node);
                    if (child != null) {
                        if (child instanceof Node) {
                            children.add(f);
                        }
                        else if (child instanceof Collection && !((Collection)child).isEmpty()) {
                            children.add(f);
                        }
                    }
                }
                catch (final IllegalArgumentException | IllegalAccessException e) {
                    return;
                }
            }
        }
    }
    
    private static void indent(final StringBuilder sb, final int indent) {
        for (int i = 0; i < indent; ++i) {
            for (int j = 0; j < 4; ++j) {
                sb.append(' ');
            }
        }
    }
    
    static {
        accessibleFields = new ClassValue<Field[]>() {
            @Override
            protected Field[] computeValue(final Class<?> type) {
                final Field[] declaredFields;
                final Field[] fields = declaredFields = type.getDeclaredFields();
                for (final Field f : declaredFields) {
                    f.setAccessible(true);
                }
                return fields;
            }
        };
    }
}
