program pointer_stmt
    implicit none

    integer :: p_scalar
    real    :: p_array

    pointer :: p_scalar, p_array(:)

    integer, target :: val = 42
    real, target :: arr(3) = [1.0, 2.0, 3.0]

    p_scalar => val
    p_array  => arr(1:2)

    print *, "Scalar pointer:", p_scalar
    print *, "Array pointer: ", p_array

    nullify(p_scalar, p_array)
    print *, "Still associated?", associated(p_scalar), associated(p_array)
end program pointer_stmt