package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;

import java.util.Collection;

public class ForallBodyForallConstruct extends ForallBodyConstruct {
    public ForallBodyForallConstruct(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public ForallConstruct getForallConstruct() {
        return getChild(ForallConstruct.class, 0);
    }
}
