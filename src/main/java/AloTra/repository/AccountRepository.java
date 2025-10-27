package AloTra.repository;

import AloTra.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    // Tương lai có thể thêm các hàm tìm kiếm khác (vd: findByUsername)
    Optional<Account> findByUsername(String username);
    Optional<Account> findByEmail(String email);
}
