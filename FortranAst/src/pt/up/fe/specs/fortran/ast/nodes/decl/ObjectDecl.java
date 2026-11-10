package pt.up.fe.specs.fortran.ast.nodes.decl;

import org.suikasoft.jOptions.Datakey.DataKey;
import org.suikasoft.jOptions.Datakey.KeyFactory;
import org.suikasoft.jOptions.Interfaces.DataStore;
import pt.up.fe.specs.fortran.ast.nodes.FortranNode;
import pt.up.fe.specs.fortran.ast.nodes.specification.coshape.CoarraySpec;
import pt.up.fe.specs.fortran.ast.nodes.specification.shape.ArraySpec;

import java.util.Collection;
import java.util.Optional;

public class ObjectDecl extends FortranNode {
    public static DataKey<String> NAME = KeyFactory.string("name");

    public ObjectDecl(DataStore data, Collection<? extends FortranNode> children) {
        super(data, children);
    }

    public String getName() {
        return get(NAME);
    }

    public Optional<ArraySpec> getArraySpec() {
        return getChildTry(ArraySpec.class, 0);
    }

    public Optional<CoarraySpec> getCoarraySpec() {
        return getChildTry(CoarraySpec.class, getNumChildren() - 1);
    }

    @Override
    public String getCode() {
        var arraySpecCode = getArraySpec().map(ArraySpec::getCode).orElse("");
        var coarraySpecCode = getCoarraySpec().map(CoarraySpec::getCode).orElse("");

        return getName() + arraySpecCode + coarraySpecCode;
    }
}
