PROGRAM POINTER_STMT
    IMPLICIT NONE

    INTEGER :: p_scalar
    REAL :: p_array

    POINTER :: p_scalar, p_array(:)

    INTEGER, TARGET :: val = 42
    REAL, TARGET :: arr(3) = [1.0, 2.0, 3.0]

    p_scalar => val
    p_array  => arr(1:2)

    PRINT *, "Scalar pointer:", p_scalar
    PRINT *, "Array pointer: ", p_array

    NULLIFY(p_scalar, p_array)
    PRINT *, "Still associated?", associated(p_scalar), associated(p_array)
END PROGRAM POINTER_STMT