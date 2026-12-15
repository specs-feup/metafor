package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.stmt.where.WhereStmt;

import java.util.Collection;

public class ForallBodyWhereStmt extends ForallBodyConstruct {
    public ForallBodyWhereStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public WhereStmt getWhereStmt() {
        return getChild(WhereStmt.class, 0);
    }

    @Override
    public String getCode() {
        return getWhereStmt().getCode();
    }
}
