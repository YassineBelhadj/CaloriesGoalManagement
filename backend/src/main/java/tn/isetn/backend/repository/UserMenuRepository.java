package tn.isetn.backend.repository;

import tn.isetn.backend.entity.UserMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserMenuRepository extends JpaRepository<UserMenu, Long> {
    Optional<UserMenu> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}