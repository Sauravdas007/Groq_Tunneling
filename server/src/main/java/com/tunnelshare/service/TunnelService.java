package com.tunnelshare.service;

import com.tunnelshare.entity.Tunnel;
import com.tunnelshare.entity.User;
import com.tunnelshare.repository.TunnelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TunnelService {

    private final TunnelRepository tunnelRepository;

    public Tunnel createTunnel(User user, int localPort, String protocol) {
        String uniqueUrl = UUID.randomUUID().toString().substring(0, 8) + ".tunnelshare.io";
        Tunnel tunnel = Tunnel.builder()
                .user(user)
                .localPort(localPort)
                .protocol(protocol)
                .publicUrl(uniqueUrl)
                .createdAt(LocalDateTime.now())
                .build();
        return tunnelRepository.save(tunnel);
    }

    public List<Tunnel> listTunnels(User user) {
        return tunnelRepository.findByUser(user);
    }

    public void deleteTunnel(User user, Long tunnelId) {
        Tunnel tunnel = tunnelRepository.findById(tunnelId)
                .orElseThrow(() -> new RuntimeException("Tunnel not found"));
        if (!tunnel.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        tunnelRepository.delete(tunnel);
    }
}

