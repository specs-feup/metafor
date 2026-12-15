package pt.up.fe.specs.fortran.ast.nodes.stmt.loop;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.expr.Expr;

import java.util.Collection;
import java.util.Optional;

public class ConcurrentControl extends FortranNode {
    public static final DataKey<String> INDEX_NAME = KeyFactory.string("indexName");

    public ConcurrentControl(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public String getIndexName() {
        return get(INDEX_NAME);
    }

    public Expr getLowerLimit() {
        return getChild(Expr.class, 0);
    }

    public Expr getUpperLimit() {
        return getChild(Expr.class, 1);
    }

    public Optional<Expr> getStep() {
        return getChildTry(Expr.class, 2);
    }

    @Override
    public String getCode() {
        var indexName = getIndexName();
        var lowerLimitCode = getLowerLimit().getCode();
        var upperLimitCode = getUpperLimit().getCode();
        var stepCode = getStep()
                .map(step -> ":" + step.getCode())
                .orElse("");

        return indexName + " = " + lowerLimitCode + ":" + upperLimitCode + stepCode;
    }
}
