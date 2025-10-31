package com.tunnelshare.repository;

import com.tunnelshare.entity.Tunnel;
import com.tunnelshare.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TunnelRepository extends JpaRepository<Tunnel, Long> {
    List<Tunnel> findByUser(User user);
    Optional<Tunnel> findByPublicUrl(String publicUrl);
}
