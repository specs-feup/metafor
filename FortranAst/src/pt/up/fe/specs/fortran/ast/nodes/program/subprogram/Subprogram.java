package pt.up.fe.specs.fortran.ast.nodes.program.subprogram;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.program.Execution;
import pt.up.fe.specs.fortran.ast.nodes.program.InternalSubprogramPart;
import pt.up.fe.specs.fortran.ast.nodes.program.Specification;
import pt.up.fe.specs.fortran.ast.nodes.stmt.Stmt;

import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public abstract class Subprogram extends FortranNode {
    public Subprogram(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    protected Stmt getStartStmt() {
        return getChild(Stmt.class, 0);
    }

    public Specification getSpecification() {
        return getChild(Specification.class, 1);
    }

    public Execution getExecution() {
        return getChild(Execution.class, 2);
    }

    public Optional<InternalSubprogramPart> getInternalPart() {
        return getChildTry(InternalSubprogramPart.class, 3);
    }

    protected Stmt getEndStmt() {
        return getChild(Stmt.class, getNumChildren() - 1);
    }

    public String getCode() {
        var startStmtCode = getStartStmt().getCode();
        var specificationCode = indent(getSpecification().getCode());
        var executionCode = indent(getExecution().getCode());
        var internalPartCode = getInternalPart()
                .map(InternalSubprogramPart::getCode)
                .orElse("");
        var endStmtCode = getEndStmt().getCode();

        return Stream.of(startStmtCode, specificationCode, executionCode, internalPartCode, endStmtCode)
                .filter(code -> !code.isBlank())
                .collect(Collectors.joining(ln()));
    }
}
