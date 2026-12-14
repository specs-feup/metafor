program forall_construct
    implicit none

    integer :: i, j
    integer :: mat(3, 3)

    forall (i = 1:3, j = 1:3)
        mat(i, j) = 0
    end forall

    forall (i = 1:3, j = 1:3, i <= j)
        mat(i, j) = merge(1, 5, i == j)
    end forall

    print *, "Row 1:", mat(1, :)
    print *, "Row 2:", mat(2, :)
    print *, "Row 3:", mat(3, :)
end program forall_construct