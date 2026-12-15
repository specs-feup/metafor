package pt.up.fe.specs.fortran.ast.nodes.stmt.forall;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.program.construct.ExecConstruct;

import javax.naming.Name;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ForallConstruct extends ExecConstruct {
    public static final DataKey<Optional<Name>> NAME = KeyFactory.optional("name");

    public ForallConstruct(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public Optional<Name> getName() {
        return get(NAME);
    }

    public ForallConstructStmt getForallConstructStmt() {
        return getChild(ForallConstructStmt.class, 0);
    }

    public List<ForallBodyConstruct> getConstructs() {
        return getChildrenOf(ForallBodyConstruct.class);
    }

    public EndForallStmt getEndForallStmt() {
        return getChild(EndForallStmt.class, getNumChildren() - 1);
    }

    @Override
    public String getCode() {
        var forallConstructStmtCode = getForallConstructStmt().getCode();
        var constructsCode = getConstructs().stream()
                .map(construct -> indent(construct.getCode()) + ln())
                .collect(Collectors.joining());
        var endForallStmtCode = getEndForallStmt().getCode();

        return forallConstructStmtCode + ln() + constructsCode + endForallStmtCode;
    }
}
