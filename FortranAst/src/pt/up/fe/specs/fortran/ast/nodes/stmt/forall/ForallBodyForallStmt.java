package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;

public class ForallBodyForallStmt extends ForallBodyConstruct {
    public ForallBodyForallStmt(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public ForallStmt getForallStmt() {
        return getChild(ForallStmt.class, 0);
    }

    @Override
    public String getCode() {
        return getForallStmt().getCode();
    }
}
