package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.where.WhereConstruct;

import java.util.Collection;

public class ForallBodyWhereConstruct extends ForallBodyConstruct {
    public ForallBodyWhereConstruct(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public WhereConstruct getWhereConstruct() {
        return getChild(WhereConstruct.class, 0);
    }

    @Override
    public String getCode() {
        return getWhereConstruct().getCode();
    }
}
