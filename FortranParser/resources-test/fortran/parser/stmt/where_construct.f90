program where_construct
    implicit none

    real :: values(5) = [-4.0, 0.0, 2.0, -1.0, 5.0]
    real :: result(5)

    ! Masked array assignment across three mutually exclusive cases
    where (values > 0.0)
        result = 1.0 / values      ! Only runs where values > 0
    elsewhere (values < 0.0)
        result = abs(values)       ! Runs where values <= 0 AND values < 0
    elsewhere
        result = -99.0             ! Runs for remaining elements (values == 0)
    end where

    print *, "Values:", values
    print *, "Result:", result

end program where_construct